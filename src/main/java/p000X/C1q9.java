package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1q9 */
/* loaded from: classes2.dex */
public final class C1q9 {
    public C460920r A00;
    public String A01;
    public Function0 A02;
    public final C273418w A03;
    public final C40651qA A04;
    public final Function0 A05;

    public C1q9(FbUserSession fbUserSession) {
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A03 = c273418wA02;
        this.A04 = new C40651qA(this);
        this.A05 = new C61812rB(this, 27);
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c273418wA02.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
        this.A01 = state != null ? state.localCallId : null;
    }

    public final C80113nm A00() {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A03.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
        String str = state != null ? state.localCallId : null;
        if (str != null) {
            return AbstractC79973nY.A01(null, str, false);
        }
        return null;
    }

    @NeverInline
    public final C80023nd A01() {
        C80113nm c80113nmA00 = A00();
        if (c80113nmA00 != null) {
            return (C80023nd) c80113nmA00.getState();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Function0 A02(Function1 function1, boolean z) {
        boolean z2;
        Function0 function0A01;
        if (this.A00 != null) {
            C78343kV.A03.A06("RpStoreWrapperForMigration", "Already have an active subscription. Original subscription will be cancelled!", new Object[0]);
            Function0 function0 = this.A02;
            if (function0 != null) {
                function0.invoke();
            }
        }
        C0M4 c0m4 = this.A03.A00;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
        String str = state != null ? state.localCallId : null;
        if (!z) {
            z2 = str == null;
        }
        C460920r c460920r = new C460920r(function1, z2);
        this.A00 = c460920r;
        C40561pr c40561pr = (C40561pr) c0m4.get();
        C40651qA c40651qA = this.A04;
        c40561pr.A03(c40651qA, C18170lm.A00);
        c40651qA.CFc(((C40561pr) c0m4.get()).A01());
        if (str != null) {
            C80113nm c80113nmA00 = A00();
            if (c80113nmA00 != null) {
                function0A01 = c80113nmA00.A01(c460920r.A00, c460920r.A01);
            } else {
                function0A01 = null;
            }
            this.A02 = function0A01;
        }
        return this.A05;
    }
}
