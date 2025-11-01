package androidx.compose.foundation.gestures;

import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C58566TSu;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60138UAd;
import p000X.U0P;
import p000X.U7L;
import p000X.UAT;

/* loaded from: classes11.dex */
public final class ScrollableNestedScrollConnection implements UAT {
    public U7L A00;
    public boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    @Override // p000X.UAT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object CLP(InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        U0P u0p;
        long jA01;
        long j3;
        if (U0P.A00(1, interfaceC09350Kg)) {
            u0p = (U0P) interfaceC09350Kg;
            int i = u0p.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0p.A00 = i - Integer.MIN_VALUE;
            } else {
                u0p = new U0P(this, interfaceC09350Kg, 1);
            }
        }
        Object objAP8 = u0p.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = u0p.A00;
        if (i2 == 0) {
            C0AX.A01(objAP8);
            if (!this.A01) {
                jA01 = 0;
                return new C58566TSu(jA01);
            }
            U7L u7l = this.A00;
            if (((ScrollingLogic) u7l).A0B) {
                j3 = 0;
                jA01 = C58566TSu.A01(j2, j3);
                return new C58566TSu(jA01);
            }
            u0p.A01 = j2;
            u0p.A00 = 1;
            objAP8 = u7l.AP8(u0p, j2);
            if (objAP8 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j2 = u0p.A01;
            C0AX.A01(objAP8);
        }
        j3 = ((C58566TSu) objAP8).A00;
        jA01 = C58566TSu.A01(j2, j3);
        return new C58566TSu(jA01);
    }

    @Override // p000X.UAT
    public long CLT(long j, long j2, int i) {
        if (!this.A01) {
            return 0L;
        }
        ScrollingLogic scrollingLogic = (ScrollingLogic) this.A00;
        if (scrollingLogic.A06.Bax()) {
            return 0L;
        }
        InterfaceC60138UAd interfaceC60138UAd = scrollingLogic.A06;
        float fA01 = scrollingLogic.A01(j2);
        if (scrollingLogic.A0C) {
            fA01 *= -1.0f;
        }
        float fAP0 = interfaceC60138UAd.AP0(fA01);
        if (scrollingLogic.A0C) {
            fAP0 *= -1.0f;
        }
        return scrollingLogic.A02(fAP0);
    }

    @Override // p000X.UAT
    public /* synthetic */ Object CLW(InterfaceC09350Kg interfaceC09350Kg, long j) {
        return new C58566TSu(0L);
    }

    @Override // p000X.UAT
    public /* synthetic */ long CLX(long j, int i) {
        return 0L;
    }
}
