package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.3yP */
/* loaded from: classes3.dex */
public final class C85423yP implements InterfaceC36412HRm {
    public InterfaceC93344Yu A00;
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A02 = C273518x.A00(67655);
    public final FbSharedPreferences A03 = (FbSharedPreferences) C272118f.A01(65663);
    public volatile int A04 = A00(this);

    @NeverInline
    public C85423yP() {
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.3yP) */
    public static final synchronized int A00(C85423yP c85423yP) {
        int size;
        synchronized (c85423yP) {
            size = c85423yP.A03.AmS(C30721Ph.A0B).entrySet().size();
        }
        return size;
    }

    @Override // p000X.InterfaceC36412HRm
    /* renamed from: A01 */
    public ArrayList AX6() {
        MessengerAccountInfo messengerAccountInfoA02;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList(5);
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            FbSharedPreferences fbSharedPreferences = this.A03;
            for (Object obj : fbSharedPreferences.AmS(C30721Ph.A0B).entrySet()) {
                C24750yX.A0C(obj);
                Map.Entry entry = (Map.Entry) obj;
                C28051Cd c28051Cd = (C28051Cd) entry.getKey();
                Object value = entry.getValue();
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                try {
                    messengerAccountInfoA02 = AbstractC85433yQ.A02((String) value);
                } catch (JSONException e) {
                    C273418w.A06(this.A01).softReport("Corrupt MessengerAccountInfo Read", "", e);
                    messengerAccountInfoA02 = null;
                }
                if (messengerAccountInfoA02 == null || (str = messengerAccountInfoA02.A05) == null || str.length() == 0 || (str2 = messengerAccountInfoA02.A0A) == null || str2.length() == 0) {
                    C24750yX.A0F(c28051Cd);
                    arrayList2.add(c28051Cd);
                } else {
                    arrayList.add(messengerAccountInfoA02);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C28051Cd c28051Cd2 = (C28051Cd) it.next();
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.Co4(c28051Cd2);
                c48cEdit.commit();
            }
        }
        return arrayList;
    }

    @Override // p000X.InterfaceC36412HRm
    public void AFE(FbUserSession fbUserSession) {
    }

    @Override // p000X.InterfaceC36412HRm
    public MessengerAccountInfo AX5(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        C4JC c4jcA06 = C30721Ph.A0B.A06(str);
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        synchronized (this) {
            FbSharedPreferences fbSharedPreferences = this.A03;
            String strBGH = fbSharedPreferences.BGH(c28051Cd);
            if (strBGH != null) {
                try {
                    MessengerAccountInfo messengerAccountInfoA02 = AbstractC85433yQ.A02(strBGH);
                    String str3 = messengerAccountInfoA02.A05;
                    if (str3 != null && str3.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                        return messengerAccountInfoA02;
                    }
                } catch (JSONException e) {
                    C273418w.A06(this.A01).softReport("Corrupt MessengerAccountInfo Read", "", e);
                }
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.Co4(c28051Cd);
                c48cEdit.commit();
            }
            return null;
        }
    }

    @Override // p000X.InterfaceC36412HRm
    public int B2j() {
        return this.A04;
    }

    @Override // p000X.InterfaceC36412HRm
    public boolean BRl() {
        return this.A04 >= 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0077  */
    @Override // p000X.InterfaceC36412HRm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessengerAccountInfo Clv(FbUserSession fbUserSession) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        User user = (User) AbstractC272018e.A05(66265);
        Object objA05 = AbstractC272018e.A05(66266);
        if (user == null) {
            return null;
        }
        C1YA c1ya = (C1YA) C272118f.A01(67656);
        C0M4 c0m4 = this.A02.A00;
        if (((C34421dv) c0m4.get()).A01()) {
            c0m4.get();
            z = C34421dv.A00(fbUserSession);
        }
        String str = user.A17;
        C24750yX.A0C(str);
        MessengerAccountInfo messengerAccountInfoAX5 = AX5(str);
        MessengerAccountType messengerAccountType = (objA05 == null || !objA05.equals(str)) ? MessengerAccountType.A08 : c1ya.A00() ? MessengerAccountType.A06 : z ? MessengerAccountType.A09 : MessengerAccountType.A03;
        if (messengerAccountInfoAX5 == null || messengerAccountInfoAX5.A05 == null || messengerAccountInfoAX5.A03 != messengerAccountType) {
            String strA00 = user.A0a.A00();
            String str2 = user.A1S;
            int iOrdinal = messengerAccountType.ordinal();
            if (iOrdinal == 1 ? !AbstractC22998Av9.A01() : iOrdinal != 4 && iOrdinal != 5) {
                str2 = null;
            }
            messengerAccountInfoAX5 = new MessengerAccountInfo(messengerAccountType, null, strA00, null, str2, null, null, str, 0, -1L, 0L, messengerAccountType == MessengerAccountType.A03, C18O.A1W(messengerAccountType, MessengerAccountType.A05), false, C18O.A1W(messengerAccountType, MessengerAccountType.A08), C18O.A1W(messengerAccountType, MessengerAccountType.A09), false);
            if (!z) {
                Ctb(messengerAccountInfoAX5);
            }
        } else if (messengerAccountType == MessengerAccountType.A03) {
            String str3 = user.A1S;
            String str4 = messengerAccountInfoAX5.A07;
            if (AbstractC22998Av9.A01() && !C24750yX.areEqual(str3, str4)) {
            }
        }
        return messengerAccountInfoAX5;
    }

    @Override // p000X.InterfaceC36412HRm
    public void Co6(String str) {
        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A0B, str);
        synchronized (this) {
            C48c c48cEdit = this.A03.edit();
            c48cEdit.Co4(c28051CdA0K);
            c48cEdit.commit();
        }
        this.A04 = A00(this);
        InterfaceC93344Yu interfaceC93344Yu = this.A00;
        if (interfaceC93344Yu != null) {
            interfaceC93344Yu.BnO();
        }
    }

    @Override // p000X.InterfaceC36412HRm
    public void Ctb(MessengerAccountInfo messengerAccountInfo) {
        C28051Cd c28051Cd = C30721Ph.A0C;
        String str = messengerAccountInfo.A0A;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A0B, str);
        synchronized (this) {
            try {
                String strA00 = messengerAccountInfo.A00();
                C48c c48cEdit = this.A03.edit();
                c48cEdit.CkF(c28051CdA0K, strA00);
                c48cEdit.commit();
            } catch (JSONException e) {
                C273418w.A06(this.A01).softReport("Corrupt MessengerAccountInfo Write", "", e);
            }
        }
        this.A04 = A00(this);
        InterfaceC93344Yu interfaceC93344Yu = this.A00;
        if (interfaceC93344Yu != null) {
            interfaceC93344Yu.BnO();
        }
    }

    @Override // p000X.InterfaceC36412HRm
    public void D0g(InterfaceC93344Yu interfaceC93344Yu) {
        this.A00 = interfaceC93344Yu;
    }
}
