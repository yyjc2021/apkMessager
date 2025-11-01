package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.traffic.constants.BweAnnotationRequestType;
import com.facebook.video.heroplayer.ipc.SubtitleConfiguration;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.6K3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6K3 implements InterfaceC55986Rtn {
    public C6L5 A00;
    public InterfaceC55707Rn8 A01;
    public AbstractC51026Oik A02;
    public ServiceEventCallbackImpl A03;
    public InterfaceC56114RwE A04;
    public C116065d4 A05;
    public InterfaceC1518278m A06;
    public final Context A07;
    public final C115835cb A08;
    public final C116265dO A09;
    public final C115685cJ A0A;
    public final C115825ca A0B;
    public final C115755cT A0C;
    public final C6K5 A0D;
    public final HeroPlayerSetting A0E;
    public final InterfaceC165427nw A0F;
    public final Map A0G;
    public final AtomicBoolean A0H;
    public final AtomicBoolean A0I;

    public C6K3(Context context, C116265dO c116265dO, InterfaceC55707Rn8 interfaceC55707Rn8, C115875cf c115875cf, ServiceEventCallbackImpl serviceEventCallbackImpl, Map map, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        HeroPlayerSetting heroPlayerSetting = c115875cf.A06;
        AtomicReference atomicReference = c115875cf.A09;
        C115755cT c115755cT = (C115755cT) atomicReference.get();
        InterfaceC165427nw interfaceC165427nw = c115875cf.A07;
        C6K5 c6k5 = new C6K5(context, c116265dO, new C6K4(), c115755cT, serviceEventCallbackImpl, heroPlayerSetting, interfaceC165427nw);
        this.A00 = null;
        this.A07 = context;
        this.A0G = map;
        this.A0E = heroPlayerSetting;
        this.A0C = (C115755cT) atomicReference.get();
        this.A03 = serviceEventCallbackImpl;
        this.A0F = interfaceC165427nw;
        this.A0D = c6k5;
        this.A0B = c115875cf.A03;
        this.A08 = c115875cf.A01;
        this.A09 = c116265dO;
        this.A0I = atomicBoolean;
        this.A0H = atomicBoolean2;
        this.A0A = (C115685cJ) c115875cf.A08.get();
        this.A01 = interfaceC55707Rn8;
        this.A02 = c115875cf.A04;
    }

    private InterfaceC56006RuA A00(InterfaceC56006RuA interfaceC56006RuA, C132016Je c132016Je, Supplier supplier) {
        InterfaceC56006RuA[] interfaceC56006RuAArr;
        C131986Jb c131986Jb = c132016Je.A0R;
        List list = c131986Jb.A0L;
        if (!this.A0E.enableVodTextTrackSwitching || list == null || list.isEmpty()) {
            Uri uri = c131986Jb.A05;
            if (uri == null) {
                return interfaceC56006RuA;
            }
            interfaceC56006RuAArr = new InterfaceC56006RuA[]{interfaceC56006RuA, A01(uri, c132016Je, supplier, null)};
        } else {
            interfaceC56006RuAArr = new InterfaceC56006RuA[list.size() + 1];
            interfaceC56006RuAArr[0] = interfaceC56006RuA;
            for (int i = 0; i < list.size(); i++) {
                SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) list.get(i);
                interfaceC56006RuAArr[i + 1] = A01(subtitleConfiguration.A00, c132016Je, supplier, subtitleConfiguration.A01 != null ? Util.A0K(subtitleConfiguration.A01) : null);
            }
        }
        return new C51451OtY(interfaceC56006RuAArr);
    }

    private C51449OtW A01(Uri uri, C132016Je c132016Je, Supplier supplier, String str) {
        String strA03 = AbstractC116985ea.A03("application/x-subrip");
        C157257Zc c157257Zc = new C157257Zc();
        c157257Zc.A02 = uri;
        c157257Zc.A06 = strA03;
        c157257Zc.A05 = str;
        c157257Zc.A01 = 2;
        c157257Zc.A00 = 0;
        c157257Zc.A04 = null;
        c157257Zc.A03 = ConstantsKt.CAMERA_ID_FRONT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C132966Mx c132966Mx = new C132966Mx(c157257Zc, null, EnumC132956Mw.DASH_TEXT, c132016Je, this.A0D, null, supplier, this.A0I, this.A0H);
        InterfaceC165187nV interfaceC165187nV = c132016Je.A0M;
        if (interfaceC165187nV != null) {
            c132966Mx.A00 = interfaceC165187nV;
        }
        C132986Mz c132986Mz = new C132986Mz(-1);
        final C50943OhP c50943OhP = new C50943OhP(2);
        final C50939OhL c50939OhL = new C50939OhL(2);
        Supplier supplier2 = new Supplier() { // from class: X.RE6
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return new C133156Nq(c50939OhL, (Executor) c50943OhP.get());
            }
        };
        long j = this.A0E.subtitleDurationToMaxValue ? Long.MAX_VALUE : -2L;
        C51449OtW c51449OtW = new C51449OtW();
        c51449OtW.A04 = c132966Mx;
        c51449OtW.A00 = j;
        c51449OtW.A06 = c132986Mz;
        c51449OtW.A08 = true;
        C6LX c6lx = new C6LX();
        c6lx.A01 = Uri.EMPTY;
        Uri uri2 = c157257Zc.A02;
        c6lx.A01(uri2.toString());
        c6lx.A07 = ImmutableList.copyOf((Collection) ImmutableList.m411of((Object) c157257Zc));
        c6lx.A08 = null;
        C6LV c6lvA00 = c6lx.A00();
        c51449OtW.A02 = c6lvA00;
        C133136No c133136No = new C133136No();
        String str2 = c157257Zc.A06;
        String strA00 = AbstractC50862Ofx.A00(291);
        if (str2 == null) {
            str2 = strA00;
        }
        c133136No.A02(str2);
        c133136No.A0Y = c157257Zc.A05;
        c133136No.A0K = 2;
        c133136No.A0H = 0;
        c133136No.A0X = null;
        c133136No.A0W = ConstantsKt.CAMERA_ID_FRONT;
        c51449OtW.A01 = new C132756Mc(c133136No);
        C53713QYu c53713QYu = new C53713QYu();
        c53713QYu.A05 = uri2;
        c53713QYu.A00 = 1;
        c51449OtW.A05 = c53713QYu.A00();
        c51449OtW.A03 = new C6MX(c6lvA00, j, true, false);
        c51449OtW.A07 = supplier2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51449OtW;
    }

    public static C116015cw A02(C132016Je c132016Je) {
        C116015cw c116015cw = new C116015cw();
        C131986Jb c131986Jb = c132016Je.A0R;
        c116015cw.A0C = c131986Jb.A0T;
        c116015cw.A07 = c132016Je.A0X;
        c116015cw.A01 = c132016Je.A0S;
        c116015cw.A03 = c131986Jb.A0K;
        c116015cw.A0D = c131986Jb.A0U;
        c116015cw.A05 = c131986Jb.A0C;
        c116015cw.A06 = c131986Jb.A0D;
        c116015cw.A00(c132016Je.A12);
        boolean z = c132016Je.A0l;
        synchronized (c116015cw) {
            c116015cw.A0A = z;
        }
        c116015cw.A0E = c132016Je.A0v;
        c116015cw.A02 = c132016Je.A0U;
        Uri uri = c131986Jb.A06;
        if (uri != null) {
            c116015cw.A04 = uri.getHost();
        }
        c116015cw.A00 = EnumC115975cr.PREFETCH == c132016Je.A0P ? BweAnnotationRequestType.ANDROID_PREFETCH_VIDEO : BweAnnotationRequestType.ANDROID_PLAYING_VIDEO;
        String str = c132016Je.A0Y;
        if (str != null) {
            c116015cw.A08 = str;
        }
        return c116015cw;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0391 A[PHI: r37
      0x0391: PHI (r37v6 int) = (r37v5 int), (r37v8 int) binds: [B:104:0x038e, B:95:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0351  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C6N5 A03(C6N3 c6n3, C132016Je c132016Je, C6K2 c6k2, C6NL c6nl, Supplier supplier) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        InterfaceC56006RuA c51450OtX;
        C7QL c7ql;
        boolean z6;
        int i;
        C6J3 c6j3;
        int size;
        int size2;
        boolean z7;
        long j;
        long j2;
        long j3;
        long j4;
        List list;
        List list2;
        String str;
        EnumC51000OiK enumC51000OiK;
        List list3;
        C6N3 c6n32 = c6n3;
        if (c6nl == null) {
            return null;
        }
        C132946Mv c132946Mv = new C132946Mv();
        c132946Mv.A00 = supplier.get() != null ? AnonymousClass001.A07(supplier.get()) : 0L;
        ServiceEventCallbackImpl serviceEventCallbackImpl = this.A03;
        C131986Jb c131986Jb = c132016Je.A0R;
        String str2 = c131986Jb.A0K;
        C52748Psj c52748Psj = new C52748Psj();
        c52748Psj.A00 = serviceEventCallbackImpl;
        c52748Psj.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C6K5 c6k5 = this.A0D;
        C56264RzG c56264RzG = new C56264RzG(c132946Mv, 13);
        EnumC132956Mw enumC132956Mw = EnumC132956Mw.DASH_VIDEO;
        InterfaceC56114RwE interfaceC56114RwE = this.A04;
        AtomicBoolean atomicBoolean = this.A0I;
        AtomicBoolean atomicBoolean2 = this.A0H;
        C132966Mx c132966Mx = new C132966Mx(null, interfaceC56114RwE, enumC132956Mw, c132016Je, c6k5, c6nl, c56264RzG, atomicBoolean, atomicBoolean2);
        InterfaceC165187nV interfaceC165187nV = c132016Je.A0M;
        if (interfaceC165187nV != null) {
            c132966Mx.A00 = interfaceC165187nV;
        }
        C56264RzG c56264RzG2 = new C56264RzG(c132946Mv, 14);
        EnumC132956Mw enumC132956Mw2 = EnumC132956Mw.DASH_AUDIO;
        HeroPlayerSetting heroPlayerSetting = this.A0E;
        if (!heroPlayerSetting.abrSetting.enableAudioBandwidthSamples) {
            interfaceC56114RwE = null;
        }
        C132966Mx c132966Mx2 = new C132966Mx(null, interfaceC56114RwE, enumC132956Mw2, c132016Je, c6k5, c6nl, c56264RzG2, atomicBoolean, atomicBoolean2);
        if (interfaceC165187nV != null) {
            c132966Mx2.A00 = interfaceC165187nV;
        }
        C132966Mx c132966Mx3 = new C132966Mx(null, null, EnumC132956Mw.DASH_UNKNOWN, c132016Je, c6k5, c6nl, new C56264RzG(c132946Mv, 15), atomicBoolean, atomicBoolean2);
        if (interfaceC165187nV != null) {
            c132966Mx3.A00 = interfaceC165187nV;
        }
        C115755cT c115755cT = this.A0C;
        int iA00 = heroPlayerSetting.useNetworkAwareSettingsForLargerChunk ? C115755cT.A00(c115755cT) : 0;
        String str3 = c132016Je.A0Z;
        C52538Pp7 c52538Pp7 = new C52538Pp7();
        c52538Pp7.A00 = str3;
        c52538Pp7.A01 = str2;
        c52538Pp7.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C115365bj c115365bj = heroPlayerSetting.bandwidthEstimationSetting;
        if (!c115365bj.useMCInitializedBandwidthSettings && !c115365bj.enableTasosBwe) {
            c115365bj = new C115365bj(new C115355bi());
        }
        if (heroPlayerSetting.enablePreSeekToApi) {
            z = heroPlayerSetting.gen.disable_pre_seek_api ? false : true;
        }
        boolean z8 = heroPlayerSetting.continuouslyLoadFromPreSeekLocation;
        long j5 = heroPlayerSetting.minBufferForPreSeekMs * 1000;
        boolean z9 = heroPlayerSetting.enableCDNDebugHeaders;
        boolean z10 = heroPlayerSetting.newDownstreamFormatChange;
        boolean z11 = heroPlayerSetting.updateConcatMsDuringPlayback;
        boolean z12 = heroPlayerSetting.enableReduceRetryBeforePlay;
        int i2 = heroPlayerSetting.minRetryCountBeforePlay;
        C115445br c115445br = heroPlayerSetting.gen;
        boolean z13 = c115445br.disable_vod_loading_retry_on_fatal;
        boolean z14 = heroPlayerSetting.fixXmlParserError;
        C115325bf c115325bf = C115325bf.A00;
        C115345bh c115345bh = new C115345bh();
        boolean z15 = heroPlayerSetting.enable500R1FallbackLogging;
        boolean z16 = heroPlayerSetting.combineInitFirstSegment;
        boolean z17 = c115445br.use_upgraded_manifest_processing_vod;
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            z2 = c115275bZ.useOriginalDashGetAdjustedSeekPositionUs;
            z3 = c115275bZ.enableCopyDashRepresentationHolder;
        } else {
            z2 = false;
            z3 = false;
        }
        boolean z18 = heroPlayerSetting.enableCancelOngoingRequestPause;
        if (!c115445br.use_maybe_notify_primary_track_format_changed_2) {
            z4 = c115445br.use_maybe_notify_primary_track_format_changed_2_iglite;
        }
        boolean z19 = c115445br.enable_m3m_update_http_loading_priority;
        if (!c115445br.upgrade_seek_to_and_discard_downstream_media_chunks) {
            z5 = c115445br.upgrade_seek_to_and_discard_downstream_media_chunks_iglite;
        }
        int i3 = heroPlayerSetting.customizedLoaderThreadPriority;
        boolean z20 = c115445br.skip_backward_manifest_check;
        boolean z21 = c115445br.enable_reset_predictive_counter;
        C24750yX.A0G(c115325bf, 46);
        C24750yX.A0G(c115365bj, 48);
        C7ZD c7zd = new C7ZD();
        c7zd.A0Y = z;
        c7zd.A0K = z8;
        c7zd.A0D = j5;
        c7zd.A0E = 0L;
        c7zd.A0m = false;
        c7zd.A0W = false;
        c7zd.A0i = false;
        c7zd.A0j = false;
        c7zd.A02 = -1;
        c7zd.A03 = -1;
        c7zd.A0e = false;
        c7zd.A07 = 0;
        c7zd.A0g = false;
        c7zd.A06 = -1;
        c7zd.A0P = z9;
        c7zd.A0k = z10;
        c7zd.A0r = z11;
        c7zd.A0n = false;
        c7zd.A0a = z12;
        c7zd.A08 = i2;
        c7zd.A05 = 0;
        c7zd.A0A = 0;
        c7zd.A0l = false;
        c7zd.A0f = false;
        c7zd.A0I = false;
        c7zd.A01 = 0;
        c7zd.A0b = false;
        c7zd.A0L = z13;
        c7zd.A0d = z14;
        c7zd.A0M = false;
        c7zd.A0H = c115325bf;
        c7zd.A0G = c115345bh;
        c7zd.A0F = c115365bj;
        c7zd.A0X = false;
        c7zd.A09 = 0;
        c7zd.A0U = false;
        c7zd.A0p = false;
        c7zd.A0R = false;
        c7zd.A0h = false;
        c7zd.A0T = false;
        c7zd.A0Z = false;
        c7zd.A0O = z15;
        c7zd.A0V = false;
        c7zd.A0N = false;
        c7zd.A04 = -1;
        c7zd.A0B = 0L;
        c7zd.A0C = 0L;
        c7zd.A0J = z16;
        c7zd.A10 = z17;
        c7zd.A0u = false;
        c7zd.A0v = false;
        c7zd.A0w = false;
        c7zd.A0y = z2;
        c7zd.A0S = z3;
        c7zd.A0Q = z18;
        c7zd.A0x = z4;
        c7zd.A0c = z19;
        c7zd.A0s = z5;
        c7zd.A00 = i3;
        c7zd.A0t = false;
        c7zd.A0q = z20;
        c7zd.A0o = z21;
        c7zd.A0z = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C152197Ab c152197AbA07 = this.A02.A07();
        c152197AbA07.A00 = c6k2;
        C115825ca c115825ca = this.A0B;
        InterfaceC55707Rn8 interfaceC55707Rn8 = this.A01;
        boolean z22 = true;
        RDN rdn = new RDN(c132966Mx3, c132966Mx, c132966Mx2, null, null, null, c152197AbA07, new C52982Pwk(), null, null, c52748Psj, c115825ca, interfaceC55707Rn8, null, null, c52538Pp7, c115755cT, iA00, false);
        C54280Qza c54280Qza = new C54280Qza();
        if (c6n3 == null) {
            c6n32 = C6N3.A00;
        }
        C51465Otm c51465Otm = new C51465Otm(heroPlayerSetting.vodMinRetryCount);
        c51465Otm.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z23 = heroPlayerSetting.enableEmsgTrackForAll;
        if (c6nl.A0Q) {
            serviceEventCallbackImpl.ADL(new P5R(str2, "MANIFEST", "DYNAMIC_MANIFEST_FOR_VOD", "Trying to play VOD with dynamic manifest"));
            return null;
        }
        if (heroPlayerSetting.gen.enable_preload_in_hero_manager) {
            String strA00 = C132016Je.A00(c132016Je, heroPlayerSetting);
            C6LX c6lx = new C6LX();
            Uri uri = Uri.EMPTY;
            c6lx.A01 = uri;
            c6lx.A0B = "application/dash+xml";
            c6lx.A01(strA00);
            C6LV c6lvA00 = c6lx.A00();
            AbstractC116205dI.A05(!c6nl.A0Q);
            C6LX c6lx2 = new C6LX(c6lvA00);
            c6lx2.A0B = "application/dash+xml";
            if (c6lvA00.A03 == null) {
                c6lx2.A01 = uri;
            }
            c51450OtX = new C51450OtX(c6lx2.A00(), null, c6n32, c54280Qza, c51465Otm, null, c52748Psj, null, interfaceC55707Rn8, c7zd, c52538Pp7, rdn, c6nl, -1L, z23);
        } else {
            C6LX c6lx3 = new C6LX();
            Uri uri2 = Uri.EMPTY;
            c6lx3.A01 = uri2;
            c6lx3.A0A = AbstractC50862Ofx.A00(152);
            c6lx3.A0B = "application/dash+xml";
            C6LV c6lvA002 = c6lx3.A00();
            AbstractC116205dI.A05(!c6nl.A0Q);
            C6LX c6lx4 = new C6LX(c6lvA002);
            c6lx4.A0B = "application/dash+xml";
            if (c6lvA002.A03 == null) {
                c6lx4.A01 = uri2;
            }
            c51450OtX = new C51450OtX(c6lx4.A00(), null, c6n32, c54280Qza, c51465Otm, null, c52748Psj, null, interfaceC55707Rn8, c7zd, c52538Pp7, rdn, c6nl, -1L, z23);
        }
        if (c6nl.A0P.size() < 1) {
            c7ql = null;
        } else {
            QOF qofA00 = C6NL.A00(c6nl, 0);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (QXX qxx : qofA00.A03) {
                int i4 = qxx.A05;
                if (i4 == 1) {
                    Iterator it = qxx.A0D.iterator();
                    while (it.hasNext()) {
                        AbstractC93734aB.A1a(arrayListA0t2, it);
                    }
                } else if (i4 == 2) {
                    Iterator it2 = qxx.A0D.iterator();
                    while (it2.hasNext()) {
                        AbstractC93734aB.A1a(arrayListA0t, it2);
                    }
                }
            }
            arrayListA0t.isEmpty();
            if (arrayListA0t.isEmpty()) {
                arrayListA0t = null;
            }
            if (arrayListA0t2.isEmpty()) {
                arrayListA0t2 = null;
            }
            if (arrayListA0t == null && arrayListA0t2 == null) {
                c7ql = null;
            } else {
                c7ql = new C7QL();
                c7ql.A01 = arrayListA0t;
                c7ql.A00 = arrayListA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        boolean z24 = true;
        if (c7ql != null && (list3 = c7ql.A01) != null) {
            z6 = false;
            if (!list3.isEmpty()) {
            }
            i = c132016Je.A0E;
            c6j3 = C6J3.AUDIO_ONLY;
            if (i != c6j3.mValue) {
                if (z6) {
                    if (heroPlayerSetting.enableProgressiveFallbackWhenNoRepresentations) {
                        serviceEventCallbackImpl.ADL(new P5R(str2, "MANIFEST", "NO_VALID_VIDEO_REPRESENTATION_FALLBACK_PROGRESSIVE", "no valid dash representations. Fallback to progressive"));
                        return null;
                    }
                    str = "no valid dash representations";
                    enumC51000OiK = EnumC51000OiK.A0w;
                } else if (z22) {
                    str = "all dash representation filtered out";
                    enumC51000OiK = EnumC51000OiK.A01;
                }
                serviceEventCallbackImpl.ADL(new P5R(str2, "MANIFEST", enumC51000OiK.name(), str));
            }
            if (c6j3.mValue != i && !z6 && !z22) {
                z24 = false;
            }
            if (c131986Jb.A05 == null || c131986Jb.A0L != null) {
                c51450OtX = A00(c51450OtX, c132016Je, new C56264RzG(c132946Mv, 16));
            }
            Integer num = C0RG.A01;
            if (!z24 || c7ql == null || (list2 = c7ql.A01) == null) {
                size = 0;
                if (c7ql == null) {
                    size2 = 0;
                }
                z7 = c6nl.A0T;
                if (z7) {
                    j = c6nl.A0A;
                    j2 = c6nl.A06;
                    j3 = c6nl.A03;
                    j4 = c6nl.A07;
                } else {
                    j = 0;
                    j2 = 0;
                    j3 = 0;
                    j4 = 0;
                }
                return new C6N5(c51450OtX, null, c132946Mv, num, C6K6.A09(c7ql), c6nl.A0J, c6nl.A0M, size, size2, j, j2, j3, j4, 0L, z7, c6nl.A0U, false, false);
            }
            size = list2.size();
            list = c7ql.A00;
            if (list == null) {
                size2 = list.size();
            }
            z7 = c6nl.A0T;
            if (z7) {
            }
            return new C6N5(c51450OtX, null, c132946Mv, num, C6K6.A09(c7ql), c6nl.A0J, c6nl.A0M, size, size2, j, j2, j3, j4, 0L, z7, c6nl.A0U, false, false);
        }
        z6 = true;
        z22 = false;
        i = c132016Je.A0E;
        c6j3 = C6J3.AUDIO_ONLY;
        if (i != c6j3.mValue) {
        }
        if (c6j3.mValue != i) {
            z24 = false;
        }
        if (c131986Jb.A05 == null) {
            c51450OtX = A00(c51450OtX, c132016Je, new C56264RzG(c132946Mv, 16));
        }
        Integer num2 = C0RG.A01;
        if (z24) {
            size = 0;
            if (c7ql == null) {
                list = c7ql.A00;
                if (list == null) {
                }
            }
        }
        z7 = c6nl.A0T;
        if (z7) {
        }
        return new C6N5(c51450OtX, null, c132946Mv, num2, C6K6.A09(c7ql), c6nl.A0J, c6nl.A0M, size, size2, j, j2, j3, j4, 0L, z7, c6nl.A0U, false, false);
    }

    @Override // p000X.InterfaceC55986Rtn
    public C6L5 AYf() {
        C6L5 c6l5 = this.A00;
        if (c6l5 != null) {
            return c6l5;
        }
        C6L5 c6l52 = new C6L5();
        this.A00 = c6l52;
        return c6l52;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    @Override // p000X.InterfaceC55986Rtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C116065d4 AZy(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je) {
        AbrContextAwareConfiguration abrContextAwareConfiguration;
        C115995cu c115995cu;
        C115315be c115315be;
        Boolean bool;
        HeroPlayerSetting heroPlayerSetting = this.A0E;
        C115315be c115315be2 = heroPlayerSetting.abrSetting;
        if (c115315be2.enableAudioIbrEvaluator || c115315be2.enableAudioAbrEvaluator || c115315be2.enableMultiAudioSupport) {
            C116015cw c116015cwA02 = A02(c132016Je);
            if (heroPlayerSetting.gen.select_lowest_audio_quality_when_device_muted) {
                Boolean bool2 = Boolean.TRUE;
                synchronized (C105744xz.A02) {
                    bool = C105744xz.A00;
                }
                if (!bool2.equals(bool)) {
                    if (c132016Je.A11) {
                    }
                    C115315be c115315be3 = heroPlayerSetting.abrSetting;
                    C115825ca c115825ca = this.A0B;
                    abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be3, c115825ca, new C115935cn(), c116015cwA02, false, false);
                    if (abrContextAwareConfiguration.getShouldEnableAudioIbrCache()) {
                    }
                    C116035cz c116035cz = new C116035cz(this.A0F, abrContextAwareConfiguration);
                    c115315be = heroPlayerSetting.abrSetting;
                    if (!c115315be.enableMultiAudioSupport) {
                    }
                    return new C116065d4(this.A07, c116035cz, null, c116015cwA02, c115995cu, this.A05, abrContextAwareConfiguration, interfaceC1518278m, c115825ca, c115315be.forceUpdateFormatListIfFormatSizeChanged);
                }
                c116015cwA02.A00(true);
                C115315be c115315be32 = heroPlayerSetting.abrSetting;
                C115825ca c115825ca2 = this.A0B;
                abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be32, c115825ca2, new C115935cn(), c116015cwA02, false, false);
                if (abrContextAwareConfiguration.getShouldEnableAudioIbrCache()) {
                    c115995cu = null;
                } else {
                    C116265dO c116265dO = this.A09;
                    c115995cu = new C115995cu(new C6LG(c116265dO), c116265dO, c132016Je.A0P, c132016Je.A0R.A07, heroPlayerSetting);
                }
                C116035cz c116035cz2 = new C116035cz(this.A0F, abrContextAwareConfiguration);
                c115315be = heroPlayerSetting.abrSetting;
                if (!c115315be.enableMultiAudioSupport || c115315be.enableAudioIbrEvaluator) {
                    return new C116065d4(this.A07, c116035cz2, null, c116015cwA02, c115995cu, this.A05, abrContextAwareConfiguration, interfaceC1518278m, c115825ca2, c115315be.forceUpdateFormatListIfFormatSizeChanged);
                }
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC55986Rtn
    public InterfaceC56114RwE Ab5() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 AiO() {
        return this.A05;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e5, code lost:
    
        if (r5 > 0) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0121  */
    @Override // p000X.InterfaceC55986Rtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC164887mv Awc(C132016Je c132016Je, C115285bb c115285bb, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, boolean z) {
        boolean z2;
        int iA02;
        int i;
        EnumC116685e4 enumC116685e4;
        EnumC116685e4 enumC116685e42;
        AtomicBoolean atomicBoolean3 = atomicBoolean;
        C131986Jb c131986Jb = c132016Je.A0R;
        int i2 = -1;
        C6L3 c6l3 = null;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0C;
        int i3 = -1;
        int i4 = c115285bb.minBufferMs;
        int i5 = c115285bb.minRebufferMs;
        int i6 = 0;
        if (c132016Je.A0H <= 0) {
            Map map = this.A0G;
            C24750yX.A0G(map, 0);
            if (map.containsKey("dash.use_play_when_ready_for_load_control")) {
                String str = (String) map.get("dash.use_play_when_ready_for_load_control");
                if (str == null) {
                    C24750yX.A0F(str);
                }
                z2 = true;
                if (Integer.parseInt(str) == 0) {
                }
            } else {
                z2 = false;
            }
        }
        C115825ca c115825ca = this.A0B;
        C115835cb c115835cb = this.A08;
        C115755cT c115755cT = this.A0C;
        C115685cJ c115685cJ = this.A0A;
        HeroPlayerSetting heroPlayerSetting = this.A0E;
        C115295bc c115295bc = heroPlayerSetting.intentBasedBufferingConfig;
        boolean z3 = c132016Je.A0y;
        int i7 = c132016Je.A0B;
        if (i7 < 0) {
            i7 = heroPlayerSetting.playerWatermarkBeforePlayedMs;
        }
        if (!heroPlayerSetting.allowOverridingPlayerWarmUpWatermark || (iA02 = c132016Je.A0A) < 0) {
            String str2 = heroPlayerSetting.gen.smart_warmup_watermark_json;
            if (!TextUtils.isEmpty(str2)) {
                EnumC116775eD enumC116775eD = EnumC116775eD.A0R;
                C24750yX.A0G(str2, 0);
                iA02 = AbstractC116675e3.A02(enumC116775eD, str2, "none", true);
                if (iA02 <= 0) {
                    iA02 = heroPlayerSetting.playerWarmUpWatermarkMs;
                }
            }
        }
        C6L3 c6l32 = new C6L3(c115755cT, c115295bc, c132016Je.A0V, atomicBoolean, atomicBoolean2, i7, iA02, c132016Je.A0H, heroPlayerSetting.dashLowWatermarkMs, heroPlayerSetting.dashHighWatermarkMs, false, z3, heroPlayerSetting.useWifiMaxWaterMarkMsConfig, heroPlayerSetting.useCellMaxWaterMarkMsConfig, heroPlayerSetting.useMinIntentBasedWatermarkBeforePlay);
        if (!C6L4.A00(c131986Jb.A06)) {
            AbstractC116205dI.A05(c131986Jb.A08 != EnumC131996Jc.DASH_LIVE);
            if (c131986Jb.A0B != null) {
                c6l3 = c6l32;
            }
        }
        AYf();
        C6L5 c6l5AYf = AYf();
        EnumC131996Jc enumC131996Jc = c131986Jb.A08;
        EnumC131996Jc enumC131996Jc2 = EnumC131996Jc.PROGRESSIVE;
        if (enumC131996Jc == enumC131996Jc2) {
            C115445br c115445br = heroPlayerSetting.gen;
            if (c115445br.use_watermark_evaluator_e2ee_progressive && c132016Je.A0h) {
                if (!c115445br.use_warmup_watermark_e2ee_progressive) {
                    atomicBoolean3 = new AtomicBoolean(false);
                }
                AtomicBoolean atomicBoolean4 = heroPlayerSetting.gen.use_before_played_watermark_e2ee_progressive ? atomicBoolean2 : new AtomicBoolean(false);
                C115445br c115445br2 = heroPlayerSetting.gen;
                c6l32 = new C6L3(null, null, num, atomicBoolean3, atomicBoolean4, (int) c115445br2.before_played_watermark_e2ee_progressive_ms, (int) c115445br2.warmup_watermark_e2ee_progressive_ms, (int) c115445br2.pause_watermark_e2ee_progressive_ms, (int) c115445br2.low_watermark_e2ee_progressive, (int) c115445br2.high_watermark_e2ee_progressive, false, c115445br2.load_data_before_played_e2ee_progressive, false, false, false);
            } else {
                if (heroPlayerSetting.useWatermarkEvaluatorForProgressive) {
                }
                if (!heroPlayerSetting.useMaxBufferForProgressive) {
                    i2 = 2097152;
                }
            }
            c6l3 = c6l32;
            if (!heroPlayerSetting.useMaxBufferForProgressive) {
            }
        }
        boolean z4 = ((heroPlayerSetting.disableCapBufferSizeLocalProgressive && (c131986Jb.A08 == enumC131996Jc2 || C6L4.A00(c131986Jb.A06))) || c132016Je.A10 || c132016Je.A19) ? true : heroPlayerSetting.prioritizeTimeOverSizeThresholds;
        int i8 = heroPlayerSetting.videoBufferSize;
        int i9 = heroPlayerSetting.audioBufferSize;
        Object obj = AbstractC116675e3.A0M.get();
        Object obj2 = AbstractC116675e3.A0L.get();
        boolean z5 = heroPlayerSetting.enableMemoryAwareBufferSizeUsingRed && (obj == (enumC116685e42 = EnumC116685e4.RED) || obj2 == enumC116685e42);
        boolean z6 = heroPlayerSetting.enableMemoryAwareBufferSizeUsingYellow && (obj == (enumC116685e4 = EnumC116685e4.YELLOW) || obj2 == enumC116685e4);
        if (z5 || z6) {
            double d = heroPlayerSetting.redMemoryBufferSizeMultiplier;
            i8 = (int) (i8 * d);
            i9 = (int) (i9 * d);
            c115285bb.isBufferConstrainedByMem = true;
        }
        boolean z7 = heroPlayerSetting.useHeroBufferSize;
        if ("fb_stories".equalsIgnoreCase(c131986Jb.A0C) && !heroPlayerSetting.disableStoriesCustomizedUnstallBuffer) {
            num2 = num;
        } else if (c132016Je.A0k) {
            num = C0RG.A01;
            num2 = num;
        }
        boolean z8 = heroPlayerSetting.updateUnstallBufferDuringPlayback;
        boolean z9 = heroPlayerSetting.reportUnexpectedStopLoading;
        boolean z10 = heroPlayerSetting.forceMinWatermarkGreaterThanMinRebuffer;
        boolean z11 = heroPlayerSetting.bypassGreaterThanMinRebufferWhenBeforePlay;
        boolean z12 = heroPlayerSetting.useMaxOfLowWatermarkOrPrevHighWaterMarkWhenForced;
        boolean z13 = c132016Je.A17;
        long j = c132016Je.A0I;
        if (!heroPlayerSetting.enableOverrideBufferWatermark || (i = c132016Je.A07) <= 0) {
            i = -1;
        }
        if (z13) {
            i = (int) j;
        }
        List list = c132016Je.A0b;
        if (list != null && !list.isEmpty()) {
            EnumC116775eD enumC116775eD2 = EnumC116775eD.A0J;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C116785eE c116785eE = (C116785eE) it.next();
                if (c116785eE.A01 == enumC116775eD2) {
                    int iA01 = AbstractC116675e3.A01(EnumC116765eC.A03, c116785eE, true);
                    if (iA01 > 0 && (i < 0 || i > iA01)) {
                        i = iA01;
                    }
                }
            }
        }
        int i10 = c132016Je.A09;
        if (i10 > 0) {
            i = i10;
            i3 = i;
        } else if (i < 0) {
            int i11 = c131986Jb.A02;
            if (i11 > 0) {
                C115445br c115445br3 = heroPlayerSetting.gen;
                if (c115445br3.enable_watermark_override_based_on_video_duration) {
                    if (i11 < c115445br3.watermark_override_video_duration_cap_ms) {
                        i10 = (int) c115445br3.watermark_override_duration_based_on_video_duration_ms;
                    }
                }
            }
        } else if (i > 0) {
            i3 = i;
        }
        C115275bZ c115275bZ = heroPlayerSetting.exoPlayerUpgradeSetting;
        if (c115275bZ != null) {
            int i12 = c115275bZ.microStallThresholdMsToUseMinBuffer;
            if (i12 == 0) {
                i12 = heroPlayerSetting.microStallThresholdMsToUseMinBuffer;
            } else {
                i6 = -1;
                if (i12 > 0) {
                }
            }
            i6 = i12;
        }
        long j2 = i6;
        if (c6l3 == null) {
            c6l3 = new C6L3();
        }
        AbstractC116205dI.A05(c115755cT != null);
        return new C6L7(c6l5AYf, c115835cb, c6l3, c115685cJ, c115825ca, c115755cT, num2, atomicBoolean, atomicBoolean2, i4, i5, i2, i8, i9, i3, j, j2, z7, z4, z2, z, false, z8, z9, z10, z12, z11, z13);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    @Override // p000X.InterfaceC55986Rtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6N5 Ayg(C132926Mt c132926Mt) {
        C6N5 c6n5;
        Uri uri;
        final InterfaceC56065RvF r0v;
        InterfaceC55596RlJ c54236Qyo;
        C6LV c6lvA00;
        List list;
        String str;
        C132016Je c132016Je = c132926Mt.A05;
        C131986Jb c131986Jb = c132016Je.A0R;
        if (!C6L4.A00(c131986Jb.A06)) {
            HeroPlayerSetting heroPlayerSetting = this.A0E;
            if ((!c131986Jb.A06() || (!TextUtils.isEmpty(heroPlayerSetting.vp9PlaybackDecoderName))) && ((!c131986Jb.A04() || !c132926Mt.A0A) && !c132926Mt.A0B)) {
                AbstractC116205dI.A05(c131986Jb.A08 != EnumC131996Jc.DASH_LIVE);
                if (c131986Jb.A0B != null) {
                    c6n5 = A03(c132926Mt.A01, c132016Je, c132926Mt.A07, c132926Mt.A08, c132926Mt.A09);
                    if (c6n5 == null) {
                        Supplier supplier = c132926Mt.A09;
                        C6K2 c6k2 = c132926Mt.A07;
                        C131986Jb c131986Jb2 = c132016Je.A0R;
                        Uri uri2 = c131986Jb2.A06;
                        c6n5 = null;
                        if (uri2 != null || c131986Jb2.A08 == EnumC131996Jc.BYTEARRAY) {
                            HeroPlayerSetting heroPlayerSetting2 = this.A0E;
                            if (heroPlayerSetting2.enableMP3Extractor && ((uri2 != null && uri2.getLastPathSegment() != null && c131986Jb2.A06.getLastPathSegment().endsWith(".mp3")) || (((list = c131986Jb2.A0M) != null && list.contains("undefined")) || ((str = c131986Jb2.A0I) != null && str.equals("undefined"))))) {
                                r0v = new R0W(c132016Je, this);
                            } else if (!heroPlayerSetting2.enableOggExtractor || (uri = c131986Jb2.A06) == null || uri.getLastPathSegment() == null || !c131986Jb2.A06.getLastPathSegment().endsWith(".ogg")) {
                                C51017Oib c51017OibA08 = this.A02.A08();
                                c51017OibA08.A04 = heroPlayerSetting2.enableOggExtractor;
                                c51017OibA08.A02 = heroPlayerSetting2.shouldAddDefaultMP4Extractor;
                                c51017OibA08.A03 = heroPlayerSetting2.gen.add_mkv_extractor;
                                c51017OibA08.A01 = c6k2;
                                c51017OibA08.A00 = c132016Je;
                                r0v = c51017OibA08;
                            } else {
                                r0v = new R0V(this);
                            }
                            C132946Mv c132946Mv = new C132946Mv();
                            c132946Mv.A00 = supplier.get() != null ? ((Number) supplier.get()).longValue() : 0L;
                            if (c131986Jb2.A08 == EnumC131996Jc.BYTEARRAY) {
                                byte[] bArr = c131986Jb2.A0W;
                                try {
                                    C160237f9 c160237f9 = new C160237f9();
                                    c160237f9.A00 = bArr;
                                    c131986Jb2.A06 = C0C4.A04(new URL((URL) null, "bytes:///video", c160237f9).toURI().toString());
                                    c54236Qyo = new C54236Qyo(new C51426Ot9(bArr));
                                } catch (MalformedURLException e) {
                                    throw AnonymousClass001.A0U(e);
                                } catch (URISyntaxException e2) {
                                    throw AnonymousClass001.A0U(e2);
                                }
                            } else {
                                C132966Mx c132966Mx = new C132966Mx(null, null, EnumC132956Mw.PROGRESSIVE, c132016Je, this.A0D, null, new C56264RzG(c132946Mv, 11), this.A0I, this.A0H);
                                InterfaceC165187nV interfaceC165187nV = c132016Je.A0M;
                                c54236Qyo = c132966Mx;
                                if (interfaceC165187nV != null) {
                                    c132966Mx.A00 = interfaceC165187nV;
                                    c54236Qyo = c132966Mx;
                                }
                            }
                            Uri uri3 = c131986Jb2.A06;
                            if (uri3 != null) {
                                if (heroPlayerSetting2.gen.enable_preload_in_hero_manager) {
                                    String strA00 = C132016Je.A00(c132016Je, heroPlayerSetting2);
                                    C6LX c6lx = new C6LX();
                                    c6lx.A01 = c131986Jb2.A06;
                                    c6lx.A01(strA00);
                                    c6lvA00 = c6lx.A00();
                                } else {
                                    C6LV c6lv = C6LV.A08;
                                    C6LX c6lx2 = new C6LX();
                                    c6lx2.A01 = uri3;
                                    c6lvA00 = c6lx2.A00();
                                }
                                InterfaceC161767he interfaceC161767he = new InterfaceC161767he() { // from class: X.6My
                                    @Override // p000X.InterfaceC161767he
                                    public final C133146Np ALV() {
                                        return new C133146Np(r0v);
                                    }
                                };
                                C132986Mz c132986Mz = new C132986Mz(3);
                                C50943OhP c50943OhP = new C50943OhP(3);
                                C132496Lc c132496Lc = c6lvA00.A03;
                                if (c132496Lc == null) {
                                    AbstractC116205dI.A01(c132496Lc);
                                    throw C0RU.createAndThrow();
                                }
                                InterfaceC56006RuA c6n0 = new C6N0(c6lvA00, c54236Qyo, null, interfaceC161767he, c132986Mz, c50943OhP, 2097152);
                                if (c131986Jb2.A05 != null || c131986Jb2.A0L != null) {
                                    c6n0 = A00(c6n0, c132016Je, new C56264RzG(c132946Mv, 12));
                                }
                                c6n5 = new C6N5(c6n0, null, c132946Mv, C0RG.A0N, "", "", "", 0, 0, 0L, 0L, 0L, 0L, 0L, false, false, false, false);
                            }
                        }
                        if (c131986Jb.A04()) {
                            AbstractC103564sq.A02("HeroExo2VodInitHelper", "AV1 decoding falls back to progressive", new Object[0]);
                            this.A03.ADL(new P5R(c131986Jb.A0K, "AV1_INSTANTIATION", "AV1_INSTANTIATION", "AV1 decoding falls back to progressive"));
                            return c6n5;
                        }
                    } else if (c131986Jb.A04()) {
                        AbstractC103564sq.A01(0, "HeroExo2VodInitHelper", "AV1 decoding using dash media source");
                    }
                }
            }
        }
        return c6n5;
    }

    @Override // p000X.InterfaceC55986Rtn
    public /* synthetic */ C53751QaI B9O() {
        return null;
    }

    @Override // p000X.InterfaceC55986Rtn
    public C116065d4 BNB(InterfaceC1518278m interfaceC1518278m, C132016Je c132016Je, C6NL c6nl) {
        AbstractC51026Oik abstractC51026Oik;
        AbstractC51026Oik abstractC51026Oik2;
        C116015cw c116015cwA02 = A02(c132016Je);
        HeroPlayerSetting heroPlayerSetting = this.A0E;
        C115315be c115315be = heroPlayerSetting.abrSetting;
        C116265dO c116265dO = this.A09;
        C115995cu c115995cu = new C115995cu(new C6LG(c116265dO), c116265dO, c132016Je.A0P, c132016Je.A0R.A07, heroPlayerSetting);
        this.A06 = interfaceC1518278m;
        InterfaceC162137iF c115935cn = (!heroPlayerSetting.enableTasosSignalsInterfaceDynamicInjection || (abstractC51026Oik2 = this.A02) == null) ? new C115935cn() : abstractC51026Oik2.A01().create(heroPlayerSetting);
        C115825ca c115825ca = this.A0B;
        AbrContextAwareConfiguration abrContextAwareConfiguration = new AbrContextAwareConfiguration(c115315be, c115825ca, c115935cn, c116015cwA02, false, false);
        InterfaceC56114RwE c116035cz = (!heroPlayerSetting.bandwidthEstimationSetting.enableBandwidthMeterDynamicInjection || (abstractC51026Oik = this.A02) == null) ? new C116035cz(this.A0F, abrContextAwareConfiguration) : abstractC51026Oik.A00().create(this.A0F, abrContextAwareConfiguration, heroPlayerSetting);
        this.A04 = c116035cz;
        C116065d4 c116065d4 = new C116065d4(this.A07, c116035cz, null, c116015cwA02, c115995cu, null, abrContextAwareConfiguration, interfaceC1518278m, c115825ca, heroPlayerSetting.abrSetting.forceUpdateFormatListIfFormatSizeChanged);
        this.A05 = c116065d4;
        return c116065d4;
    }

    @Override // p000X.InterfaceC55986Rtn
    public void D0K(boolean z) {
        this.A0I.set(z);
    }
}
