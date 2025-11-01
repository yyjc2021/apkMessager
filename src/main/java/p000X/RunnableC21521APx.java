package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.APx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21521APx implements Runnable {
    public static final String __redex_internal_original_name = "AvatarInRtcSharedStateImpl$initEffectListener$1$onEffectRenderStarted$1";
    public final /* synthetic */ C8I7 A00;

    public RunnableC21521APx(C8I7 c8i7) {
        this.A00 = c8i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8I7 c8i7 = this.A00;
        if (c8i7.A03 == C8I9.A04) {
            EffectItem effectItem = c8i7.A02;
            C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(c8i7.A0O);
            FbUserSession fbUserSession = c8i7.A0C;
            if (effectItem != null) {
                C21064A0u.A01(fbUserSession, c21064A0u, "avatar_effect_did_apply", "", ((BaseItem) effectItem).A09, effectItem.A0W);
            } else {
                C21064A0u.A00(fbUserSession, c21064A0u, "avatar_effect_did_apply", "");
            }
            C201669ha c201669ha = (C201669ha) AbstractC29061Hl.A06(((C8IB) c8i7.A0R.getValue()).A04, 67108);
            synchronized (c201669ha) {
                if (C273418w.A0C(c201669ha.A00).isMarkerOn(579669752)) {
                    C78353kW c78353kW = C78343kV.A03;
                    AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "markEffectSuccessfullyRendered");
                    c201669ha.A01 = true;
                    C273418w.A0C(c201669ha.A00).markerPoint(579669752, "effect_rendered");
                    C273418w.A0C(c201669ha.A00).markerAnnotate(579669752, "skip_self_view_render", true);
                    AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "marker ends with success");
                    C273418w.A0C(c201669ha.A00).markerEnd(579669752, (short) 2);
                } else {
                    AbstractC165607oQ.A1T(C78343kV.A03, "AvatarEffectDeliveryQPLLogger", "markEffectSuccessfullyRendered skipped because marker is not started");
                }
            }
            C8I7.A03(C8I9.A03, c8i7, c8i7.A06);
            c8i7.A06 = true;
        }
    }
}
