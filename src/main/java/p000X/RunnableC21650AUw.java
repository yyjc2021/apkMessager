package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.AUw */
/* loaded from: classes5.dex */
public final class RunnableC21650AUw implements Runnable {
    public static final String __redex_internal_original_name = "VaultedGrootComponentSpec$onCreateLayout$preloadRunnable$1";
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C6I3 A01;
    public final /* synthetic */ PlayerOrigin A02;
    public final /* synthetic */ C6J9 A03;

    public RunnableC21650AUw(C273418w c273418w, C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        this.A03 = c6j9;
        this.A02 = playerOrigin;
        this.A01 = c6i3;
        this.A00 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        List list;
        C7YO c7yoA0o;
        EnumC131996Jc enumC131996Jc;
        ImmutableMap immutableMap;
        C189248vp c189248vp = (C189248vp) C273418w.A0D(this.A00);
        C6J9 c6j9 = this.A03;
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        C24750yX.A0B(videoPlayerParams);
        PlayerOrigin playerOrigin = this.A02;
        if (playerOrigin == null) {
            playerOrigin = PlayerOrigin.A0Y;
        }
        C6I3 c6i3 = this.A01;
        if (c6i3 == null) {
            c6i3 = C6I3.A0F;
        }
        C131986Jb c131986JbA00 = AbstractC50925Oh7.A00(AbstractC165637oT.A0G(C18P.A0H()), playerOrigin, EnumC51004OiO.A0R, videoPlayerParams, false);
        boolean z = videoPlayerParams.A1i;
        C115585c8 c115585c8 = c189248vp.A06;
        boolean zA00 = AbstractC188388uP.A00(c115585c8, playerOrigin, z);
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        C6J9 c6j9A01 = c6j8.A01();
        String str2 = c6i3.value;
        int i = videoPlayerParams.A0b.mValue;
        boolean z2 = false;
        String strA1A = null;
        C103414sZ c103414sZ = new C103414sZ();
        Integer num = C0RG.A00;
        AudioFocusLossSettings audioFocusLossSettings = new AudioFocusLossSettings();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z3 = false;
        boolean z4 = videoPlayerParams.A1J;
        boolean z5 = videoPlayerParams.A1e;
        int i2 = videoPlayerParams.A0K;
        int i3 = videoPlayerParams.A0I;
        int i4 = videoPlayerParams.A0F;
        int i5 = videoPlayerParams.A0G;
        int iA00 = C188328uJ.A00((C188328uJ) C273418w.A0D(c189248vp.A05));
        boolean z6 = videoPlayerParams.A1j;
        AbstractC189078vY abstractC189078vY = AbstractC189078vY.$redex_init_class;
        AbstractC188398uQ.A00(c115585c8, playerOrigin.A01, z);
        AbstractC189068vX.A01.A00(c115585c8, c6i3, playerOrigin, c6j9A01);
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0C(c17700kr);
        arrayListA0t.clear();
        arrayListA0t.addAll(c17700kr);
        boolean zA0K = C273418w.A0K(c189248vp.A03);
        int i6 = videoPlayerParams.A09;
        int i7 = videoPlayerParams.A08;
        boolean z7 = videoPlayerParams.A2F ? true : c115585c8.A0N() ? !videoPlayerParams.A1S : false;
        List list2 = videoPlayerParams.A0v;
        int i8 = videoPlayerParams.A0H;
        Boolean bool = videoPlayerParams.A0f;
        boolean z8 = videoPlayerParams.A2G;
        Float f = videoPlayerParams.A0h;
        boolean z9 = videoPlayerParams.A23;
        long j = videoPlayerParams.A0R;
        boolean z10 = videoPlayerParams.A13;
        boolean z11 = zA00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(2342156004242233631L) && (immutableMap = videoPlayerParams.A0e) != null) {
            strA1A = AbstractC165607oQ.A1A(immutableMap, "upstream_player_source");
        }
        String str3 = mobileConfigUnsafeContext.Ac4(2342157301300863243L) ? videoPlayerParams.A0k : null;
        String str4 = videoPlayerParams.A0u;
        C02M.A05("AudioAndPlayerUtil.setAudioLangPreferenceInVideoPlayRequest", 892500473);
        try {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            ArrayList arrayListA0f = AbstractC165647oU.A0f();
            String str5 = null;
            VideoPlayerParams videoPlayerParams2 = c6j9A01.A03;
            if (videoPlayerParams2 != null) {
                str = videoPlayerParams2.A0q;
                list = videoPlayerParams2.A0w;
                str5 = videoPlayerParams2.A0k;
            } else {
                str = null;
                list = null;
            }
            String strA00 = C116885eQ.A02.A00();
            if (list == null || list.isEmpty()) {
                if (str3 != null) {
                    c7yoA0o = AbstractC165637oT.A0o(str3, strA00, arrayListA0f);
                    arrayListA0f.add(c7yoA0o);
                }
            } else if (C18N.A1X(interfaceC90164IoA08, 2342168343659895058L)) {
                String strA01 = C3MD.A00.A01(str, str5, str4, list);
                if (!C24750yX.areEqual(strA01, "original_language")) {
                    if (strA01 != null) {
                        arrayListA0f.add(AbstractC165617oR.A0c(strA01));
                    }
                    c7yoA0o = AbstractC165617oR.A0c(strA00);
                    arrayListA0f.add(c7yoA0o);
                }
            }
            C02M.A00(-696575169);
            boolean z12 = c115585c8.A0K();
            C6I3 c6i32 = C6I3.A0F;
            if (c6i3 == c6i32 && mobileConfigUnsafeContext.Ac4(36312947766597813L)) {
                z3 = true;
            }
            if (c115585c8.A0J() && C18N.A1X(AbstractC165637oT.A0e(c189248vp.A01), 36310791694779805L) && (((enumC131996Jc = c131986JbA00.A08) == EnumC131996Jc.DASH_VOD || enumC131996Jc == EnumC131996Jc.PROGRESSIVE) && c6i32 == c6i3)) {
                z2 = true;
            }
            C132016Je c132016JeA00 = AbstractC132006Jd.A00(videoPlayerParams.A0W, null, audioFocusLossSettings, EnumC115975cr.PRELOAD, c103414sZ, c131986JbA00, bool, null, f, num, "original_language", str2, videoPlayerParams.A0r, "", strA1A, list2, arrayListA0f, arrayListA0t, 1.0f, -1.0f, 1, i7, i6, -1, -1, i4, i5, -1, i3, i2, i8, -1, i, 0, iA00, -1, j, false, false, false, z3, z10, z2, false, false, false, false, false, false, z4, false, videoPlayerParams.A1N, false, z5, z6, zA0K, z12, false, false, false, false, videoPlayerParams.A1p, true, false, false, z11, z9, false, false, z8, z7);
            C115635cD c115635cDA02 = C115635cD.A02();
            if (c115635cDA02 != null) {
                c115635cDA02.A0I(c132016JeA00);
            }
        } catch (Throwable th) {
            C02M.A00(1306429709);
            throw th;
        }
    }
}
