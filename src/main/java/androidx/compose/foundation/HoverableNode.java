package androidx.compose.foundation;

import p000X.AbstractC42681u7;
import p000X.AbstractC58722TbZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22460Am0;
import p000X.C29009Dkz;
import p000X.C44832L7p;
import p000X.C4D0;
import p000X.C58597TYv;
import p000X.C58600TYy;
import p000X.C58601TYz;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60160UBq;
import p000X.InterfaceC60170UCa;
import p000X.SUB;
import p000X.TCs;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class HoverableNode extends AbstractC58722TbZ implements InterfaceC60170UCa {
    public InterfaceC60160UBq A00;
    public C58600TYy A01;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(HoverableNode hoverableNode, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C58600TYy c58600TYy;
        if (C22460Am0.A02(0, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(hoverableNode, interfaceC09350Kg, 0);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (hoverableNode.A01 == null) {
                c58600TYy = new C58600TYy();
                InterfaceC60160UBq interfaceC60160UBq = hoverableNode.A00;
                c22460Am0.A01 = c58600TYy;
                c22460Am0.A00 = 1;
                if (interfaceC60160UBq.AQJ(c58600TYy, c22460Am0) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c58600TYy = (C58600TYy) c22460Am0.A01;
        C0AX.A01(obj);
        hoverableNode.A01 = c58600TYy;
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(HoverableNode hoverableNode, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(0, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(hoverableNode, interfaceC09350Kg, 0);
            }
        }
        Object obj = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C58600TYy c58600TYy = hoverableNode.A01;
            if (c58600TYy != null) {
                C58597TYv c58597TYv = new C58597TYv();
                c58597TYv.A00 = c58600TYy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC60160UBq interfaceC60160UBq = hoverableNode.A00;
                c29009Dkz.A00 = 1;
                if (interfaceC60160UBq.AQJ(c58597TYv, c29009Dkz) == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        hoverableNode.A01 = null;
        return C0Es.A00;
    }

    public static final void A02(HoverableNode hoverableNode) {
        C58600TYy c58600TYy = hoverableNode.A01;
        if (c58600TYy != null) {
            C58597TYv c58597TYv = new C58597TYv();
            c58597TYv.A00 = c58600TYy;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C58601TYz) hoverableNode.A00).A00.DG3(c58597TYv);
            hoverableNode.A01 = null;
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean BUQ() {
        return false;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        A02(this);
    }

    @Override // p000X.InterfaceC60170UCa
    public void CL7(TCs tCs, SUB sub, long j) {
        C4D0 c4d0A07;
        int i;
        if (sub == SUB.A04) {
            int i2 = tCs.A00;
            if (AnonymousClass001.A1P(i2, 4)) {
                c4d0A07 = A07();
                i = 5;
            } else {
                if (i2 != 5) {
                    return;
                }
                c4d0A07 = A07();
                i = 6;
            }
            AbstractC42681u7.A02(null, null, new C44832L7p(this, null, i), c4d0A07, 3);
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ void CeB() {
        A02(this);
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean D7G() {
        return false;
    }
}
