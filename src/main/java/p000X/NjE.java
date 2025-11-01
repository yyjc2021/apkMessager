package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.interstitial.logging.LogInterstitialParams;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjE implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(NjE.class);
    public static final String __redex_internal_original_name = "InterstitialLogger";
    public final C273418w A01 = C273518x.A00(131098);
    public final C28371Dz A00 = (C28371Dz) C272118f.A01(65728);
    public final C273418w A03 = C273518x.A00(65733);
    public final C273418w A02 = C273518x.A00(131671);
    public final C273418w A04 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);

    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, String str) {
        ImmutableMap immutableMapM424of;
        C119195jf c119195jfA02;
        C24750yX.A0G(str, 1);
        Integer num = C0RG.A00;
        InterfaceC58382jU interfaceC58382jUA0X = ((C58342jQ) C273418w.A0D(this.A01)).A0X(fbUserSession, str);
        if (interfaceC58382jUA0X == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (interfaceC58382jUA0X instanceof AbstractC120575mF) {
            C61002pe c61002pe = ((AbstractC120575mF) interfaceC58382jUA0X).A00;
            InterstitialTrigger interstitialTrigger = c61002pe.A01;
            immutableMapM424of = (interstitialTrigger == null || (c119195jfA02 = ((C119125jD) C273418w.A0D(c61002pe.A0C)).A00.A02((C121275nV) C273418w.A0D(c61002pe.A0H), interstitialTrigger)) == null) ? RegularImmutableMap.A03 : ImmutableMap.m424of((Object) "promotion_id", (Object) c119195jfA02.A00._promotionId);
            C24750yX.A0F(immutableMapM424of);
            if (immutableMapM424of == null) {
            }
        } else {
            immutableMapM424of = RegularImmutableMap.A03;
        }
        ((C100884nR) C273418w.A0D(this.A04)).A06(C18M.A00(460), str);
        ImmutableMap immutableMapA0u = AbstractC44812L6r.A0u(immutableMapM424of);
        C24750yX.A0G(num, 2);
        LogInterstitialParams logInterstitialParams = new LogInterstitialParams();
        logInterstitialParams.A02 = str;
        logInterstitialParams.A01 = num;
        logInterstitialParams.A00 = immutableMapA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0C(L7R.A00(this.A00, this, logInterstitialParams, 14));
    }
}
