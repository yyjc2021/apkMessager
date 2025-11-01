package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jn4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41759Jn4 {
    public AbstractC40107J0w A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    @NeverInline
    public static final C41759Jn4 A00(AbstractC40107J0w abstractC40107J0w, String str, boolean z, boolean z2, boolean z3) {
        C18P.A1J(abstractC40107J0w, str);
        C41759Jn4 c41759Jn4 = new C41759Jn4();
        c41759Jn4.A04 = z;
        c41759Jn4.A00 = abstractC40107J0w;
        c41759Jn4.A02 = z2;
        c41759Jn4.A01 = str;
        c41759Jn4.A03 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41759Jn4;
    }

    public static boolean A01(C41759Jn4 c41759Jn4, Object obj, C0WC c0wc, boolean z) {
        return c0wc.AH4(obj, A00(c41759Jn4.A00, c41759Jn4.A01, c41759Jn4.A04, z, c41759Jn4.A03));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41759Jn4) {
                C41759Jn4 c41759Jn4 = (C41759Jn4) obj;
                if (this.A04 != c41759Jn4.A04 || !C24750yX.areEqual(this.A00, c41759Jn4.A00) || this.A02 != c41759Jn4.A02 || !C24750yX.areEqual(this.A01, c41759Jn4.A01) || this.A03 != c41759Jn4.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A01, AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A04)), this.A02)), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationUiState(isKeyboardVisible=");
        sbA0k.append(this.A04);
        sbA0k.append(", contentState=");
        sbA0k.append(this.A00);
        sbA0k.append(", disableInput=");
        sbA0k.append(this.A02);
        sbA0k.append(", placeholderText=");
        sbA0k.append(this.A01);
        sbA0k.append(", isImagineUpsellBannerVisible=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
