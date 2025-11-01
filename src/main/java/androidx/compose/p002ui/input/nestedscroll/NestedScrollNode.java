package androidx.compose.p002ui.input.nestedscroll;

import p000X.AbstractC42831uN;
import p000X.AbstractC58545TNe;
import p000X.AbstractC58722TbZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C4D0;
import p000X.C58566TSu;
import p000X.C58570TUn;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60171UCb;
import p000X.U0I;
import p000X.U0P;
import p000X.UAT;

/* loaded from: classes11.dex */
public final class NestedScrollNode extends AbstractC58722TbZ implements InterfaceC60171UCb, UAT {
    public UAT A00;
    public NestedScrollDispatcher A01;
    public NestedScrollNode A02;
    public Object A03;

    public static final C4D0 A00(NestedScrollNode nestedScrollNode) {
        C4D0 c4d0A00;
        NestedScrollNode nestedScrollNode2;
        if ((!nestedScrollNode.A09 || (nestedScrollNode2 = (NestedScrollNode) AbstractC58545TNe.A00(nestedScrollNode)) == null || (c4d0A00 = A00(nestedScrollNode2)) == null || !AbstractC42831uN.A05(c4d0A00)) && (c4d0A00 = nestedScrollNode.A01.A03) == null) {
            throw AnonymousClass001.A0P("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return c4d0A00;
    }

    @Override // p000X.InterfaceC60171UCb
    public Object BKz() {
        return "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    @Override // p000X.UAT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object CLP(InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        U0I u0i;
        long j3;
        long j4;
        long j5 = j;
        long j6 = j2;
        if (interfaceC09350Kg instanceof U0I) {
            u0i = (U0I) interfaceC09350Kg;
            int i = u0i.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0i.label = i - Integer.MIN_VALUE;
            } else {
                u0i = new U0I(this, interfaceC09350Kg);
            }
        }
        Object objCLP = u0i.result;
        C0AY c0ay = C0AY.A02;
        int i2 = u0i.label;
        if (i2 == 0) {
            C0AX.A01(objCLP);
            UAT uat = this.A00;
            u0i.J$0 = j;
            u0i.J$1 = j2;
            u0i.label = 1;
            objCLP = uat.CLP(u0i, j5, j6);
            if (objCLP == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                j3 = u0i.J$0;
                C0AX.A01(objCLP);
                j4 = ((C58566TSu) objCLP).A00;
                return new C58566TSu(C58566TSu.A02(j3, j4));
            }
            j6 = u0i.J$1;
            j5 = u0i.J$0;
            C0AX.A01(objCLP);
        }
        j3 = ((C58566TSu) objCLP).A00;
        NestedScrollNode nestedScrollNode = this.A09 ? (NestedScrollNode) AbstractC58545TNe.A00(this) : this.A02;
        if (nestedScrollNode == null) {
            j4 = 0;
            return new C58566TSu(C58566TSu.A02(j3, j4));
        }
        long jA02 = C58566TSu.A02(j5, j3);
        long jA01 = C58566TSu.A01(j6, j3);
        u0i.J$0 = j3;
        u0i.label = 2;
        objCLP = nestedScrollNode.CLP(u0i, jA02, jA01);
        if (objCLP == c0ay) {
            return c0ay;
        }
        j4 = ((C58566TSu) objCLP).A00;
        return new C58566TSu(C58566TSu.A02(j3, j4));
    }

    @Override // p000X.UAT
    public long CLT(long j, long j2, int i) {
        NestedScrollNode nestedScrollNode;
        long jCLT = this.A00.CLT(j, j2, i);
        return C58570TUn.A02(jCLT, (!this.A09 || (nestedScrollNode = (NestedScrollNode) AbstractC58545TNe.A00(this)) == null) ? 0L : nestedScrollNode.CLT(C58570TUn.A02(j, jCLT), C58570TUn.A01(j2, jCLT), i));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    @Override // p000X.UAT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object CLW(InterfaceC09350Kg interfaceC09350Kg, long j) {
        U0P u0p;
        long j2;
        NestedScrollNode nestedScrollNode;
        if (U0P.A00(2, interfaceC09350Kg)) {
            u0p = (U0P) interfaceC09350Kg;
            int i = u0p.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                u0p.A00 = i - Integer.MIN_VALUE;
            } else {
                u0p = new U0P(this, interfaceC09350Kg, 2);
            }
        }
        Object objCLW = u0p.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = u0p.A00;
        if (i2 == 0) {
            C0AX.A01(objCLW);
            if (!this.A09 || (nestedScrollNode = (NestedScrollNode) AbstractC58545TNe.A00(this)) == null) {
                j2 = 0;
                UAT uat = this.A00;
                long jA01 = C58566TSu.A01(j, j2);
                u0p.A01 = j2;
                u0p.A00 = 2;
                objCLW = uat.CLW(u0p, jA01);
                if (objCLW == c0ay) {
                    return c0ay;
                }
                return new C58566TSu(C58566TSu.A02(j2, ((C58566TSu) objCLW).A00));
            }
            u0p.A01 = j;
            u0p.A00 = 1;
            objCLW = nestedScrollNode.CLW(u0p, j);
            if (objCLW == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                j2 = u0p.A01;
                C0AX.A01(objCLW);
                return new C58566TSu(C58566TSu.A02(j2, ((C58566TSu) objCLW).A00));
            }
            j = u0p.A01;
            C0AX.A01(objCLW);
        }
        j2 = ((C58566TSu) objCLW).A00;
        UAT uat2 = this.A00;
        long jA012 = C58566TSu.A01(j, j2);
        u0p.A01 = j2;
        u0p.A00 = 2;
        objCLW = uat2.CLW(u0p, jA012);
        if (objCLW == c0ay) {
        }
        return new C58566TSu(C58566TSu.A02(j2, ((C58566TSu) objCLW).A00));
    }

    @Override // p000X.UAT
    public long CLX(long j, int i) {
        NestedScrollNode nestedScrollNode;
        long jCLX = (!this.A09 || (nestedScrollNode = (NestedScrollNode) AbstractC58545TNe.A00(this)) == null) ? 0L : nestedScrollNode.CLX(j, i);
        return C58570TUn.A02(jCLX, this.A00.CLX(C58570TUn.A01(j, jCLX), i));
    }
}
