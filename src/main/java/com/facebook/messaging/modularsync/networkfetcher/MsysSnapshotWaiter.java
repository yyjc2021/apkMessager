package com.facebook.messaging.modularsync.networkfetcher;

import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C29004Dku;
import p000X.C2C4;
import p000X.C2Vx;
import p000X.C2YX;
import p000X.C47762Mnm;
import p000X.ECD;
import p000X.InterfaceC09350Kg;

/* loaded from: classes9.dex */
public final class MsysSnapshotWaiter {
    public int A00;
    public C2Vx A01;
    public ECD A02;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[Catch: all -> 0x0090, TRY_ENTER, TryCatch #0 {all -> 0x0090, blocks: (B:31:0x0068, B:32:0x0072, B:41:0x008f, B:22:0x0057, B:24:0x005b, B:26:0x005f), top: B:47:0x0057, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:31:0x0068, B:32:0x0072, B:41:0x008f, B:22:0x0057, B:24:0x005b, B:26:0x005f), top: B:47:0x0057, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004Dku;
        MsysSnapshotWaiter msysSnapshotWaiter;
        boolean z;
        if (C29004Dku.A02(5, interfaceC09350Kg)) {
            c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004Dku = new C29004Dku(this, interfaceC09350Kg, 5);
            }
        }
        Object obj = c29004Dku.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004Dku.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            ECD ecd = this.A02;
            c29004Dku.A01 = this;
            c29004Dku.A00 = 1;
            if (ecd.AAi(c29004Dku) == c0ay) {
                return c0ay;
            }
            msysSnapshotWaiter = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            msysSnapshotWaiter = (MsysSnapshotWaiter) c29004Dku.A01;
            C0AX.A01(obj);
        }
        C2YX c2yxA00 = msysSnapshotWaiter.A01.A00(msysSnapshotWaiter.A00);
        C2C4 c2c4 = new C2C4();
        if (c2yxA00 != null) {
            C47762Mnm c47762Mnm = new C47762Mnm(c2c4);
            synchronized (c2yxA00) {
                try {
                    if (c2yxA00.A05) {
                        z = true;
                        if (z) {
                            ((C2C4) c47762Mnm.A00).A0U(C0Es.A00);
                        } else {
                            c2yxA00.A06.add(c47762Mnm);
                        }
                    } else {
                        if (c2yxA00.A04) {
                            if (!c2yxA00.A03) {
                            }
                            if (z) {
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                    return C0Es.A00;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c29004Dku.A01 = null;
        c29004Dku.A00 = 2;
        if (c2c4.AAi(c29004Dku) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
