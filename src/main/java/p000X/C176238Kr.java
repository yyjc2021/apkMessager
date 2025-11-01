package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.fragments.statusbar.CallStatusBarViewState;
import com.google.common.base.Optional;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8Kr */
/* loaded from: classes5.dex */
public final class C176238Kr extends C8r3 {
    public int A00;
    public int A01;
    public Function0 A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final AbstractC89654Ge A0E;
    public final C4JB A0F;
    public final InterfaceC21970AdT A0G;
    public final C1q9 A0H;
    public final C188478uY A0I;
    public final C4I1 A0J;
    public final C0K4 A0K;
    public final C0K4 A0L;
    public final Context A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176238Kr(FbUserSession fbUserSession, Context context) {
        super("CallStatusBarPresenter");
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A0M = context;
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65715);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A0C = C273318u.A01(context, 66391);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A07 = C273318u.A01(context, 67007);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 65628);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 66124);
        this.A0H = new C1q9(fbUserSession);
        this.A0G = new C91M(this, 4);
        this.A0I = new C188478uY(this, 20);
        this.A0J = new C191368zZ(this, 8);
        this.A0F = new C188508ub(this, 12);
        this.A0E = new C191448zo(this, 7);
        this.A0K = AnonymousClass016.A01(new C186638qM(this, 42));
        this.A0L = AnonymousClass016.A01(new C186638qM(this, 43));
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0b() {
        boolean z;
        C185108nB c185108nB;
        String strA05;
        Context context;
        int i;
        Object[] objArr;
        String strA02;
        StringBuilder sb;
        String string;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A05.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        int i2 = ((State) abstractC186988qxA01.A06(interfaceC881448s)).callState;
        boolean z2 = true;
        if (i2 != 0) {
            z = i2 != 4;
        }
        C0M4 c0m4 = this.A06.A00;
        boolean z3 = ((C40531pn) c0m4.get()).A0O;
        if (((C40531pn) c0m4.get()).A0Q) {
            C273418w.A0G(this.A0D);
        }
        C0K4 c0k4 = this.A0K;
        if (!((Boolean) c0k4.getValue()).booleanValue()) {
            boolean zA05 = ((C40601pw) this.A08.A00.get()).A05();
            if (!z || z3 || zA05) {
            }
        } else if (!z || z3) {
            z2 = false;
        } else if (!((C40531pn) c0m4.get()).A0J) {
            AbstractC78323kT.A00(EnumC78313kS.A07, null, ((C40531pn) c0m4.get()).A0j, null, null);
        }
        C40531pn c40531pn = (C40531pn) c0m4.get();
        if (c40531pn.A0J != z2) {
            c40531pn.A0J = z2;
            C40531pn.A00(C185098nA.A00, c40531pn);
        }
        if (Optional.fromNullable(super.A01).isPresent()) {
            CallStatusBarViewState callStatusBarViewState = (CallStatusBarViewState) Optional.fromNullable(super.A01).get();
            c185108nB = new C185108nB();
            if (callStatusBarViewState == null) {
                C2N6.A06(callStatusBarViewState);
                throw C0RU.createAndThrow();
            }
            c185108nB.A01 = callStatusBarViewState.A01;
            c185108nB.A00 = callStatusBarViewState.A00;
            c185108nB.A03 = callStatusBarViewState.A03;
            c185108nB.A04 = callStatusBarViewState.A04;
            c185108nB.A02 = callStatusBarViewState.A02;
        } else {
            c185108nB = new C185108nB();
        }
        c185108nB.A04 = z2;
        if (((Boolean) c0k4.getValue()).booleanValue()) {
            C53062Yh c53062Yh = ((C8LI) this.A0B.A00.get()).A00;
            strValueOf = String.valueOf(c53062Yh != null ? ((C125465vQ) this.A0C.A00.get()).A01(c53062Yh, 3) : null);
        }
        if (((Boolean) this.A0L.getValue()).booleanValue()) {
            c185108nB.A02 = strValueOf;
            C185848of c185848of = (C185848of) this.A07.A00.get();
            CallModel callModelA01 = C8QN.A01(((C40561pr) c185848of.A02.A00.get()).A01());
            if (callModelA01 == null || (string = C185848of.A02(callModelA01, c185848of)) == null) {
                sb = new StringBuilder();
                sb.append(" \u2e31 ");
                string = c185848of.A00.getString(2132035428);
            } else {
                sb = new StringBuilder();
                sb.append(" \u2e31 ");
            }
            sb.append(string);
            c185108nB.A01 = sb.toString();
        } else {
            C185848of c185848of2 = (C185848of) C273418w.A0D(this.A07);
            CallModel callModelA012 = C8QN.A01(AbstractC165637oT.A0k(c185848of2.A02));
            if (strValueOf != null) {
                if (callModelA012 == null || (strA02 = C185848of.A02(callModelA012, c185848of2)) == null) {
                    context = c185848of2.A00;
                    i = 2132035427;
                    objArr = new Object[]{strValueOf};
                } else {
                    context = c185848of2.A00;
                    i = 2132035426;
                    objArr = new Object[]{strValueOf, strA02};
                }
                strA05 = context.getString(i, objArr);
                C24750yX.A0C(strA05);
            } else {
                strA05 = c185848of2.A05(callModelA012, true, false);
            }
            c185108nB.A02 = strA05;
        }
        c185108nB.A03 = this.A03;
        c185108nB.A00 = this.A01;
        A0a(new CallStatusBarViewState(c185108nB));
    }
}
