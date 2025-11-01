package p000X;

import android.util.Property;
import android.view.View;

/* renamed from: X.SlP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57326SlP {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;

    public void A00(View view) {
        float f = this.A05;
        float f2 = this.A06;
        float f3 = this.A07;
        float f4 = this.A03;
        float f5 = this.A04;
        float f6 = this.A00;
        float f7 = this.A01;
        float f8 = this.A02;
        Property property = S8n.A01;
        view.setTranslationX(f);
        view.setTranslationY(f2);
        view.setTranslationZ(f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C57326SlP)) {
            return false;
        }
        C57326SlP c57326SlP = (C57326SlP) obj;
        return c57326SlP.A05 == this.A05 && c57326SlP.A06 == this.A06 && c57326SlP.A07 == this.A07 && c57326SlP.A03 == this.A03 && c57326SlP.A04 == this.A04 && c57326SlP.A00 == this.A00 && c57326SlP.A01 == this.A01 && c57326SlP.A02 == this.A02;
    }

    public int hashCode() {
        float f = this.A05;
        int iA06 = AbstractC50866Og1.A06((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)), f) * 31;
        float f2 = this.A06;
        int iA062 = (iA06 + AbstractC50866Og1.A06((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)), f2)) * 31;
        float f3 = this.A07;
        int iA063 = (iA062 + AbstractC50866Og1.A06((f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1)), f3)) * 31;
        float f4 = this.A03;
        int iA064 = (iA063 + AbstractC50866Og1.A06((f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1)), f4)) * 31;
        float f5 = this.A04;
        int iA065 = (iA064 + AbstractC50866Og1.A06((f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1)), f5)) * 31;
        float f6 = this.A00;
        int iA066 = (iA065 + AbstractC50866Og1.A06((f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1)), f6)) * 31;
        float f7 = this.A01;
        int iA067 = (iA066 + AbstractC50866Og1.A06((f7 > 0.0f ? 1 : (f7 == 0.0f ? 0 : -1)), f7)) * 31;
        float f8 = this.A02;
        return iA067 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0);
    }
}
