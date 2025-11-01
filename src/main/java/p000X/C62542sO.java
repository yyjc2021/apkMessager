package p000X;

import com.facebook.endtoend.EndToEnd;
import com.facebook.messenger.platform_logger.MPLTracker;

/* renamed from: X.2sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62542sO implements C0KI {

    /* renamed from: $t */
    public final int f174$t;
    public final Object A00;
    public final Object A01;

    public C62542sO(Object obj, Object obj2, int i) {
        this.f174$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C0KI
    public final void Bw7(int i, boolean z) {
        C1R1 c1r1;
        Integer num;
        switch (this.f174$t) {
            case 0:
                if (i == 1 || i == 2) {
                    c1r1 = (C1R1) this.A01;
                    num = C0RG.A0Y;
                } else if (i == 3 || i == 4) {
                    c1r1 = (C1R1) this.A01;
                    num = C0RG.A01;
                } else {
                    c1r1 = (C1R1) this.A01;
                    num = C0RG.A00;
                }
                C1R1.A00(c1r1, num);
                break;
            case 1:
                if (!z && !EndToEnd.A05() && !EndToEnd.A04() && !EndToEnd.isRunningEndToEndTest()) {
                    C30651Ow c30651Ow = (C30651Ow) this.A00;
                    MPLTracker.interactionDropped(c30651Ow.A01, c30651Ow.A00);
                    break;
                }
                break;
            default:
                if (z) {
                    if (i == 3 || i == 4) {
                        C1Z8.A00((C1Z8) this.A01);
                        break;
                    }
                }
                break;
        }
    }
}
