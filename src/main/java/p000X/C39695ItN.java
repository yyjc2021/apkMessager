package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.ItN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39695ItN extends CQF {
    public boolean A00 = true;

    public C39695ItN() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39695ItN) && this.A00 == ((C39695ItN) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("NavigateToMetaAIThread(shouldOpenKeyBoard=", ')', this.A00);
    }
}
