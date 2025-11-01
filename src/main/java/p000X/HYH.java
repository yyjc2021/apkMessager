package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public abstract class HYH {
    public static final C36738HcQ A00(HYA hya) {
        C36738HcQ c36738HcQ;
        C36724HcC c36724HcC;
        Object obj = hya.A00.get(R.id._name_removed__res_0x7f0b0233);
        if (obj == null) {
            throw AnonymousClass001.A0R("Attempting to extract missing value. Please ensure that the value is passed to the BloksObjectSet correctly");
        }
        HYX hyx = (HYX) AbstractC29061Hl.A06(AbstractC93754aD.A0M((Context) obj), 115657);
        synchronized (hyx) {
            c36738HcQ = hyx.A00;
            if (c36738HcQ == null) {
                C104284ub c104284ub = (C104284ub) AbstractC272018e.A05(49419);
                FbUserSession fbUserSession = hyx.A01;
                C36722HcA c36722HcA = new C36722HcA(new C36720Hc8(((C50662Ld) AbstractC29061Hl.A06(fbUserSession, 67579)).AMI(573037134)), c104284ub);
                LBU lbu = (LBU) ((C36727HcF) C272118f.A01(115659)).A00.getValue();
                LBW lbw = (LBW) C272118f.A01(115658);
                if (lbu != null) {
                    AssetManager assets = ((HT1) C273418w.A0D(hyx.A03)).getAssets();
                    C24750yX.A0C(assets);
                    c36724HcC = new C36724HcC(assets, lbu, lbw, fbUserSession);
                } else {
                    c36724HcC = null;
                }
                JKI jki = (JKI) C272118f.A01(115656);
                C36729HcH c36729HcH = jki.A00;
                if (c36729HcH == null) {
                    C104284ub c104284ub2 = (C104284ub) AbstractC272018e.A05(49419);
                    c36729HcH = new C36729HcH(new C36722HcA(new C36720Hc8(((C45O) C272118f.A01(67578)).AMI(71779060)), c104284ub2), new C36730HcI(), c104284ub2);
                    jki.A00 = c36729HcH;
                }
                if (c36729HcH == null) {
                    C24750yX.A0K(c36729HcH, "null cannot be cast to non-null type com.instagram.common.bloks.componentquery.cache.BloksComponentQueryWriteThroughCache");
                    throw C0RU.createAndThrow();
                }
                C36729HcH c36729HcH2 = new C36729HcH(c36722HcA, new C36730HcI(), c104284ub);
                ComponentCallbacks2C36728HcG componentCallbacks2C36728HcG = new ComponentCallbacks2C36728HcG(C18N.A0D(), (C114515Zu) C272118f.A01(114757));
                C0M4 c0m4 = hyx.A02.A00;
                c0m4.get();
                LBX lbx = new LBX(FbInjector.A00(), fbUserSession, C0RG.A00);
                C36731HcJ c36731HcJ = new C36731HcJ(c36724HcC, c36729HcH2, c36729HcH);
                C36616HaR c36616HaRA00 = ((FbUserSessionImpl) fbUserSession).A04 ? (C36616HaR) JJI.A00.getValue() : C41123JcY.A00(fbUserSession);
                c0m4.get();
                c36738HcQ = new C36738HcQ(c36724HcC, componentCallbacks2C36728HcG, c104284ub, lbx, new LBX(FbInjector.A00(), fbUserSession, C0RG.A01), c36731HcJ, c36616HaRA00);
                hyx.A00 = c36738HcQ;
            }
            C24750yX.A0K(c36738HcQ, "null cannot be cast to non-null type com.instagram.common.bloks.componentquery.BloksComponentQueryStore");
        }
        C24750yX.A0C(c36738HcQ);
        return c36738HcQ;
    }
}
