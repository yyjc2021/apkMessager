package p000X;

import android.view.DragEvent;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S6M extends AbstractC58722TbZ implements InterfaceC60171UCb, UCX, U6A {
    public S6M A01;
    public Object A02 = C210259zb.A00;
    public long A00 = 0;

    public S6M() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A0F(C57096Sdn c57096Sdn) {
        S6M s6m = this.A01;
        if (s6m != null) {
            s6m.A0F(c57096Sdn);
        }
        this.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r0
      0x0027: PHI (r0v10 X.S6M) = (r0v6 X.S6M), (r0v11 X.S6M) binds: [B:25:0x0054, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d A[PHI: r0
      0x003d: PHI (r0v8 X.S6M) = (r0v6 X.S6M), (r0v11 X.S6M) binds: [B:22:0x003b, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(C57096Sdn c57096Sdn) {
        InterfaceC60171UCb interfaceC60171UCb;
        S6M s6m;
        S6M s6m2 = this.A01;
        if (s6m2 != null) {
            DragEvent dragEvent = c57096Sdn.A00;
            if (AbstractC57383SmN.A00(s6m2, AbstractC56225RyY.A0O(dragEvent.getX(), dragEvent.getY()))) {
                s6m = s6m2;
            } else {
                if (this.A03.A09) {
                    C03G c03g = new C03G();
                    AbstractC58545TNe.A02(this, new C29972E3n(1, c03g, c57096Sdn, this));
                    interfaceC60171UCb = (InterfaceC60171UCb) c03g.element;
                } else {
                    interfaceC60171UCb = null;
                }
                s6m = (S6M) interfaceC60171UCb;
                if (s6m != null) {
                    if (s6m2 == null) {
                        s6m.A0G(c57096Sdn);
                    }
                } else if (s6m2 != null) {
                    s6m2.A0F(c57096Sdn);
                }
            }
            if (!C24750yX.areEqual(s6m, s6m2)) {
                if (s6m != null) {
                    s6m.A0G(c57096Sdn);
                }
                if (s6m2 != null) {
                }
            } else if (s6m != null) {
            }
        }
        this.A01 = s6m;
    }

    public boolean A0H(C57096Sdn c57096Sdn) {
        S6M s6m = this.A01;
        if (s6m == null) {
            return false;
        }
        return s6m.A0H(c57096Sdn);
    }

    @Override // p000X.InterfaceC60171UCb
    public Object BKz() {
        return this.A02;
    }

    @Override // p000X.UCX
    public /* synthetic */ void CKD(InterfaceC60153UAx interfaceC60153UAx) {
    }

    @Override // p000X.UCX
    public void COx(long j) {
        this.A00 = j;
    }
}
