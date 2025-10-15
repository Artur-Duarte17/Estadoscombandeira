package com.example.recyclerview.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.estadoscombandeira.databinding.PostItemBinding // gerado a partir do post_item.xml
import com.example.recyclerview.data.Estado

// Adapter recebe a lista e um callback de clique (para abrir a tela de detalhes)
class PostsListAdaptar(
    private val estados: List<Estado>, // Fonte de dados da lista
    private val onItemClick: (Estado) -> Unit, // Ação ao clicar numa linha
) : RecyclerView.Adapter<PostsListAdaptar.ViewHolder>() {
    // ViewHolder "segura" as referências de views de UMA linha (post_item.xml)
    class ViewHolder(
        private val binding: PostItemBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        // Preenche a célula com o conteúdo de 1 Estado
        fun bind(
            estado: Estado,
            onClick: (Estado) -> Unit,
        ) = with(binding) {
            imgBandeira.setImageResource(estado.bandeiraResId) // imagem
            txtNome.text = estado.nome // texto
            root.setOnClickListener { onClick(estado) } // clique da célula
        }
    }

    // Inflar o layout do item e criar um ViewHolder novo quando necessário
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = PostItemBinding.inflate(inflater, parent, false)
        return ViewHolder(binding)
    }

    // Reusar um ViewHolder, preenchendo com o Estado da posição 'position'
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int,
    ) {
        val estado = estados[position]
        holder.bind(estado, onItemClick)
    }

    // Quantidade de linhas da lista
    override fun getItemCount(): Int = estados.size
}
