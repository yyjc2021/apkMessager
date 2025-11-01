package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JrO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41903JrO {
    public J1D A00;
    public Boolean A01;

    public C41903JrO(J1D j1d, Boolean bool) {
        this.A00 = j1d;
        this.A01 = bool;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(J1D j1d, C41903JrO c41903JrO, C0WC c0wc) {
        c0wc.D60(new C41903JrO(j1d, c41903JrO.A01));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41903JrO) {
                C41903JrO c41903JrO = (C41903JrO) obj;
                if (!C24750yX.areEqual(this.A00, c41903JrO.A00) || !C24750yX.areEqual(this.A01, c41903JrO.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(nuxState=");
        sbA0k.append(this.A00);
        sbA0k.append(", voiceSetting=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C41903JrO() {
        this.A00 = null;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
