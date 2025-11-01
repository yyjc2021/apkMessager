package com.mapbox.mapboxsdk.style.layers;

import com.google.gson.JsonArray;
import com.mapbox.mapboxsdk.MapStrictMode;
import com.mapbox.mapboxsdk.exceptions.ConversionException;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.style.expressions.Expression;
import com.mapbox.mapboxsdk.utils.ColorUtils;

/* loaded from: classes10.dex */
public class PropertyValue {
    public static final String TAG = "Mbgl-PropertyValue";
    public final String name;
    public final Object value;

    public PropertyValue(String str, Object obj) {
        this.name = str;
        this.value = obj;
    }

    public Integer getColorInt() {
        Integer numValueOf = null;
        if (isValue()) {
            Object obj = this.value;
            if (obj instanceof String) {
                try {
                    numValueOf = Integer.valueOf(ColorUtils.rgbaToColor((String) obj));
                    return numValueOf;
                } catch (ConversionException e) {
                    Logger.m431e(TAG, String.format("%s could not be converted to a Color int: %s", this.name, e.getMessage()));
                    MapStrictMode.strictModeViolation(e);
                    return numValueOf;
                }
            }
        }
        Logger.m431e(TAG, String.format("%s is not a String value and can not be converted to a color it", this.name));
        return null;
    }

    public Expression getExpression() {
        if (isExpression()) {
            Object obj = this.value;
            return obj instanceof JsonArray ? Expression.Converter.convert((JsonArray) obj) : (Expression) obj;
        }
        Logger.m437w(TAG, String.format("%s not an expression, try PropertyValue#getValue()", this.name));
        return null;
    }

    public Object getValue() {
        if (isValue()) {
            return this.value;
        }
        Logger.m437w(TAG, String.format("%s not a value, try PropertyValue#getExpression()", this.name));
        return null;
    }

    public boolean isExpression() {
        if (isNull()) {
            return false;
        }
        Object obj = this.value;
        return (obj instanceof JsonArray) || (obj instanceof Expression);
    }

    public boolean isNull() {
        return this.value == null;
    }

    public boolean isValue() {
        return (isNull() || isExpression()) ? false : true;
    }

    public String toString() {
        return String.format("%s: %s", this.name, this.value);
    }
}
