package org.example.Model;

import com.google.gson.annotations.SerializedName;

// esto es por si el objeto es llamado en otras monedas y conversion_rate es un objetos llamando multiples monedas
public class conversion_rate {
    @SerializedName("conversion_rate")
    private double conversion_rate;
}
