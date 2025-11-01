package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Set;

/* renamed from: X.AUs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21646AUs implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$tryEnforceSoundOn$1";
    public final /* synthetic */ PlayerOrigin A00;
    public final /* synthetic */ VideoPlayerParams A01;
    public final /* synthetic */ C167327sI A02;
    public final /* synthetic */ InterfaceC22337Ajy A03;

    public RunnableC21646AUs(PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, C167327sI c167327sI, InterfaceC22337Ajy interfaceC22337Ajy) {
        this.A02 = c167327sI;
        this.A03 = interfaceC22337Ajy;
        this.A01 = videoPlayerParams;
        this.A00 = playerOrigin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EnumC105054wK enumC105054wK;
        VideoPlayerParams videoPlayerParams;
        C167327sI c167327sI = this.A02;
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z == null || (enumC105054wK = c50977OhxA0Z.A14) == null) {
            enumC105054wK = EnumC105054wK.A00;
        }
        InterfaceC22337Ajy interfaceC22337Ajy = this.A03;
        interfaceC22337Ajy.D6m(enumC105054wK.value, 1.0f);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
        if (mobileConfigUnsafeContext.Ac4(36314292091560256L) || ((videoPlayerParams = this.A01) != null && videoPlayerParams.A1w && mobileConfigUnsafeContext.Ac4(36314292092346692L))) {
            c167327sI.A00 = 1.0f;
        }
        if (mobileConfigUnsafeContext.Ac4(36314292086120706L)) {
            if (c50977OhxA0Z != null) {
                c50977OhxA0Z.A0D(enumC105054wK);
                return;
            }
            return;
        }
        VideoPlayerParams videoPlayerParams2 = this.A01;
        if (videoPlayerParams2 != null) {
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c167327sI.A0o);
            C115545c3 c115545c3 = c167327sI.A19;
            C77173i9 c77173i9 = videoPlayerParams2.A0d;
            C6I3 c6i3B6N = c167327sI.B6N();
            String str = enumC105054wK.value;
            int iAhp = interfaceC22337Ajy.Ahp();
            String str2 = videoPlayerParams2.A0u;
            PlayerOrigin playerOrigin = this.A00;
            Set set = C115545c3.A1B;
            c115545c3.A0h(fbUserSessionA0M, c6i3B6N, playerOrigin, videoPlayerParams2, c77173i9, str, str2, null, null, iAhp);
        }
    }
}
