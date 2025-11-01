package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.SlX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57333SlX {
    public long A00;
    public long A01;
    public boolean A02;

    public final C57333SlX A00(C57333SlX c57333SlX) {
        long jA02 = C58570TUn.A02(this.A01, c57333SlX.A01);
        long jMax = Math.max(this.A00, c57333SlX.A00);
        boolean z = this.A02;
        C57333SlX c57333SlX2 = new C57333SlX();
        c57333SlX2.A01 = jA02;
        c57333SlX2.A00 = jMax;
        c57333SlX2.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57333SlX2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57333SlX) {
                C57333SlX c57333SlX = (C57333SlX) obj;
                if (this.A01 != c57333SlX.A01 || this.A00 != c57333SlX.A00 || this.A02 != c57333SlX.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A01)), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MouseWheelScrollDelta(value=");
        C58570TUn.A04(this.A01, sbA0k);
        sbA0k.append(", timeMillis=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldApplyImmediately=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
