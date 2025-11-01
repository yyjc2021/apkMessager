package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40521pm implements AnonymousClass475 {
    public int A00;
    public C33881cw A01;
    public Function0 A02;
    public final FbUserSession A03;
    public final C40611px A05;
    public final C40531pn A06;
    public final C40561pr A08;
    public final C40601pw A0A;
    public final C1q9 A0B;
    public final C40591pv A0D;
    public final C0K4 A07 = AnonymousClass016.A01(new C61762r5(this, 4));
    public final C2u1 A0C = new C2u1(this, 1);
    public final C4I1 A0E = new C187198rN(this, 1);
    public final C4JB A09 = new C4JB() { // from class: X.1qB
        @Override // p000X.C4JB
        public final void CK3() {
            C40521pm.A00(this.A00);
        }
    };
    public final AbstractC89654Ge A04 = new AbstractC89654Ge() { // from class: X.1qC
    };

    public C40521pm(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        this.A06 = (C40531pn) C1C7.A01(null, null, fbUserSession, 65715);
        this.A08 = (C40561pr) C1C7.A01(null, null, fbUserSession, 68177);
        this.A0D = (C40591pv) C1C7.A01(null, null, fbUserSession, 65628);
        this.A0A = (C40601pw) C1C7.A01(null, null, fbUserSession, 68132);
        this.A05 = (C40611px) C1C7.A01(null, null, fbUserSession, 66479);
        this.A0B = new C1q9(fbUserSession);
    }

    public static final void A00(C40521pm c40521pm) {
        C33881cw c33881cw = c40521pm.A01;
        if (c33881cw != null) {
            c33881cw.A00();
        }
    }

    @Override // p000X.AnonymousClass475
    public void A6O(C33881cw c33881cw) {
        C24750yX.A0G(c33881cw, 0);
        this.A01 = c33881cw;
        this.A0D.A01(this.A0E);
        this.A0A.A02(this.A09);
        C40561pr c40561pr = this.A08;
        c40561pr.A03(this.A0C, C18170lm.A00);
        AbstractC186988qx abstractC186988qxA01 = c40561pr.A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A05(interfaceC881448s);
        this.A00 = state != null ? state.callState : 0;
        A00(this);
        this.A02 = this.A0B.A02(new C61792r9(this, 39), false);
    }

    @Override // p000X.AnonymousClass475
    public C62082rd ALw() {
        return new C185058n6();
    }

    @Override // p000X.AnonymousClass475
    public void Cop() {
        this.A01 = null;
        this.A0D.A02(this.A0E);
        this.A0A.A03(this.A09);
        C40611px c40611px = this.A05;
        if (c40611px != null) {
            c40611px.A0D(this.A04);
        }
        C40531pn c40531pn = this.A06;
        if (c40531pn.A0J) {
            c40531pn.A0J = false;
            C40531pn.A00(C185098nA.A00, c40531pn);
        }
        this.A08.A02(this.A0C);
        this.A00 = 0;
        Function0 function0 = this.A02;
        if (function0 != null) {
            function0.invoke();
        }
        this.A02 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    @Override // p000X.AnonymousClass475
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D8n(FbUserSession fbUserSession) {
        boolean z;
        AbstractC186988qx abstractC186988qxA01 = this.A08.A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        int i = ((State) abstractC186988qxA01.A06(interfaceC881448s)).callState;
        if (i != 0) {
            z = i != 4;
        }
        boolean z2 = this.A06.A0O;
        if (((Boolean) this.A07.getValue()).booleanValue()) {
            return z && !z2;
        }
        return (!z || z2 || this.A0A.A05()) ? false : true;
    }
}
