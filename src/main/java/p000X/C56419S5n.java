package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.S5n, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56419S5n extends AbstractC58722TbZ implements UCX, UCV {
    public E71 A00;
    public boolean A01;

    public static final TNO A00(C56419S5n c56419S5n, InterfaceC60153UAx interfaceC60153UAx, Function0 function0) {
        TNO tno;
        if (!c56419S5n.A09 || !c56419S5n.A01) {
            return null;
        }
        S7C s7cA04 = TVU.A04(c56419S5n);
        if (!interfaceC60153UAx.BVT() || (tno = (TNO) function0.invoke()) == null) {
            return null;
        }
        TNO tnoBeX = s7cA04.BeX(interfaceC60153UAx, false);
        return tno.A02(AbstractC56226RyZ.A0Q(tnoBeX.A01, tnoBeX.A03));
    }

    @Override // p000X.UCV
    public Object ACH(InterfaceC60153UAx interfaceC60153UAx, InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C22684Apk(interfaceC60153UAx, this, new C59817Ty9(2, function0, this, interfaceC60153UAx), function0, (InterfaceC09350Kg) null, 2, 42));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    @Override // p000X.UCX
    public void CKD(InterfaceC60153UAx interfaceC60153UAx) {
        this.A01 = true;
    }

    @Override // p000X.UCX
    public /* synthetic */ void COx(long j) {
    }
}
