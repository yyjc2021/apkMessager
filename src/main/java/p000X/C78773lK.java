package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3lK */
/* loaded from: classes3.dex */
public final class C78773lK {
    public String A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09 = C273318u.A00(65552);
    public final AnonymousClass154 A0A;

    public C78773lK() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 98373);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A06 = C273318u.A01(contextA002, 16689);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A01 = contextA003;
        this.A07 = C273518x.A00(32836);
        this.A08 = C273318u.A00(68802);
        this.A03 = C273518x.A00(100090);
        this.A02 = C273318u.A00(66281);
        this.A05 = C273518x.A00(68117);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        C273318u.A01(contextA004, 67037);
        this.A0A = new AnonymousClass154();
    }

    public int A00() {
        return ((C5V1) C273418w.A0D(((C51032No) C273418w.A0D(this.A04)).A01)).A00;
    }

    public int A01() {
        ((C5V1) ((C51032No) this.A04.A00.get()).A01.A00.get()).A01.A00.get();
        return C01892.orca_notification_icon;
    }

    public Uri A02() {
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A09.A00.get());
        if (this.A00 == null) {
            this.A08.A00.get();
            String strA01 = ((C78823lP) this.A07.A00.get()).A01(this.A01);
            if (strA01 == null) {
                throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Unable to load sound! ", "out_of_app_message"));
            }
            this.A00 = strA01;
        }
        C51032No c51032No = (C51032No) this.A04.A00.get();
        String str = this.A00;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strBGH = ((FbSharedPreferences) c51032No.A00.A00.get()).BGH(C1DM.A3Z);
        if (strBGH != null) {
            str = strBGH;
        }
        AnonymousClass154 anonymousClass154 = this.A0A;
        Uri uriA01 = C0C4.A01(anonymousClass154, str);
        if (AbstractC78843lT.A00(this.A01, uriA01) == null) {
            String str2 = this.A00;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            uriA01 = C0C4.A01(anonymousClass154, str2);
        }
        if (uriA01 != null) {
            return uriA01;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Unable to resolve valid ringtone Uri for ", this.A00));
    }

    public boolean A03() {
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A09.A00.get());
        return ((FbSharedPreferences) ((C51032No) this.A04.A00.get()).A00.A00.get()).Ac7(C1DM.A3E, true);
    }

    public boolean A04() {
        return ((C51032No) this.A04.A00.get()).A01();
    }

    public boolean A05() {
        return C273418w.A0B(((C51032No) C273418w.A0D(this.A04)).A00).Ac7(C1DM.A3T, true);
    }

    public boolean A06() {
        return ((FbSharedPreferences) ((C51032No) this.A04.A00.get()).A00.A00.get()).Ac7(C1DM.A0I, true);
    }

    public boolean A07(Message message, ThreadSummary threadSummary) {
        C24750yX.A0G(message, 0);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A09);
        if (message.A28 || (threadSummary != null && ((C113985Wj) C273418w.A0D(this.A03)).A00(fbUserSessionA04, threadSummary))) {
            return false;
        }
        return C273418w.A0B(((C51032No) C273418w.A0D(this.A04)).A00).Ac7(C1DM.A3T, true);
    }

    public boolean A08(ThreadKey threadKey) {
        if (ThreadKey.A0f(threadKey) || ThreadKey.A0k(threadKey)) {
            return false;
        }
        return !AnonymousClass001.A1U(C273418w.A0D(this.A02)) || AnonymousClass001.A1U(AbstractC272018e.A05(98344));
    }
}
