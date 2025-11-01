package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9RW */
/* loaded from: classes5.dex */
public final class C9RW extends AbstractC201259gm {
    public boolean A00;

    public C9RW(boolean z) {
        this.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C9RW) && this.A00 == ((C9RW) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("TransitionComplete(enableCamera=", ')', this.A00);
    }
}
