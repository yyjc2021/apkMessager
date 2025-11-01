package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.lang.ref.WeakReference;

/* renamed from: X.Ojp */
/* loaded from: classes10.dex */
public final class RunnableC51088Ojp implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayerLogger$logRepresentationEnded$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C51073Oja A01;
    public final /* synthetic */ C6PD A02;
    public final /* synthetic */ String A03;

    public RunnableC51088Ojp(C51073Oja c51073Oja, C6PD c6pd, String str, int i) {
        this.A01 = c51073Oja;
        this.A02 = c6pd;
        this.A03 = str;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0067 A[PHI: r16
      0x0067: PHI (r16v3 boolean) = (r16v0 boolean), (r16v4 boolean) binds: [B:120:0x0065, B:118:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01a2 A[PHI: r16
      0x01a2: PHI (r16v1 boolean) = (r16v0 boolean), (r16v3 boolean), (r16v3 boolean) binds: [B:120:0x0065, B:122:0x0069, B:124:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws NumberFormatException {
        boolean z;
        boolean z2;
        AbstractC51089Ojq abstractC51089Ojq;
        int iA03;
        int iA02;
        int i;
        String str;
        int iA032;
        int iA022;
        int i2;
        int i3;
        String str2;
        Object obj;
        C51073Oja c51073Oja = this.A01;
        C51073Oja.A05(c51073Oja);
        Object objA03 = C51073Oja.A03(c51073Oja);
        Object objA10 = AbstractC93734aB.A10();
        if (objA03 == null) {
            objA03 = objA10;
        }
        VideoPlayerParams videoPlayerParams = c51073Oja.A0b;
        String str3 = videoPlayerParams.A0u;
        if (str3 == null) {
            str3 = "";
        }
        C6PD c6pd = this.A02;
        C6PD c6pd2 = c6pd;
        if (c6pd != null && (obj = c6pd.fbQualityLabel) != null) {
            objA10 = obj;
        }
        Object[] objArr = {objA03, str3, objA10, Integer.valueOf(c6pd != null ? c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : 0), Integer.valueOf(c6pd != null ? c6pd.width : 0), Integer.valueOf(c6pd != null ? c6pd.height : 0)};
        if (c51073Oja.A0i) {
            C51073Oja.A07(c51073Oja, "REPRESENTATION_ENDED: playerid [%s] for vid %s: next format: %s, bitrate: %d kbps,  w: %d, h: %d", objArr);
        }
        if (c6pd == null || (str2 = c6pd.mimeType) == null) {
            z = false;
            if (c6pd != null) {
                String str4 = c6pd.mimeType;
                z2 = str4 != null && C24750yX.A0W("audio", 1, str4);
            }
        } else {
            z = true;
            if (!C24750yX.A0W("video", 1, str2)) {
            }
        }
        if (c51073Oja.A0p == C0RG.A01) {
            if (z) {
                c51073Oja.A0L = this.A03;
            } else if (!C18N.A1X(C103434sb.A01(c51073Oja.A0X), 36310791711098283L)) {
                c6pd = c51073Oja.A0I;
            }
            WeakReference weakReference = c51073Oja.A0N;
            abstractC51089Ojq = weakReference != null ? (AbstractC51089Ojq) weakReference.get() : null;
            C115545c3 c115545c3 = c51073Oja.A0c;
            FbUserSession fbUserSession = c51073Oja.A0V;
            C6I3 c6i3 = c51073Oja.A0D;
            String strA01 = AbstractC132046Ji.A01(c51073Oja.A0p);
            int i4 = c51073Oja.A02;
            int i5 = c51073Oja.A01;
            int i6 = this.A00;
            int i7 = c51073Oja.A00;
            PlayerOrigin playerOrigin = c51073Oja.A0F;
            String str5 = c51073Oja.A0E.value;
            C6PD c6pd3 = c51073Oja.A0I;
            C6PD c6pd4 = c51073Oja.A0H;
            Integer num = C0RG.A00;
            String strA04 = C51073Oja.A04(c51073Oja);
            if (abstractC51089Ojq == null) {
                iA03 = abstractC51089Ojq.A03();
                iA02 = abstractC51089Ojq.A02();
            } else {
                iA03 = 0;
                iA02 = 0;
            }
            c115545c3.A0c(fbUserSession, c6i3, playerOrigin, videoPlayerParams, c6pd3, c6pd, c6pd4, num, strA01, str3, str5, strA04, C51073Oja.A02(c51073Oja), i4, i5, i6, i7, iA03, iA02, c51073Oja.A0R, c51073Oja.A0O);
            if (c51073Oja.A0I != null) {
                C52R c52r = c51073Oja.A0a;
                String strA03 = C51073Oja.A03(c51073Oja);
                if (strA03 == null) {
                    strA03 = "";
                }
                PlayerOrigin playerOrigin2 = c51073Oja.A0F;
                C6I3 c6i32 = c51073Oja.A0D;
                C6PD c6pd5 = c51073Oja.A0I;
                int i8 = c6pd5 != null ? c6pd5.bitrate : c51073Oja.A03;
                String str6 = c6pd5 != null ? c6pd5.fbQualityLabel : null;
                if (c6pd != null) {
                    i = c6pd.bitrate;
                    str = c6pd.fbQualityLabel;
                } else {
                    i = 0;
                    str = null;
                }
                boolean z3 = videoPlayerParams.A1U;
                boolean z4 = videoPlayerParams.A1i;
                String str7 = c6pd5 != null ? c6pd5.codecs : null;
                String strA0r = AbstractC50863Ofy.A0r(c6pd5);
                String strA0r2 = AbstractC50863Ofy.A0r(c51073Oja.A0H);
                float fA00 = C51073Oja.A00(c51073Oja);
                String strA0B = c51073Oja.A0d.A0B();
                if (abstractC51089Ojq != null) {
                    iA032 = abstractC51089Ojq.A03();
                    iA022 = abstractC51089Ojq.A02();
                } else {
                    iA032 = 0;
                    iA022 = 0;
                }
                C6PD c6pd6 = c51073Oja.A0I;
                if (c6pd6 != null) {
                    i2 = c6pd6.width;
                    i3 = c6pd6.height;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                c52r.A0F(c6i32, playerOrigin2, str3, strA03, "heroplayer2", str6, str, str7, strA0r, strA0r2, strA0B, fA00, i8, i, i6, iA032, iA022, i2, i3, 0L, -1L, z3, z4);
            }
            if (!z) {
            }
        } else {
            c51073Oja.A0L = null;
            if (z) {
                WeakReference weakReference2 = c51073Oja.A0N;
                if (weakReference2 != null) {
                }
                C115545c3 c115545c32 = c51073Oja.A0c;
                FbUserSession fbUserSession2 = c51073Oja.A0V;
                C6I3 c6i33 = c51073Oja.A0D;
                String strA012 = AbstractC132046Ji.A01(c51073Oja.A0p);
                int i42 = c51073Oja.A02;
                int i52 = c51073Oja.A01;
                int i62 = this.A00;
                int i72 = c51073Oja.A00;
                PlayerOrigin playerOrigin3 = c51073Oja.A0F;
                String str52 = c51073Oja.A0E.value;
                C6PD c6pd32 = c51073Oja.A0I;
                C6PD c6pd42 = c51073Oja.A0H;
                Integer num2 = C0RG.A00;
                String strA042 = C51073Oja.A04(c51073Oja);
                if (abstractC51089Ojq == null) {
                }
                c115545c32.A0c(fbUserSession2, c6i33, playerOrigin3, videoPlayerParams, c6pd32, c6pd, c6pd42, num2, strA012, str3, str52, strA042, C51073Oja.A02(c51073Oja), i42, i52, i62, i72, iA03, iA02, c51073Oja.A0R, c51073Oja.A0O);
                if (c51073Oja.A0I != null) {
                }
                if (!z) {
                }
            }
        }
        c51073Oja.A0I = c6pd;
        if (!z2) {
            c6pd2 = c51073Oja.A0H;
        }
        c51073Oja.A0H = c6pd2;
        c51073Oja.A00 = this.A00;
    }
}
