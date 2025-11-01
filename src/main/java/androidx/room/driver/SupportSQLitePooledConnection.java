package androidx.room.driver;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC160217f7;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C103084ro;
import p000X.C103274sE;
import p000X.C186458q2;
import p000X.C18N;
import p000X.C79E;
import p000X.EnumC103264sD;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC165557oC;
import p000X.InterfaceC50424OSc;
import p000X.InterfaceC50575Oaq;
import p000X.InterfaceC50857OfT;

/* loaded from: classes4.dex */
public final class SupportSQLitePooledConnection implements InterfaceC50575Oaq, InterfaceC50424OSc {
    public final C103084ro A00;

    public SupportSQLitePooledConnection(C103084ro c103084ro) {
        this.A00 = c103084ro;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.7oC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.7oC] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(EnumC103264sD enumC103264sD, SupportSQLitePooledConnection supportSQLitePooledConnection, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C186458q2 c186458q2;
        if (C186458q2.A00(2, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(supportSQLitePooledConnection, interfaceC09350Kg, 2);
            }
        }
        Object objInvoke = c186458q2.A03;
        C0AY c0ay = C0AY.A02;
        ?? r1 = c186458q2.A00;
        try {
            try {
                if (r1 == 0) {
                    if (objInvoke instanceof C0AK) {
                        C0AX.A01(objInvoke);
                    }
                    InterfaceC165557oC interfaceC165557oC = supportSQLitePooledConnection.A00.A00;
                    interfaceC165557oC.BSy();
                    int iOrdinal = enumC103264sD.ordinal();
                    if (iOrdinal == 0) {
                        interfaceC165557oC.ABR();
                    } else if (iOrdinal == 1) {
                        interfaceC165557oC.ABQ();
                    } else {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        interfaceC165557oC.ABP();
                    }
                    C103274sE c103274sE = new C103274sE(supportSQLitePooledConnection);
                    c186458q2.A01 = supportSQLitePooledConnection;
                    c186458q2.A02 = interfaceC165557oC;
                    c186458q2.A00 = 1;
                    objInvoke = function2.invoke(c103274sE, c186458q2);
                    r1 = interfaceC165557oC;
                    if (objInvoke == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (r1 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    InterfaceC165557oC interfaceC165557oC2 = (InterfaceC165557oC) c186458q2.A02;
                    C0AX.A01(objInvoke);
                    r1 = interfaceC165557oC2;
                }
                r1.D5i();
                return objInvoke;
            } catch (AbstractC160217f7 unused) {
                throw AnonymousClass001.A0R("getResult");
            }
        } finally {
            r1.ARY();
            r1.BSy();
        }
    }

    @Override // p000X.InterfaceC50424OSc
    public InterfaceC50857OfT B8W() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50575Oaq
    public Boolean BSx(InterfaceC09350Kg interfaceC09350Kg) {
        return Boolean.valueOf(this.A00.A00.BSy());
    }

    @Override // p000X.InterfaceC161867ho
    public Object DK4(String str, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        C79E c79eCiQ = this.A00.CiQ(str);
        try {
            Object objInvoke = function1.invoke(c79eCiQ);
            c79eCiQ.close();
            return objInvoke;
        } finally {
        }
    }

    @Override // p000X.InterfaceC50575Oaq
    public Object DLx(EnumC103264sD enumC103264sD, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        return A00(enumC103264sD, this, interfaceC09350Kg, function2);
    }
}
