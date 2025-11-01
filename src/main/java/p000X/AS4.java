package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.avatar.AvatarSDKBridge;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AS4 implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcController$downloadAndApply$1";
    public final /* synthetic */ EffectItem A00;
    public final /* synthetic */ C8IB A01;

    public AS4(EffectItem effectItem, C8IB c8ib) {
        this.A01 = c8ib;
        this.A00 = effectItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8IB c8ib = this.A01;
        C0M4 c0m4 = c8ib.A06.A00;
        AbstractC36549HYc abstractC36549HYc = (AbstractC36549HYc) c0m4.get();
        EffectItem effectItem = this.A00;
        boolean zA06 = abstractC36549HYc.A06(effectItem);
        C78353kW c78353kW = C78343kV.A03;
        if (zA06) {
            AbstractC165607oQ.A1T(c78353kW, "AvatarInRtcController", "Effect is downloaded already");
            C273418w.A07(c8ib.A05).A06(new AS3(effectItem, c8ib));
            return;
        }
        AbstractC165607oQ.A1T(c78353kW, "AvatarInRtcController", "Effect is not downloaded yet");
        ((AbstractC36549HYc) c0m4.get()).A05(null, new ACO(effectItem, c8ib, 3), effectItem, false);
        if (effectItem.A07()) {
            C273418w.A0G(c8ib.A07);
            FbUserSession fbUserSession = c8ib.A04;
            if (C18N.A1X(C1CO.A08(), 36313901247176631L)) {
                AbstractC165607oQ.A1T(c78353kW, "AvatarInRtcController", "Effect is not downloaded yet. Starting prefetch");
                AvatarSDKBridge avatarSDKBridge = ((C205429oq) C272118f.A01(67313)).A00;
                String str = C1CL.A00(fbUserSession).mAuthToken;
                C24750yX.A0C(str);
                avatarSDKBridge.startOwnAvatarPrefetch(str, 1);
                AbstractC165607oQ.A1T(c78353kW, "AvatarInRtcController", "Effect is not downloaded yet. End of prefetch call");
            }
        }
    }
}
