package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8vp */
/* loaded from: classes5.dex */
public final class C189248vp {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04 = C273518x.A00(16715);
    public final C273418w A05;
    public final C115585c8 A06;

    public C189248vp() {
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        this.A06 = c115585c8A00;
        this.A01 = C273518x.A00(147566);
        this.A02 = C273518x.A00(49291);
        this.A00 = C273318u.A00(16425);
        this.A05 = C273518x.A00(67593);
        this.A03 = C273318u.A00(98507);
    }

    public static final void A00(FbUserSession fbUserSession, C6I3 c6i3, PlayerOrigin playerOrigin, VideoPlayerParams videoPlayerParams, final C189248vp c189248vp, EnumC141916kS enumC141916kS, boolean z) {
        List list;
        C7YO c7yoA0o;
        EnumC131996Jc enumC131996Jc;
        ImmutableMap immutableMap;
        C24750yX.A0G(playerOrigin, 3);
        if (videoPlayerParams.A1a) {
            return;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C131986Jb c131986JbA00 = AbstractC50925Oh7.A00(AbstractC165637oT.A0G(C18P.A0H()), playerOrigin, EnumC51004OiO.A0R, videoPlayerParams, false);
        boolean z2 = videoPlayerParams.A1i;
        C115585c8 c115585c8 = c189248vp.A06;
        boolean zA00 = AbstractC188388uP.A00(c115585c8, playerOrigin, z2);
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        C6J9 c6j9A01 = c6j8.A01();
        String str = c6i3.value;
        EnumC115975cr enumC115975cr = EnumC115975cr.WARM_UP;
        int i = videoPlayerParams.A0b.mValue;
        boolean z3 = false;
        String strA1A = null;
        C103414sZ c103414sZ = new C103414sZ();
        Integer num = C0RG.A00;
        AudioFocusLossSettings audioFocusLossSettings = new AudioFocusLossSettings();
        String str2 = null;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean z4 = false;
        boolean z5 = videoPlayerParams.A1J;
        boolean z6 = videoPlayerParams.A1e;
        int i2 = videoPlayerParams.A0K;
        int i3 = videoPlayerParams.A0I;
        int i4 = videoPlayerParams.A0F;
        int i5 = videoPlayerParams.A0G;
        int iA00 = C188328uJ.A00((C188328uJ) C273418w.A0D(c189248vp.A05));
        boolean z7 = videoPlayerParams.A1j;
        AbstractC189078vY abstractC189078vY = AbstractC189078vY.$redex_init_class;
        AbstractC188398uQ.A00(c115585c8, playerOrigin.A01, z2);
        AbstractC189068vX.A01.A00(c115585c8, c6i3, playerOrigin, c6j9A01);
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0C(c17700kr);
        arrayListA0t.clear();
        arrayListA0t.addAll(c17700kr);
        boolean zA0K = C273418w.A0K(c189248vp.A03);
        int i6 = videoPlayerParams.A09;
        int i7 = videoPlayerParams.A08;
        boolean z8 = videoPlayerParams.A2F ? true : c115585c8.A0N() ? !videoPlayerParams.A1S : false;
        List list2 = videoPlayerParams.A0v;
        int i8 = videoPlayerParams.A0H;
        Boolean bool = videoPlayerParams.A0f;
        boolean z9 = videoPlayerParams.A2G;
        Float f = videoPlayerParams.A0h;
        boolean z10 = videoPlayerParams.A23;
        long j = videoPlayerParams.A0R;
        boolean z11 = videoPlayerParams.A13;
        boolean z12 = zA00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(2342156004242233631L) && (immutableMap = videoPlayerParams.A0e) != null) {
            strA1A = AbstractC165607oQ.A1A(immutableMap, "upstream_player_source");
        }
        String str3 = mobileConfigUnsafeContext.Ac4(2342157301300863243L) ? videoPlayerParams.A0k : null;
        String str4 = videoPlayerParams.A0u;
        C02M.A05("AudioAndPlayerUtil.setAudioLangPreferenceInVideoPlayRequest", 892500473);
        try {
            InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
            ArrayList arrayListA0f = AbstractC165647oU.A0f();
            String str5 = null;
            VideoPlayerParams videoPlayerParams2 = c6j9A01.A03;
            if (videoPlayerParams2 != null) {
                str2 = videoPlayerParams2.A0q;
                list = videoPlayerParams2.A0w;
                str5 = videoPlayerParams2.A0k;
            } else {
                list = null;
            }
            String strA00 = C116885eQ.A02.A00();
            if (list == null || list.isEmpty()) {
                if (str3 != null) {
                    c7yoA0o = AbstractC165637oT.A0o(str3, strA00, arrayListA0f);
                    arrayListA0f.add(c7yoA0o);
                }
            } else if (C18N.A1X(interfaceC90164IoA082, 2342168343659895058L)) {
                String strA01 = C3MD.A00.A01(str2, str5, str4, list);
                if (!C24750yX.areEqual(strA01, "original_language")) {
                    if (strA01 != null) {
                        arrayListA0f.add(AbstractC165617oR.A0c(strA01));
                    }
                    c7yoA0o = AbstractC165617oR.A0c(strA00);
                    arrayListA0f.add(c7yoA0o);
                }
            }
            C02M.A00(-696575169);
            boolean z13 = c115585c8.A0K();
            C6I3 c6i32 = C6I3.A0F;
            if (c6i3 == c6i32 && mobileConfigUnsafeContext.Ac4(36312947766597813L)) {
                z4 = true;
            }
            if (c115585c8.A0J() && C18N.A1X(AbstractC165637oT.A0e(c189248vp.A01), 36310791694779805L) && (((enumC131996Jc = c131986JbA00.A08) == EnumC131996Jc.DASH_VOD || enumC131996Jc == EnumC131996Jc.PROGRESSIVE) && c6i32 == c6i3)) {
                z3 = true;
            }
            final C141926kT c141926kT = new C141926kT(AbstractC132006Jd.A01(audioFocusLossSettings, enumC115975cr, c103414sZ, c131986JbA00, bool, f, num, "original_language", str, strA1A, list2, arrayListA0f, arrayListA0t, i7, i6, -1, -1, i4, i5, i3, i2, i8, i, iA00, j, z4, z11, z3, z5, false, z6, z7, zA0K, z13, true, z12, z10, z9, z8), enumC141916kS, true, AnonymousClass001.A1O(C18N.A1X(interfaceC90164IoA08, 36312995032406341L) ? 1 : 0), z);
            Runnable runnable = new Runnable() { // from class: X.8vo
                public static final String __redex_internal_original_name = "VideoPlayerWarmupUtil$warmUpVideoPlayer$warmupPlayerJob$1";

                @Override // java.lang.Runnable
                public final void run() {
                    ((FbVpsController) C273418w.A0D(this.A00.A02)).A0H(c141926kT);
                }
            };
            if (C18N.A1X(AbstractC165637oT.A0e(c189248vp.A01), 36311702229094009L)) {
                ((C4C8) C273418w.A0D(c189248vp.A00)).Cht(new AT9(c189248vp, runnable), 500L);
                return;
            }
            InterfaceC89564Ft interfaceC89564Ft = (InterfaceC89564Ft) C273418w.A0D(c189248vp.A04);
            C468724i c468724i = InterfaceC89564Ft.A00;
            c468724i.A04 = StringFormatUtil.formatStrLocaleSafe("FeedPlayerWarmup", new Object[0]);
            c468724i.A05 = "FeedPlayerWarmup";
            c468724i.A03 = runnable;
            c468724i.A01(AnonymousClass244.A0B, AnonymousClass244.A0L, AnonymousClass244.A0Y, AnonymousClass244.A0F);
            C24750yX.A0F(C467223t.A00((C467223t) interfaceC89564Ft, c468724i.A00(), true));
        } catch (Throwable th) {
            C02M.A00(1306429709);
            throw th;
        }
    }
}
