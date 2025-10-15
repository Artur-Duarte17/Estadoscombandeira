package com.example.estadoscombandeira

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.estadoscombandeira.databinding.ActivityEstadoDetalheBinding

class EstadoDetalheActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEstadoDetalheBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEstadoDetalheBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1) Recuperar os dados enviados pela MainActivity
        val nome = intent.getStringExtra("nome") ?: "-"
        val capital = intent.getStringExtra("capital") ?: "-"
        val populacao = intent.getLongExtra("populacao", 0L)
        val regiao = intent.getStringExtra("regiao") ?: "-"
        val bandeiraResId = intent.getIntExtra("bandeiraResId", 0)

        // 2) Exibir na UI (usa defaults para evitar crashes se algo vier nulo/0)
        if (bandeiraResId != 0) binding.imgBandeira.setImageResource(bandeiraResId)
        binding.txtNome.text = "Nome: $nome"
        binding.txtCapital.text = "Capital: $capital"
        binding.txtPopulacao.text = "População: %,d".format(populacao) // 1.234.567
        binding.txtRegiao.text = "Região: $regiao"
    }
}
