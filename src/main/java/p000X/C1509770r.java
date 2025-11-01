package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1509770r implements InterfaceC21900AcK {
    public final ThreadKey A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    @NeverInline
    public C1509770r(C157847aj c157847aj) {
        this.A01 = c157847aj.A01;
        this.A02 = c157847aj.A02;
        this.A03 = c157847aj.A03;
        this.A04 = c157847aj.A04;
        this.A00 = c157847aj.A00;
    }

    public C1509770r(ThreadKey threadKey) {
        this.A01 = false;
        this.A02 = false;
        this.A03 = false;
        this.A04 = false;
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1509770r) {
                C1509770r c1509770r = (C1509770r) obj;
                if (this.A01 != c1509770r.A01 || this.A02 != c1509770r.A02 || this.A03 != c1509770r.A03 || this.A04 != c1509770r.A04 || !C24750yX.areEqual(this.A00, c1509770r.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A01), this.A02), this.A03), this.A04));
    }
}
