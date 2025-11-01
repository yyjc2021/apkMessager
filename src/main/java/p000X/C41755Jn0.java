package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Jn0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41755Jn0 {
    public J18 A00 = new C39584Ira(new C41765JnA(null, null, null, null, null, null));
    public boolean A03 = false;
    public String A01 = null;
    public String A02 = null;

    public C41755Jn0() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C41755Jn0 A00(J18 j18, String str, String str2, boolean z) {
        C24750yX.A0G(j18, 0);
        C41755Jn0 c41755Jn0 = new C41755Jn0();
        c41755Jn0.A00 = j18;
        c41755Jn0.A03 = z;
        c41755Jn0.A01 = str;
        c41755Jn0.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41755Jn0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41755Jn0) {
                C41755Jn0 c41755Jn0 = (C41755Jn0) obj;
                if (!C24750yX.areEqual(this.A00, c41755Jn0.A00) || this.A03 != c41755Jn0.A03 || !C24750yX.areEqual(this.A01, c41755Jn0.A01) || !C24750yX.areEqual(this.A02, c41755Jn0.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(C18N.A06(this.A00), this.A03) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DeterministicThreadUIState(content=");
        sbA0k.append(this.A00);
        sbA0k.append(", streamFinished=");
        sbA0k.append(this.A03);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A01);
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
