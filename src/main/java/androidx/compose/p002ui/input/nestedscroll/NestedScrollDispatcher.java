package androidx.compose.p002ui.input.nestedscroll;

import kotlin.jvm.functions.Function0;
import p000X.AbstractC58545TNe;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C29009Dkz;
import p000X.C4D0;
import p000X.C56252Rz4;
import p000X.C58566TSu;
import p000X.InterfaceC09350Kg;

/* loaded from: classes11.dex */
public final class NestedScrollDispatcher {
    public NestedScrollNode A00;
    public NestedScrollNode A01;
    public Function0 A02 = new C56252Rz4(this, 1);
    public C4D0 A03;

    public static final NestedScrollNode A00(NestedScrollDispatcher nestedScrollDispatcher) {
        NestedScrollNode nestedScrollNode = nestedScrollDispatcher.A01;
        if (nestedScrollNode == null || !nestedScrollNode.A09) {
            return null;
        }
        return (NestedScrollNode) AbstractC58545TNe.A00(nestedScrollNode);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C29009Dkz c29009Dkz;
        long j2;
        if (C29009Dkz.A03(8, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 8);
            }
        }
        Object objCLW = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objCLW);
            NestedScrollNode nestedScrollNodeA00 = A00(this);
            if (nestedScrollNodeA00 == null) {
                j2 = 0;
                return new C58566TSu(j2);
            }
            c29009Dkz.A00 = 1;
            objCLW = nestedScrollNodeA00.CLW(c29009Dkz, j);
            if (objCLW == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objCLW);
        }
        j2 = ((C58566TSu) objCLW).A00;
        return new C58566TSu(j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0045 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        C29009Dkz c29009Dkz;
        NestedScrollNode nestedScrollNodeA00;
        long j3;
        if (C29009Dkz.A03(7, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 7);
            }
        }
        Object objCLP = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objCLP);
            if (A00(this) == null) {
                nestedScrollNodeA00 = this.A00;
                if (nestedScrollNodeA00 != null) {
                    c29009Dkz.A00 = 1;
                    objCLP = nestedScrollNodeA00.CLP(c29009Dkz, j, j2);
                    if (objCLP == c0ay) {
                        return c0ay;
                    }
                }
                j3 = 0;
            } else {
                nestedScrollNodeA00 = A00(this);
                if (nestedScrollNodeA00 != null) {
                    c29009Dkz.A00 = 2;
                    objCLP = nestedScrollNodeA00.CLP(c29009Dkz, j, j2);
                    if (objCLP == c0ay) {
                    }
                }
                j3 = 0;
            }
            return new C58566TSu(j3);
        }
        if (i2 != 1 && i2 != 2) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objCLP);
        j3 = ((C58566TSu) objCLP).A00;
        return new C58566TSu(j3);
    }
}
