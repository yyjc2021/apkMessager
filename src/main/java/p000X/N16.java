package p000X;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class N16 {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public final Bundle A00() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("InputAutocomplete", this.A04);
        bundleA0G.putString("PlaceHolder", this.A09);
        bundleA0G.putString("DetectionResult", this.A03);
        bundleA0G.putString("Message", null);
        bundleA0G.putString("InputType", this.A07);
        bundleA0G.putString("InputId", this.A05);
        bundleA0G.putString("InputName", this.A06);
        bundleA0G.putString("AutofillTag", this.A01);
        bundleA0G.putString("label", this.A08);
        bundleA0G.putString("detected_autofill_tag", this.A02);
        bundleA0G.putBoolean("is_valid_credit_card", this.A0C);
        bundleA0G.putBoolean("is_digit", this.A0A);
        bundleA0G.putBoolean("is_luhn_compliant", this.A0B);
        bundleA0G.putInt("text_length", this.A00);
        return bundleA0G;
    }
}
