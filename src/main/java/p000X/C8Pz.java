package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.call.gen.CallModel;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Pz */
/* loaded from: classes5.dex */
public final class C8Pz implements InterfaceC22282Aj2 {
    public long A00;
    public long A01;
    public Integer A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C125175ur A0C;

    public C8Pz(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0B = C273318u.A01(contextA00, 67089);
        this.A06 = C273518x.A00(65750);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A05 = C273318u.A01(contextA002, 66415);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 69080);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0A = C273518x.A00(66729);
        C125175ur c125175ur = new C125175ur();
        this.A0C = c125175ur;
        this.A09 = C273518x.A00(16414);
        this.A01 = -1L;
        this.A00 = -1L;
        if (((C125145uo) this.A0A.A00.get()).A01) {
            c125175ur.A01(new CallableC187768sW(this, 4), (Executor) this.A09.A00.get());
        }
    }

    public static final C8p4 A00(C8Pz c8Pz) {
        return (C8p4) C273418w.A0D(c8Pz.A0B);
    }

    public static final void A01(C8Pz c8Pz, String str, String str2, String str3, String str4, long j) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1747)), 118);
        if (C0JZ.A00(c56332fO)) {
            CallableC21677AVy callableC21677AVy = new CallableC21677AVy(c56332fO, c8Pz, (CallModel) AbstractC186988qx.A04(CallModel.CONVERTER, AbstractC165637oT.A0k(c8Pz.A07)), ((C8QM) C273418w.A0D(c8Pz.A05)).A01(), str, str2, str3, str4, j);
            if (((C125145uo) C273418w.A0D(c8Pz.A0A)).A01) {
                c8Pz.A0C.A01(callableC21677AVy, C273418w.A0E(c8Pz.A09));
            } else {
                callableC21677AVy.call();
            }
        }
    }

    @Override // p000X.InterfaceC22282Aj2
    public void BhB(int i) {
        A00(this).A02(this.A04, new AGF(i), "screen_sharing_did_start", "SCREEN_SHARING");
        this.A00 = C273418w.A01(this.A06);
    }

    @Override // p000X.InterfaceC22282Aj2
    public void BhC(String str) {
        C8p4 c8p4A00 = A00(this);
        FbUserSession fbUserSession = this.A04;
        AGE age = new AGE();
        age.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8p4A00.A02(fbUserSession, age, "tap_stop_screen_sharing", "SCREEN_SHARING");
    }
}
