package androidx.room.coroutines;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C186448q1;
import p000X.C79B;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

/* loaded from: classes4.dex */
public final class FlowUtil$createFlow$$inlined$map$1$2 implements InterfaceC17470kT {
    public final /* synthetic */ C79B A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ InterfaceC17470kT A02;

    public FlowUtil$createFlow$$inlined$map$1$2(C79B c79b, Function1 function1, InterfaceC17470kT interfaceC17470kT) {
        this.A02 = interfaceC17470kT;
        this.A00 = c79b;
        this.A01 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        InterfaceC17470kT interfaceC17470kT;
        if (C186448q1.A00(2, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 2);
            }
        }
        Object objA01 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            if (objA01 instanceof C0AK) {
                C0AX.A01(objA01);
            }
            interfaceC17470kT = this.A02;
            C79B c79b = this.A00;
            Function1 function1 = this.A01;
            c186448q1.A01 = interfaceC17470kT;
            c186448q1.A00 = 1;
            objA01 = DBUtil__DBUtil_androidKt.A01(c79b, c186448q1, function1, true, false);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            interfaceC17470kT = (InterfaceC17470kT) c186448q1.A01;
            C0AX.A01(objA01);
        }
        c186448q1.A01 = null;
        c186448q1.A00 = 2;
        if (interfaceC17470kT.emit(objA01, c186448q1) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }
}
