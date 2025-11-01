package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes7.dex */
public final class EIU implements Runnable {
    public static final String __redex_internal_original_name = "MontagePlayerLogger$logVideoPlayerParams$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EIR A01;
    public final /* synthetic */ PlayerOrigin A02;
    public final /* synthetic */ VideoPlayerParams A03;

    public EIU(FbUserSession fbUserSession, EIR eir, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams) {
        this.A01 = eir;
        this.A00 = fbUserSession;
        this.A02 = playerOrigin;
        this.A03 = videoPlayerParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((MobileConfigUnsafeContext) C1CO.A0B(this.A03, 2)).Ac4(36311594847767992L);
    }
}
