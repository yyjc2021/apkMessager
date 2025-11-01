package p000X;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "")
/* renamed from: X.OjQ */
/* loaded from: classes10.dex */
public final class C51063OjQ implements InterfaceC56173RxD, InterfaceC165417nv {
    public static final AtomicInteger A0x = new AtomicInteger();
    public long A00;
    public C6I3 A01;
    public EnumC105054wK A02;
    public C188798v6 A03;
    public PlayerOrigin A04;
    public VideoPlayerParams A05;
    public C51073Oja A06;
    public AbstractC51089Ojq A07;
    public C118835ih A08;
    public List A09;
    public List A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public int A0E;
    public Bitmap A0F;
    public InterfaceC12540aG A0G;
    public C6I4 A0H;
    public C6JO A0I;
    public EnumC105054wK A0J;
    public C51065OjS A0K;
    public C6JZ A0L;
    public C50914Ogu A0M;
    public final Context A0N;
    public final C1CI A0O;
    public final C273418w A0P;
    public final C103434sb A0Q;
    public final InterfaceC56019RuP A0R;
    public final C51068OjV A0S;
    public final HeroPlayerSetting A0T;
    public final C6G0 A0U;
    public final AtomicInteger A0V;
    public final AtomicReference A0W;
    public final AtomicReference A0X;
    public final int A0Y;
    public final Handler A0Z;
    public final Looper A0a;
    public final Looper A0b;
    public final FbUserSession A0c;
    public final C0Js A0d;
    public final C0M4 A0e;
    public final C0M4 A0f;
    public final C0M4 A0g;
    public final InterfaceC90164Io A0h;
    public final C6JG A0i;
    public final C52R A0j;
    public final C6JJ A0k;
    public final C115545c3 A0l;
    public final C51064OjR A0m;
    public final C115635cD A0n;
    public final C6JN A0o;
    public volatile int A0p;
    public volatile int A0q;
    public volatile long A0r;
    public volatile Surface A0s;
    public volatile Surface A0t;
    public volatile C51016Oia A0u;
    public volatile boolean A0v;
    public volatile boolean A0w;

    public C51063OjQ(Context context, Looper looper, Looper looper2, InterfaceC12540aG interfaceC12540aG, FbUserSession fbUserSession, C1CI c1ci, C0Js c0Js, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C103434sb c103434sb, C6JG c6jg, C6JO c6jo, C52R c52r, C6JJ c6jj, InterfaceC56019RuP interfaceC56019RuP, C115545c3 c115545c3, C115635cD c115635cD, C6JN c6jn, HeroPlayerSetting heroPlayerSetting, C6G0 c6g0, InterfaceC12750aj interfaceC12750aj) {
        AbstractC93754aD.A1M(looper, looper2);
        AbstractC165617oR.A1W(c0Js, 9, c1ci);
        AbstractC22360AkL.A1R(c103434sb, c6jg);
        C24750yX.A0G(heroPlayerSetting, 15);
        C24750yX.A0G(c52r, 18);
        C24750yX.A0G(c6jj, 19);
        C24750yX.A0G(interfaceC12540aG, 21);
        C24750yX.A0G(interfaceC12750aj, 22);
        this.A0m = new C51064OjR(this);
        this.A0V = AbstractC50863Ofy.A18(1);
        this.A0X = AbstractC50863Ofy.A19("Unset");
        this.A0W = AbstractC50863Ofy.A19("Unset");
        this.A04 = PlayerOrigin.A0m;
        this.A01 = C6I3.A0N;
        this.A02 = EnumC105054wK.A2g;
        this.A0J = EnumC105054wK.A2f;
        this.A0H = C6I4.A05;
        this.A05 = new VideoPlayerParams(new C6J1());
        this.A09 = AbstractC50863Ofy.A16();
        this.A0q = -1;
        this.A00 = -1L;
        this.A0P = C273518x.A00(66151);
        C02M.A05("FbHeroPlayer.ctor", -455962654);
        try {
            this.A0n = c115635cD;
            this.A0c = fbUserSession;
            this.A0o = c6jn;
            this.A0E = A0x.incrementAndGet();
            this.A0b = looper;
            this.A0a = looper2;
            this.A0Z = new Handler(looper2);
            this.A0Q = c103434sb;
            this.A0i = c6jg;
            this.A0T = heroPlayerSetting;
            this.A0K = new C51065OjS(this, null);
            this.A0G = interfaceC12540aG;
            this.A0I = c6jo;
            A03();
            this.A0R = interfaceC56019RuP;
            this.A0l = c115545c3;
            this.A0d = c0Js;
            this.A0g = c0m4;
            this.A0U = c6g0;
            this.A0O = c1ci;
            this.A03 = null;
            this.A05 = new VideoPlayerParams(new C6J1());
            this.A0e = c0m42;
            this.A0f = c0m43;
            this.A0S = new C51068OjV(context, c1ci);
            this.A0j = c52r;
            this.A0Y = C0CS.A00(context, 300.0f);
            this.A0h = C1CO.A08();
            this.A0B = interfaceC12750aj.get() == TriState.YES;
            this.A0D = false;
            this.A0k = c6jj;
            this.A0N = context;
            C02M.A00(-1031488200);
        } catch (Throwable th) {
            C02M.A00(-457189256);
            throw th;
        }
    }

    private final int A00(int i) {
        if (i == -1) {
            return -1;
        }
        if (this.A05.A1a || this.A0D) {
            C118835ih c118835ih = this.A08;
            if (c118835ih == null) {
                AbstractC50863Ofy.A1B();
                throw C0RU.createAndThrow();
            }
            i += (int) c118835ih.A0F();
            List<C200059d8> list = this.A0A;
            if (list != null) {
                for (C200059d8 c200059d8 : list) {
                    long j = i;
                    long j2 = c200059d8.A01;
                    if (j < j2) {
                        break;
                    }
                    i += (int) (c200059d8.A00 - j2);
                }
            }
        }
        if (i >= 0) {
            return i;
        }
        C18960nH.A0O("FbHeroPlayer", AbstractC165597oP.A00(721), Integer.valueOf(i));
        C6G0 c6g0 = this.A0U;
        String strA0Z = AbstractC10760Rg.A0Z("FbHeroPlayer", "_seekTo");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC165597oP.A00(720));
        sbA0k.append(i);
        sbA0k.append(" videoId=");
        String str = this.A05.A0u;
        sbA0k.append(str);
        sbA0k.append(", PlayerOrigin=");
        sbA0k.append(this.A04.A00);
        sbA0k.append(", playerType=");
        c6g0.A05(strA0Z, AnonymousClass001.A0e(this.A01.value, sbA0k), str);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C131986Jb A01(VideoPlayerParams videoPlayerParams) {
        VideoDataSource videoDataSource;
        EnumC52194Pfb enumC52194Pfb;
        String str;
        C2R7 c2r7;
        String strA02;
        String str2;
        Uri uri;
        if (videoPlayerParams == null || (videoDataSource = videoPlayerParams.A0a) == null) {
            return null;
        }
        String str3 = videoDataSource.A0B;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C51072OjZ c51072OjZ = (C51072OjZ) this.A0e.get();
        String str4 = videoPlayerParams.A0u;
        if (c51072OjZ.A07(str4)) {
            if (!c51072OjZ.A08(str4)) {
                C24750yX.A0G(str4, 0);
                QL0 ql0A06 = c51072OjZ.A06(str4);
                if (ql0A06 == null || ql0A06.A09 != EnumC52194Pfb.A04 || C51072OjZ.A00(c51072OjZ, ql0A06) >= 0) {
                    C51106OkC c51106OkC = (C51106OkC) this.A0f.get();
                    C24750yX.A0G(this.A0c, 0);
                    try {
                        Integer num = C0RG.A03;
                        String strA0T = null;
                        int i = 0;
                        C51072OjZ c51072OjZ2 = c51106OkC.A02;
                        QL0 ql0A062 = c51072OjZ2.A06(str4);
                        boolean z = c51072OjZ2.A05;
                        SQLiteDatabase sQLiteDatabase = z;
                        if (!z) {
                            ListenableFuture listenableFuture = c51072OjZ2.A02;
                            if (listenableFuture == null) {
                                throw AnonymousClass001.A0O();
                            }
                            try {
                                C51072OjZ.A01(c51072OjZ2);
                                sQLiteDatabase = listenableFuture;
                            } catch (Exception e) {
                                C18960nH.A0Q(C51072OjZ.A09, e, "Exception initializing db");
                                throw new IllegalStateException(e);
                            }
                        }
                        try {
                            try {
                                SQLiteDatabase sQLiteDatabase2 = c51072OjZ2.get();
                                C24750yX.A0C(sQLiteDatabase2);
                                AbstractC058503g.A01(sQLiteDatabase2, -918952850);
                                boolean z2 = false;
                                try {
                                    Cursor cursorQuery = sQLiteDatabase2.query("saved_videos_analytics", null, C51113OkJ.A01, new String[]{str4}, null, null, null, null);
                                    C24750yX.A0C(cursorQuery);
                                    try {
                                        if (cursorQuery.getCount() > 1) {
                                            throw C18N.A0k();
                                        }
                                        if (cursorQuery.getCount() == 1) {
                                            cursorQuery.moveToFirst();
                                            z2 = true;
                                            cursorQuery.getString(cursorQuery.getColumnIndex(TraceFieldType.VideoId));
                                            cursorQuery.getInt(cursorQuery.getColumnIndex("download_attempts"));
                                            cursorQuery.getLong(cursorQuery.getColumnIndex("download_start_time"));
                                            cursorQuery.getLong(cursorQuery.getColumnIndex("download_end_time"));
                                            cursorQuery.getInt(cursorQuery.getColumnIndex("view_count"));
                                            strA0T = AbstractC44811L6q.A0T(cursorQuery, "download_origin");
                                            i = cursorQuery.getInt(cursorQuery.getColumnIndex("watch_percentage"));
                                        }
                                        if (!cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                        sQLiteDatabase2.setTransactionSuccessful();
                                        AbstractC058503g.A03(sQLiteDatabase2, -570930998);
                                        try {
                                            c2r7 = new C2R7("offline_video_playback_blocked");
                                            NetworkInfo networkInfoA0B = c51106OkC.A01.A0B(null, false);
                                            if (networkInfoA0B != null) {
                                                c2r7.A0E(A02(C0RG.A00), str4);
                                                c2r7.A0D(A02(C0RG.A01), ql0A062 != null ? ql0A062.A06 : -1L);
                                                c2r7.A0D(A02(C0RG.A0C), ql0A062 != null ? ql0A062.A05 : -1L);
                                                if (ql0A062 != null && (uri = ql0A062.A08) != null) {
                                                    c2r7.A0E(A02(C0RG.A06), uri.getLastPathSegment());
                                                }
                                                c2r7.A0E(A02(C0RG.A0Y), z2 ? strA0T : null);
                                                c2r7.A0C(A02(C0RG.A0G), z2 ? i : -1);
                                                c2r7.A0C(A02(C0RG.A0N), (ql0A062 == null || (str2 = ql0A062.A0C) == null) ? 0 : str2.hashCode());
                                                c2r7.A0E(A02(C0RG.A15), networkInfoA0B.getTypeName());
                                                c2r7.A0E(A02(C0RG.A1G), networkInfoA0B.getSubtypeName());
                                                c2r7.A0E("pigeon_reserved_keyword_module", "OfflineVideoModule");
                                            }
                                            boolean z3 = false;
                                            if (ql0A062 == null) {
                                                strA02 = A02(num);
                                            } else {
                                                strA02 = A02(num);
                                                if (ql0A062.A09 == EnumC52194Pfb.A04) {
                                                    z3 = true;
                                                }
                                            }
                                            c2r7.A0G(strA02, z3);
                                            String strA022 = A02(C0RG.A0A);
                                            QL0 ql0 = (QL0) c51072OjZ2.A04.get(str4);
                                            c2r7.A0D(strA022, ql0 == null ? c51072OjZ2.A05 ? 0L : Long.MAX_VALUE : c51072OjZ2.A01.now() - ql0.A02);
                                        } catch (Exception unused) {
                                            c2r7 = null;
                                        }
                                        C35291fi c35291fi = c51106OkC.A00;
                                        if (C51582Ovo.A00 == null) {
                                            synchronized (C51582Ovo.class) {
                                                try {
                                                    if (C51582Ovo.A00 == null) {
                                                        C51582Ovo.A00 = new C51582Ovo(c35291fi);
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                        C51582Ovo.A00.A03(c2r7);
                                    } catch (Throwable th2) {
                                        if (cursorQuery.isClosed()) {
                                            throw th2;
                                        }
                                        cursorQuery.close();
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            } catch (Exception e2) {
                                C18960nH.A0H(C51072OjZ.A09, "Exception", e2);
                                throw e2;
                            }
                        } catch (Throwable th4) {
                            AbstractC058503g.A03(sQLiteDatabase, -1764130780);
                            throw th4;
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            C24750yX.A0G(str4, 0);
            if (c51072OjZ.A08(str4)) {
                QL0 ql0A063 = c51072OjZ.A06(str4);
                if (ql0A063 != null && (((enumC52194Pfb = ql0A063.A09) == EnumC52194Pfb.A04 || enumC52194Pfb == EnumC52194Pfb.A05) && (str = ql0A063.A0C) != null)) {
                    linkedHashMapA10.put(String.valueOf(ql0A063.A08), str);
                }
            } else {
                C18960nH.A0O(C51072OjZ.A09, "Video is not validated against server. Not played saved video %s", str4);
            }
            linkedHashMapA10.size();
            str3 = null;
        }
        Uri uri2 = videoDataSource.A07;
        Uri uri3 = videoDataSource.A05;
        boolean z4 = videoPlayerParams.A1a;
        long j = videoPlayerParams.A0S;
        long j2 = videoPlayerParams.A0T;
        int i2 = videoPlayerParams.A0E;
        boolean z5 = videoPlayerParams.A1Y;
        boolean z6 = videoPlayerParams.A1k;
        PlayerOrigin playerOrigin = this.A04;
        return C131986Jb.A00(uri2, uri3, str3, str4, playerOrigin.A00, playerOrigin.A01, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, videoPlayerParams.A0l, videoDataSource.A0C, linkedHashMapA10, i2, videoPlayerParams.A0C, videoPlayerParams.A0O, j, j2, z4, z5, z6, AnonymousClass001.A1S(videoPlayerParams.A0Z), videoPlayerParams.A1i, videoPlayerParams.A1c, videoPlayerParams.A1M, videoPlayerParams.A1U, videoPlayerParams.A1T, videoPlayerParams.A1O);
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 0:
                return TraceFieldType.VideoId;
            case 1:
                return "video_size";
            case 2:
                return "downloaded_size";
            case 3:
                return "download_session_id";
            case 4:
                return "download_origin";
            case 5:
                return "download_duration";
            case 6:
                return "download_attempts";
            case 7:
                return AbstractC76793hO.A00(146);
            case 8:
                return "connection_sub_type";
            case 9:
                return "offline_video_size";
            case 10:
                return "available_disk_size";
            case 11:
                return "saved_offline";
            case 12:
                return "disk_quota";
            case 13:
                return "offline_video_count";
            case 14:
                return "video_file_name";
            case 15:
                return "delete_reason";
            case 16:
                return "exception";
            case 17:
                return AbstractC44809L6o.A00(7);
            case 18:
                return "time_since_last_check";
            case 19:
                return "download_option_state";
            case 20:
                return "download_type";
            case 21:
                return "player_origin";
            case 22:
                return "pending_download_count";
            default:
                return "video_watch_percentage";
        }
    }

    private final void A03() {
        C115635cD c115635cD = this.A0n;
        C6JN c6jn = this.A0o;
        Looper looper = this.A0b;
        Handler handler = this.A0Z;
        C51065OjS c51065OjS = this.A0K;
        if (c51065OjS == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HeroPlayerSetting heroPlayerSetting = this.A0T;
        if (heroPlayerSetting == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C6JO c6jo = this.A0I;
        if (c6jo == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C24750yX.A0J(looper, handler);
        AtomicLong atomicLong = C118835ih.A0h;
        C118835ih c118835ih = new C118835ih(handler, looper, c6jo, AbstractC51066OjT.A00(), c51065OjS, c115635cD, c6jn, heroPlayerSetting, AnonymousClass001.A0x());
        this.A08 = c118835ih;
        C115415bo c115415bo = heroPlayerSetting.loggerSDKConfig;
        if (c115415bo == null || !c115415bo.mEnabledForFbHeroPlayer) {
            return;
        }
        String str = "heroPlayer";
        C51067OjU c51067OjU = new C51067OjU(c118835ih, heroPlayerSetting.gen.use_groot_player_id_as_player_instance_id ? Long.valueOf(AbstractC165607oQ.A06(this)) : null);
        C115415bo c115415bo2 = heroPlayerSetting.loggerSDKConfig;
        C24750yX.A0B(c115415bo2);
        C6JS c6js = new C6JS(null, c115415bo2);
        InterfaceC12540aG interfaceC12540aG = this.A0G;
        if (interfaceC12540aG == null) {
            str = "logger";
        } else {
            C115415bo c115415bo3 = heroPlayerSetting.loggerSDKConfig;
            C24750yX.A0B(c115415bo3);
            C50914Ogu c50914Ogu = new C50914Ogu(interfaceC12540aG, null, c51067OjU, c6js, null, c115415bo3, (FbDspCorrelationManagerImpl) C273418w.A0D(this.A0P));
            this.A0M = c50914Ogu;
            C118835ih c118835ih2 = this.A08;
            if (c118835ih2 != null) {
                c118835ih2.A0P(c50914Ogu);
                C50914Ogu c50914Ogu2 = this.A0M;
                if (c50914Ogu2 == null) {
                    return;
                }
                C118835ih c118835ih3 = this.A08;
                if (c118835ih3 != null) {
                    c118835ih3.A0I.A00.add(c50914Ogu2);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0065 A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:56:0x0008, B:58:0x000d, B:59:0x0018, B:62:0x0023, B:64:0x0027, B:66:0x002d, B:68:0x0037, B:70:0x003b, B:71:0x003d, B:73:0x0041, B:75:0x0047, B:76:0x004d, B:78:0x005c, B:80:0x0060, B:81:0x0062, B:100:0x00a6, B:101:0x00ad, B:82:0x0065, B:84:0x006b, B:85:0x006d, B:87:0x0087, B:89:0x008b, B:96:0x0097, B:97:0x009b), top: B:105:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x006b A[Catch: all -> 0x00ae, TryCatch #0 {all -> 0x00ae, blocks: (B:56:0x0008, B:58:0x000d, B:59:0x0018, B:62:0x0023, B:64:0x0027, B:66:0x002d, B:68:0x0037, B:70:0x003b, B:71:0x003d, B:73:0x0041, B:75:0x0047, B:76:0x004d, B:78:0x005c, B:80:0x0060, B:81:0x0062, B:100:0x00a6, B:101:0x00ad, B:82:0x0065, B:84:0x006b, B:85:0x006d, B:87:0x0087, B:89:0x008b, B:96:0x0097, B:97:0x009b), top: B:105:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(EnumC105054wK enumC105054wK, C51063OjQ c51063OjQ, int i) {
        C51073Oja c51073Oja;
        C118835ih c118835ih;
        AbstractC51089Ojq abstractC51089Ojq;
        C02M.A05("FbHeroPlayer.playInternal", -2088623832);
        try {
            if (c51063OjQ.A0B) {
                A08(c51063OjQ, Integer.valueOf(i));
            }
            c51063OjQ.A0v = true;
            if (!c51063OjQ.DE8() || (abstractC51089Ojq = c51063OjQ.A07) == null || !C18O.A1Y(Boolean.valueOf(AnonymousClass001.A1S(abstractC51089Ojq.A00)), true)) {
                c51063OjQ.A0J = enumC105054wK;
                c51073Oja = c51063OjQ.A06;
                if (c51073Oja != null) {
                    c51073Oja.A0o = enumC105054wK;
                }
                RunnableC51092Ojt runnableC51092Ojt = new RunnableC51092Ojt(enumC105054wK, c51063OjQ);
                C1CI c1ci = c51063OjQ.A0O;
                C24750yX.A0G(c1ci, 1);
                c1ci.A04(runnableC51092Ojt);
                c51063OjQ.A0S.A01(c51063OjQ.A05);
                if (A09(c51063OjQ) || c51063OjQ.A0s != null) {
                    c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                        if (i != -1) {
                            i = c51063OjQ.A00(i);
                        }
                        c118835ih.A0N(i);
                    }
                }
                C02M.A00(1405556396);
                return;
            }
            AbstractC51089Ojq abstractC51089Ojq2 = c51063OjQ.A07;
            if ((abstractC51089Ojq2 != null ? abstractC51089Ojq2.A00 : null) != c51063OjQ.A0t) {
                AbstractC51089Ojq abstractC51089Ojq3 = c51063OjQ.A07;
                A06(c51063OjQ, "playInternal invoking HeroPlayer.setSurface Surface %s", String.valueOf(abstractC51089Ojq3 != null ? AbstractC18990nK.A00(abstractC51089Ojq3.A00) : null));
                C118835ih c118835ih2 = c51063OjQ.A08;
                if (c118835ih2 != null) {
                    AbstractC51089Ojq abstractC51089Ojq4 = c51063OjQ.A07;
                    c118835ih2.A0O(abstractC51089Ojq4 != null ? abstractC51089Ojq4.A00 : null);
                    c51063OjQ.A0J = enumC105054wK;
                    c51073Oja = c51063OjQ.A06;
                    if (c51073Oja != null) {
                    }
                    RunnableC51092Ojt runnableC51092Ojt2 = new RunnableC51092Ojt(enumC105054wK, c51063OjQ);
                    C1CI c1ci2 = c51063OjQ.A0O;
                    C24750yX.A0G(c1ci2, 1);
                    c1ci2.A04(runnableC51092Ojt2);
                    c51063OjQ.A0S.A01(c51063OjQ.A05);
                    if (A09(c51063OjQ)) {
                    }
                    c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                    }
                }
            }
            C24750yX.A0O("heroPlayer");
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-1285661965);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C51063OjQ c51063OjQ) {
        C118835ih c118835ih;
        C118835ih c118835ih2 = c51063OjQ.A08;
        if (c118835ih2 != null) {
            c118835ih2.A0K();
            C6JZ c6jz = c51063OjQ.A0L;
            if (c6jz != null) {
                C50914Ogu c50914Ogu = c6jz.A00;
                if (c50914Ogu != null) {
                    String strA02 = c50914Ogu.A07;
                    if (strA02 == null) {
                        strA02 = C50914Ogu.A02(c50914Ogu);
                    }
                    C50915Ogv c50915Ogv = c50914Ogu.A0D;
                    C50915Ogv.A00(EnumC51012OiW.A0G, c50915Ogv, strA02);
                    C50915Ogv.A01(c50915Ogv, strA02);
                    c50914Ogu.A07 = null;
                    C50974Ohu c50974OhuA00 = c50914Ogu.A0C.A00(c50914Ogu.A02, strA02);
                    if (c50974OhuA00 != null) {
                        C6JP c6jpBDK = c50914Ogu.A0B.BDK();
                        C115415bo c115415bo = c50914Ogu.A0E;
                        if (c115415bo.gen.enable_dropped_frames_metadata && c6jpBDK != null) {
                            C50914Ogu.A05(c50914Ogu);
                            c50914Ogu.A0K(C7V9.A00(c6jpBDK));
                        }
                        C50974Ohu.A03(c50974OhuA00, c115415bo.mEnableResetEvent ? "reset" : "requested_pause", strA02, r7.Ahp(), c50914Ogu.A01, SystemClock.elapsedRealtime(), false);
                        c50974OhuA00.A04();
                    }
                }
                c6jz.A00 = null;
            }
            C50914Ogu c50914Ogu2 = c51063OjQ.A0M;
            if (c50914Ogu2 == null) {
                c118835ih = c51063OjQ.A08;
                if (c118835ih != null) {
                    c118835ih.A0P(null);
                    return;
                }
            } else {
                C118835ih c118835ih3 = c51063OjQ.A08;
                if (c118835ih3 != null) {
                    c118835ih3.A0I.A00.remove(c50914Ogu2);
                    c118835ih = c51063OjQ.A08;
                    if (c118835ih != null) {
                    }
                }
            }
        }
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    public static final void A06(C51063OjQ c51063OjQ, String str, Object... objArr) {
        if (c51063OjQ.A0B) {
            Integer numValueOf = Integer.valueOf(c51063OjQ.hashCode());
            C118835ih c118835ih = c51063OjQ.A08;
            if (c118835ih != null) {
                Integer numValueOf2 = Integer.valueOf(c118835ih.hashCode());
                C118835ih c118835ih2 = c51063OjQ.A08;
                if (c118835ih2 != null) {
                    C18960nH.A0O("FbHeroPlayer", "fbhero[%x] hero[%d], playerId[%d], inst[%d], ginst[%d], videoId[%s], playerType[%s]: %s", numValueOf, numValueOf2, Long.valueOf(c118835ih2.A0W), Integer.valueOf(c51063OjQ.A0E), Integer.valueOf(A0x.get()), c51063OjQ.A05.A0u, c51063OjQ.A01.value, StringFormatUtil.formatStrLocaleSafe(str, Arrays.copyOf(objArr, objArr.length)));
                    return;
                }
            }
            C24750yX.A0O("heroPlayer");
            throw C0RU.createAndThrow();
        }
    }

    public static final void A07(C51063OjQ c51063OjQ, boolean z) {
        C51073Oja c51073Oja = c51063OjQ.A06;
        if (c51073Oja != null) {
            c51073Oja.A08();
        }
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        c118835ih.A0U(null);
        if (c51063OjQ.A0v && z) {
            if (c51063OjQ.A0O.A0A()) {
                AbstractC51089Ojq abstractC51089Ojq = c51063OjQ.A07;
                if (abstractC51089Ojq != null && AbstractC22359AkK.A1Y(Boolean.valueOf(AnonymousClass001.A1S(abstractC51089Ojq.A00)))) {
                    InterfaceC56019RuP interfaceC56019RuP = c51063OjQ.A0R;
                    interfaceC56019RuP.Boz();
                    c51063OjQ.Cmn();
                    int i = c51063OjQ.A0Y;
                    int iA03 = abstractC51089Ojq.A03();
                    int iA02 = abstractC51089Ojq.A02();
                    Matrix matrix = AbstractC53309QBq.A00;
                    double dMin = Math.min(i / Math.max(iA03, iA02), 1.0d);
                    Bitmap bitmapA04 = abstractC51089Ojq.A04(dMin, dMin);
                    c51063OjQ.A0F = bitmapA04;
                    interfaceC56019RuP.CJV(bitmapA04);
                }
            } else {
                c51063OjQ.A0U.A05("FbHeroPlayer", "pauseInternal should take a paused bitmap but not on UI thread", c51063OjQ.A05.A0u);
            }
        }
        C51073Oja c51073Oja2 = c51063OjQ.A06;
        if (c51063OjQ.A0v && c51073Oja2 != null) {
            c51063OjQ.A0v = false;
            c51063OjQ.A0R.Bok(c51073Oja2.A0n, -1);
        }
        c51063OjQ.A0v = false;
    }

    public static final void A08(C51063OjQ c51063OjQ, Object... objArr) {
        c51063OjQ.hashCode();
        C118835ih c118835ih = c51063OjQ.A08;
        if (c118835ih != null) {
            c118835ih.hashCode();
            if (c51063OjQ.A08 != null) {
                Arrays.copyOf(objArr, objArr.length);
                return;
            }
        }
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    public static final boolean A09(C51063OjQ c51063OjQ) {
        if (C6I3.A0K == c51063OjQ.A01 || C24750yX.areEqual(EnumC131616Hn.A0d.toString(), c51063OjQ.A04.A00)) {
            return true;
        }
        return C24750yX.areEqual(EnumC131616Hn.A1J.toString(), c51063OjQ.A04.A00) && C18N.A1X(C103434sb.A01(c51063OjQ.A0Q), 2342154604066377146L);
    }

    public final float A0A() {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        if (c118835ih.A0W()) {
            return AbstractC50864Ofz.A0d(c118835ih).A00;
        }
        return 1.0f;
    }

    public final String A0B() {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        C132016Je c132016Je = c118835ih.A0H.A07;
        if (c132016Je != null) {
            return c132016Je.A0Z;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:375:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0368 A[Catch: all -> 0x05b8, TryCatch #1 {all -> 0x05b8, blocks: (B:417:0x0308, B:419:0x034e, B:421:0x0358, B:422:0x035a, B:424:0x0368, B:425:0x036c, B:427:0x0384, B:431:0x0392, B:433:0x039d), top: B:541:0x0308 }] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0425 A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0462 A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0466 A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x046b A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x04a9 A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x04b7 A[Catch: all -> 0x05ca, TryCatch #4 {all -> 0x05ca, blocks: (B:281:0x001b, B:293:0x005e, B:295:0x0107, B:297:0x010b, B:532:0x05c5, B:533:0x05c9, B:298:0x0113, B:300:0x0117, B:301:0x0124, B:303:0x0128, B:304:0x0135, B:306:0x0139, B:308:0x013d, B:309:0x0145, B:311:0x0149, B:312:0x0153, B:314:0x0165, B:318:0x0171, B:319:0x0173, B:321:0x017f, B:323:0x0192, B:324:0x0197, B:325:0x019c, B:327:0x01a2, B:329:0x01a6, B:331:0x01aa, B:333:0x01ae, B:461:0x0470, B:335:0x01b4, B:337:0x01b8, B:339:0x01bc, B:341:0x01c0, B:350:0x01de, B:352:0x01f2, B:354:0x01f6, B:355:0x01fa, B:357:0x0202, B:359:0x0206, B:361:0x0214, B:366:0x021c, B:368:0x0222, B:370:0x0231, B:372:0x0237, B:374:0x0246, B:378:0x0251, B:381:0x0262, B:383:0x026e, B:385:0x027a, B:387:0x028a, B:391:0x02b1, B:399:0x02c1, B:401:0x02cd, B:409:0x02e8, B:411:0x02ec, B:413:0x02f6, B:416:0x0300, B:434:0x041e, B:436:0x0425, B:438:0x042b, B:440:0x0430, B:441:0x0435, B:444:0x043d, B:446:0x0443, B:448:0x0447, B:450:0x044d, B:451:0x044f, B:454:0x0459, B:456:0x0460, B:455:0x045d, B:457:0x0462, B:459:0x0466, B:460:0x046b, B:531:0x05c1, B:389:0x029a, B:343:0x01c6, B:345:0x01ca, B:347:0x01ce, B:463:0x0498, B:465:0x04a0, B:466:0x04a5, B:468:0x04a9, B:469:0x04b3, B:471:0x04b7, B:473:0x04bd, B:474:0x04c1, B:475:0x04c8, B:478:0x04cf, B:479:0x04d0, B:518:0x059e, B:524:0x05b1, B:477:0x04cb), top: B:547:0x001b, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x02ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC56173RxD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AC0(VideoPlayerParams videoPlayerParams, C51071OjY c51071OjY) {
        int i;
        C6JZ c6jz;
        Surface surface;
        AbstractC51089Ojq abstractC51089Ojq;
        AbstractC51089Ojq abstractC51089Ojq2;
        long jA00;
        C50914Ogu c50914Ogu;
        C6JZ c6jz2;
        boolean z;
        ImmutableMap immutableMap;
        int i2;
        String str;
        EnumC115975cr enumC115975cr;
        int i3;
        C103414sZ c103414sZ;
        AudioFocusLossSettings audioFocusLossSettings;
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        ArrayList arrayListA0t3;
        boolean z2;
        Float f;
        boolean z3;
        boolean zA1X;
        int iA00;
        boolean zEquals;
        int i4;
        boolean z4;
        String strA0e;
        int i5;
        int i6;
        boolean z5;
        ImmutableMap immutableMap2;
        Float fValueOf;
        AbstractC51089Ojq abstractC51089Ojq3;
        C118835ih c118835ih;
        C51016Oia c51016Oia;
        String str2;
        String str3;
        VideoDataSource videoDataSource;
        String str4;
        AbstractC51089Ojq abstractC51089Ojq4;
        String str5 = videoPlayerParams.A0u;
        A06(this, "bindVideoSources: %s", str5);
        C02M.A05("FbHeroPlayer.bindVideoSources", -1930816157);
        try {
            C02M.A05("FbHeroPlayer.releaseInternal", 2029437913);
            try {
                C51073Oja c51073Oja = this.A06;
                if (c51073Oja != null) {
                    c51073Oja.A08();
                    C51073Oja.A03(c51073Oja);
                    c51073Oja.A0q = true;
                    if (isPlaying() || BaE()) {
                        if (this.A0B) {
                            A08(this, new Object[0]);
                        }
                        C51073Oja.A06(c51073Oja, new RunnableC54784RNc(c51073Oja));
                    }
                }
                this.A0v = false;
                A05(this);
                this.A0C = false;
                this.A0q = -1;
                this.A0A = null;
                this.A0u = null;
                C02M.A00(355710907);
                this.A09 = AnonymousClass001.A0t();
                int i7 = videoPlayerParams.A0O;
                this.A0q = i7;
                C131986Jb c131986JbA01 = A01(videoPlayerParams);
                this.A03 = new C188798v6(i7);
                C115545c3 c115545c3 = this.A0l;
                FbUserSession fbUserSession = this.A0c;
                Integer num = C0RG.A00;
                C0Js c0Js = this.A0d;
                C0M4 c0m4 = this.A0g;
                C6G0 c6g0 = this.A0U;
                Looper looper = this.A0a;
                C103434sb c103434sb = this.A0Q;
                HeroPlayerSetting heroPlayerSetting = this.A0T;
                C0M4 c0m42 = this.A0e;
                C6JJ c6jj = this.A0k;
                C52R c52r = this.A0j;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A0h;
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36314287790170361L);
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36314287790235898L);
                boolean z6 = heroPlayerSetting.enableDebugLogs;
                C24750yX.A0H(c115545c3, 0, fbUserSession);
                AbstractC22363AkO.A0u(3, num, c0Js, c0m4, c6g0);
                C24750yX.A0G(looper, 7);
                C24750yX.A0G(c103434sb, 9);
                AbstractC165617oR.A1W(c0m42, 11, c6jj);
                C24750yX.A0G(c52r, 13);
                C51073Oja c51073Oja2 = new C51073Oja(looper, fbUserSession, c0Js, c0m4, c0m42, c103434sb, c52r, c6jj, videoPlayerParams, c115545c3, this, heroPlayerSetting, c6g0, num, zAc4, zAc42, z6);
                this.A06 = c51073Oja2;
                PlayerOrigin playerOrigin = this.A04;
                C24750yX.A0G(playerOrigin, 0);
                C51073Oja.A06(c51073Oja2, new RunnableC51075Ojc(playerOrigin, c51073Oja2));
                C51073Oja c51073Oja3 = this.A06;
                if (c51073Oja3 != null) {
                    C6I3 c6i3 = this.A01;
                    if (c6i3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C51073Oja.A06(c51073Oja3, new RunnableC51076Ojd(c6i3, c51073Oja3));
                }
                C51073Oja c51073Oja4 = this.A06;
                if (c51073Oja4 != null) {
                    EnumC105054wK enumC105054wK = this.A02;
                    C24750yX.A0G(enumC105054wK, 0);
                    C51073Oja.A06(c51073Oja4, new RunnableC51077Oje(enumC105054wK, c51073Oja4));
                }
                C51073Oja c51073Oja5 = this.A06;
                if (c51073Oja5 != null) {
                    C6I4 c6i4 = this.A0H;
                    C24750yX.A0G(c6i4, 0);
                    C51073Oja.A06(c51073Oja5, new RunnableC51078Ojf(c6i4, c51073Oja5));
                }
                C51073Oja c51073Oja6 = this.A06;
                if (c51073Oja6 != null && (abstractC51089Ojq4 = this.A07) != null) {
                    C51073Oja.A06(c51073Oja6, new RunnableC51079Ojg(c51073Oja6, abstractC51089Ojq4));
                }
                C51073Oja c51073Oja7 = this.A06;
                if (c51073Oja7 != null) {
                    C51073Oja.A06(c51073Oja7, new RunnableC51080Ojh(c51073Oja7, videoPlayerParams.A0L));
                }
                this.A0K = new C51065OjS(this, this.A06);
                A03();
                if (Bbb()) {
                    PlayerOrigin playerOrigin2 = this.A04;
                    c103434sb.A0J.get();
                    if (C24750yX.areEqual(playerOrigin2 != null ? playerOrigin2.A00 : null, EnumC131616Hn.A0d.toString())) {
                        A06(this, "bindVideoSources() invoking HeroPlayer.setSurface Surface %s", AbstractC18990nK.A00(this.A0s));
                        C118835ih c118835ih2 = this.A08;
                        if (c118835ih2 == null) {
                            AbstractC50863Ofy.A1B();
                            throw C0RU.createAndThrow();
                        }
                        c118835ih2.A0O(this.A0s);
                    }
                }
                this.A05 = videoPlayerParams;
                if (!videoPlayerParams.A1M && (videoDataSource = videoPlayerParams.A0a) != null && (videoDataSource.A07 != null || ((str4 = videoDataSource.A0B) != null && str4.length() != 0))) {
                    c6g0.A05(AbstractC10760Rg.A0Z("FbHeroPlayer", "_bindVideoSources"), AbstractC10760Rg.A13("video with a null Uri for videoId=", str5, ", PlayerOrigin=", this.A04.A00, ", playerType=", this.A01.value), str5);
                }
                VideoDataSource videoDataSource2 = videoPlayerParams.A0a;
                if (videoDataSource2 == null || (videoDataSource2.A07 == null && ((str3 = videoDataSource2.A0B) == null || str3.length() == 0))) {
                    c6jz = this.A0L;
                    if (c6jz != null && this.A0M != null) {
                        InterfaceC55968RtR interfaceC55968RtR = c6jz.A01;
                        jA00 = C7AL.A00(str5, false);
                        if (jA00 == -1 && str5 != null && heroPlayerSetting.gen.enable_video_id_hash_code_fallback_in_parsing) {
                            jA00 = str5.hashCode();
                        }
                        c50914Ogu = this.A0M;
                        if (c50914Ogu != null) {
                            c50914Ogu.A0L(null, interfaceC55968RtR, jA00, videoPlayerParams.A1i);
                        }
                        c6jz2 = this.A0L;
                        if (c6jz2 != null) {
                            C50914Ogu c50914Ogu2 = this.A0M;
                            c6jz2.A00 = c50914Ogu2;
                            if (c50914Ogu2 != null) {
                                c50914Ogu2.A03 = c6jz2.A01;
                            }
                        }
                    }
                    this.A0V.set(1);
                    this.A0C = true;
                    synchronized (this) {
                        try {
                            this.A0r = 0L;
                            this.A0p = 0;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C02M.A05("FbHeroPlayer.tryPushSurface", 107123183);
                    try {
                        if (C18N.A1X(C103434sb.A01(c103434sb), 36311629207965201L)) {
                            AbstractC51089Ojq abstractC51089Ojq5 = this.A07;
                            surface = (abstractC51089Ojq5 == null || !C18O.A1Y(Boolean.valueOf(AnonymousClass001.A1S(abstractC51089Ojq5.A00)), true) || (abstractC51089Ojq2 = this.A07) == null) ? null : abstractC51089Ojq2.A00;
                        } else {
                            surface = this.A0s;
                        }
                        if (DE8() && surface != null && surface != this.A0t) {
                            AbstractC51089Ojq abstractC51089Ojq6 = this.A07;
                            if (abstractC51089Ojq6 != null && C18O.A1Y(Boolean.valueOf(AnonymousClass001.A1S(abstractC51089Ojq6.A00)), true) && ((abstractC51089Ojq = this.A07) == null || abstractC51089Ojq.A00 != surface)) {
                                String strA0Z = AbstractC10760Rg.A0Z("FbHeroPlayer", "_tryPushSurface");
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("surfaceAvailable is not the same as mVideoSurfaceTarget.getVideoSurface() for videoId=");
                                sbA0k.append(this.A05.A0u);
                                sbA0k.append(", PlayerOrigin=");
                                sbA0k.append(this.A04.A00);
                                sbA0k.append(", playerType=");
                                sbA0k.append(this.A01.value);
                                sbA0k.append(", surfaceAvailable=");
                                sbA0k.append(surface);
                                sbA0k.append(", mVideoSurfaceTarget.getVideoSurface()=");
                                AbstractC51089Ojq abstractC51089Ojq7 = this.A07;
                                c6g0.A05(strA0Z, AnonymousClass001.A0b(abstractC51089Ojq7 != null ? abstractC51089Ojq7.A00 : null, sbA0k), this.A05.A0u);
                            }
                            A06(this, "tryPushSurface() invoking HeroPlayer.setSurface Surface %s", AbstractC165617oR.A0v(surface));
                            C118835ih c118835ih3 = this.A08;
                            if (c118835ih3 == null) {
                                AbstractC50863Ofy.A1B();
                                throw C0RU.createAndThrow();
                            }
                            c118835ih3.A0O(surface);
                        }
                        C02M.A00(1002259514);
                        C02M.A00(505287415);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        i = 1501116003;
                    }
                } else {
                    ((C1070450z) c103434sb.A0J.get()).A02();
                    PlayerOrigin playerOrigin3 = this.A04;
                    C6I3 c6i32 = this.A01;
                    boolean z7 = videoPlayerParams.A1a;
                    boolean z8 = false;
                    if (!z7) {
                        String str6 = playerOrigin3.A01;
                        if (!"living_room".equals(str6 != null ? C24750yX.A04(str6) : null) && c103434sb.A0X && C24750yX.areEqual(EnumC131616Hn.A26.toString(), playerOrigin3.A00) && c6i32 == C6I3.A0K) {
                            z8 = true;
                        }
                    }
                    PlayerOrigin playerOrigin4 = this.A04;
                    if (c103434sb.A0Y) {
                        boolean z9 = AbstractC18140lj.A0c(EnumC131616Hn.A1q.toString(), playerOrigin4.A01, true);
                        PlayerOrigin playerOrigin5 = this.A04;
                        if (c103434sb.A0Z) {
                            boolean z10 = AbstractC18140lj.A0c(EnumC131616Hn.A1r.toString(), playerOrigin5.A01, true);
                            String str7 = this.A04.A01;
                            if (z7 || ((C18N.A1X(C103434sb.A01(c103434sb), 36311646385409595L) && str7 != null && "living_room".equals(C24750yX.A04(str7))) || "fb_stories".equals(this.A04.A00) || (((C24750yX.areEqual(EnumC131616Hn.A1E.toString(), this.A04.A00) || C24750yX.areEqual(EnumC131616Hn.A1J.toString(), this.A04.A00)) && AbstractC18130li.A0V(C18O.A0k(C103434sb.A01(c103434sb), 36874304280920396L), String.valueOf(str7), false)) || videoPlayerParams.A1q || z8 || z9))) {
                                z = true;
                                if ((str7 != null || !"living_room".equals(C24750yX.A04(str7)) || !C18N.A1X(C103434sb.A01(c103434sb), 36311702221819507L) || z7) && !z8 && !z9) {
                                    boolean z11 = z10;
                                    immutableMap = videoPlayerParams.A0e;
                                    if (immutableMap != null) {
                                        try {
                                            String str8 = (String) immutableMap.get("position_in_unit");
                                            i2 = str8 != null ? Integer.parseInt(str8) : 0;
                                        } catch (NumberFormatException unused) {
                                        }
                                        C02M.A05("FbHeroPlayer.createVideoPlayRequest", 868656384);
                                        try {
                                            str = this.A01.value;
                                            enumC115975cr = EnumC115975cr.IN_PLAY;
                                            VideoPlayerParams videoPlayerParams2 = this.A05;
                                            i3 = videoPlayerParams2.A0b.mValue;
                                            c103414sZ = new C103414sZ();
                                            audioFocusLossSettings = new AudioFocusLossSettings();
                                            arrayListA0t = AnonymousClass001.A0t();
                                            arrayListA0t2 = AnonymousClass001.A0t();
                                            arrayListA0t3 = AnonymousClass001.A0t();
                                            z2 = videoPlayerParams2.A1J;
                                            f = videoPlayerParams.A0h;
                                            z3 = videoPlayerParams2.A1e;
                                            PlayerOrigin playerOrigin6 = this.A04;
                                            zA1X = C18N.A1X(C103434sb.A01(c103434sb), 36311384394239012L);
                                            C24750yX.A0G(playerOrigin6, 0);
                                            if (zA1X && EnumC131616Hn.A0d == C7V6.A00(playerOrigin6.A00)) {
                                                num = C0RG.A0C;
                                            }
                                            iA00 = this.A0i.A00(this.A04, videoPlayerParams.A0I);
                                            zEquals = "living_room".equals(c131986JbA01 == null ? c131986JbA01.A0D : null);
                                            i4 = videoPlayerParams.A06;
                                            z4 = videoPlayerParams.A00;
                                            strA0e = C18O.A0e();
                                            VideoPlayerParams videoPlayerParams3 = this.A05;
                                            i5 = videoPlayerParams3.A0F;
                                            i6 = videoPlayerParams3.A0G;
                                            z5 = videoPlayerParams3.A1j;
                                            immutableMap2 = videoPlayerParams3.A0e;
                                            if (immutableMap2 != null || (str2 = (String) immutableMap2.get("unified_upload_mos_client_side")) == null) {
                                                fValueOf = null;
                                                C132016Je c132016JeA00 = AbstractC132006Jd.A00(videoPlayerParams.A0W, null, audioFocusLossSettings, enumC115975cr, c103414sZ, c131986JbA01, null, fValueOf, f, num, null, str, null, strA0e, null, arrayListA0t, arrayListA0t3, arrayListA0t2, 1.5f, -1.0f, i4, -1, -1, 45000, 33000, i5, i6, -1, iA00, -1, -1, i2, i3, 0, 0, -1, videoPlayerParams.A0R, false, false, false, false, videoPlayerParams.A13, false, false, false, false, false, false, false, z2, z4, false, false, z3, z5, false, false, z11, false, false, false, false, z, false, zEquals, false, videoPlayerParams.A23, false, false, false, false);
                                                C02M.A00(-1047375610);
                                                abstractC51089Ojq3 = this.A07;
                                                if (abstractC51089Ojq3 == null || this.A05.A0u == null) {
                                                    c118835ih = this.A08;
                                                    if (c118835ih == null) {
                                                        AbstractC50863Ofy.A1B();
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    c118835ih.A0S(c132016JeA00);
                                                    c6jz = this.A0L;
                                                    if (c6jz != null) {
                                                        InterfaceC55968RtR interfaceC55968RtR2 = c6jz.A01;
                                                        jA00 = C7AL.A00(str5, false);
                                                        if (jA00 == -1) {
                                                            jA00 = str5.hashCode();
                                                        }
                                                        c50914Ogu = this.A0M;
                                                        if (c50914Ogu != null) {
                                                        }
                                                        c6jz2 = this.A0L;
                                                        if (c6jz2 != null) {
                                                        }
                                                    }
                                                    this.A0V.set(1);
                                                    this.A0C = true;
                                                    synchronized (this) {
                                                    }
                                                } else {
                                                    C118835ih c118835ih4 = this.A08;
                                                    if (c118835ih4 == null) {
                                                        AbstractC50863Ofy.A1B();
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    C133586Pj c133586PjA0H = c118835ih4.A0H(c132016JeA00, abstractC51089Ojq3.A0B());
                                                    if (c133586PjA0H != null && (c51016Oia = c133586PjA0H.A06) != null) {
                                                        this.A0u = c51016Oia;
                                                        C51016Oia c51016Oia2 = this.A0u;
                                                        this.A0s = c51016Oia2 != null ? c51016Oia2.A00 : null;
                                                        AbstractC51089Ojq abstractC51089Ojq8 = this.A07;
                                                        C51016Oia c51016Oia3 = this.A0u;
                                                        if (abstractC51089Ojq8 != null && c51016Oia3 != null) {
                                                            try {
                                                                abstractC51089Ojq8.A09(c51016Oia3);
                                                            } catch (UnsupportedOperationException unused2) {
                                                                c51016Oia3.release();
                                                            }
                                                            this.A0u = null;
                                                        }
                                                    }
                                                    c118835ih = this.A08;
                                                    if (c118835ih == null) {
                                                    }
                                                }
                                            } else {
                                                try {
                                                    fValueOf = Float.valueOf(Float.parseFloat(str2));
                                                } catch (NumberFormatException unused3) {
                                                }
                                                C132016Je c132016JeA002 = AbstractC132006Jd.A00(videoPlayerParams.A0W, null, audioFocusLossSettings, enumC115975cr, c103414sZ, c131986JbA01, null, fValueOf, f, num, null, str, null, strA0e, null, arrayListA0t, arrayListA0t3, arrayListA0t2, 1.5f, -1.0f, i4, -1, -1, 45000, 33000, i5, i6, -1, iA00, -1, -1, i2, i3, 0, 0, -1, videoPlayerParams.A0R, false, false, false, false, videoPlayerParams.A13, false, false, false, false, false, false, false, z2, z4, false, false, z3, z5, false, false, z11, false, false, false, false, z, false, zEquals, false, videoPlayerParams.A23, false, false, false, false);
                                                C02M.A00(-1047375610);
                                                abstractC51089Ojq3 = this.A07;
                                                if (abstractC51089Ojq3 == null) {
                                                    c118835ih = this.A08;
                                                    if (c118835ih == null) {
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i = 1531098254;
                                        }
                                    } else {
                                        i2 = -1;
                                        C02M.A05("FbHeroPlayer.createVideoPlayRequest", 868656384);
                                        str = this.A01.value;
                                        enumC115975cr = EnumC115975cr.IN_PLAY;
                                        VideoPlayerParams videoPlayerParams22 = this.A05;
                                        i3 = videoPlayerParams22.A0b.mValue;
                                        c103414sZ = new C103414sZ();
                                        audioFocusLossSettings = new AudioFocusLossSettings();
                                        arrayListA0t = AnonymousClass001.A0t();
                                        arrayListA0t2 = AnonymousClass001.A0t();
                                        arrayListA0t3 = AnonymousClass001.A0t();
                                        z2 = videoPlayerParams22.A1J;
                                        f = videoPlayerParams.A0h;
                                        z3 = videoPlayerParams22.A1e;
                                        PlayerOrigin playerOrigin62 = this.A04;
                                        zA1X = C18N.A1X(C103434sb.A01(c103434sb), 36311384394239012L);
                                        C24750yX.A0G(playerOrigin62, 0);
                                        if (zA1X) {
                                            num = C0RG.A0C;
                                        }
                                        iA00 = this.A0i.A00(this.A04, videoPlayerParams.A0I);
                                        zEquals = "living_room".equals(c131986JbA01 == null ? c131986JbA01.A0D : null);
                                        i4 = videoPlayerParams.A06;
                                        z4 = videoPlayerParams.A00;
                                        strA0e = C18O.A0e();
                                        VideoPlayerParams videoPlayerParams32 = this.A05;
                                        i5 = videoPlayerParams32.A0F;
                                        i6 = videoPlayerParams32.A0G;
                                        z5 = videoPlayerParams32.A1j;
                                        immutableMap2 = videoPlayerParams32.A0e;
                                        if (immutableMap2 != null) {
                                            fValueOf = null;
                                            C132016Je c132016JeA0022 = AbstractC132006Jd.A00(videoPlayerParams.A0W, null, audioFocusLossSettings, enumC115975cr, c103414sZ, c131986JbA01, null, fValueOf, f, num, null, str, null, strA0e, null, arrayListA0t, arrayListA0t3, arrayListA0t2, 1.5f, -1.0f, i4, -1, -1, 45000, 33000, i5, i6, -1, iA00, -1, -1, i2, i3, 0, 0, -1, videoPlayerParams.A0R, false, false, false, false, videoPlayerParams.A13, false, false, false, false, false, false, false, z2, z4, false, false, z3, z5, false, false, z11, false, false, false, false, z, false, zEquals, false, videoPlayerParams.A23, false, false, false, false);
                                            C02M.A00(-1047375610);
                                            abstractC51089Ojq3 = this.A07;
                                            if (abstractC51089Ojq3 == null) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                z = false;
                                if (z10) {
                                }
                                if (str7 != null) {
                                    if (z10) {
                                    }
                                    immutableMap = videoPlayerParams.A0e;
                                    if (immutableMap != null) {
                                    }
                                } else {
                                    if (z10) {
                                    }
                                    immutableMap = videoPlayerParams.A0e;
                                    if (immutableMap != null) {
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                i = -246862527;
            }
            C02M.A00(i);
        } catch (Throwable th5) {
            C02M.A00(-845964888);
            throw th5;
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public int AWn() {
        List list = this.A0A;
        if (list == null || list.isEmpty()) {
            C118835ih c118835ih = this.A08;
            if (c118835ih != null) {
                return (int) (c118835ih.A0W() ? Math.max(0L, c118835ih.A0D() - c118835ih.A0F()) : 0L);
            }
        } else {
            C118835ih c118835ih2 = this.A08;
            if (c118835ih2 != null) {
                int iA0D = (int) c118835ih2.A0D();
                List list2 = this.A0A;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    int i = iA0D;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C200059d8 c200059d8 = (C200059d8) it.next();
                        long j = iA0D;
                        long j2 = c200059d8.A01;
                        if (j >= j2) {
                            if (j2 <= j && j < c200059d8.A00) {
                                C18960nH.A0O(AbstractC165597oP.A00(337), AbstractC165597oP.A00(548), AnonymousClass001.A1Z(iA0D));
                                i -= iA0D - ((int) j2);
                                break;
                            }
                            i -= (int) (c200059d8.A00 - j2);
                        } else {
                            break;
                        }
                    }
                    iA0D = i;
                }
                long j3 = iA0D;
                C118835ih c118835ih3 = this.A08;
                if (c118835ih3 != null) {
                    return Math.max(0, (int) (j3 - c118835ih3.A0F()));
                }
            }
        }
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public int AWp() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return (int) c118835ih.A0D();
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public String AZF() {
        return "heroplayer2";
    }

    @Override // p000X.InterfaceC56173RxD
    public int AZv() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0D : 0L);
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public List Aae() {
        return this.A09;
    }

    @Override // p000X.InterfaceC56173RxD
    public int Acd() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0F : 0L);
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165417nv
    public C6I4 AeN() {
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public VideoPlayerParams Ai8() {
        return this.A05;
    }

    @Override // p000X.InterfaceC165417nv
    public String Akh() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean AuT() {
        C131986Jb c131986Jb;
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        C132016Je c132016Je = c118835ih.A0H.A07;
        return (c132016Je == null || (c131986Jb = c132016Je.A0R) == null || !c131986Jb.A0R) ? false : true;
    }

    @Override // p000X.InterfaceC56173RxD
    public int Ava() {
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            return c51073Oja.A0m;
        }
        return 0;
    }

    @Override // p000X.InterfaceC56173RxD
    public long AwU() {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ih);
        if (c118835ih.A0W()) {
            return c6jqA0c.A05;
        }
        return 0L;
    }

    @Override // p000X.InterfaceC55706Rn7
    public C115415bo Ax4() {
        return this.A0T.loggerSDKConfig;
    }

    @Override // p000X.InterfaceC165417nv
    public Integer Ayk() {
        String str;
        ImmutableMap immutableMap = this.A05.A0e;
        if (immutableMap == null || (str = (String) immutableMap.get("media_viewer_chaining_depth")) == null) {
            return null;
        }
        return ECG.A0n(str);
    }

    @Override // p000X.InterfaceC56173RxD
    public C188798v6 B05() {
        return this.A03;
    }

    @Override // p000X.InterfaceC165417nv
    public String B32() {
        return this.A05.A0p;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B3f() {
        return this.A02;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B5w() {
        return this.A0J;
    }

    @Override // p000X.InterfaceC165417nv
    public float B65() {
        return A0A();
    }

    @Override // p000X.InterfaceC56173RxD
    public int B6H() {
        return hashCode();
    }

    @Override // p000X.InterfaceC56173RxD, p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        return this.A04;
    }

    @Override // p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        return this.A01;
    }

    @Override // p000X.InterfaceC165417nv
    public C44877L9r B8z() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public int BG5() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return c118835ih.A0C();
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165417nv
    public String BIt() {
        ImmutableMap immutableMap = this.A05.A0e;
        if (immutableMap != null) {
            return (String) immutableMap.get("thread_id");
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC132026Jf BKy() {
        ImmutableMap immutableMap = this.A05.A0e;
        if (immutableMap != null) {
            return C7B8.A00((String) immutableMap.get(TraceFieldType.TransportType));
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public int BN6() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0R : 0L);
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public int BNC() {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        int iA0G = (int) c118835ih.A0G();
        return (iA0G >= 0 || !((MobileConfigUnsafeContext) C103434sb.A01(this.A0Q)).Ac4(36311629215960596L) || this.A0q <= 0) ? iA0G : this.A0q;
    }

    @Override // p000X.InterfaceC165417nv, p000X.L6S, p000X.InterfaceC165437nx
    public String BNI() {
        return this.A05.A0u;
    }

    @Override // p000X.InterfaceC165417nv
    public String BNJ() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public VideoPlayerParams BNR() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56173RxD
    public Integer BNU() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNW() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNX() {
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC131996Jc BNi() {
        C131986Jb c131986JbA01 = A01(this.A05);
        if (c131986JbA01 != null) {
            return c131986JbA01.A08;
        }
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public float BOO() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return c118835ih.A0U;
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZL() {
        ImmutableMap immutableMap = this.A05.A0e;
        if (immutableMap != null) {
            return Boolean.valueOf(Boolean.parseBoolean((String) immutableMap.get("is_msg_self_sent")));
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZM() {
        ImmutableMap immutableMap = this.A05.A0e;
        if (immutableMap != null) {
            return Boolean.valueOf(Boolean.parseBoolean((String) immutableMap.get("is_msg_sent_by_device")));
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean Ba2() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean BaE() {
        if (!this.A0v) {
            return false;
        }
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return !c118835ih.A0X();
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbb() {
        return this.A0s != null;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbd() {
        return this.A0w;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean Bbf() {
        return null;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bbl() {
        return this.A0v;
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean Bce() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return c118835ih.A0d;
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public void Bkt(EnumC105054wK enumC105054wK, boolean z) {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        c118835ih.A0V(XplatRemoteAsset.UNKNOWN, !z ? 1 : 0);
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cgd(EnumC105054wK enumC105054wK) {
        if (this.A0B) {
            C24750yX.A0C(StringFormatUtil.formatStrLocaleSafe("pause EventTrigger[%s]", enumC105054wK.value));
            A08(this, new Object[0]);
        }
        C02M.A05("FbHeroPlayer.pause", 1594438430);
        try {
            C51073Oja c51073Oja = this.A06;
            if (c51073Oja != null) {
                c51073Oja.A0n = enumC105054wK;
            }
            A07(this, EnumC105054wK.A1N == enumC105054wK);
            C02M.A00(594510677);
        } catch (Throwable th) {
            C02M.A00(166679445);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void ChJ(EnumC105054wK enumC105054wK) {
        A04(enumC105054wK, this, -1);
    }

    @Override // p000X.InterfaceC56173RxD
    public void ChL(C51118OkO c51118OkO, EnumC105054wK enumC105054wK) {
        A04(enumC105054wK, this, c51118OkO.A01);
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cmn() {
        Bitmap bitmap = this.A0F;
        if (bitmap != null) {
            bitmap.recycle();
            this.A0F = null;
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cpj(InterfaceC56019RuP interfaceC56019RuP) {
    }

    @Override // p000X.InterfaceC56173RxD, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        String str;
        String str2;
        String str3;
        Integer num;
        C24750yX.A0G(c6g2, 0);
        c6g2.A05("FbHeroPlayer", "mVideoSourcesBound", String.valueOf(this.A0C));
        c6g2.A05("FbHeroPlayer", "mPlayerOrigin", this.A04.toString());
        c6g2.A05("FbHeroPlayer", "mPlayerType", this.A01.toString());
        c6g2.A05("FbHeroPlayer", "mOriginalTriggerType", this.A02.toString());
        c6g2.A05("FbHeroPlayer", "mChannelEligibility", this.A0H.toString());
        c6g2.A05("FbHeroPlayer", "mAttemptToPlay", String.valueOf(this.A0v));
        AbstractC51089Ojq abstractC51089Ojq = this.A07;
        if (abstractC51089Ojq != null) {
            c6g2.A05("FbHeroPlayer", "TargetSurfaceId", AbstractC18990nK.A00(abstractC51089Ojq.A00));
        } else {
            c6g2.A05("FbHeroPlayer", "Error", "FbHeroPlayerSurfaceTargetNotSet");
            c6g2.A03("FbHeroPlayerSurfaceTargetNotSet", C0RG.A00);
        }
        Bitmap bitmap = this.A0F;
        if (bitmap != null) {
            c6g2.A05("FbHeroPlayer", "mPauseBitmap", String.valueOf(bitmap.hashCode()));
        }
        if (this.A0t != null) {
            Surface surface = this.A0t;
            c6g2.A05("FbHeroPlayer", "mSurfaceLastReleased", String.valueOf(surface != null ? surface.hashCode() : 0));
            Surface surface2 = this.A0t;
            c6g2.A05("FbHeroPlayer", "mSurfaceLastReleasedValid", String.valueOf(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null));
        }
        if (this.A0s != null) {
            c6g2.A05("FbHeroPlayer", "mSurfaceAvailable", AbstractC18990nK.A00(this.A0s));
            Surface surface3 = this.A0s;
            c6g2.A05("FbHeroPlayer", "mSurfaceAvailableValid", String.valueOf(surface3 != null ? Boolean.valueOf(surface3.isValid()) : null));
        }
        c6g2.A05("FbHeroPlayer", "mInstanceId", String.valueOf(this.A0E));
        c6g2.A05("FbHeroPlayer", "mVideoDurationMs", String.valueOf(this.A0q));
        c6g2.A05("FbHeroPlayer", "mIsTemplatedManifest", String.valueOf(this.A0D));
        c6g2.A05("FbHeroPlayer", "mSurfaceUpdated", String.valueOf(this.A0w));
        c6g2.A05("FbHeroPlayer", "mIsLiveRewound", String.valueOf(false));
        c6g2.A02(C0RG.A03, (String) this.A0X.get());
        c6g2.A02(C0RG.A04, (String) this.A0W.get());
        C131986Jb c131986JbA01 = A01(this.A05);
        String str4 = StrictModeDI.empty;
        if (c131986JbA01 != null) {
            Integer num2 = C0RG.A05;
            EnumC131996Jc enumC131996Jc = c131986JbA01.A08;
            c6g2.A02(num2, enumC131996Jc == null ? StrictModeDI.empty : enumC131996Jc.name());
            Integer num3 = C0RG.A06;
            String str5 = c131986JbA01.A0D;
            if (str5 == null) {
                str5 = StrictModeDI.empty;
            }
            c6g2.A02(num3, str5);
            c6g2.A02(C0RG.A0D, String.valueOf(c131986JbA01.A0U));
            c6g2.A02(C0RG.A0E, String.valueOf(c131986JbA01.A0O));
            c6g2.A02(C0RG.A0F, String.valueOf(c131986JbA01.A05()));
            Integer num4 = C0RG.A0H;
            EnumC115985cs enumC115985cs = c131986JbA01.A07;
            c6g2.A02(num4, enumC115985cs == null ? StrictModeDI.empty : enumC115985cs.name());
        }
        C51073Oja c51073Oja = this.A06;
        String str6 = "NullHeroPlayerLogger";
        c6g2.A02(C0RG.A0I, (c51073Oja == null || (num = c51073Oja.A0p) == null) ? "NullHeroPlayerLogger" : AbstractC132046Ji.A02(num));
        Integer num5 = C0RG.A08;
        if (c51073Oja == null) {
            str = "NullHeroPlayerLogger";
        } else {
            C6PD c6pd = c51073Oja.A0I;
            if (c6pd == null || (str = c6pd.codecs) == null) {
                str = StrictModeDI.empty;
            }
        }
        c6g2.A02(num5, str);
        Integer num6 = C0RG.A0R;
        if (c51073Oja == null) {
            str2 = "NullHeroPlayerLogger";
        } else {
            C6PD c6pd2 = c51073Oja.A0H;
            if (c6pd2 == null || (str2 = c6pd2.f385id) == null) {
                str2 = StrictModeDI.empty;
            }
        }
        c6g2.A02(num6, str2);
        Integer num7 = C0RG.A0T;
        if (c51073Oja == null) {
            str4 = "NullHeroPlayerLogger";
        } else {
            C6PD c6pd3 = c51073Oja.A0H;
            if (c6pd3 != null && (str3 = c6pd3.fbEncodingTag) != null) {
                str4 = str3;
            }
        }
        c6g2.A02(num7, str4);
        Integer num8 = C0RG.A07;
        if (c51073Oja != null) {
            C115545c3 c115545c3 = c51073Oja.A0c;
            String str7 = c51073Oja.A0b.A0u;
            if (str7 == null) {
                str7 = "";
            }
            String string = Integer.valueOf(((C50962Ohi) C273418w.A0D(c115545c3.A0Y)).A02(str7)).toString();
            if (string != null) {
                str6 = string;
            }
        }
        c6g2.A02(num8, str6);
        c6g2.A02(C0RG.A0K, String.valueOf(BOO()));
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            Integer num9 = C0RG.A0Z;
            String strA00 = c118835ih.A05.A00();
            if (strA00 == null) {
                strA00 = "NullHeroPlayer";
            }
            c6g2.A02(num9, strA00);
            Integer num10 = C0RG.A0a;
            C118835ih c118835ih2 = this.A08;
            if (c118835ih2 != null) {
                c6g2.A02(num10, String.valueOf(c118835ih2.A0W));
                int i = this.A0p;
                c6g2.A02(C0RG.A0o, String.valueOf(i > 0 ? this.A0r / i : -1L));
                c6g2.A02(C0RG.A0p, String.valueOf(i));
                this.A05.Cqg(c6g2);
                List list = c6g2.A02;
                C24750yX.A0G(list, 1);
                R9G r9g = new R9G();
                r9g.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C188798v6 c188798v6 = this.A03;
                if (c188798v6 != null) {
                    c188798v6.A00(r9g);
                }
                C118835ih c118835ih3 = this.A08;
                if (c118835ih3 != null) {
                    c118835ih3.A0R(r9g);
                    return;
                }
            }
        }
        C24750yX.A0O("heroPlayer");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56173RxD
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        boolean z = this.A0B;
        if (z) {
            A08(this, AnonymousClass001.A1Z(i));
        }
        if (z) {
            A08(this, AnonymousClass001.A1Z(i));
        }
        if (enumC105054wK != EnumC105054wK.A05) {
            i = A00(i);
        }
        boolean z2 = enumC105054wK == EnumC105054wK.A2g;
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        c118835ih.A0M(i, enumC105054wK.value, z2);
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RUs(enumC105054wK, c51073Oja, getCurrentPosition(), i));
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void CwV(int i) {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        Integer numValueOf = Integer.valueOf(i);
        Object[] objArr = {numValueOf};
        if (c118835ih.A0B) {
            C118835ih.A0A(c118835ih, "setAudioUsage: %d", objArr);
        }
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, numValueOf, 23);
    }

    @Override // p000X.InterfaceC56173RxD
    public void CxH(C6I4 c6i4) {
        this.A0H = c6i4;
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51078Ojf(c6i4, c51073Oja));
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void D11(C6JZ c6jz) {
        this.A0L = c6jz;
    }

    @Override // p000X.InterfaceC56173RxD
    public void D2z(float f) {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        c118835ih.A0L(f);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D38(PlayerOrigin playerOrigin) {
        this.A04 = playerOrigin;
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51075Ojc(playerOrigin, c51073Oja));
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3A(C6I3 c6i3) {
        this.A01 = c6i3;
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        String str = c6i3.value;
        Object[] objArr = {str};
        if (c118835ih.A0B) {
            C118835ih.A0A(c118835ih, "setClientPlayerType: %s", objArr);
        }
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, str, 27);
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51076Ojd(c6i3, c51073Oja));
        }
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3x(EnumC105054wK enumC105054wK, int i) {
        if (this.A0B) {
            A08(this, AnonymousClass001.A1Z(i));
        }
        if (i < 0) {
            C18960nH.A0O("FbHeroPlayer", "setRelativePosition's relativeMediaTimeMs is negative: %d. Forcing to 0", AnonymousClass001.A1Z(i));
            i = 0;
        }
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        C118835ih.A0A(c118835ih, "setRelativePosition: relativePositionMs: %d", AnonymousClass001.A1Z(i));
        C118835ih.A02(c118835ih.A0F.obtainMessage(18, i, 0), c118835ih);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D3z(AbstractC51089Ojq abstractC51089Ojq) {
        boolean z = this.A0B;
        if (z) {
            A08(this, String.valueOf(abstractC51089Ojq.A00));
        }
        this.A07 = abstractC51089Ojq;
        C51064OjR c51064OjR = this.A0m;
        abstractC51089Ojq.A02 = c51064OjR;
        C51016Oia c51016Oia = this.A0u;
        if (c51016Oia != null) {
            try {
                abstractC51089Ojq.A09(c51016Oia);
            } catch (UnsupportedOperationException unused) {
                c51016Oia.release();
            }
            this.A0u = null;
        }
        C51073Oja c51073Oja = this.A06;
        if (c51073Oja != null) {
            C51073Oja.A06(c51073Oja, new RunnableC51079Ojg(c51073Oja, abstractC51089Ojq));
        }
        this.A0S.A00 = abstractC51089Ojq;
        AbstractC51089Ojq abstractC51089Ojq2 = this.A07;
        if (abstractC51089Ojq2 == null || !C18O.A1Y(Boolean.valueOf(AnonymousClass001.A1S(abstractC51089Ojq2.A00)), true)) {
            return;
        }
        if (z) {
            AbstractC51089Ojq abstractC51089Ojq3 = this.A07;
            A08(this, String.valueOf(abstractC51089Ojq3 != null ? abstractC51089Ojq3.A00 : null));
        }
        AbstractC51089Ojq abstractC51089Ojq4 = this.A07;
        c51064OjR.A01(abstractC51089Ojq4 != null ? abstractC51089Ojq4.A00 : null, false);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D6U(EnumC105054wK enumC105054wK, Integer num, String str) {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        C118835ih.A0A(c118835ih, "setCustomQuality: %s", str);
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, str, 13);
    }

    @Override // p000X.InterfaceC56173RxD
    public void D6l(float f) {
        C118835ih c118835ih = this.A08;
        if (c118835ih == null) {
            AbstractC50863Ofy.A1B();
            throw C0RU.createAndThrow();
        }
        c118835ih.A0V(XplatRemoteAsset.UNKNOWN, f);
    }

    @Override // p000X.InterfaceC56173RxD
    public boolean DE8() {
        C103434sb c103434sb = this.A0Q;
        PlayerOrigin playerOrigin = this.A04;
        c103434sb.A0J.get();
        return !C24750yX.areEqual(playerOrigin != null ? playerOrigin.A00 : null, EnumC131616Hn.A0d.toString());
    }

    @Override // p000X.InterfaceC56173RxD
    public void DJY(RectF rectF) {
        C02M.A05("FbHeroPlayer.updateTransforms", -780498725);
        try {
            C51068OjV c51068OjV = this.A0S;
            VideoPlayerParams videoPlayerParams = this.A05;
            C1CI c1ci = c51068OjV.A01;
            if (c1ci.A0A()) {
                C51068OjV.A00(rectF, videoPlayerParams, c51068OjV);
            } else {
                c1ci.A06(new RunnableC54928RTh(rectF, videoPlayerParams, c51068OjV));
            }
            C02M.A00(-1390709795);
        } catch (Throwable th) {
            C02M.A00(567663611);
            throw th;
        }
    }

    @Override // p000X.InterfaceC165417nv
    public Context getContext() {
        return this.A0N;
    }

    @Override // p000X.InterfaceC55812Rq8
    public int getCurrentPosition() {
        long jA0E;
        C02M.A05("FbHeroPlayer.getCurrentPosition", -1472015030);
        try {
            if (this.A05.A1a || !this.A0D) {
                C118835ih c118835ih = this.A08;
                if (c118835ih != null) {
                    jA0E = c118835ih.A0E();
                    int i = (int) jA0E;
                    C02M.A00(-161805165);
                    return i;
                }
                C24750yX.A0O("heroPlayer");
                throw C0RU.createAndThrow();
            }
            C118835ih c118835ih2 = this.A08;
            if (c118835ih2 != null) {
                jA0E = c118835ih2.A0W() ? Math.max(0L, c118835ih2.A0D() - c118835ih2.A0F()) : 0L;
                int i2 = (int) jA0E;
                C02M.A00(-161805165);
                return i2;
            }
            C24750yX.A0O("heroPlayer");
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-806141097);
            throw th;
        }
    }

    @Override // p000X.InterfaceC55812Rq8
    public boolean isPlaying() {
        C118835ih c118835ih = this.A08;
        if (c118835ih != null) {
            return c118835ih.A0X();
        }
        AbstractC50863Ofy.A1B();
        throw C0RU.createAndThrow();
    }
}
