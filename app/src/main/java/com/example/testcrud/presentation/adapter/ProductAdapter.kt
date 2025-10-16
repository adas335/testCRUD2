package com.example.testcrud.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.testcrud.data.model.ProductModel
import com.example.testcrud.databinding.ItemsProductoBinding
//import com.example.testcrud.UtilsCommon
import pe.pcs.libpcs.UtilsCommon

class ProductAdapter(
    private val listener: IOnClickListener
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var lista = emptyList<ProductModel>()

    interface IOnClickListener {
        fun clickEditar(productModel: ProductModel)
        fun clickEliminar(productModel: ProductModel)
    }

    inner class ProductViewHolder(private val binding: ItemsProductoBinding) : RecyclerView.ViewHolder(binding.root) {
        fun enlazar(productModel: ProductModel) {
            binding.tvTitulo.text = productModel.descripcion
            binding.tvCodigoBarra.text = productModel.codigobarra
            binding.tvPrecio.text = UtilsCommon.formatFromDoubleToString(productModel.precio)
            binding.tvCategoria.text = productModel.categoria

            binding.ibEditar.setOnClickListener {
                listener.clickEditar(productModel)
            }

            binding.ibEliminar.setOnClickListener {
                listener.clickEliminar(productModel)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        return ProductViewHolder(
            ItemsProductoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun getItemCount(): Int {
        return lista.size
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.enlazar(lista[position])
    }

    fun setLista(_lista: List<ProductModel>) {
        this.lista = _lista
        notifyDataSetChanged()
    }


}