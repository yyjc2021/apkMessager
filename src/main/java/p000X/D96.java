package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public abstract class D96 {
    public final C273418w A03;
    public final C0WC A04;
    public volatile boolean A05;
    public volatile boolean A06;
    public final C273418w A01 = C273318u.A00(83150);
    public final C273418w A02 = C273518x.A00(65608);
    public AbstractC63382tr A00 = AbstractC43031uk.A01();

    public D96(FbUserSession fbUserSession, BTJ btj, boolean z) {
        this.A04 = AbstractC22352AkD.A10(new BTS(btj, new BSb(null, null, null, 1983, false, z, false, false, false)));
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 82998);
    }

    public static EnumC25977CLx A01(HT4 ht4) {
        return (EnumC25977CLx) ht4.A0h(EnumC25977CLx.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -409620554);
    }

    public static C23976BVw A02(UserKey userKey, InterfaceC78183kB interfaceC78183kB, CharSequence charSequence, CharSequence charSequence2, String str) {
        C23976BVw c23976BVw = new C23976BVw();
        c23976BVw.A02 = userKey;
        c23976BVw.A05 = charSequence;
        c23976BVw.A04 = charSequence2;
        c23976BVw.A07 = str;
        c23976BVw.A03 = interfaceC78183kB;
        return c23976BVw;
    }

    public final void A03(BSb bSb) {
        C0WC c0wc = this.A04;
        BTJ btj = (BTJ) ((BTS) c0wc.getValue()).A01;
        C24750yX.A0I(btj, bSb);
        AbstractC22356AkH.A1U(c0wc, new BTS(btj, bSb));
    }

    public void A04(Function0 function0) {
        if (this instanceof C5L) {
            C5L c5l = (C5L) this;
            C0M4 c0m4 = c5l.A0A.A00;
            if (((C27559CxY) c0m4.get()).A07.getValue() == null) {
                ((C27559CxY) c0m4.get()).A01(c5l.A06, AbstractC22356AkH.A13(c5l.A07), false);
            }
            if (c5l.A03) {
                return;
            }
            c5l.A03 = true;
            C5L.A00(c5l);
            return;
        }
        if (this instanceof C5K) {
            C5K c5k = (C5K) this;
            LifecycleOwner lifecycleOwner = c5k.A01;
            AbstractC63382tr abstractC63382tr = ((D96) c5k).A00;
            C22380Akg.A09(function0, c5k, AbstractC43061un.A00(lifecycleOwner, abstractC63382tr), 40);
            ((C27559CxY) C273418w.A0D(c5k.A04)).A01(c5k.A00, AbstractC43061un.A00(lifecycleOwner, abstractC63382tr), true);
            return;
        }
        C5J c5j = (C5J) this;
        Context context = c5j.A00;
        C0M4 c0m42 = c5j.A02.A00;
        if (((C477828k) c0m42.get()).A01) {
            return;
        }
        c5j.A03(BSb.A00(BTS.A00(((D96) c5j).A04), null, null, 2045, true, false));
        ((C477828k) c0m42.get()).A04(context);
    }
}
