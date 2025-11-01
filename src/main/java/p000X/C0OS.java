package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0OS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0OS implements InterfaceC12090Wz {
    public final Function2 A00;
    public final InterfaceC12090Wz A01;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    @Override // p000X.InterfaceC12090Wz, p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        C0OT c0ot;
        if (interfaceC09350Kg instanceof C0OT) {
            c0ot = (C0OT) interfaceC09350Kg;
            int i = c0ot.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0ot.label = i - Integer.MIN_VALUE;
            } else {
                c0ot = new C0OT(interfaceC09350Kg, this);
            }
        }
        Object obj = c0ot.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c0ot.label;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            InterfaceC12090Wz interfaceC12090Wz = this.A01;
            C0BS c0bs = new C0BS(this.A00, interfaceC17470kT);
            c0ot.label = 1;
            if (interfaceC12090Wz.collect(c0bs, c0ot) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw new C20440pp();
    }

    @NeverInline
    public C0OS(Function2 function2, InterfaceC12090Wz interfaceC12090Wz) {
        this.A01 = interfaceC12090Wz;
        this.A00 = function2;
    }
}
