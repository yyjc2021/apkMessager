package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Ohx */
/* loaded from: classes10.dex */
public final class C50977Ohx implements InterfaceC56021RuR, InterfaceC56084RvZ {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public VideoPlayerParams A08;
    public C6PD A09;
    public C6PD A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public float A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public C56332fO A0L;
    public QXJ A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public final int A0U;
    public final FbUserSession A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C52R A0b;
    public final C115545c3 A0c;
    public final C167327sI A0d;
    public final C96514fa A0e;
    public final boolean A0f;
    public final int A0g;
    public final Context A0h;
    public final C0Js A0i;
    public final C103434sb A0j;
    public final C50966Ohm A0k;
    public final C4DM A0l;
    public final C143506nH A0m;
    public final C53896QiC A0n;
    public final InterfaceC51007OiR A0o;
    public final HeroPlayerSetting A0p;
    public final C6G0 A0q;
    public final C96224f2 A0r;
    public final String A0s;
    public final String A0t;
    public final String A0u;
    public final String A0v;
    public final String A0w;
    public final boolean A0x;
    public final boolean A0y;
    public final boolean A0z;
    public final boolean A10;
    public volatile int A11;
    public volatile C6I4 A12;
    public volatile C6I3 A13;
    public volatile EnumC105054wK A14;
    public volatile EnumC105054wK A15;
    public volatile EnumC105054wK A16;
    public volatile PlayerOrigin A17;
    public volatile C77173i9 A18;
    public volatile Integer A19;
    public volatile String A1A;
    public volatile String A1B;
    public volatile String A1C;
    public volatile boolean A1D;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C50977Ohx(FbUserSession fbUserSession, C0Js c0Js, C0M4 c0m4, C103434sb c103434sb, C52R c52r, VideoPlayerParams videoPlayerParams, C115545c3 c115545c3, C143506nH c143506nH, C53896QiC c53896QiC, C167327sI c167327sI, InterfaceC51007OiR interfaceC51007OiR, HeroPlayerSetting heroPlayerSetting, C6G0 c6g0, boolean z, boolean z2, boolean z3) {
        boolean z4;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c0m4, 14);
        this.A0V = fbUserSession;
        this.A0c = c115545c3;
        this.A0m = c143506nH;
        this.A0b = c52r;
        this.A0o = interfaceC51007OiR;
        this.A0n = c53896QiC;
        this.A0d = c167327sI;
        this.A0z = z2;
        this.A10 = z3;
        this.A0i = c0Js;
        this.A0j = c103434sb;
        this.A0p = heroPlayerSetting;
        this.A0q = c6g0;
        this.A08 = videoPlayerParams;
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A0h = contextA0H;
        Integer num = C0RG.A0C;
        VideoPlayerParams videoPlayerParams2 = this.A08;
        String str = videoPlayerParams2.A0u;
        String str2 = videoPlayerParams2.A0j;
        Integer num2 = C0RG.A00;
        C50978Ohy c50978Ohy = new C50978Ohy(str, num2, str2);
        C96224f2 c96224f2 = new C96224f2(num, AbstractC10760Rg.A0o(c50978Ohy.A02, c50978Ohy.A01, c50978Ohy.A00 != null ? "VIDEO" : StrictModeDI.empty, '|', '|'));
        this.A0r = c96224f2;
        this.A0e = AbstractC96244f4.A00(contextA0H, c96224f2);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A0Y = c273418wA0b;
        this.A0f = C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36324247819343287L);
        if (C18N.A1X(C1CO.A03(), 72342337484825233L)) {
            z4 = C18N.A1X(C1CO.A03(), 72342337484759696L);
        }
        this.A0x = z4;
        this.A19 = num2;
        this.A0E = -1.0f;
        this.A03 = -1L;
        this.A04 = -1L;
        this.A02 = -1L;
        this.A06 = -1L;
        this.A07 = -1L;
        this.A05 = -1L;
        this.A01 = -1L;
        this.A0B = "";
        EnumC105054wK enumC105054wK = EnumC105054wK.A2f;
        this.A14 = enumC105054wK;
        this.A16 = enumC105054wK;
        this.A13 = C6I3.A0F;
        this.A17 = PlayerOrigin.A0m;
        this.A15 = EnumC105054wK.A2g;
        this.A12 = C6I4.A05;
        this.A0a = C273518x.A00(66885);
        this.A0Z = C273518x.A00(148432);
        this.A0W = C273518x.A00(16795);
        this.A0X = C273518x.A00(132558);
        C6PD c6pd = this.A0A;
        this.A0u = c6pd != null ? c6pd.fbQualityLabel : null;
        this.A0g = c6pd != null ? c6pd.bitrate : this.A11;
        C6PD c6pd2 = this.A0A;
        this.A0v = c6pd2 != null ? c6pd2.codecs : null;
        C6PD c6pd3 = this.A09;
        this.A0s = c6pd3 != null ? c6pd3.codecs : null;
        this.A0w = c6pd2 != null ? c6pd2.f385id : null;
        this.A0t = c6pd3 != null ? c6pd3.f385id : null;
        this.A0U = ((C50962Ohi) C273418w.A0D(c115545c3.A0Y)).A02(this.A08.A0u);
        this.A18 = this.A08.A0d;
        this.A0y = z;
        this.A0l = C4DM.A05;
        this.A0F = c103434sb.A0C;
        this.A0k = new C50966Ohm(c0Js, c0m4, c6g0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x001c A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:22:0x0001, B:24:0x0007, B:26:0x000b, B:32:0x001c, B:27:0x0010, B:29:0x0016), top: B:36:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A00() {
        Uri uri;
        try {
            if (this.A19 == C0RG.A01) {
                String str = this.A0O;
                uri = str != null ? Uri.parse(str) : null;
                if (uri != null) {
                    return uri.getHost();
                }
            } else {
                VideoDataSource videoDataSource = this.A08.A0a;
                if (videoDataSource != null) {
                    uri = videoDataSource.A07;
                }
                if (uri != null) {
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002d A[PHI: r2
      0x002d: PHI (r2v1 android.net.Uri) = (r2v0 android.net.Uri), (r2v5 android.net.Uri), (r2v5 android.net.Uri) binds: [B:51:0x002c, B:49:0x0025, B:59:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A01() {
        Uri uri;
        String host;
        try {
        } catch (Exception unused) {
            uri = null;
        }
        if (!this.A0z && !this.A10) {
            uri = null;
            host = null;
        } else if (this.A19 == C0RG.A01) {
            String str = this.A0O;
            uri = str != null ? Uri.parse(str) : null;
            if (uri == null) {
                try {
                    host = uri.getHost();
                } catch (Exception unused2) {
                }
            } else {
                host = null;
            }
        } else {
            VideoDataSource videoDataSource = this.A08.A0a;
            if (videoDataSource != null) {
                uri = videoDataSource.A07;
            }
            if (uri == null) {
            }
        }
        if (!this.A10) {
            return host;
        }
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    public static String A02(C167327sI c167327sI) {
        return String.valueOf(c167327sI.A13());
    }

    public static String A03(C167327sI c167327sI) {
        c167327sI.B8z();
        c167327sI.B8z();
        c167327sI.B8z();
        return c167327sI.B8z().A00();
    }

    public static final JSONObject A04(C56523SCf c56523SCf) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("adFormat", c56523SCf.A0P(PgU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 397642643).toString());
        jSONObjectA15.put("instreamPlacement", c56523SCf.A0P(EnumC56766SVa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1695162379));
        jSONObjectA15.put("timeOffsetInMs", c56523SCf.A0F(683716742));
        jSONObjectA15.put("index", c56523SCf.A0F(100346066));
        jSONObjectA15.put("insertionPointOrigin", c56523SCf.A0P(PgS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 890520645));
        return jSONObjectA15;
    }

    private final void A05() {
        Integer num;
        String str;
        VideoPlayerParams videoPlayerParams = this.A08;
        if (videoPlayerParams.A1a) {
            num = C0RG.A0C;
        } else {
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            num = (videoDataSource == null || (str = videoDataSource.A0B) == null || str.length() == 0) ? C0RG.A0N : C0RG.A01;
        }
        this.A19 = num;
    }

    public static void A06(QX1 qx1, String str, String str2) {
        QX1.A00(qx1, str, str2, qx1.A01.currentMonotonicTimestampNanos());
    }

    private final void A07(C50966Ohm c50966Ohm, C6JQ c6jq, C6JP c6jp, String str, long j, boolean z) {
        long j2 = (long) (c50966Ohm.A01().A02 * 1000.0f);
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0B, String.valueOf(j2));
        }
        long jA0B = C18N.A0B(C103434sb.A01(this.A0j), 36593104202106086L);
        if (1 > jA0B || jA0B >= j2) {
            return;
        }
        C115545c3 c115545c3 = this.A0c;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        int i = c6jp.A07;
        long j3 = c6jp.A0B;
        int i2 = this.A00;
        String str2 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        String str3 = enumC105054wK != null ? enumC105054wK.value : null;
        VideoPlayerParams videoPlayerParams = this.A08;
        String str4 = C4DM.A05.value;
        String strA012 = A01();
        boolean z2 = this.A0T;
        boolean z3 = this.A0Q;
        long j4 = c6jq.A02;
        long j5 = c6jq.A06;
        long j6 = c6jq.A00;
        long j7 = c6jq.A01;
        boolean z4 = this.A1D;
        String str5 = str3;
        C56332fO c56332fOA0V = c115545c3.A0V(c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, strA01, str2, str5, str4, strA012, this.A0B, str, "", this.A0d.A19(), this.A0E, i, i2, j3, j4, j5, j6, j7, c6jp.A0R, c6jp.A0D, j, -1L, z2, z3, false, z4, false, this.A0R);
        if (c56332fOA0V != null) {
            C7V7.A00(c56332fOA0V, j2, false, z);
        }
    }

    public static void A08(C50977Ohx c50977Ohx, InterfaceC51007OiR interfaceC51007OiR, ImmutableMap immutableMap, String str) {
        String str2 = (String) immutableMap.get(str);
        if (str2 != null) {
            interfaceC51007OiR.BiC(c50977Ohx.A08.A0u, str, str2);
        }
    }

    private final void A09(String str, Object... objArr) {
        if (this.A0y) {
            C18960nH.A0O("FbGrootLoggingImpl", str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void A0A(int i, int i2) {
        this.A0K = i;
        this.A0J = i2;
        C6PD c6pd = this.A0A;
        if (c6pd != null) {
            this.A0E = MosScoreCalculation.A01(C18N.A1X(C103434sb.A01(this.A0j), 36310791713719728L) ? c6pd.fbPlaybackResolutionCsvqm : c6pd.fbPlaybackResolutionMos, this.A0K, this.A0J);
        }
    }

    public void A0B(long j, String str, long j2, String str2, String str3, String str4) {
        if (C18N.A1X(C103434sb.A01(this.A0j), 36312995017726194L)) {
            C115545c3 c115545c3 = this.A0c;
            C6I3 c6i3 = this.A13;
            String strA01 = AbstractC132046Ji.A01(this.A19);
            String str5 = this.A08.A0u;
            PlayerOrigin playerOrigin = this.A17;
            C24750yX.A0G(c6i3, 0);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c115545c3.A0W), "imf");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("imf_event_type", str);
                AbstractC50864Ofz.A1M(c62112rgA0A, AbstractC50963Ohj.A00(str5));
                c62112rgA0A.A7f("imf_emsg_id", str3);
                c62112rgA0A.A7f("imf_topic", str2);
                c62112rgA0A.A6X("offset_ms", Long.valueOf(j2));
                c62112rgA0A.A7f("debug_reason", str4);
                c62112rgA0A.A5g("video_time_position", Double.valueOf(j));
                c62112rgA0A.A7f("player_origin", playerOrigin != null ? playerOrigin.A00 : null);
                c62112rgA0A.A7f("player_format", c6i3.value);
                c62112rgA0A.A7f("streaming_format", strA01);
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A0C(C6I3 c6i3) {
        this.A13 = c6i3;
        if (this.A0f && C18N.A1X(AbstractC93744aC.A0L(this.A0Y), 36324247819670971L)) {
            this.A0e.A00(EnumC96304fB.A0a, c6i3 == C6I3.A09 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        }
    }

    public final void A0D(EnumC105054wK enumC105054wK) {
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String str = enumC105054wK.value;
        int iAhp = this.A0d.Ahp();
        String str2 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        VideoPlayerParams videoPlayerParams = this.A08;
        C6PD c6pd = this.A0A;
        String str3 = c6pd != null ? c6pd.f385id : null;
        C6PD c6pd2 = this.A09;
        c115545c3.A0h(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c77173i9, str, str2, str3, c6pd2 != null ? c6pd2.f385id : null, iAhp);
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0h, C18M.A00(600));
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public int BSA() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC56021RuR
    public void BfM(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, int i, long j, boolean z, boolean z2) throws JSONException, NumberFormatException {
        this.A0S = false;
        C50966Ohm c50966Ohm = this.A0k;
        C50966Ohm.A00(c50966Ohm);
        float f = c50966Ohm.A01().A02;
        int i2 = c50966Ohm.A01().A04;
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0X, "");
        }
        C167327sI c167327sI = this.A0d;
        A09("CANCELLED: playerId %s may end stall for vid %s , current %.2fs stall time, total %d stalls", A02(c167327sI), this.A08.A0u, Float.valueOf(f), Integer.valueOf(i2));
        String str5 = str;
        if (str.length() == 0) {
            str5 = this.A1B;
        }
        this.A1B = null;
        this.A1B = str5;
        String str6 = str2;
        if (str2 == null || str2.length() == 0) {
            str6 = this.A1C;
        }
        this.A1C = null;
        this.A1C = str6;
        VideoPlayerParams videoPlayerParams = this.A08;
        String str7 = videoPlayerParams.A0s;
        if (str7 == null || !C115545c3.A0U(videoPlayerParams.A0u, str7)) {
            str7 = null;
        }
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        String str8 = this.A14.value;
        int iA00 = (int) c6jp.A00();
        String str9 = this.A0l.value;
        String str10 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        String str11 = enumC105054wK != null ? enumC105054wK.value : null;
        C51101Ok7 c51101Ok7A01 = c50966Ohm.A01();
        VideoPlayerParams videoPlayerParams2 = this.A08;
        String strA012 = A01();
        int i3 = this.A08.A0O;
        boolean z3 = this.A1D;
        C53896QiC c53896QiC = this.A0n;
        C6JJ c6jj = c53896QiC != null ? c53896QiC.A01 : null;
        boolean z4 = this.A0R;
        String strA00 = A00();
        String str12 = this.A0P;
        int iBG5 = c167327sI.BG5();
        long j2 = c6jp.A0F;
        long j3 = c6jq.A02;
        c115545c3.A0a(fbUserSession, c51101Ok7A01, c6i3, playerOrigin, c6jj, videoPlayerParams2, c77173i9, strA01, str8, str9, str10, str4, str11, "groot", strA012, str, str2, str3, strA00, str12, AbstractC165627oS.A16(c167327sI), str7, this.A1A, iA00, i, i3, iBG5, j2, j3, z3, z4, z, z2);
        this.A0b.A09(c50966Ohm, this.A13, this.A14, this.A17, this.A19, this.A08.A0u, A02(c167327sI), str, str2, str4, j2, j3, this.A08.A1i);
        A07(c50966Ohm, c6jq, c6jp, "", j, true);
        if (c53896QiC != null) {
            int iA002 = (int) c6jp.A00();
            PlayerOrigin playerOrigin2 = this.A17;
            C6I3 c6i32 = this.A13;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, iA002);
            C53896QiC.A01(fbUserSession, c6i32, playerOrigin2, c53896QiC, "live_video_cancelled", mapA0w, null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_start_cancelled");
        }
        c50966Ohm.A03();
    }

    @Override // p000X.InterfaceC56021RuR
    public void BfR(QXJ qxj, C6JP c6jp, Integer num, String str, String str2, boolean z) throws JSONException, NumberFormatException {
        int iA00;
        int i;
        int i2;
        VideoPlayerParams videoPlayerParams = this.A08;
        if (videoPlayerParams.A1a || (iA00 = videoPlayerParams.A0O) <= 0 || z || this.A0p.enableVideoPositionLoggingInCompleteEvent) {
            iA00 = (int) c6jp.A00();
        }
        C167327sI c167327sI = this.A0d;
        List listA1B = c167327sI.A1B();
        this.A0S = false;
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0Y, String.valueOf(iA00));
        }
        A09("COMPLETED: playerid %s for vid %s", A02(c167327sI), this.A08.A0u);
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(num);
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        int i3 = this.A0I;
        int i4 = this.A0H;
        int i5 = this.A00;
        String str3 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        c167327sI.B8z();
        String strA03 = A03(c167327sI);
        EnumC105054wK enumC105054wK = this.A15;
        String str4 = enumC105054wK != null ? enumC105054wK.value : null;
        int i6 = qxj.A03;
        int i7 = qxj.A04;
        int i8 = (int) qxj.A08;
        long j = qxj.A05;
        int i9 = qxj.A02;
        long j2 = qxj.A07;
        C7Z5 c7z5 = new C7Z5(i6, i7, j, i8, i9, j2);
        C7Z5 c7z52 = new C7Z5(qxj.A00, qxj.A01, j, (int) qxj.A06, i9, j2);
        C51101Ok7 c51101Ok7A01 = this.A0k.A01();
        VideoPlayerParams videoPlayerParams2 = this.A08;
        String str5 = this.A0l.value;
        String strA012 = A01();
        int i10 = this.A0K;
        int i11 = this.A0J;
        boolean z2 = this.A08.A26;
        boolean z3 = this.A0T;
        boolean z4 = this.A0Q;
        boolean z5 = this.A1D;
        int i12 = c6jp.A04;
        int i13 = c6jp.A05;
        int i14 = c6jp.A0A;
        int i15 = c6jp.A08;
        int i16 = c6jp.A02;
        int i17 = c6jp.A03;
        boolean z6 = this.A0R;
        String strA00 = A00();
        int iBG5 = c167327sI.BG5();
        boolean zA01 = c6jp.A01();
        boolean z7 = c6jp.A0j;
        boolean z8 = c6jp.A0n;
        String str6 = c6jp.A0b;
        C24750yX.A0B(str6);
        c115545c3.A0Z(fbUserSession, c7z5, c7z52, c51101Ok7A01, c6i3, playerOrigin, videoPlayerParams2, c6pd, c6pd2, c77173i9, strA01, str3, str2, strA03, str4, "groot", str5, strA012, str, strA00, str6, listA1B, i3, i4, iA00, i5, i10, i11, i12, i13, i14, i15, i16, i17, iBG5, z2, z3, z4, z5, z6, zA01, z7, z8);
        C52R c52r = this.A0b;
        String str7 = this.A08.A0u;
        String strA02 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        int i18 = this.A0g;
        String str8 = this.A0u;
        VideoPlayerParams videoPlayerParams3 = this.A08;
        int i19 = videoPlayerParams3.A0O;
        boolean z9 = videoPlayerParams3.A1U;
        long j3 = this.A03;
        long j4 = this.A04;
        long j5 = this.A02;
        long j6 = this.A06;
        long j7 = this.A07;
        long j8 = this.A05;
        boolean z10 = videoPlayerParams3.A1i;
        String str9 = this.A0v;
        String str10 = this.A0w;
        String str11 = this.A0t;
        float f = this.A0E;
        int i20 = this.A0K;
        int i21 = this.A0J;
        C6PD c6pd3 = this.A0A;
        if (c6pd3 != null) {
            i = c6pd3.width;
            i2 = c6pd3.height;
        } else {
            i = 0;
            i2 = 0;
        }
        c52r.A0E(c6i32, playerOrigin2, num, str7, strA02, "groot", str8, str9, str10, str11, str2, f, i18, i19, i6, i8, i20, i21, i, i2, j3, j4, j5, j6, j7, j8, z9, z10);
        C53896QiC c53896QiC = this.A0n;
        if (c53896QiC != null) {
            C53896QiC.A01(fbUserSession, this.A13, this.A17, c53896QiC, "live_video_finished_playing", C53896QiC.A00((int) c6jp.A00(), i6, i8), null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_video_completed");
        }
        this.A03 = -1L;
        this.A04 = -1L;
        this.A02 = -1L;
        this.A06 = -1L;
        this.A07 = -1L;
        this.A05 = -1L;
        this.A01 = -1L;
    }

    @Override // p000X.InterfaceC56084RvZ
    public void Bfa(QXJ qxj, int i, long j, long j2, long j3, boolean z, boolean z2) throws NumberFormatException {
        long jNow = this.A0i.now();
        C167327sI c167327sI = this.A0d;
        A09("STOP_BUFFERING: playerId %s for vid %s", A02(c167327sI), this.A08.A0u);
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0Z, String.valueOf(jNow));
        }
        if (this.A03 == -1) {
            this.A03 = i;
            this.A04 = this.A01;
            this.A02 = jNow;
        }
        this.A06 = i;
        this.A07 = this.A01;
        this.A05 = jNow;
        this.A01 = -1L;
        this.A0M = qxj;
        C52R c52r = this.A0b;
        String str = this.A08.A0u;
        String strA02 = A02(c167327sI);
        PlayerOrigin playerOrigin = this.A17;
        C6I3 c6i3 = this.A13;
        Integer num = this.A19;
        boolean z3 = this.A08.A1i;
        c52r.A0D(c6i3, playerOrigin, num, str, strA02, this.A0v, this.A0w, this.A0t, c167327sI.A19(), this.A0E, i, this.A0g, j2, j3, z3);
        C56332fO c56332fO = this.A0L;
        if (c56332fO != null) {
            C7V7.A00(c56332fO, j, z, z2);
            this.A0L = null;
        }
        C53896QiC c53896QiC = this.A0n;
        if (c53896QiC != null) {
            C53896QiC.A01(this.A0V, this.A13, this.A17, c53896QiC, "live_video_end_buffering", C53896QiC.A00(i, 1, (int) j), null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_buffering_end");
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bff(QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str, boolean z) {
        if (c6jp.A00() >= 0 && this.A0S) {
            BgP(qxj, c6jq, c6jp, this.A19, XplatRemoteAsset.UNKNOWN, null, AbstractC10760Rg.A0Z("logPausedOnError: ", c53860QhX.A02), null, null, str, (int) c6jp.A00(), -1, 0, 0L, z);
        }
        this.A0S = false;
        String str2 = c53860QhX.A02;
        C18960nH.A0N("FbGrootLoggingImpl", "HeroPlayer error[%s] playerType[%s] videoId[%s]", str2, this.A13, this.A08.A0u);
        String strA0Z = AbstractC10760Rg.A0Z("HeroPlayer error:", str2);
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C6I3 c6i3 = this.A13;
        VideoPlayerParams videoPlayerParams = this.A08;
        String str3 = videoPlayerParams.A0u;
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        Uri uri = videoDataSource != null ? videoDataSource.A07 : null;
        EnumC105054wK enumC105054wK = this.A15;
        String str4 = enumC105054wK != null ? enumC105054wK.value : null;
        PlayerOrigin playerOrigin = this.A17;
        EnumC51121OkR enumC51121OkR = c53860QhX.A01;
        C24750yX.A0B(enumC51121OkR);
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        C24750yX.A0B(enumC51000OiK);
        String str5 = c53860QhX.A03;
        C24750yX.A0B(str5);
        VideoPlayerParams videoPlayerParams2 = this.A08;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        int i = c6jp.A07;
        int i2 = c6jp.A06;
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        boolean z2 = c6jq.A0B;
        boolean z3 = this.A0R;
        String strA02 = A02(this.A0d);
        String str6 = this.A0P;
        String str7 = this.A0N;
        String str8 = this.A0v;
        String str9 = this.A0s;
        int iA00 = (int) c6jp.A00();
        long j = c6jp.A0F;
        long j2 = c6jq.A02;
        boolean zA01 = c6jp.A01();
        C24750yX.A0G(strA0Z, 1);
        C24750yX.A0G(c6i3, 2);
        AbstractC22360AkL.A1P(playerOrigin, enumC51121OkR);
        c115545c3.A0b(fbUserSession, c6i3, playerOrigin, new VideoDataSource(new RectF(VideoDataSource.A0D), null, uri, null, EnumC90224Ix.A03, null), videoPlayerParams2, c6pd, c6pd2, new Present(enumC51121OkR), new Present(enumC51000OiK), null, strA0Z, str3, str4, str5, "groot", strA01, strA02, str, str6, str7, str8, str9, i, i2, iA00, j, j2, z2, z3, zA01, z);
        this.A0q.A04(enumC51000OiK, enumC51121OkR, "FbGrootLoggingImpl", this.A08.A0u, strA0Z);
        C53896QiC c53896QiC = this.A0n;
        if (c53896QiC != null) {
            c53896QiC.A02(fbUserSession, this.A13, this.A17, str2, (int) c6jp.A00());
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, AbstractC10760Rg.A0Z("video_player_error_", str2));
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bfg(C53860QhX c53860QhX, String str, String str2, String str3, long j, long j2, long j3) throws NumberFormatException {
        String str4;
        int i;
        int i2;
        C167327sI c167327sI = this.A0d;
        String strA02 = A02(c167327sI);
        String str5 = this.A08.A0u;
        if ((c53860QhX == null || (str4 = c53860QhX.A02) == null) && (str4 = this.A1B) == null) {
            str4 = StrictModeDI.empty;
        }
        A09("ERROR_RECOVERY_ATTEMPT: playerId=%s, vid=%s, lastError=%s, reason=%s", strA02, str5, str4, str2);
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        VideoPlayerParams videoPlayerParams = this.A08;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        String str6 = videoPlayerParams.A0u;
        String strA022 = A02(c167327sI);
        C6I3 c6i3 = this.A13;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        String str7 = enumC105054wK != null ? enumC105054wK.value : null;
        String str8 = this.A14.value;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        VideoPlayerParams videoPlayerParams2 = this.A08;
        int i3 = this.A0I;
        int i4 = this.A0H;
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        String strA00 = A00();
        C24750yX.A0G(c77173i9, 1);
        C24750yX.A0G(str6, 2);
        C18O.A1N(c6i3, 4, playerOrigin);
        if (c115545c3.A0w) {
            String strA03 = C115545c3.A03(str8, str7);
            String str9 = c6i3.value;
            C2R7 c2r7 = new C2R7(AbstractC115555c4.A01(C0RG.A0q));
            c2r7.A0E("streaming_format", strA01);
            c2r7.A0B("video_time_position", j / 1000.0f);
            c2r7.A0E("video_play_reason", strA03);
            c2r7.A0C(AbstractC93724aA.A00(328), C115545c3.A00(c115545c3));
            c2r7.A0E("url", str);
            c2r7.A0B(AbstractC93724aA.A00(494), j2 / 1000.0d);
            c2r7.A0B("playback_duration", j3 / 1000.0d);
            c2r7.A0D(AbstractC93724aA.A00(128), (long) Math.max(0.0d, j3 - j2));
            if (c115545c3.A0m) {
                c2r7.A0E("fbvp_session_id", str3);
            }
            C115545c3.A0M(c2r7, str8, c53860QhX != null ? c53860QhX.A02 : "", str2, null);
            if (c53860QhX != null) {
                Optional optionalFromNullable = Optional.fromNullable(c53860QhX.A01);
                EnumC51000OiK enumC51000OiK = c53860QhX.A00;
                Optional optionalFromNullable2 = Optional.fromNullable(enumC51000OiK);
                String str10 = c53860QhX.A02;
                C24750yX.A0B(str10);
                c2r7.A0E(TraceFieldType.ErrorDomain, C115545c3.A02(optionalFromNullable, optionalFromNullable2, str10));
                c2r7.A0C(TraceFieldType.ErrorCode, enumC51000OiK.errorCode);
                c2r7.A0E("error", enumC51000OiK.name());
                c2r7.A0E("reliability_label", enumC51000OiK.reliabilityLabel.A00());
                c2r7.A0E("error_type", AbstractC53222Q7v.A00(enumC51000OiK.reliabilityLabel.A01));
            }
            c2r7.A0G(C18M.A00(103), ((FbNetworkManager) C273418w.A0D(c115545c3.A0P)).A0R());
            C115545c3.A0J(c2r7, c115545c3, str6);
            C115545c3.A0K(c2r7, c6pd, c6pd2, i3, i4);
            AbstractC50963Ohj.A02(c2r7, videoPlayerParams2, str6);
            C115545c3.A0G(c2r7, c115545c3);
            if (str9 != null) {
                ((LAH) C273418w.A0D(c115545c3.A0L)).A00(str6);
            }
            C115545c3.A0H(c2r7, c115545c3, str6);
            C115545c3.A09(c2r7, fbUserSession, c6i3, playerOrigin, c115545c3, c77173i9, str6, strA00, AnonymousClass001.A1P(videoPlayerParams2.A1i ? 1 : 0, 1), false);
        } else {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c115545c3.A0W), "error_recovery_attempt");
            if (c62112rgA0A.isSampled()) {
                C55592e6 c55592e6 = (C55592e6) C1C7.A05(fbUserSession, 65831);
                AbstractC50864Ofz.A1M(c62112rgA0A, AbstractC50963Ohj.A00(str6));
                c62112rgA0A.A7f("player", strA022);
                c62112rgA0A.A7f("player_format", c6i3.value);
                c62112rgA0A.A7f("player_origin", playerOrigin.A00);
                c62112rgA0A.A7f("player_suborigin", playerOrigin.A01);
                String strA012 = AbstractC50963Ohj.A01(c55592e6);
                if (strA012 == null) {
                    strA012 = "";
                }
                c62112rgA0A.A7f(AbstractC93724aA.A00(970), strA012);
                c62112rgA0A.A7f(AbstractC93724aA.A00(1466), str7);
                c62112rgA0A.A7f("video_play_reason", C115545c3.A03(str8, str7));
                c62112rgA0A.A5g("video_time_position", Double.valueOf(j / 1000.0d));
                c62112rgA0A.A7f("url", str);
                c62112rgA0A.A7f("streaming_format", strA01);
                c62112rgA0A.A7f("debug_reason", StringFormatUtil.formatStrLocaleSafe("%s; %s", str8, AbstractC93724aA.A00(1557)));
                c62112rgA0A.A7f("error_user_info", str2);
                c62112rgA0A.A5N(C18M.A00(103), Boolean.valueOf(((FbNetworkManager) C273418w.A0D(c115545c3.A0P)).A0R()));
                c62112rgA0A.A5g(AbstractC93724aA.A00(494), Double.valueOf(j2 / 1000.0d));
                c62112rgA0A.A5g("playback_duration", Double.valueOf(j3 / 1000.0d));
                c62112rgA0A.A6X(AbstractC93724aA.A00(128), Long.valueOf((long) Math.max(0.0d, j3 - j2)));
                if (c115545c3.A0m) {
                    c62112rgA0A.A7f("fbvp_session_id", str3);
                }
                if (c53860QhX != null) {
                    c62112rgA0A.A7f(TraceFieldType.ErrorDomain, c53860QhX.A01.value);
                    EnumC51000OiK enumC51000OiK2 = c53860QhX.A00;
                    c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(enumC51000OiK2.errorCode));
                    c62112rgA0A.A7f(TraceFieldType.Error, c53860QhX.A02);
                    c62112rgA0A.A7f("error", enumC51000OiK2.name());
                    c62112rgA0A.A7f("reliability_label", enumC51000OiK2.reliabilityLabel.A00());
                    c62112rgA0A.A7f("error_type", AbstractC53222Q7v.A00(enumC51000OiK2.reliabilityLabel.A01));
                }
                c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(videoPlayerParams2.A1a));
                c62112rgA0A.A5N("playback_is_broadcast", Boolean.valueOf(videoPlayerParams2.A1M));
                c62112rgA0A.A7f(AbstractC56223RyW.A00(116), videoPlayerParams2.A0Y.name());
                C17340kF c17340kF = c115545c3.A0A;
                Object objA03 = c17340kF.A03(str6);
                if (objA03 == null) {
                    objA03 = AbstractC50863Ofy.A18(0);
                    c17340kF.A05(str6, objA03);
                }
                synchronized (c17340kF) {
                    c62112rgA0A.A6X("seq_num", C18N.A0l(((AtomicInteger) objA03).getAndIncrement()));
                    c62112rgA0A.A5g("vpts", Double.valueOf(SystemClock.elapsedRealtime()));
                }
                c62112rgA0A.Beo();
            }
        }
        C52R c52r = this.A0b;
        String str11 = this.A08.A0u;
        String strA023 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        Integer num = this.A19;
        int i5 = this.A0g;
        String strValueOf = String.valueOf(this.A0u);
        VideoPlayerParams videoPlayerParams3 = this.A08;
        boolean z = videoPlayerParams3.A1U;
        boolean z2 = videoPlayerParams3.A1i;
        String strValueOf2 = String.valueOf(this.A0v);
        String strValueOf3 = String.valueOf(this.A0w);
        String str12 = this.A0t;
        float f = this.A0E;
        int i6 = this.A0K;
        int i7 = this.A0J;
        C6PD c6pd3 = this.A0A;
        if (c6pd3 != null) {
            i = c6pd3.width;
            i2 = c6pd3.height;
        } else {
            i = 0;
            i2 = 0;
        }
        String str13 = c53860QhX != null ? c53860QhX.A02 : this.A1B;
        C24750yX.A0G(playerOrigin2, 3);
        AbstractC165617oR.A1W(c6i32, 4, strValueOf2);
        C24750yX.A0G(strValueOf3, 13);
        int iA00 = AbstractC152417Ay.A00(c6i32, playerOrigin2, str11, strA023);
        if (iA00 != 0) {
            if (C52R.A05()) {
                c52r.A0F.markerAnnotate(1900557, iA00, AbstractC93724aA.A00(156), String.valueOf(z));
            }
            C52R.A00(c6i32, null, c52r, null, null, playerOrigin2, null, C0RG.A0D, num, str11, strA023, "groot", strValueOf, "", null, null, String.valueOf(z), String.valueOf(z2), null, strValueOf2, strValueOf3, str12, AbstractC51081Oji.A00(C0RG.A00), str13, str2, str3, f, 0, (int) j, i5, 0, 0, i6, i7, i, i2, j, 0L, 0L, j2, j3);
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bfs(String str, String str2) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        C167327sI c167327sI = this.A0d;
        List listA1B = c167327sI.A1B();
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        int i = this.A0I;
        String str3 = this.A08.A0u;
        C77173i9 c77173i9 = this.A18;
        boolean z = this.A08.A1i;
        int iAhp = c167327sI.Ahp();
        PlayerOrigin playerOrigin = this.A17;
        VideoPlayerParams videoPlayerParams = this.A08;
        String str4 = this.A0l.value;
        EnumC105054wK enumC105054wK = this.A15;
        String str5 = enumC105054wK != null ? enumC105054wK.value : null;
        c167327sI.A1A();
        AtomicReference atomicReference = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference.get();
        if (interfaceC22337Ajy != null) {
            interfaceC22337Ajy.BNd();
        }
        InterfaceC22337Ajy interfaceC22337Ajy2 = (InterfaceC22337Ajy) atomicReference.get();
        if (interfaceC22337Ajy2 != null) {
            interfaceC22337Ajy2.Avc();
        }
        int i2 = this.A0K;
        int i3 = this.A0J;
        boolean z2 = this.A0T;
        boolean z3 = this.A0Q;
        boolean z4 = this.A1D;
        String strA00 = A00();
        float fA0x = c167327sI.A0x();
        int iBG5 = c167327sI.BG5();
        InterfaceC22337Ajy interfaceC22337Ajy3 = (InterfaceC22337Ajy) atomicReference.get();
        String strB1A = interfaceC22337Ajy3 != null ? interfaceC22337Ajy3.B1A() : null;
        InterfaceC22337Ajy interfaceC22337Ajy4 = (InterfaceC22337Ajy) atomicReference.get();
        C115545c3.A0R(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c115545c3, c77173i9, str, strA01, str3, str4, str5, "groot", str2, strA00, strB1A, interfaceC22337Ajy4 != null ? interfaceC22337Ajy4.Aep() : null, listA1B, fA0x, i, iAhp, i2, i3, iBG5, z, z2, z3, z4);
        this.A0M = new QXJ(0, 0, 0, 0, 0, 0L, 0L, 0L, 0L);
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bg1(String str, long j, long j2, long j3, long j4) {
        if (C18N.A1X(C103434sb.A01(this.A0j), 36310598422299325L)) {
            this.A0c.A0p(this.A13, this.A17, AbstractC132046Ji.A01(this.A19), this.A08.A0u, str, j, j2, j4, j3);
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void BgP(QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, long j, boolean z) throws JSONException, NumberFormatException {
        int i4;
        int i5;
        int i6;
        long j2;
        int i7;
        long j3;
        int i8;
        int i9;
        int i10;
        long j4;
        int i11;
        long j5;
        int i12;
        int i13;
        int i14;
        C24750yX.A0G(num, 6);
        this.A0S = false;
        C167327sI c167327sI = this.A0d;
        A09("PAUSED: playerid %s for vid %s", A02(c167327sI), this.A08.A0u);
        List listA1B = c167327sI.A1B();
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0e, String.valueOf(i));
        }
        String str7 = str3;
        if (str3 == null || str3.length() == 0) {
            str7 = this.A1B;
        }
        this.A1B = null;
        this.A1B = str7;
        String str8 = str4;
        if (str4 == null || str4.length() == 0) {
            str8 = this.A1C;
        }
        this.A1C = null;
        this.A1C = str8;
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(num);
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        int i15 = this.A0I;
        int i16 = this.A0H;
        String str9 = this.A16.value;
        int i17 = this.A00;
        String str10 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        c167327sI.B8z();
        String strA03 = A03(c167327sI);
        EnumC105054wK enumC105054wK = this.A15;
        String str11 = enumC105054wK != null ? enumC105054wK.value : null;
        if (qxj != null) {
            i4 = qxj.A03;
            i5 = qxj.A04;
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (qxj != null) {
            i6 = (int) qxj.A08;
            j2 = qxj.A05;
            i7 = qxj.A02;
            j3 = qxj.A07;
        } else {
            i6 = 0;
            j2 = 0;
            i7 = 0;
            j3 = 0;
        }
        C7Z5 c7z5 = new C7Z5(i4, i5, j2, i6, i7, j3);
        if (qxj != null) {
            i8 = qxj.A00;
            i9 = qxj.A01;
            i10 = (int) qxj.A06;
            j4 = qxj.A05;
            i11 = qxj.A02;
            j5 = qxj.A07;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
            j4 = 0;
            i11 = 0;
            j5 = 0;
        }
        C7Z5 c7z52 = new C7Z5(i8, i9, j4, i10, i11, j5);
        C51101Ok7 c51101Ok7A01 = this.A0k.A01();
        VideoPlayerParams videoPlayerParams = this.A08;
        String str12 = this.A0l.value;
        String strA012 = A01();
        int i18 = this.A0K;
        int i19 = this.A0J;
        boolean z2 = this.A0T;
        boolean z3 = this.A0Q;
        boolean z4 = this.A1D;
        int i20 = c6jp.A04;
        int i21 = c6jp.A05;
        int i22 = c6jp.A0A;
        int i23 = c6jp.A08;
        int i24 = c6jp.A02;
        int i25 = c6jp.A03;
        boolean z5 = this.A0R;
        String strA00 = A00();
        int iBG5 = c167327sI.BG5();
        String strA16 = c167327sI.A16();
        long j6 = c6jp.A0F;
        long j7 = c6jq.A02;
        boolean zA01 = c6jp.A01();
        boolean z6 = c6jp.A0j;
        boolean z7 = c6jp.A0n;
        boolean z8 = c6jp.A0l;
        boolean zBooleanValue = c167327sI.Bbf().booleanValue();
        boolean z9 = c6jp.A0f;
        String str13 = c6jp.A0b;
        C24750yX.A0B(str13);
        c115545c3.A0Y(fbUserSession, c7z5, c7z52, c51101Ok7A01, c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, c77173i9, strA01, str9, str10, str6, strA03, str11, "groot", str12, strA012, str3, str4, str5, strA00, strA16, str13, listA1B, i15, i16, i, i17, i18, i19, i20, i21, i22, i23, i24, i25, i2, i3, iBG5, j, j6, j7, z2, z3, z4, z5, zA01, z, z6, z7, z8, zBooleanValue, z9);
        C52R c52r = this.A0b;
        String str14 = this.A08.A0u;
        String strA02 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        int i26 = this.A0g;
        String str15 = this.A0u;
        int i27 = this.A08.A0O;
        long jA0z = c167327sI.A0z();
        int i28 = this.A00;
        EnumC105054wK enumC105054wK2 = this.A16;
        VideoPlayerParams videoPlayerParams2 = this.A08;
        boolean z10 = videoPlayerParams2.A1U;
        int i29 = qxj != null ? qxj.A03 : 0;
        int i30 = qxj != null ? (int) qxj.A08 : 0;
        long j8 = this.A03;
        long j9 = this.A04;
        long j10 = this.A02;
        long j11 = this.A06;
        long j12 = this.A07;
        long j13 = this.A05;
        boolean z11 = videoPlayerParams2.A1i;
        String str16 = this.A0v;
        String str17 = this.A0w;
        String str18 = this.A0t;
        float f = this.A0E;
        int i31 = this.A0K;
        int i32 = this.A0J;
        C6PD c6pd3 = this.A0A;
        if (c6pd3 != null) {
            i12 = c6pd3.width;
            i13 = c6pd3.height;
        } else {
            i12 = 0;
            i13 = 0;
        }
        int i33 = 0;
        c52r.A0C(c6i32, enumC105054wK2, playerOrigin2, num, str14, strA02, "groot", str15, str, str2, str16, str17, str18, str3, str4, str6, f, i26, i27, i, i28, i29, i30, i31, i32, i12, i13, jA0z, j8, j9, j10, j11, j12, j13, j, j6, j7, z10, z11);
        C53896QiC c53896QiC = this.A0n;
        if (c53896QiC != null) {
            PlayerOrigin playerOrigin3 = this.A17;
            C6I3 c6i33 = this.A13;
            if (qxj != null) {
                i14 = qxj.A03;
                i33 = (int) qxj.A08;
            } else {
                i14 = 0;
            }
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_paused", C53896QiC.A00(i, i14, i33), null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_video_paused");
        }
        this.A03 = -1L;
        this.A04 = -1L;
        this.A02 = -1L;
        this.A06 = -1L;
        this.A07 = -1L;
        this.A05 = -1L;
        this.A01 = -1L;
    }

    @Override // p000X.InterfaceC56021RuR
    public void BgW(C6JP c6jp, float f, long j) throws NumberFormatException {
        C167327sI c167327sI = this.A0d;
        A09("PLAYBACK_SPEED_CHANGED: playerid [%s] for vid %s: next speed: %f, pos: %d", A02(c167327sI), this.A08.A0u, Float.valueOf(f), Long.valueOf(j));
        C115545c3 c115545c3 = this.A0c;
        if (c115545c3.A0v) {
            List listA1B = c167327sI.A1B();
            FbUserSession fbUserSession = this.A0V;
            VideoPlayerParams videoPlayerParams = this.A08;
            C6I3 c6i3 = this.A13;
            String str = this.A08.A0u;
            String strA01 = AbstractC132046Ji.A01(this.A19);
            int i = this.A00;
            PlayerOrigin playerOrigin = this.A17;
            EnumC105054wK enumC105054wK = this.A15;
            String str2 = enumC105054wK != null ? enumC105054wK.value : null;
            boolean z = this.A0R;
            boolean z2 = this.A0T;
            boolean z3 = this.A0Q;
            C6PD c6pd = this.A0A;
            C6PD c6pd2 = this.A09;
            int i2 = c6jp.A07;
            int i3 = c6jp.A06;
            int iBG5 = c167327sI.BG5();
            InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) c167327sI.A1z.get();
            c115545c3.A0d(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, str, "groot", strA01, str2, interfaceC22337Ajy != null ? interfaceC22337Ajy.Aep() : null, listA1B, f, i, i2, i3, iBG5, j, z, z2, z3);
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void BgZ(int i, int i2) throws NumberFormatException {
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        String str = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        c115545c3.A0i(fbUserSession, c6i3, playerOrigin, this.A08, c77173i9, strA01, str, enumC105054wK != null ? enumC105054wK.value : null, "groot", i, i2);
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bh0() {
        C115545c3 c115545c3 = this.A0c;
        String str = this.A08.A0u;
        EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0W;
        EnumC51000OiK enumC51000OiK = EnumC51000OiK.A15;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Video was released while playing. playerOrigin=");
        c115545c3.A0r(enumC51000OiK, enumC51121OkR, str, AnonymousClass001.A0b(this.A17, sbA0k));
        this.A0q.A03(enumC51000OiK, enumC51121OkR, this.A08.A0u, AnonymousClass001.A0b(this.A17, AnonymousClass001.A0n("Video was released while playing. playerOrigin=")));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c2  */
    @Override // p000X.InterfaceC56021RuR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bh2(C6PD c6pd, String str, int i, long j, long j2) throws NumberFormatException {
        boolean z;
        boolean z2;
        int i2;
        int i3;
        C167327sI c167327sI = this.A0d;
        String strA02 = A02(c167327sI);
        String str2 = this.A08.A0u;
        String str3 = c6pd.fbQualityLabel;
        if (str3 == null) {
            str3 = StrictModeDI.empty;
        }
        A09("REPRESENTATION_ENDED: playerid [%s] for vid %s: next format: %s, bitrate: %d kbps,  w: %d, h: %d", strA02, str2, str3, Integer.valueOf(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), Integer.valueOf(c6pd.width), Integer.valueOf(c6pd.height));
        A05();
        String str4 = c6pd.mimeType;
        String str5 = null;
        if (str4 != null) {
            z = C24750yX.A0W("video", 1, str4);
        }
        String str6 = c6pd.mimeType;
        if (str6 != null) {
            z2 = C24750yX.A0W("audio", 1, str6);
        }
        if (this.A19 == C0RG.A01) {
            if (z) {
                this.A0O = str;
            } else if (z2 && C18N.A1X(C103434sb.A01(this.A0j), 36310791711098283L)) {
            }
            C115545c3 c115545c3 = this.A0c;
            FbUserSession fbUserSession = this.A0V;
            VideoPlayerParams videoPlayerParams = this.A08;
            C6I3 c6i3 = this.A13;
            String strA01 = AbstractC132046Ji.A01(this.A19);
            int i4 = this.A0I;
            int i5 = this.A0H;
            String str7 = this.A08.A0u;
            int i6 = this.A0G;
            PlayerOrigin playerOrigin = this.A17;
            EnumC105054wK enumC105054wK = this.A15;
            c115545c3.A0c(fbUserSession, c6i3, playerOrigin, videoPlayerParams, this.A0A, c6pd, this.A09, C0RG.A00, strA01, str7, enumC105054wK == null ? enumC105054wK.value : null, A01(), A00(), i4, i5, i, i6, this.A0K, this.A0J, this.A0T, this.A0Q);
            if (this.A0A != null) {
                C52R c52r = this.A0b;
                String str8 = this.A08.A0u;
                String strA022 = A02(c167327sI);
                PlayerOrigin playerOrigin2 = this.A17;
                C6I3 c6i32 = this.A13;
                int i7 = this.A0g;
                String str9 = this.A0u;
                int i8 = c6pd.bitrate;
                String str10 = c6pd.fbQualityLabel;
                VideoPlayerParams videoPlayerParams2 = this.A08;
                boolean z3 = videoPlayerParams2.A1U;
                boolean z4 = videoPlayerParams2.A1i;
                String str11 = this.A0v;
                String str12 = this.A0w;
                String str13 = this.A0t;
                float f = this.A0E;
                String strA19 = c167327sI.A19();
                int i9 = this.A0K;
                int i10 = this.A0J;
                C6PD c6pd2 = this.A0A;
                if (c6pd2 != null) {
                    i2 = c6pd2.width;
                    i3 = c6pd2.height;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                c52r.A0F(c6i32, playerOrigin2, str8, strA022, "groot", str9, str10, str11, str12, str13, strA19, f, i7, i8, i, i9, i10, i2, i3, j, j2, z3, z4);
            }
        } else {
            this.A0O = null;
            if (z) {
                C115545c3 c115545c32 = this.A0c;
                FbUserSession fbUserSession2 = this.A0V;
                VideoPlayerParams videoPlayerParams3 = this.A08;
                C6I3 c6i33 = this.A13;
                String strA012 = AbstractC132046Ji.A01(this.A19);
                int i42 = this.A0I;
                int i52 = this.A0H;
                String str72 = this.A08.A0u;
                int i62 = this.A0G;
                PlayerOrigin playerOrigin3 = this.A17;
                EnumC105054wK enumC105054wK2 = this.A15;
                c115545c32.A0c(fbUserSession2, c6i33, playerOrigin3, videoPlayerParams3, this.A0A, c6pd, this.A09, C0RG.A00, strA012, str72, enumC105054wK2 == null ? enumC105054wK2.value : null, A01(), A00(), i42, i52, i, i62, this.A0K, this.A0J, this.A0T, this.A0Q);
                if (this.A0A != null) {
                }
            }
        }
        String str14 = c6pd.mimeType;
        this.A0A = (str14 == null || !C24750yX.A0W("video", 1, str14)) ? this.A0A : c6pd;
        String str15 = c6pd.mimeType;
        C6PD c6pd3 = (str15 == null || !C24750yX.A0W("audio", 1, str15)) ? this.A09 : c6pd;
        this.A09 = c6pd3;
        if (c6pd3 != null) {
            String str16 = c6pd.mimeType;
            C24750yX.A0B(str16);
            if (C24750yX.A0W("audio", 1, str16)) {
                C167327sI.A0R(c167327sI.B6J(), c167327sI, c167327sI.BNI());
                c167327sI.A1E.A0A(c167327sI.B6J(), c167327sI.BNI());
            }
        }
        this.A0G = i;
        if (this.A0A != null) {
            boolean zA1X = C18N.A1X(C103434sb.A01(this.A0j), 36310791713719728L);
            C6PD c6pd4 = this.A0A;
            if (zA1X) {
                if (c6pd4 != null) {
                    str5 = c6pd4.fbPlaybackResolutionCsvqm;
                }
            } else if (c6pd4 != null) {
                str5 = c6pd4.fbPlaybackResolutionMos;
            }
            this.A0E = MosScoreCalculation.A01(str5, this.A0K, this.A0J);
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bh4(C6JP c6jp, String str, int i, long j, long j2) throws NumberFormatException {
        C03R c03rA17;
        boolean z;
        Uri uri;
        String str2;
        String str3;
        String str4;
        C167227rv c167227rv;
        this.A0S = false;
        C50966Ohm c50966Ohm = this.A0k;
        c50966Ohm.A03();
        if (this.A0j.A0V) {
            c50966Ohm.A04(i);
        } else {
            c50966Ohm.A02();
        }
        C167327sI c167327sI = this.A0d;
        A09("REQUESTED_PLAYING: playerId %s may start stall for vid %s", A02(c167327sI), this.A08.A0u);
        A05();
        this.A00 = i;
        C115545c3 c115545c3 = this.A0c;
        this.A0R = c115545c3.A0k.compareAndSet(false, true);
        String strA16 = AbstractC165627oS.A16(c167327sI);
        VideoPlayerParams videoPlayerParams = this.A08;
        String str5 = videoPlayerParams.A0s;
        if (str5 == null || !C115545c3.A0U(videoPlayerParams.A0u, str5)) {
            str5 = null;
        }
        boolean zA0t = c115545c3.A0t(this.A17, this.A08.A0u, strA16, str5, i, false);
        Pair pair = (Pair) ((C131276Fw) C273418w.A0D(this.A0a)).A0G.peekLast();
        if (pair == null || (c167227rv = (C167227rv) pair.second) == null) {
            c03rA17 = null;
        } else {
            HashMap map = c167227rv.A0A;
            synchronized (map) {
                if (map.isEmpty()) {
                    c03rA17 = new C03R(null, null);
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    Iterator itA10 = AnonymousClass001.A10(map);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        AbstractC50864Ofz.A1S(sbA0k);
                        sbA0k.append(AnonymousClass001.A0j(entryA13));
                        if (entryA13.getValue() != null) {
                            AbstractC50864Ofz.A1S(sbA0k2);
                            sbA0k2.append(AnonymousClass001.A0i(entryA13));
                        }
                    }
                    c03rA17 = C18N.A17(sbA0k.toString(), sbA0k2.toString());
                }
            }
            HashMap map2 = c167227rv.A0A;
            synchronized (map2) {
                map2.clear();
            }
        }
        if (zA0t || str5 != null) {
            VideoDataSource videoDataSource = this.A08.A0a;
            List<String> pathSegments = (videoDataSource == null || (uri = videoDataSource.A07) == null) ? null : uri.getPathSegments();
            int iHashCode = (!this.A17.A00.equals("messaging") || pathSegments == null || pathSegments.isEmpty() || AbstractC18180ln.A0e((String) AbstractC12100Xa.A0U(pathSegments)) == null) ? this.A08.A0u.hashCode() : Integer.parseInt((String) AbstractC12100Xa.A0U(pathSegments));
            InterfaceC51007OiR interfaceC51007OiR = this.A0o;
            interfaceC51007OiR.D6L(this.A08.A0u, iHashCode);
            interfaceC51007OiR.BiO(this.A08.A0u, str5);
            ImmutableMap immutableMap = this.A08.A0e;
            if (immutableMap != null) {
                A08(this, interfaceC51007OiR, immutableMap, "is_msg_sent_by_device");
            }
            ImmutableMap immutableMap2 = this.A08.A0e;
            if (immutableMap2 != null) {
                A08(this, interfaceC51007OiR, immutableMap2, "is_msg_self_sent");
            }
            ImmutableMap immutableMap3 = this.A08.A0e;
            if (immutableMap3 != null) {
                A08(this, interfaceC51007OiR, immutableMap3, TraceFieldType.TransportType);
            }
            ImmutableMap immutableMap4 = this.A08.A0e;
            if (immutableMap4 != null) {
                A08(this, interfaceC51007OiR, immutableMap4, "media_viewer_chaining_depth");
            }
            String str6 = this.A08.A0u;
            String strValueOf = String.valueOf(i);
            String strValueOf2 = String.valueOf(((C50962Ohi) C273418w.A0D(c115545c3.A0Y)).A02(str6));
            String strValueOf3 = String.valueOf(zA0t);
            String strA02 = ((C2TX) C273418w.A0D(this.A0W)).A02();
            String str7 = this.A1A;
            if (str7 == null) {
                str7 = "";
            }
            String strA00 = AbstractC93724aA.A00(495);
            String strA002 = AbstractC93724aA.A00(440);
            String strA003 = AbstractC93724aA.A00(1511);
            z = false;
            L76.A01("start_position", strValueOf);
            L76.A01(strA00, strValueOf2);
            L76.A01("should_log_started", strValueOf3);
            L76.A01(strA002, str);
            L76.A01(strA003, strA02);
            interfaceC51007OiR.BiB(str6, RegularImmutableMap.A00(null, new Object[]{"start_position", strValueOf, strA00, strValueOf2, "should_log_started", strValueOf3, strA002, str, strA003, strA02, "product_key", str7}, 6));
            if (c03rA17 != null) {
                String str8 = (String) c03rA17.first;
                if (str8 != null) {
                    interfaceC51007OiR.BiC(this.A08.A0u, AbstractC93724aA.A00(1488), str8);
                }
                String str9 = (String) c03rA17.second;
                if (str9 != null) {
                    interfaceC51007OiR.BiC(this.A08.A0u, "player_reuse_failure_details", str9);
                }
            }
        } else {
            z = false;
        }
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String str10 = this.A14.value;
        String str11 = this.A0l.value;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        String str12 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        String str13 = enumC105054wK != null ? enumC105054wK.value : null;
        C6I4 c6i4 = this.A12;
        VideoPlayerParams videoPlayerParams2 = this.A08;
        String str14 = videoPlayerParams2.A0t;
        VideoDataSource videoDataSource2 = videoPlayerParams2.A0a;
        if (videoDataSource2 == null || (str4 = videoDataSource2.A0B) == null || str4.length() == 0) {
            z = true;
        }
        boolean z2 = !z;
        int i2 = videoPlayerParams2.A0O;
        boolean z3 = this.A1D;
        C53896QiC c53896QiC = this.A0n;
        C6JJ c6jj = c53896QiC != null ? c53896QiC.A01 : null;
        String str15 = this.A1B;
        String str16 = this.A1C;
        boolean z4 = this.A0R;
        String strA004 = A00();
        String strA19 = c167327sI.A19();
        c167327sI.B8z();
        String strA03 = A03(c167327sI);
        boolean zAuT = c167327sI.AuT();
        float fA0x = c167327sI.A0x();
        double d = this.A08.A03;
        int iBG5 = c167327sI.BG5();
        String strA162 = c167327sI.A16();
        String str17 = this.A0C;
        if (c03rA17 != null) {
            str2 = (String) c03rA17.first;
            str3 = (String) c03rA17.second;
        } else {
            str2 = null;
            str3 = null;
        }
        c115545c3.A0X(fbUserSession, c6i4, c6i3, playerOrigin, c6jj, videoPlayerParams2, c77173i9, c6jp != null ? c6jp.A0a : null, str10, str11, strA01, str12, str13, "groot", str14, str15, str16, strA004, strA19, strA03, strA162, str17, strA16, str, str2, str3, str5, this.A1A, d, fA0x, i, i2, iBG5, z2, z3, z4, zAuT);
        C52R c52r = this.A0b;
        String str18 = this.A08.A0u;
        String strA022 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        Integer num = this.A19;
        EnumC105054wK enumC105054wK2 = this.A15;
        VideoPlayerParams videoPlayerParams3 = this.A08;
        c52r.A0A(c6i32, enumC105054wK2, this.A14, playerOrigin2, videoPlayerParams3, num, str18, strA022, "groot", this.A1B, this.A1C, c167327sI.A19(), i, j, j2, videoPlayerParams3.A1U, videoPlayerParams3.A1i);
        if (c53896QiC != null) {
            PlayerOrigin playerOrigin3 = this.A17;
            C6I3 c6i33 = this.A13;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, i);
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_requested_playing", mapA0w, null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_requested_playing");
        }
    }

    @Override // p000X.InterfaceC56084RvZ
    public void BhP(C6JQ c6jq, C6JP c6jp, String str, int i, long j, boolean z, boolean z2) throws NumberFormatException {
        this.A01 = this.A0i.now();
        C167327sI c167327sI = this.A0d;
        A09("START_BUFFERING: playerId %s for vid %s", A02(c167327sI), this.A08.A0u);
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0g, String.valueOf(this.A01));
        }
        C52R c52r = this.A0b;
        String str2 = this.A08.A0u;
        String strA02 = A02(c167327sI);
        PlayerOrigin playerOrigin = this.A17;
        C6I3 c6i3 = this.A13;
        Integer num = this.A19;
        boolean z3 = this.A08.A1i;
        int i2 = this.A0g;
        String str3 = this.A0v;
        String str4 = this.A0w;
        String str5 = this.A0t;
        float f = this.A0E;
        EnumC105054wK enumC105054wK = z2 ? EnumC105054wK.A2L : EnumC105054wK.A2f;
        String strA19 = c167327sI.A19();
        int i3 = c6jq.A00;
        long j2 = c6jp.A0F;
        long j3 = c6jq.A02;
        c52r.A0B(c6i3, enumC105054wK, playerOrigin, num, str2, strA02, str3, str4, str5, strA19, f, i, i2, i3, j2, j3, z3);
        if (C18N.A1X(C103434sb.A01(this.A0j), 36323938583860135L)) {
            C115545c3 c115545c3 = this.A0c;
            C6I3 c6i32 = this.A13;
            String strA01 = AbstractC132046Ji.A01(this.A19);
            C6PD c6pd = this.A0A;
            C6PD c6pd2 = this.A09;
            int i4 = this.A0I;
            long j4 = c6jp.A0B;
            int i5 = this.A00;
            String str6 = this.A08.A0u;
            PlayerOrigin playerOrigin2 = this.A17;
            EnumC105054wK enumC105054wK2 = this.A15;
            String str7 = enumC105054wK2 != null ? enumC105054wK2.value : null;
            VideoPlayerParams videoPlayerParams = this.A08;
            String str8 = C4DM.A05.value;
            String strA012 = A01();
            boolean z4 = this.A0T;
            boolean z5 = this.A0Q;
            long j5 = c6jq.A06;
            long j6 = i3;
            long j7 = c6jq.A01;
            boolean z6 = this.A1D;
            long j8 = c6jp.A0R;
            long j9 = c6jp.A0D;
            float f2 = this.A0E;
            this.A0L = c115545c3.A0V(c6i32, playerOrigin2, videoPlayerParams, c6pd, c6pd2, strA01, str6, str7, str8, strA012, this.A0B, z2 ? EnumC105054wK.A2L.value : "", str, c167327sI.A19(), f2, i4, i5, j4, j3, j5, j6, j7, j8, j9, -1L, j, z4, z5, z, z6, true, this.A0R);
        }
        C53896QiC c53896QiC = this.A0n;
        if (c53896QiC != null) {
            FbUserSession fbUserSession = this.A0V;
            PlayerOrigin playerOrigin3 = this.A17;
            C6I3 c6i33 = this.A13;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, i);
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_start_buffering", mapA0w, null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_buffering_start");
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void BhQ(C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, long j, boolean z, boolean z2) throws JSONException, NumberFormatException {
        boolean zA1U;
        String str7 = str3;
        String str8 = str4;
        this.A0S = true;
        C50966Ohm c50966Ohm = this.A0k;
        C50966Ohm.A00(c50966Ohm);
        C167327sI c167327sI = this.A0d;
        String strA02 = A02(c167327sI);
        String str9 = this.A08.A0u;
        Float fValueOf = Float.valueOf(c50966Ohm.A01().A02);
        Integer numValueOf = Integer.valueOf(c50966Ohm.A01().A04);
        String str10 = this.A0u;
        if (str10 == null) {
            str10 = "";
        }
        int i4 = this.A0g;
        A09("STARTED_OR_UNPAUSED_PLAYING: playerId %s may end stall for vid %s , current %.2fs stall time, total %d stalls with quality: %s, bitrate: %d", strA02, str9, fValueOf, numValueOf, str10, Integer.valueOf(i4));
        this.A19 = AbstractC132046Ji.A00(c6jp.A0e);
        this.A0T = z;
        this.A0Q = z2;
        this.A00 = (int) c6jp.A00();
        if (str3 == null || str7.length() == 0) {
            str7 = this.A1B;
        }
        this.A1B = null;
        if (str4 == null || str8.length() == 0) {
            str8 = this.A1C;
        }
        this.A1C = null;
        if (this.A18 == null || this.A18._children.size() == 0 || this.A18.A0E(0) == null) {
            zA1U = false;
        } else {
            C47646Mlp c47646Mlp = (C47646Mlp) C273418w.A0D(this.A0X);
            String strA0L = this.A18.A0E(0).A0L();
            C24750yX.A0C(strA0L);
            zA1U = AbstractC50863Ofy.A1U(c47646Mlp.A00, strA0L.hashCode());
        }
        if (this.A0f) {
            this.A0e.A00(EnumC96304fB.A0f, String.valueOf(this.A00));
        }
        VideoPlayerParams videoPlayerParams = this.A08;
        String str11 = videoPlayerParams.A0s;
        if (str11 == null || !C115545c3.A0U(videoPlayerParams.A0u, str11)) {
            str11 = null;
        }
        C115545c3 c115545c3 = this.A0c;
        FbUserSession fbUserSession = this.A0V;
        C77173i9 c77173i9 = this.A18;
        C6I3 c6i3 = this.A13;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        int i5 = c6jp.A07;
        int i6 = c6jp.A06;
        C6PD c6pd = this.A0A;
        C6PD c6pd2 = this.A09;
        String str12 = this.A14.value;
        int i7 = this.A00;
        C4DM c4dm = this.A0l;
        String str13 = c4dm.value;
        String str14 = this.A08.A0u;
        PlayerOrigin playerOrigin = this.A17;
        c167327sI.B8z();
        String strA03 = A03(c167327sI);
        EnumC105054wK enumC105054wK = this.A15;
        String str15 = enumC105054wK != null ? enumC105054wK.value : null;
        C6I4 c6i4 = this.A12;
        C51101Ok7 c51101Ok7A01 = c50966Ohm.A01();
        VideoPlayerParams videoPlayerParams2 = this.A08;
        boolean z3 = this.A0T;
        boolean z4 = this.A0Q;
        int i8 = videoPlayerParams2.A0O;
        boolean z5 = this.A1D;
        C53896QiC c53896QiC = this.A0n;
        C6JJ c6jj = c53896QiC != null ? c53896QiC.A01 : null;
        boolean z6 = c6jq.A0B;
        boolean z7 = this.A0R;
        AtomicReference atomicReference = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference.get();
        c115545c3.A0W(fbUserSession, c6i4, c51101Ok7A01, c6i3, playerOrigin, c6jj, videoPlayerParams2, c6pd, c6pd2, c77173i9, strA01, str12, str13, str14, str5, strA03, str15, "groot", str2, A00(), this.A0P, str7, str8, c167327sI.A16(), str, c6jq.A0A, c6jp.A0q, this.A0C, AbstractC165627oS.A16(c167327sI), str6, str11, this.A1A, c167327sI.A0x(), i5, i6, i7, i, i8, c167327sI.BG5(), i2, i3, z3, z4, z5, z6, z7, interfaceC22337Ajy != null ? AbstractC165627oS.A1V(interfaceC22337Ajy.DLW() ? 1 : 0) : false, this.A0D, c6jp.A0l, c167327sI.Bbf().booleanValue(), c6jp.A0j, zA1U);
        C52R c52r = this.A0b;
        String str16 = this.A08.A0u;
        String strA022 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        Integer num = this.A19;
        int i9 = this.A00;
        long jA0z = c167327sI.A0z();
        EnumC105054wK enumC105054wK2 = this.A14;
        boolean z8 = this.A08.A1i;
        String str17 = this.A0v;
        String str18 = this.A0w;
        String str19 = this.A0t;
        float f = this.A0E;
        InterfaceC22337Ajy interfaceC22337Ajy2 = (InterfaceC22337Ajy) atomicReference.get();
        c52r.A08(c50966Ohm, c6i32, c4dm, enumC105054wK2, playerOrigin2, num, str16, strA022, str10, str17, str18, str19, str, str7, str8, str5, f, i4, i9, jA0z, c6jp.A0F, c6jq.A02, z8, interfaceC22337Ajy2 != null ? AbstractC165627oS.A1V(interfaceC22337Ajy2.DLW() ? 1 : 0) : false);
        A07(c50966Ohm, c6jq, c6jp, str, j, false);
        c50966Ohm.A03();
        this.A0I = i5;
        this.A0H = i6;
        if (c53896QiC != null) {
            int i10 = this.A00;
            PlayerOrigin playerOrigin3 = this.A17;
            C6I3 c6i33 = this.A13;
            HashMap mapA0w = AnonymousClass001.A0w();
            AnonymousClass001.A1E("pos", mapA0w, i10);
            C53896QiC.A01(fbUserSession, c6i33, playerOrigin3, c53896QiC, "live_video_started_playing", mapA0w, null);
        }
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, "video_player_started_playing");
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bhe(C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, int i, long j) {
        int i2;
        int i3;
        C167327sI c167327sI = this.A0d;
        String strA02 = A02(c167327sI);
        String str3 = this.A08.A0u;
        String str4 = c6pd.fbQualityLabel;
        String str5 = c6pd2.fbQualityLabel;
        if (str5 == null) {
            str5 = StrictModeDI.empty;
        }
        String str6 = c53860QhX.A02;
        A09("VIDEO_PLAYBACK_FALLBACK: playerid [%s] for vid %s: blocked format: %s, fallback format: %s, reason: %s, error: %s", strA02, str3, str4, str5, str2, str6);
        String str7 = c6pd.mimeType;
        if (str7 == null || !C24750yX.A0W("video", 1, str7)) {
            return;
        }
        C115545c3 c115545c3 = this.A0c;
        String str8 = this.A08.A0u;
        String strA022 = A02(c167327sI);
        String strA19 = c167327sI.A19();
        C6I3 c6i3 = this.A13;
        PlayerOrigin playerOrigin = this.A17;
        EnumC105054wK enumC105054wK = this.A15;
        String strA01 = AbstractC132046Ji.A01(this.A19);
        int i4 = this.A0I;
        int i5 = this.A0H;
        C6PD c6pd3 = this.A09;
        C18O.A1M(str8, 1, c6i3);
        C24750yX.A0G(playerOrigin, 5);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c115545c3.A0W), "video_playback_fallback");
        if (c62112rgA0A.isSampled()) {
            AbstractC50864Ofz.A1M(c62112rgA0A, AbstractC50963Ohj.A00(str8));
            c62112rgA0A.A7f("player", strA022);
            c62112rgA0A.A7f("fbvp_session_id", strA19);
            c62112rgA0A.A7f("player_format", c6i3.value);
            c62112rgA0A.A7f("player_origin", playerOrigin.A00);
            c62112rgA0A.A7f("player_suborigin", playerOrigin.A01);
            c62112rgA0A.A7f("video_play_reason", enumC105054wK != null ? enumC105054wK.value : StrictModeDI.empty);
            c62112rgA0A.A5g("video_time_position", Double.valueOf(j));
            c62112rgA0A.A7f("streaming_format", strA01);
            c62112rgA0A.A7f("url", str);
            c62112rgA0A.A5N("is_abr_enabled", Boolean.valueOf(i4 > 1));
            if (i4 == 0) {
                i4 = i;
            }
            c62112rgA0A.A6X(AbstractC93724aA.A00(980), C18N.A0l(i4));
            c62112rgA0A.A6X("available_audio_qualities", C18N.A0l(i5));
            c62112rgA0A.A7f("debug_reason", enumC105054wK != null ? enumC105054wK.value : StrictModeDI.empty);
            c62112rgA0A.A7f(TraceFieldType.ErrorDomain, c53860QhX.A01.value);
            EnumC51000OiK enumC51000OiK = c53860QhX.A00;
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(enumC51000OiK.errorCode));
            c62112rgA0A.A7f(TraceFieldType.Error, str6);
            c62112rgA0A.A7f("error_user_info", str2);
            c62112rgA0A.A7f("reliability_label", enumC51000OiK.reliabilityLabel.A00());
            c62112rgA0A.A7f("representation_id", c6pd.f385id);
            c62112rgA0A.A7f("video_encoding_tag", c6pd.fbEncodingTag);
            c62112rgA0A.A7f(AbstractC93724aA.A00(1518), c6pd.fbQualityLabel);
            c62112rgA0A.A7f("video_container_format", c6pd.containerMimeType);
            c62112rgA0A.A7f(AbstractC93724aA.A00(1422), c6pd2.f385id);
            if (c6pd3 != null) {
                c62112rgA0A.A7f("audio_representation_id", c6pd3.f385id);
                c62112rgA0A.A6X("audio_bitrate", C18N.A0l(c6pd3.bitrate));
                c62112rgA0A.A7f("audio_container_format", c6pd3.containerMimeType);
            }
            c62112rgA0A.A5N("playback_is_live_streaming", Boolean.valueOf(strA01.equals(AbstractC132046Ji.A01(C0RG.A0C))));
            C17340kF c17340kF = c115545c3.A0A;
            Object objA03 = c17340kF.A03(str8);
            if (objA03 == null) {
                objA03 = AbstractC50863Ofy.A18(0);
                c17340kF.A05(str8, objA03);
            }
            synchronized (c17340kF) {
                c62112rgA0A.A6X("seq_num", C18N.A0l(((AtomicInteger) objA03).getAndIncrement()));
                c62112rgA0A.A5g("vpts", Double.valueOf(SystemClock.elapsedRealtime()));
            }
            c62112rgA0A.Beo();
        }
        C52R c52r = this.A0b;
        String str9 = this.A08.A0u;
        String strA023 = A02(c167327sI);
        PlayerOrigin playerOrigin2 = this.A17;
        C6I3 c6i32 = this.A13;
        Integer num = this.A19;
        int i6 = c6pd.bitrate;
        String str10 = c6pd.fbQualityLabel;
        int i7 = c6pd2.bitrate;
        String str11 = c6pd2.fbQualityLabel;
        VideoPlayerParams videoPlayerParams = this.A08;
        boolean z = videoPlayerParams.A1U;
        boolean z2 = videoPlayerParams.A1i;
        String str12 = c6pd2.codecs;
        String str13 = c6pd2.f385id;
        String str14 = this.A0t;
        float f = this.A0E;
        String strA192 = c167327sI.A19();
        int i8 = this.A0K;
        int i9 = this.A0J;
        C6PD c6pd4 = this.A0A;
        if (c6pd4 != null) {
            i2 = c6pd4.width;
            i3 = c6pd4.height;
        } else {
            i2 = 0;
            i3 = 0;
        }
        String strName = c53860QhX.A00.name();
        long jA12 = c167327sI.A12();
        long jA11 = c167327sI.A11();
        C24750yX.A0J(playerOrigin2, c6i32);
        int iA00 = AbstractC152417Ay.A00(c6i32, playerOrigin2, str9, strA023);
        if (iA00 != 0) {
            if (C52R.A05()) {
                c52r.A0F.markerAnnotate(1900557, iA00, AbstractC93724aA.A00(156), String.valueOf(z));
            }
            C1BN.A09();
            C52R.A00(c6i32, null, c52r, null, null, playerOrigin2, null, C0RG.A0B, num, str9, strA023, "groot", str10, str11, null, null, String.valueOf(z), String.valueOf(z2), null, str12, str13, str14, AbstractC51081Oji.A00(C0RG.A00), str2, strName, strA192, f, 0, (int) j, i6, i7, 0, i8, i9, i2, i3, j, 0L, 0L, jA12, jA11);
        }
    }

    @Override // p000X.InterfaceC56084RvZ
    public void Bhf() {
        C115545c3 c115545c3 = this.A0c;
        AbstractC93754aD.A1K(this.A13, this.A17);
        C273418w.A0G(c115545c3.A0b);
    }

    @Override // p000X.InterfaceC56021RuR
    public void Bhk(C53860QhX c53860QhX) throws NumberFormatException {
        C167327sI c167327sI = this.A0d;
        String strA02 = A02(c167327sI);
        String str = this.A08.A0u;
        EnumC51121OkR enumC51121OkR = c53860QhX.A01;
        String strName = enumC51121OkR.name();
        EnumC51000OiK enumC51000OiK = c53860QhX.A00;
        String strName2 = enumC51000OiK.name();
        String str2 = c53860QhX.A02;
        C18960nH.A0O("FbGrootLoggingImpl", "WARNING: playerId [%s] for vid %s: errorDomain=%s, errorCode=%s, errorMessage=%s, proxyStatus=%s", strA02, str, strName, strName2, str2, c53860QhX.A03);
        C115545c3 c115545c3 = this.A0c;
        String str3 = this.A08.A0u;
        C24750yX.A0B(str2);
        c115545c3.A0q(c167327sI.B6J(), c167327sI.BNR(), enumC51000OiK, enumC51121OkR, str3, str2, A02(c167327sI), c167327sI.A19(), AbstractC132046Ji.A01(this.A19), c167327sI.Ahp(), c167327sI.A12(), c167327sI.A11());
        if (this.A0x) {
            A06((QX1) C273418w.A0D(this.A0Z), this.A08.A0u, AbstractC10760Rg.A0Z("video_player_warning_", str2));
        }
    }

    @Override // p000X.InterfaceC56021RuR
    public void CwO(String str) {
        this.A0N = str;
    }

    @Override // p000X.InterfaceC56021RuR
    public void D6D(String str) {
        this.A0P = str;
    }
}
