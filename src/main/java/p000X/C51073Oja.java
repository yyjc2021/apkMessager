package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.Oja, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51073Oja implements Handler.Callback {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public C56332fO A0B;
    public C6I4 A0C;
    public C6I3 A0D;
    public EnumC105054wK A0E;
    public PlayerOrigin A0F;
    public C53896QiC A0G;
    public C6PD A0H;
    public C6PD A0I;
    public Integer A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public WeakReference A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public String A0S;
    public final int A0T;
    public final Handler A0U;
    public final FbUserSession A0V;
    public final C0Js A0W;
    public final C103434sb A0X;
    public final C50966Ohm A0Y;
    public final C4DM A0Z;
    public final C52R A0a;
    public final VideoPlayerParams A0b;
    public final C115545c3 A0c;
    public final C51063OjQ A0d;
    public final C6G0 A0e;
    public final Runnable A0f;
    public final boolean A0g;
    public final boolean A0h;
    public final boolean A0i;
    public final Thread A0j;
    public final boolean A0k;
    public final boolean A0l;
    public volatile int A0m;
    public volatile EnumC105054wK A0n;
    public volatile EnumC105054wK A0o;
    public volatile Integer A0p;
    public volatile boolean A0q;

    public C51073Oja(Looper looper, FbUserSession fbUserSession, C0Js c0Js, C0M4 c0m4, C0M4 c0m42, C103434sb c103434sb, C52R c52r, C6JJ c6jj, VideoPlayerParams videoPlayerParams, C115545c3 c115545c3, C51063OjQ c51063OjQ, HeroPlayerSetting heroPlayerSetting, C6G0 c6g0, Integer num, boolean z, boolean z2, boolean z3) {
        this.A0b = videoPlayerParams;
        this.A0V = fbUserSession;
        EnumC105054wK enumC105054wK = EnumC105054wK.A2f;
        this.A0o = enumC105054wK;
        this.A0n = enumC105054wK;
        this.A0c = c115545c3;
        this.A0D = C6I3.A0F;
        this.A0F = PlayerOrigin.A0m;
        this.A0E = EnumC105054wK.A2g;
        this.A0C = C6I4.A05;
        Integer num2 = C0RG.A00;
        this.A0p = num2;
        this.A0J = num2;
        this.A06 = -1L;
        this.A07 = -1L;
        this.A05 = -1L;
        this.A09 = -1L;
        this.A0A = -1L;
        this.A08 = -1L;
        this.A04 = -1L;
        this.A0K = "";
        this.A0f = new RunnableC51074Ojb(this);
        this.A0p = num;
        this.A0W = c0Js;
        this.A0Y = new C50966Ohm(c0Js, c0m4, c6g0);
        Handler handler = new Handler(looper, this);
        this.A0U = handler;
        this.A0j = AbstractC50863Ofy.A0x(handler);
        this.A0T = c103434sb.A0C;
        this.A0h = C18N.A1X(C103434sb.A01(c103434sb), 2342154638420413968L);
        this.A0d = c51063OjQ;
        C51072OjZ c51072OjZ = (C51072OjZ) c0m42.get();
        String str = videoPlayerParams.A0u;
        C4DM c4dm = (c51072OjZ.A07(str) && ((C51072OjZ) c0m42.get()).A08(str)) ? C4DM.A04 : C4DM.A05;
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        if (videoDataSource == null) {
            c4dm = C4DM.A05;
        } else if (c4dm != C4DM.A04) {
            c4dm = videoDataSource.A08;
        }
        this.A0Z = c4dm;
        this.A0a = c52r;
        if (c52r.A0M == null) {
            c52r.A0M = new C152407Ax(looper, c52r.A0F);
        }
        this.A0X = c103434sb;
        this.A0k = z;
        this.A0l = z2;
        this.A0i = z3;
        this.A0g = heroPlayerSetting.cleanUpHeartbeatMessagesIfNotPlaying;
        this.A0G = (videoPlayerParams.A1c && c103434sb.A0b) ? new C53896QiC(c6jj, videoPlayerParams, c115545c3) : null;
        this.A0e = c6g0;
    }

    public static final float A00(C51073Oja c51073Oja) {
        String str;
        AbstractC51089Ojq abstractC51089OjqA01 = A01(c51073Oja);
        if (c51073Oja.A0I == null || abstractC51089OjqA01 == null) {
            return -1.0f;
        }
        boolean zA1X = C18N.A1X(C103434sb.A01(c51073Oja.A0X), 36310791713719728L);
        C6PD c6pd = c51073Oja.A0I;
        if (zA1X) {
            if (c6pd == null) {
                C24750yX.A0F(c6pd);
            }
            str = c6pd.fbPlaybackResolutionCsvqm;
        } else {
            if (c6pd == null) {
                C24750yX.A0F(c6pd);
            }
            str = c6pd.fbPlaybackResolutionMos;
        }
        int iA03 = abstractC51089OjqA01.A03();
        int iA02 = abstractC51089OjqA01.A02();
        if (str != null) {
            return MosScoreCalculation.A01(str, iA03, iA02);
        }
        return -1.0f;
    }

    public static AbstractC51089Ojq A01(C51073Oja c51073Oja) {
        WeakReference weakReference = c51073Oja.A0N;
        if (weakReference != null) {
            return (AbstractC51089Ojq) weakReference.get();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:13:0x001c, B:8:0x0010, B:10:0x0016), top: B:17:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(C51073Oja c51073Oja) {
        Uri uri;
        try {
            if (c51073Oja.A0p == C0RG.A01) {
                String str = c51073Oja.A0L;
                uri = str != null ? Uri.parse(str) : null;
                if (uri != null) {
                    return uri.getHost();
                }
            } else {
                VideoDataSource videoDataSource = c51073Oja.A0b.A0a;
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

    public static final String A03(C51073Oja c51073Oja) {
        C51063OjQ c51063OjQ = c51073Oja.A0d;
        if (c51063OjQ != null) {
            C118835ih c118835ih = c51063OjQ.A08;
            if (c118835ih == null) {
                AbstractC50863Ofy.A1B();
                throw C0RU.createAndThrow();
            }
            String strValueOf = String.valueOf(c118835ih.A0W);
            if (!C24750yX.areEqual(strValueOf, c51073Oja.A0S)) {
                c51073Oja.A0S = strValueOf;
            }
        }
        return c51073Oja.A0S;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002d A[PHI: r2
      0x002d: PHI (r2v1 android.net.Uri) = (r2v0 android.net.Uri), (r2v5 android.net.Uri), (r2v5 android.net.Uri) binds: [B:19:0x002c, B:17:0x0025, B:27:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A04(C51073Oja c51073Oja) {
        Uri uri;
        String host;
        try {
        } catch (Exception unused) {
            uri = null;
        }
        if (!c51073Oja.A0k && !c51073Oja.A0l) {
            uri = null;
            host = null;
        } else if (c51073Oja.A0p == C0RG.A01) {
            String str = c51073Oja.A0L;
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
            VideoDataSource videoDataSource = c51073Oja.A0b.A0a;
            if (videoDataSource != null) {
                uri = videoDataSource.A07;
            }
            if (uri == null) {
            }
        }
        if (!c51073Oja.A0l) {
            return host;
        }
        if (uri != null) {
            return uri.toString();
        }
        return null;
    }

    public static final void A05(C51073Oja c51073Oja) {
        Integer num;
        String str;
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        if (videoPlayerParams.A1a) {
            num = C0RG.A0C;
        } else {
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            num = (videoDataSource == null || (str = videoDataSource.A0B) == null || str.length() == 0) ? C0RG.A0N : C0RG.A01;
        }
        c51073Oja.A0p = num;
    }

    public static final void A06(C51073Oja c51073Oja, Runnable runnable) {
        if (Thread.currentThread() == c51073Oja.A0j) {
            runnable.run();
        } else {
            c51073Oja.A0U.post(runnable);
        }
    }

    public static final void A07(C51073Oja c51073Oja, String str, Object... objArr) {
        if (c51073Oja.A0i) {
            C18960nH.A0O("FbHeroPlayerLogger", str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    public final void A08() {
        if (!this.A0h || this.A0T == 0) {
            return;
        }
        A03(this);
        this.A0U.removeMessages(1);
    }

    public final void A09(C50966Ohm c50966Ohm, C6JQ c6jq, C6JP c6jp, String str, long j, boolean z) {
        long j2 = (long) (c50966Ohm.A01().A02 * 1000.0f);
        C103434sb c103434sb = this.A0X;
        if (C18N.A0B(C103434sb.A01(c103434sb), 36593104202106086L) <= 0 || j2 <= C18N.A0B(C103434sb.A01(c103434sb), 36593104202106086L)) {
            return;
        }
        C115545c3 c115545c3 = this.A0c;
        C6I3 c6i3 = this.A0D;
        String strA01 = AbstractC132046Ji.A01(this.A0p);
        C6PD c6pd = this.A0I;
        C6PD c6pd2 = this.A0H;
        int i = c6jp.A07;
        long j3 = c6jp.A0B;
        int i2 = this.A0m;
        VideoPlayerParams videoPlayerParams = this.A0b;
        String str2 = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin = this.A0F;
        String str3 = this.A0E.value;
        String str4 = C4DM.A05.value;
        String strA04 = A04(this);
        boolean z2 = this.A0R;
        boolean z3 = this.A0O;
        long j4 = c6jq.A02;
        long j5 = c6jq.A06;
        long j6 = c6jq.A00;
        long j7 = c6jq.A01;
        C51063OjQ c51063OjQ = this.A0d;
        long j8 = c6jp.A0R;
        long j9 = c6jp.A0D;
        C56332fO c56332fOA0V = c115545c3.A0V(c6i3, playerOrigin, videoPlayerParams, c6pd, c6pd2, strA01, str2, str3, str4, strA04, this.A0K, str, "", c51063OjQ.A0B(), A00(this), i, i2, j3, j4, j5, j6, j7, j8, j9, j, -1L, z2, z3, false, false, false, this.A0P);
        if (c56332fOA0V != null) {
            C7V7.A00(c56332fOA0V, j2, false, z);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws NumberFormatException {
        C51063OjQ c51063OjQ;
        int iA03;
        int iA02;
        C24750yX.A0G(message, 0);
        if (message.what == 1) {
            Object obj = message.obj;
            AbstractC44810L6p.A1J(obj);
            String str = (String) obj;
            FbUserSession fbUserSession = this.A0V;
            if (!this.A0q && (c51063OjQ = this.A0d) != null && c51063OjQ.isPlaying() && c51063OjQ.A0v) {
                VideoPlayerParams videoPlayerParams = this.A0b;
                AbstractC51089Ojq abstractC51089OjqA01 = A01(this);
                C118835ih c118835ih = c51063OjQ.A08;
                if (c118835ih != null) {
                    List listA0I = c118835ih.A0I();
                    if (listA0I == null) {
                        listA0I = C17700kr.A00;
                    }
                    C115545c3 c115545c3 = this.A0c;
                    C6I3 c6i3 = this.A0D;
                    String strA01 = AbstractC132046Ji.A01(this.A0p);
                    int i = this.A02;
                    String str2 = videoPlayerParams.A0u;
                    C77173i9 c77173i9 = videoPlayerParams.A0d;
                    boolean z = videoPlayerParams.A1i;
                    int currentPosition = c51063OjQ.getCurrentPosition();
                    PlayerOrigin playerOrigin = this.A0F;
                    C4DM c4dm = this.A0Z;
                    String str3 = c4dm != null ? c4dm.value : null;
                    String str4 = this.A0E.value;
                    if (abstractC51089OjqA01 != null) {
                        AbstractC18990nK.A00(abstractC51089OjqA01.A00);
                        iA03 = abstractC51089OjqA01.A03();
                        iA02 = abstractC51089OjqA01.A02();
                    } else {
                        iA03 = 0;
                        iA02 = 0;
                    }
                    boolean z2 = this.A0R;
                    boolean z3 = this.A0O;
                    String strA02 = A02(this);
                    float fA0A = c51063OjQ.A0A();
                    int iBG5 = c51063OjQ.BG5();
                    C118835ih c118835ih2 = c51063OjQ.A08;
                    if (c118835ih2 != null) {
                        C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ih2);
                        String str5 = (!c118835ih2.A0W() || c6jqA0c == null) ? null : c6jqA0c.A0A;
                        C118835ih c118835ih3 = c51063OjQ.A08;
                        if (c118835ih3 != null) {
                            C115545c3.A0R(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c115545c3, c77173i9, str, strA01, str2, str3, str4, "heroplayer2", null, strA02, str5, c118835ih3.A0W() ? AbstractC50864Ofz.A0d(c118835ih3).A0q : null, listA0I, fA0A, i, currentPosition, iA03, iA02, iBG5, z, z2, z3, false);
                            if (!this.A0q) {
                                Handler handler = this.A0U;
                                handler.sendMessageDelayed(handler.obtainMessage(1, str), this.A0T);
                            }
                        }
                    }
                }
                AbstractC50863Ofy.A1B();
                throw C0RU.createAndThrow();
            }
            if (this.A0g) {
                A08();
                return true;
            }
        }
        return true;
    }
}
