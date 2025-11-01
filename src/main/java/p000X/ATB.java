package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes5.dex */
public final class ATB implements Runnable {
    public static final String __redex_internal_original_name = "GrootVideoRenderLogic$onMount$preloadRunnable$1";
    public final /* synthetic */ C167327sI A00;
    public final /* synthetic */ C6J9 A01;

    public ATB(C167327sI c167327sI, C6J9 c6j9) {
        this.A00 = c167327sI;
        this.A01 = c6j9;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a9 A[Catch: all -> 0x030f, TryCatch #6 {all -> 0x030f, blocks: (B:72:0x0254, B:74:0x025f, B:76:0x0263, B:77:0x0265, B:79:0x0269, B:80:0x026d, B:82:0x0275, B:84:0x027b, B:86:0x0286, B:93:0x029b, B:94:0x02a2, B:97:0x02ad, B:96:0x02a9), top: B:140:0x0254 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String str;
        C7YO c7yoA0o;
        C115635cD c115635cDA02;
        VideoPlayerParams videoPlayerParams;
        VideoPlayerParams videoPlayerParams2;
        ImmutableMap immutableMap;
        C6J9 c6j9BB3;
        VideoPlayerParams videoPlayerParams3;
        String strA1A;
        C167327sI c167327sI = this.A00;
        VideoPlayerParams videoPlayerParams4 = this.A01.A03;
        C24750yX.A0B(videoPlayerParams4);
        C02M.A05("FbGrootPlayer.getVideoPlayRequestBuilder", 26736042);
        try {
            PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
            AtomicReference atomicReference = c167327sI.A0Y;
            C6I3 c6i3 = (C6I3) atomicReference.get();
            C24750yX.A0F(playerOrigin);
            C131986Jb c131986JbA01 = AbstractC50925Oh7.A01(playerOrigin, videoPlayerParams4, c167327sI.A0b);
            boolean zA0o = C167327sI.A0o(c167327sI);
            boolean zA0p = C167327sI.A0p(c167327sI);
            boolean zA0i = C167327sI.A0i(videoPlayerParams4, c167327sI);
            boolean z4 = false;
            if (zA0o || zA0p || zA0i) {
                z = C167327sI.A0l(c167327sI) ? false : true;
            }
            int i2 = -1;
            try {
                ImmutableMap immutableMap2 = videoPlayerParams4.A0e;
                if (immutableMap2 != null && (strA1A = AbstractC165607oQ.A1A(immutableMap2, "position_in_unit")) != null) {
                    i2 = Integer.parseInt(strA1A);
                }
            } catch (NumberFormatException unused) {
            }
            C6J9 c6j9 = (C6J9) c167327sI.A27.get();
            if (C167327sI.A0m(c167327sI) || ((c6j9BB3 = c167327sI.BB3()) != null && (videoPlayerParams3 = c6j9BB3.A03) != null && videoPlayerParams3.A1R)) {
                z2 = c167327sI.A1O.enableNeedCenteringIndependentlyGroot;
            }
            boolean zA0m = C167327sI.A0m(c167327sI);
            C115585c8 c115585c8 = c167327sI.A05;
            boolean zA00 = AbstractC188388uP.A00(c115585c8, playerOrigin, zA0m);
            if (!c167327sI.A1l.get()) {
                z3 = zA00;
            }
            C6I3 c6i32 = (C6I3) atomicReference.get();
            String str2 = c6i32 != null ? c6i32.value : null;
            int i3 = videoPlayerParams4.A0b.mValue;
            String strA1A2 = null;
            C103414sZ c103414sZ = new C103414sZ();
            Integer num = C0RG.A00;
            List list = null;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            boolean z5 = videoPlayerParams4.A1J;
            Float f = videoPlayerParams4.A0h;
            boolean z6 = videoPlayerParams4.A1e;
            boolean zA0j = C167327sI.A0j(videoPlayerParams4, c167327sI, z);
            int iA00 = c167327sI.A15.A00(playerOrigin, videoPlayerParams4.A0I);
            boolean zA0s = C167327sI.A0s(c167327sI, c131986JbA01, videoPlayerParams4.A15);
            int i4 = videoPlayerParams4.A06;
            boolean z7 = videoPlayerParams4.A00;
            boolean z8 = videoPlayerParams4.A1N;
            try {
                C02M.A05("FbGrootPlayer.setPlayRequestSessionId", -891228691);
                String strA0e = C18O.A0e();
                C02M.A00(-1071095298);
                int i5 = videoPlayerParams4.A0F;
                int i6 = videoPlayerParams4.A0G;
                int i7 = c167327sI.A0n;
                boolean z9 = videoPlayerParams4.A1j;
                AudioFocusLossSettings audioFocusLossSettingsA04 = C167327sI.A04(c167327sI, videoPlayerParams4.A0c);
                Boolean bool = videoPlayerParams4.A0f;
                if (z2 && c167327sI.A1k.get()) {
                    z4 = true;
                }
                boolean z10 = videoPlayerParams4.A2G;
                String str3 = videoPlayerParams4.A0r;
                AbstractC189078vY abstractC189078vY = AbstractC189078vY.$redex_init_class;
                AbstractC188398uQ.A00(c115585c8, playerOrigin.A01, C167327sI.A0m(c167327sI));
                boolean z11 = c167327sI.A2B;
                AbstractC189068vX.A01.A00(c115585c8, c6i3, playerOrigin, c6j9);
                C02M.A05("FbGrootPlayer.maybeGetVideoEffects", 438015511);
                try {
                    C17700kr c17700kr = C17700kr.A00;
                    C24750yX.A0C(c17700kr);
                    C02M.A00(-1939267344);
                    arrayListA0t.clear();
                    arrayListA0t.addAll(c17700kr);
                    Float fA09 = C167327sI.A09(c167327sI);
                    int i8 = videoPlayerParams4.A09;
                    int i9 = videoPlayerParams4.A08;
                    InterfaceC55596RlJ interfaceC55596RlJ = videoPlayerParams4.A0W;
                    boolean z12 = videoPlayerParams4.A2F ? true : c115585c8.A0N() ? !videoPlayerParams4.A1S : false;
                    int i10 = videoPlayerParams4.A0K;
                    boolean z13 = videoPlayerParams4.A13;
                    boolean z14 = videoPlayerParams4.A16;
                    List list2 = videoPlayerParams4.A0v;
                    boolean z15 = videoPlayerParams4.A1p;
                    int i11 = videoPlayerParams4.A0J;
                    boolean z16 = videoPlayerParams4.A1n;
                    boolean z17 = videoPlayerParams4.A1o;
                    try {
                        C02M.A05("FbGrootPlayer.setFOSPlayLowestQuality", 1527387926);
                        C0M4 c0m4 = c167327sI.A0z.A00;
                        boolean zA05 = ((C40691qE) c0m4.get()).A05("freels_lowest_video_quality");
                        C02M.A00(607562148);
                        try {
                            C02M.A05("FbGrootPlayer.setFOSPreloadDisabled", 780646659);
                            boolean zA052 = ((C40691qE) c0m4.get()).A05("disable_video_autoplay");
                            C02M.A00(507408701);
                            int i12 = videoPlayerParams4.A0H;
                            float fA00 = C167327sI.A00(c6i3, c167327sI);
                            boolean z18 = videoPlayerParams4.A1r;
                            boolean z19 = videoPlayerParams4.A1B;
                            boolean z20 = videoPlayerParams4.A23;
                            long j = videoPlayerParams4.A0R;
                            boolean z21 = videoPlayerParams4.A2B;
                            boolean z22 = videoPlayerParams4.A1E;
                            boolean z23 = videoPlayerParams4.A1D;
                            boolean z24 = videoPlayerParams4.A2D;
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
                            if (mobileConfigUnsafeContext.Ac4(2342156004242233631L) && (immutableMap = videoPlayerParams4.A0e) != null) {
                                strA1A2 = AbstractC165607oQ.A1A(immutableMap, "upstream_player_source");
                            }
                            C82N c82n = (C82N) c167327sI.A28.get();
                            C82N c82n2 = c82n != null ? c82n : null;
                            String str4 = (!mobileConfigUnsafeContext.Ac4(2342157301300863243L) || c6j9 == null || (videoPlayerParams2 = c6j9.A03) == null) ? null : videoPlayerParams2.A0k;
                            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c167327sI.A0o);
                            String strBNI = c167327sI.BNI();
                            C24750yX.A0G(fbUserSessionA0M, 1);
                            C02M.A05("AudioAndPlayerUtil.setAudioLangPreferenceInVideoPlayRequest", 892500473);
                            try {
                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                ArrayList arrayListA0f = AbstractC165647oU.A0f();
                                String str5 = null;
                                if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
                                    str = null;
                                    if (c6j9 != null) {
                                    }
                                    String strA00 = C116885eQ.A02.A00();
                                    if (list != null || list.isEmpty()) {
                                        if (str4 != null) {
                                            c7yoA0o = AbstractC165637oT.A0o(str4, strA00, arrayListA0f);
                                            arrayListA0f.add(c7yoA0o);
                                        }
                                    } else if (C18N.A1X(interfaceC90164IoA08, 2342168343659895058L)) {
                                        String strA01 = C3MD.A00.A01(str, str5, strBNI, list);
                                        if (!C24750yX.areEqual(strA01, "original_language")) {
                                            if (strA01 != null) {
                                                arrayListA0f.add(AbstractC165617oR.A0c(strA01));
                                            }
                                            c7yoA0o = AbstractC165617oR.A0c(strA00);
                                            arrayListA0f.add(c7yoA0o);
                                        }
                                    }
                                    C02M.A00(-696575169);
                                    boolean z25 = c115585c8.A0K();
                                    boolean z26 = (c167327sI.B6N() != C6I3.A0F && mobileConfigUnsafeContext.Ac4(36312947766597813L)) || videoPlayerParams4.A11;
                                    C02M.A00(-1742774294);
                                    C132016Je c132016JeA00 = AbstractC132006Jd.A00(interfaceC55596RlJ, c82n2, audioFocusLossSettingsA04, EnumC115975cr.PRELOAD, c103414sZ, c131986JbA01, bool, fA09, f, num, "original_language", str2, str3, strA0e, strA1A2, list2, arrayListA0f, arrayListA0t, 1.5f, fA00, i4, i9, i8, 45000, 33000, i5, i6, i11, iA00, i10, i12, i2, i3, 0, i7, -1, j, false, false, false, z26, z13, zA0s, z14, zA05, zA052, z19, z23, z22, z5, z7, z8, true, z6, z9, z11, z25, z, z4, z16, z17, z15, zA0j, z18, false, z3, z20, z21, z24, z10, z12);
                                    c115635cDA02 = C115635cD.A02();
                                    if (c115635cDA02 == null) {
                                        c115635cDA02.A0I(c132016JeA00);
                                        return;
                                    }
                                    return;
                                }
                                str = videoPlayerParams.A0q;
                                VideoPlayerParams videoPlayerParams5 = c6j9.A03;
                                if (videoPlayerParams5 != null) {
                                    list = videoPlayerParams5.A0w;
                                    str5 = videoPlayerParams5.A0k;
                                }
                                String strA002 = C116885eQ.A02.A00();
                                if (list != null) {
                                    if (str4 != null) {
                                    }
                                }
                                C02M.A00(-696575169);
                                if (c115585c8.A0K()) {
                                }
                                if (c167327sI.B6N() != C6I3.A0F) {
                                }
                                C02M.A00(-1742774294);
                                C132016Je c132016JeA002 = AbstractC132006Jd.A00(interfaceC55596RlJ, c82n2, audioFocusLossSettingsA04, EnumC115975cr.PRELOAD, c103414sZ, c131986JbA01, bool, fA09, f, num, "original_language", str2, str3, strA0e, strA1A2, list2, arrayListA0f, arrayListA0t, 1.5f, fA00, i4, i9, i8, 45000, 33000, i5, i6, i11, iA00, i10, i12, i2, i3, 0, i7, -1, j, false, false, false, z26, z13, zA0s, z14, zA05, zA052, z19, z23, z22, z5, z7, z8, true, z6, z9, z11, z25, z, z4, z16, z17, z15, zA0j, z18, false, z3, z20, z21, z24, z10, z12);
                                c115635cDA02 = C115635cD.A02();
                                if (c115635cDA02 == null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                i = 1306429709;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 289388656;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1253844220;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = -1702715518;
                }
            } catch (Throwable th5) {
                th = th5;
                i = 2063870818;
            }
        } catch (Throwable th6) {
            C02M.A00(1247928802);
            throw th6;
        }
    }
}
