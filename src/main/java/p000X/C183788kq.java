package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183788kq extends C0JW implements InterfaceC21954AdD {
    public static final C135416Wm A03;
    public String A00;
    public boolean A01;
    public boolean A02;

    static {
        C135416Wm c135416Wm = C135416Wm.A01;
        A03 = new C135416Wm(ImmutableList.m410of());
    }

    public C183788kq(String str, boolean z, boolean z2) {
        this.A00 = str;
        this.A02 = z;
        this.A01 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC21954AdD
    public int BS6() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C183788kq) {
                C183788kq c183788kq = (C183788kq) obj;
                if (!C24750yX.areEqual(this.A00, c183788kq.A00) || this.A02 != c183788kq.A02 || this.A01 != c183788kq.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC93734aB.A03(this.A00), this.A02), this.A01);
    }
}
