package p000X;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.1uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43141uv extends AbstractC878247c {
    public final C43121ut A00;
    public final /* synthetic */ AtomicReferenceArray A01;

    public C43141uv(C43121ut c43121ut, C43141uv c43141uv, int i, long j) {
        super(c43141uv, i, j);
        this.A00 = c43121ut;
        this.A01 = new AtomicReferenceArray(AbstractC43131uu.A01 * 2);
    }

    @Override // p000X.AbstractC878247c
    public int A04() {
        return AbstractC43131uu.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        r3.set(r1, null);
     */
    @Override // p000X.AbstractC878247c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(int i) {
        int i2 = AbstractC43131uu.A01;
        boolean z = false;
        if (i >= i2) {
            z = true;
            i -= i2;
        }
        AtomicReferenceArray atomicReferenceArray = this.A01;
        int i3 = i * 2;
        atomicReferenceArray.get(i3);
        while (true) {
            Object obj = atomicReferenceArray.get(i3 + 1);
            if ((obj instanceof InterfaceC88844Cg) || (obj instanceof C5LJ)) {
                if (A0A(i, obj, z ? AbstractC43131uu.A0A : AbstractC43131uu.A09)) {
                    atomicReferenceArray.set(i3, null);
                    A09(i, !z);
                    break;
                }
            } else {
                if (obj == AbstractC43131uu.A0A || obj == AbstractC43131uu.A09) {
                    break;
                }
                if (obj != AbstractC43131uu.A0F && obj != AbstractC43131uu.A0G) {
                    if (obj != AbstractC43131uu.A07 && obj != AbstractC43131uu.A03 && obj != AbstractC43131uu.A04) {
                        throw C18P.A0d(obj, "unexpected state: ", AnonymousClass001.A0k());
                    }
                    return;
                }
            }
        }
        if (z) {
            C24750yX.A0F(this.A00);
        }
    }

    public final void A09(int i, boolean z) {
        if (z) {
            C43121ut c43121ut = this.A00;
            if (c43121ut == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            c43121ut.A0M((super.A00 * AbstractC43131uu.A01) + i);
        }
        A05();
    }

    public final boolean A0A(int i, Object obj, Object obj2) {
        return C1DV.A00(obj, obj2, this.A01, (i * 2) + 1);
    }
}
