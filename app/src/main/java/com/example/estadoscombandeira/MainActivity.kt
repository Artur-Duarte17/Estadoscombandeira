package com.example.estadoscombandeira

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.estadoscombandeira.EstadoDetalheActivity
import com.example.estadoscombandeira.R
import com.example.estadoscombandeira.databinding.ActivityMainBinding // gerado do activity_main.xml
import com.example.recyclerview.data.Estado
import com.example.recyclerview.ui.PostsListAdaptar

class MainActivity : AppCompatActivity() {
    // ViewBinding evita findViewById e dá acesso tipado às views
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // "Infla" o XML em memória e captura as referências
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1) Fonte de dados (exemplos). Depois você completa os 27.
        val estados =
            listOf(
                Estado("Acre", "Rio Branco", 906_876, "Norte", R.drawable.ac),
                Estado("Alagoas", "Maceió", 3_395_954, "Nordeste", R.drawable.al),
                Estado("Amapá", "Macapá", 877_613, "Norte", R.drawable.ap),
                // ... adicione o restante
            )

        // 2) Configuração do RecyclerView: layout vertical + adapter com callback de clique
        binding.recycleView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity) // lista vertical
            adapter =
                PostsListAdaptar(estados) { estadoClicado ->
                    // 3) Clique em uma linha → montar Intent e abrir detalhes
                    val i =
                        Intent(this@MainActivity, EstadoDetalheActivity::class.java).apply {
                            putExtra("nome", estadoClicado.nome)
                            putExtra("capital", estadoClicado.capital)
                            putExtra("populacao", estadoClicado.populacao)
                            putExtra("regiao", estadoClicado.regiao)
                            putExtra("bandeiraResId", estadoClicado.bandeiraResId)
                        }
                    startActivity(i)
                }
        }
    }
}
