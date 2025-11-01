package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;

/* renamed from: X.RTi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54929RTi implements Runnable {
    public static final String __redex_internal_original_name = "VideoStateManager$debugVideoStates$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C167207rt A01;
    public final /* synthetic */ C131276Fw A02;

    public RunnableC54929RTi(FbUserSession fbUserSession, C167207rt c167207rt, C131276Fw c131276Fw) {
        this.A02 = c131276Fw;
        this.A00 = fbUserSession;
        this.A01 = c167207rt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbGrootDebugDataModel fbGrootDebugDataModel = new FbGrootDebugDataModel(this.A02);
        C167207rt c167207rt = this.A01;
        C4GG c4ggA0e = C18N.A0e(fbGrootDebugDataModel.videoStates);
        while (c4ggA0e.hasNext()) {
            FbGrootDebugDataModel.State state = (FbGrootDebugDataModel.State) c4ggA0e.next();
            if (!C24750yX.areEqual(state.videoId, c167207rt.A01) && C24750yX.areEqual(state.currentPlayer.playerId, StrictModeDI.empty)) {
                C24750yX.areEqual(state.transitionInfo.transitionState, "UNSET");
            }
        }
        C4GG c4ggA0e2 = C18N.A0e(fbGrootDebugDataModel.transitionNodes);
        while (c4ggA0e2.hasNext()) {
            c4ggA0e2.next();
        }
    }
}
