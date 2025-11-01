package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.TGd */
/* loaded from: classes11.dex */
public final class C58444TGd {
    public static final C58444TGd A02;
    public float A00;
    public C22180su A01;

    static {
        C22180su c22180su = new C22180su(0.0f, 0.0f);
        C58444TGd c58444TGd = new C58444TGd();
        c58444TGd.A00 = 0.0f;
        c58444TGd.A01 = c22180su;
        if (Float.isNaN(0.0f)) {
            throw AnonymousClass001.A0L("current must not be NaN");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c58444TGd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58444TGd) {
                C58444TGd c58444TGd = (C58444TGd) obj;
                if (this.A00 != c58444TGd.A00 || !C24750yX.areEqual(this.A01, c58444TGd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AbstractC36435HSq.A09(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProgressBarRangeInfo(current=");
        sbA0k.append(this.A00);
        sbA0k.append(AnonymousClass000.A00(158));
        sbA0k.append(this.A01);
        sbA0k.append(", steps=");
        return AbstractC36440HSv.A0h(sbA0k, 0);
    }
}
