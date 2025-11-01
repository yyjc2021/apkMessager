package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import java.util.List;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GiX */
/* loaded from: classes7.dex */
public final class C34979GiX implements InterfaceC36412HRm {
    public InterfaceC93344Yu A00;
    public final C273418w A04 = C273518x.A00(67655);
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A02 = C273518x.A00(101092);
    public final C273418w A03 = C273318u.A00(101095);
    public final C4G2 A01 = new C34692Gdk(this, 0);

    @Override // p000X.InterfaceC36412HRm
    public void AFE(FbUserSession fbUserSession) {
        C34342GIy c34342GIy = (C34342GIy) C1C7.A02(null, fbUserSession, 101093);
        synchronized (c34342GIy) {
            c34342GIy.A01 = null;
            c34342GIy.A02 = null;
            c34342GIy.A00 = 0L;
        }
        ((C34188GBp) C273418w.A0D(this.A03)).A01();
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo AX5(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        C34188GBp c34188GBp = (C34188GBp) C273418w.A0D(this.A03);
        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A0E, str);
        synchronized (c34188GBp) {
            C0M4 c0m4 = c34188GBp.A00.A00;
            String strBGH = C18N.A0R(c0m4).BGH(c28051CdA0K);
            if (strBGH != null) {
                try {
                    MessengerAccountInfo messengerAccountInfoA02 = AbstractC85433yQ.A02(strBGH);
                    String str3 = messengerAccountInfoA02.A05;
                    if (str3 != null && str3.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                        return messengerAccountInfoA02;
                    }
                } catch (JSONException unused) {
                }
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Co4(c28051CdA0K);
                c48cA0U.commit();
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x005d  */
    @Override // p000X.InterfaceC36412HRm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List AX6() {
        boolean z;
        boolean z2;
        C31388Eln c31388Eln;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        C273418w.A0G(this.A04);
        if (!C34421dv.A00(fbUserSessionA04)) {
            return AnonymousClass001.A0t();
        }
        synchronized (this) {
            C34342GIy c34342GIy = (C34342GIy) AbstractC29061Hl.A06(fbUserSessionA04, 101093);
            synchronized (c34342GIy) {
                long jA0D = C18P.A0D(c34342GIy.A03);
                long j = c34342GIy.A00;
                long j2 = jA0D - j;
                if (j > 0) {
                    z = j2 > 10000;
                }
                if (z || (c31388Eln = c34342GIy.A01) == null || ((C31666EqT) c31388Eln.A0O(C31666EqT.class, 458178189)) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (((C31666EqT) c34342GIy.A01.A0O(C31666EqT.class, 458178189)).A0w() == null) {
                    }
                }
            }
            if (!z2) {
                C24750yX.A0G(fbUserSessionA04, 0);
                C0M4 c0m4 = this.A02.A00;
                if (((EXo) c0m4.get()).A00 == null) {
                    ((EXo) c0m4.get()).Cwp(this.A01);
                    EXo eXo = (EXo) c0m4.get();
                    C32962Fg6 c32962Fg6 = new C32962Fg6();
                    c32962Fg6.A00 = fbUserSessionA04;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    eXo.DCN(c32962Fg6);
                }
            }
        }
        return ((C34188GBp) C273418w.A0D(this.A03)).A00();
    }

    @Override // p000X.InterfaceC36412HRm
    public int B2j() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        C273418w.A0G(this.A04);
        if (C34421dv.A00(fbUserSessionA04)) {
            return ((C34188GBp) C273418w.A0D(this.A03)).A00().size();
        }
        return 0;
    }

    @Override // p000X.InterfaceC36412HRm
    public boolean BRl() {
        return false;
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo Clv(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC36412HRm
    public void Co6(String str) {
    }

    @Override // p000X.InterfaceC36412HRm
    public void Ctb(MessengerAccountInfo messengerAccountInfo) {
    }

    @Override // p000X.InterfaceC36412HRm
    public void D0g(InterfaceC93344Yu interfaceC93344Yu) {
        this.A00 = interfaceC93344Yu;
    }
}
