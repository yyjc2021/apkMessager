package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public final class GRY {
    public EnumC34131dQ A00;
    public E7D A01;
    public UBW A02;
    public InterfaceC165347no A03;
    public Boolean A04;
    public Boolean A05;
    public CharSequence A06;
    public CharSequence A07;
    public CharSequence A08;
    public String A09;

    public GRY(GLA gla) {
        C2N6.A06(gla);
        this.A03 = gla.A03;
        this.A02 = gla.A02;
        this.A06 = gla.A06;
        this.A04 = gla.A04;
        this.A00 = gla.A00;
        this.A09 = gla.A09;
        this.A07 = gla.A07;
        this.A01 = gla.A01;
        this.A08 = gla.A08;
        this.A05 = gla.A05;
    }

    public static GRY A00() {
        return new GRY();
    }

    public static void A01(Context context, GRY gry, int i) {
        gry.A02(context.getString(i));
    }

    public void A02(CharSequence charSequence) {
        this.A08 = charSequence;
        ECF.A1Y(charSequence);
    }

    public GRY() {
    }
}
