package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.3yL */
/* loaded from: classes3.dex */
public final class C85383yL implements InterfaceC36412HRm {
    public InterfaceC93344Yu A00;
    public final C273418w A04 = C273318u.A00(65552);
    public final C273418w A01 = C273518x.A00(32898);
    public final C273418w A03 = C273518x.A00(66068);
    public final C273418w A02 = C273318u.A00(98430);

    public C85383yL() {
        C4NH c4nh = new C4NH(this, 0);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        C1Dq c1Dq = new C1Dq((C4DX) C28231Dh.A01(contextA00, 16473));
        c1Dq.A05(c4nh, "com.facebook.orca.ACTION_ADMINED_PAGES_INVALIDATE");
        c1Dq.A05(c4nh, "com.facebook.orca.ACTION_ADMINED_PAGES_INVALIDATE_COMPLETED");
        c1Dq.A05(c4nh, "com.facebook.orca.ACTION_ADMINED_PAGES_UPDATED");
        c1Dq.A02().Cm1();
        Context contextA002 = FbInjector.A00();
        C85393yM c85393yM = (C85393yM) this.A02.A00.get();
        C24750yX.A0F(contextA002);
        c85393yM.A03(contextA002, ((C85413yO) this.A01.A00.get()).A04());
        InterfaceC93344Yu interfaceC93344Yu = this.A00;
        if (interfaceC93344Yu != null) {
            interfaceC93344Yu.BnO();
        }
    }

    @Override // p000X.InterfaceC36412HRm
    public void AFE(FbUserSession fbUserSession) {
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo AX5(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A04.A00.get());
        C85393yM c85393yM = (C85393yM) this.A02.A00.get();
        C85393yM.A00(c85393yM);
        C4JC c4jcA06 = C30721Ph.A0C.A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        synchronized (c85393yM) {
            String strBGH = C85393yM.A00(c85393yM).BGH(c28051Cd);
            if (strBGH != null) {
                try {
                    MessengerAccountInfo messengerAccountInfoA02 = AbstractC85433yQ.A02(strBGH);
                    String str3 = messengerAccountInfoA02.A05;
                    if (str3 != null && str3.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                        return messengerAccountInfoA02;
                    }
                } catch (JSONException e) {
                    C273418w.A06(c85393yM.A00).softReport("Corrupt MessengerAccountInfo Read", strBGH, e);
                }
                C48c c48cEdit = C85393yM.A00(c85393yM).edit();
                c48cEdit.Co4(c28051Cd);
                c48cEdit.commit();
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00a4  */
    @Override // p000X.InterfaceC36412HRm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ List AX6() {
        boolean z;
        boolean z2;
        C58462jc c58462jcA16;
        C58462jc c58462jcA0z;
        if (!((C2AO) this.A03.A00.get()).A09()) {
            return new ArrayList();
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        synchronized (this) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA06, 49614);
            C85413yO c85413yO = (C85413yO) this.A01.A00.get();
            synchronized (c85413yO) {
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                long jNow = ((InterfaceC17960lN) c85413yO.A07.get()).now() - c85413yO.A00;
                c85413yO.A0A.get();
                if ((jNow > ((long) C2AO.A00())) || c85413yO.A05) {
                    z = false;
                } else {
                    C58462jc c58462jc = c85413yO.A02;
                    if (c58462jc == null || (c58462jcA16 = c58462jc.A16()) == null || (c58462jcA0z = c58462jcA16.A0z()) == null) {
                        z2 = false;
                        if (!z2 && c85413yO.A04().A16() != null) {
                            z = true;
                            if (c85413yO.A04().A16().A0z() == null) {
                            }
                        }
                    } else {
                        z2 = true;
                        if (C0DB.A01(c58462jcA0z.A1K(-64262029, 1252421754))) {
                        }
                        if (!z2) {
                            z = false;
                        }
                    }
                }
            }
            if (!z) {
                C0M4 c0m4 = c273418wA02.A00;
                if (((C48Q) ((C1080055g) c0m4.get())).A00 == null) {
                    ((C1080055g) c0m4.get()).DCN(ECE.A00(23));
                }
            }
        }
        return ((C85393yM) this.A02.A00.get()).A02();
    }

    @Override // p000X.InterfaceC36412HRm
    public int B2j() {
        C85393yM c85393yM = (C85393yM) C273418w.A0D(this.A02);
        if (!c85393yM.A04 || !c85393yM.A03) {
            C85393yM.A00(c85393yM);
            C85393yM.A01(c85393yM);
        }
        return c85393yM.A02;
    }

    @Override // p000X.InterfaceC36412HRm
    public boolean BRl() {
        return false;
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo Clv(FbUserSession fbUserSession) {
        User user = (User) AbstractC272018e.A05(66265);
        if (user == null) {
            return null;
        }
        String str = user.A17;
        C24750yX.A0C(str);
        MessengerAccountInfo messengerAccountInfoAX5 = AX5(str);
        if (messengerAccountInfoAX5 != null && messengerAccountInfoAX5.A05 != null) {
            return messengerAccountInfoAX5;
        }
        MessengerAccountType messengerAccountType = MessengerAccountInfo.A0H;
        String str2 = user.A0a.displayName;
        boolean zA0D = user.A0D();
        if (zA0D) {
            messengerAccountType = MessengerAccountType.A07;
        }
        return new MessengerAccountInfo(messengerAccountType, null, str2, null, null, null, null, str, 0, -1L, 0L, false, false, zA0D, false, false, false);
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
