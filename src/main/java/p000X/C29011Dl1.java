package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dl1 */
/* loaded from: classes6.dex */
public final class C29011Dl1 extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f1431$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29011Dl1(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f1431$t = i;
        this.A01 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f1431$t;
        Object obj = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            default:
                i = 6;
                break;
        }
        return new C29011Dl1(obj, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj;
        if (this.f1431$t != 0) {
            return ((C29011Dl1) create(interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }
        Object obj2 = this.A01;
        if (interfaceC09350Kg != null) {
            interfaceC09350Kg.getContext();
        }
        C0AX.A01(C0Es.A00);
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0019 A[PHI: r1
      0x0019: PHI (r1v11 java.lang.Object) = (r1v8 java.lang.Object), (r1v12 java.lang.Object) binds: [B:71:0x0085, B:56:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0087 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        boolean z;
        C79B c79b;
        int i;
        Object objAAi;
        switch (this.f1431$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return this.A01;
            case 1:
                obj2 = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    C23143Axu c23143Axu = (C23143Axu) this.A01;
                    this.A00 = 1;
                    C2C4 c2c4 = new C2C4();
                    c23143Axu.A0B.DGA(new C23925BRc(c2c4));
                    objAAi = c2c4.AAi(this);
                    return objAAi == obj2 ? obj2 : objAAi;
                }
                C0AX.A01(obj);
                return obj;
            case 2:
                C0AY c0ay = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    Function1 function1 = (Function1) this.A01;
                    this.A00 = 1;
                    obj = function1.invoke(this);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                }
                C25651C0g c25651C0g = new C25651C0g();
                c25651C0g.A00 = obj;
                objAAi = c25651C0g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            case 3:
                obj2 = C0AY.A02;
                z = true;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    NOC noc = ((MDCoreAuthoritativeStoreV1Impl) this.A01).A02;
                    this.A00 = 1;
                    c79b = noc.A0B;
                    i = 11;
                    objAAi = DBUtil__DBUtil_androidKt.A01(c79b, this, new C50236OHw(i), z, false);
                    if (objAAi == obj2) {
                    }
                }
                C0AX.A01(obj);
                return obj;
            case 4:
                obj2 = C0AY.A02;
                z = true;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    NOC noc2 = ((MDCoreAuthoritativeStoreV1Impl) this.A01).A02;
                    this.A00 = 1;
                    c79b = noc2.A0B;
                    i = 15;
                    objAAi = DBUtil__DBUtil_androidKt.A01(c79b, this, new C50236OHw(i), z, false);
                    if (objAAi == obj2) {
                    }
                }
                C0AX.A01(obj);
                return obj;
            case 5:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    C2C4 c2c42 = new C2C4();
                    ((JQx) this.A01).A01 = c2c42;
                    this.A00 = 1;
                    if (c2c42.AAi(this) == c0ay2) {
                        return c0ay2;
                    }
                }
                return C0Es.A00;
            default:
                C0AY c0ay3 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    Function1 function12 = (Function1) this.A01;
                    this.A00 = 1;
                    obj = function12.invoke(this);
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                }
                C25863CHj c25863CHj = new C25863CHj();
                c25863CHj.A00 = obj;
                objAAi = c25863CHj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
    }
}
