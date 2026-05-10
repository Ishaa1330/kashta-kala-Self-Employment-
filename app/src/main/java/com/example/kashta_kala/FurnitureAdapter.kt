package com.example.kashta_kala



    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import android.widget.ImageView
    import android.widget.TextView
    import androidx.recyclerview.widget.RecyclerView

    class FurnitureAdapter(
        private val furnitureList: List<FurnitureModel>
    ) : RecyclerView.Adapter<FurnitureAdapter.ViewHolder>() {

        class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

            val image: ImageView =
                itemView.findViewById(R.id.furnitureImage)

            val name: TextView =
                itemView.findViewById(R.id.furnitureName)

            val price: TextView =
                itemView.findViewById(R.id.furniturePrice)
        }

        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): ViewHolder {

            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_furniture, parent, false)

            return ViewHolder(view)
        }

        override fun onBindViewHolder(
            holder: ViewHolder,
            position: Int
        ) {

            val furniture = furnitureList[position]

            holder.image.setImageResource(furniture.image)
            holder.name.text = furniture.name
            holder.price.text = furniture.price
        }

        override fun getItemCount(): Int {
            return furnitureList.size
        }
    }
