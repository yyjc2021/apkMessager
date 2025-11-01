package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.P2pPaymentActivity;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6WE */
/* loaded from: classes4.dex */
public final class C6WE {
    public final C1Ae A01;
    public final InterfaceC12750aj A02 = new C187288rW(7);
    public final C273418w A00 = C273518x.A00(132092);

    public C6WE(C1Ae c1Ae) {
        this.A01 = c1Ae;
    }

    public static final P2pPaymentConfig A00(TriState triState, CurrencyAmount currencyAmount, LBG lbg, ImmutableList immutableList, String str, String str2, String str3, boolean z) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String str4 = currencyAmount.A00;
        C2N6.A07(str4, "currencyCode");
        MGg mGg = MGg.A06;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Boolean boolA0K = AnonymousClass001.A0K();
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HashSet hashSetA0e = AbstractC93764aE.A0e(AbstractC44809L6o.A00(397), hashSetA0x, hashSetA0x);
        String strA00 = AbstractC44809L6o.A00(548);
        C2N6.A07(triState, strA00);
        if (!hashSetA0e.contains(strA00)) {
            hashSetA0e = C18N.A0y(hashSetA0e);
            hashSetA0e.add(strA00);
        }
        return new P2pPaymentConfig(null, triState, null, null, null, null, mGg, lbg, null, null, null, null, immutableList, null, boolA0K, str4, str3, str2, "", null, null, null, null, str, hashSetA0e, z, false);
    }

    public final Intent A01(Context context, CurrencyAmount currencyAmount, P2pPaymentConfig p2pPaymentConfig, ImmutableList immutableList, String str) {
        C24750yX.A0G(context, 0);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        C2N6.A07(currencyAmount, "amount");
        HashSet hashSetA0e = AbstractC93764aE.A0e("amount", hashSetA0x, hashSetA0x);
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        P2pPaymentData p2pPaymentData = new P2pPaymentData(null, currencyAmount, null, null, null, null, immutableList, null, null, null, null, str, null, null, null, hashSetA0e);
        ((C48663NFh) C273418w.A0D(this.A00)).A02(MFC.A05, p2pPaymentConfig, p2pPaymentData);
        Intent intentA1A = P2pPaymentActivity.A1A(context, p2pPaymentConfig, p2pPaymentData);
        C24750yX.A0C(intentA1A);
        return intentA1A;
    }

    public final ImmutableList A02(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 0);
        String str = ((User) this.A02.get()).A17;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!C24750yX.areEqual(str, strA0h)) {
                User userA00 = ((C48332Ba) AbstractC93754aD.A0m(this.A01, fbUserSession, 65744)).A00(C18N.A0a(strA0h));
                if (userA00 == null) {
                    C1CP c1cp = new C1CP();
                    c1cp.A04(strA0h);
                    userA00 = new User(c1cp);
                }
                builderA0x.add((Object) userA00);
            }
        }
        return C1C4.A01(builderA0x);
    }
}
