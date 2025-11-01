package p000X;

import com.fasterxml.jackson.annotation.JsonProperty;

/* loaded from: classes5.dex */
public final class A27 {

    @JsonProperty("brightness")
    public final float brightness;

    @JsonProperty("contrast")
    public final float contrast;

    @JsonProperty("filterName")
    public final String filterName;

    @JsonProperty("hue")
    public final float hue;

    @JsonProperty("hueColorize")
    public final boolean isHueColorize;

    @JsonProperty("saturation")
    public final float saturation;

    public A27(String str, float f, float f2) {
        this.filterName = str;
        this.saturation = 0.0f;
        this.brightness = f;
        this.contrast = f2;
        this.hue = 0.0f;
        this.isHueColorize = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        A27 a27 = obj instanceof A27 ? (A27) obj : null;
        if (a27 != null && Float.compare(a27.saturation, this.saturation) == 0 && Float.compare(a27.brightness, this.brightness) == 0 && Float.compare(a27.contrast, this.contrast) == 0 && Float.compare(a27.hue, this.hue) == 0 && this.isHueColorize == a27.isHueColorize) {
            return C24750yX.areEqual(this.filterName, a27.filterName);
        }
        return false;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.filterName);
        float f = this.saturation;
        int iFloatToIntBits = (iA03 + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.brightness;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        float f3 = this.contrast;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f3 == 0.0f ? 0 : Float.floatToIntBits(f3))) * 31;
        float f4 = this.hue;
        return ((iFloatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31) + (this.isHueColorize ? 1 : 0);
    }

    public A27() {
        this("default", 0.0f, 0.0f);
    }
}
