package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.QOi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53566QOi {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final Boolean A05;
    public final Boolean A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final C53566QOi A0B;
    public final /* synthetic */ int A0C;

    public C53566QOi(C53566QOi c53566QOi, Boolean bool, Boolean bool2, String str, String str2, String str3, float f, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A0C = i5;
        String strA0b = str;
        String str4 = str2;
        String str5 = str3;
        if (z) {
            strA0b = StringFormatUtil.formatStrLocaleSafe("%s:%s:%s", str, str2 == null ? "" : str4, str3 == null ? "" : str5);
            C24750yX.A0C(strA0b);
        } else if (str2 != null) {
            strA0b = AbstractC10760Rg.A0b(str, str2, ':');
        }
        this.A0A = strA0b;
        this.A08 = str;
        this.A09 = str2;
        this.A05 = bool;
        this.A06 = bool2;
        this.A02 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A01 = i4;
        this.A07 = str3;
        this.A00 = f;
        this.A0B = c53566QOi;
    }

    public int hashCode() {
        int i = this.A0C;
        return i <= 0 ? super.hashCode() : i;
    }
}
