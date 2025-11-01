package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JrL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41900JrL {
    public String A00;

    public C41900JrL(String str) {
        this.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static boolean A00(C41764Jn9 c41764Jn9, Object obj, String str, C0WC c0wc) {
        return c0wc.AH4(obj, new C41764Jn9(new KOJ(new C41900JrL(str)), c41764Jn9.A03, c41764Jn9.A05, c41764Jn9.A04, c41764Jn9.A01, c41764Jn9.A00));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C41900JrL) || !C24750yX.areEqual(this.A00, ((C41900JrL) obj).A00)) {
                return false;
            }
            "".equals("");
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC93734aB.A03(this.A00) + 1231) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ErrorInfo(errorMessage=");
        sbA0k.append(this.A00);
        AbstractC36437HSs.A1Y(sbA0k, ", canRetry=");
        sbA0k.append(AbstractC22351AkC.A00(90));
        return AbstractC22360AkL.A0t("", sbA0k);
    }

    public C41900JrL() {
        this.A00 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
