package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.List;
import java.util.Map;

/* renamed from: X.6Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131986Jb {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public EnumC115985cs A07;
    public EnumC131996Jc A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public List A0L;
    public List A0M;
    public Map A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public byte[] A0W;

    public C131986Jb(Uri uri, Uri uri2, EnumC115985cs enumC115985cs, EnumC131996Jc enumC131996Jc, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A02 = -1;
        this.A0J = null;
        this.A0F = null;
        this.A06 = uri;
        String queryParameter = null;
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter(TraceFieldType.Bitrate);
            } catch (UnsupportedOperationException unused) {
            }
        }
        this.A0J = queryParameter;
        String queryParameter2 = null;
        if (uri != null) {
            try {
                queryParameter2 = uri.getQueryParameter(FalcoACSProvider.TAG);
            } catch (UnsupportedOperationException unused2) {
            }
        }
        this.A0F = queryParameter2;
        this.A0K = str;
        this.A0B = str2;
        this.A0I = null;
        this.A0M = null;
        this.A05 = uri2;
        this.A0C = str3;
        this.A0D = str4;
        this.A0E = str5;
        this.A08 = enumC131996Jc;
        this.A03 = j;
        this.A04 = j2;
        this.A01 = i;
        this.A0R = z;
        this.A0V = z2;
        this.A0H = null;
        this.A0N = map;
        this.A0T = z3;
        this.A0U = z4;
        this.A0O = false;
        this.A0S = z5;
        this.A0P = false;
        this.A0G = str6;
        this.A0Q = z6;
        this.A07 = enumC115985cs;
        this.A09 = str7;
        this.A00 = i2;
        this.A0A = str8;
        this.A0W = null;
        this.A0L = null;
        this.A02 = i3;
    }

    public static C131986Jb A00(Uri uri, Uri uri2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        EnumC131996Jc enumC131996Jc;
        if ((TextUtils.isEmpty(str) && z10) || z) {
            enumC131996Jc = EnumC131996Jc.DASH_LIVE;
        } else {
            if (TextUtils.isEmpty(str)) {
                return new C131986Jb(uri, uri2, EnumC115985cs.GENERAL, EnumC131996Jc.PROGRESSIVE, str2, null, str3, str4, str5, C6J3.AUDIO_VIDEO.toString(), null, null, map, -1, -1, -1, -1L, -1L, false, false, z4, z5, z6, false);
            }
            enumC131996Jc = EnumC131996Jc.DASH_VOD;
        }
        return new C131986Jb(uri, uri2, z8 ? z9 ? EnumC115985cs.ESPORTS : EnumC115985cs.GAMING : EnumC115985cs.GENERAL, enumC131996Jc, str2, str, str3, str4, str5, C6J3.AUDIO_VIDEO.toString(), str6, str7, map, i, i2, i3, j, j2, z2, z3, z4, z5, z6, z7);
    }

    public static C131986Jb A01(Uri uri, String str, Map map) {
        return new C131986Jb(uri, null, EnumC115985cs.GENERAL, EnumC131996Jc.PROGRESSIVE, str, null, "", "", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, C6J3.AUDIO_VIDEO.toString(), null, null, map, -1, -1, -1, -1L, -1L, false, false, false, false, false, false);
    }

    public static boolean A02(Uri uri) {
        if (uri == null) {
            return false;
        }
        String string = uri.toString();
        return string.contains(".mpd") && string.contains("live-dash");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair A03() {
        String str;
        Uri uri;
        boolean z = false;
        if ((this.A08 == EnumC131996Jc.DASH_LIVE) && ((uri = this.A06) == null || TextUtils.isEmpty(uri.toString()))) {
            str = "DashLive with null or empty url";
        } else if (this.A08 == EnumC131996Jc.PROGRESSIVE) {
            Uri uri2 = this.A06;
            if (uri2 == null) {
                str = "Progressive with null url";
            } else if (uri2.getPath() == null) {
                str = "Progressive with null url path";
            } else if (this.A06.getPath().endsWith(".mpd")) {
                str = "Progressive with MPD";
            }
        } else if (this.A06 == null && TextUtils.isEmpty(this.A0B)) {
            str = "VOD with null url and empty manifest";
        } else {
            z = true;
            str = "";
        }
        return new Pair(z, str);
    }

    public boolean A04() {
        List list = this.A0M;
        if (list != null) {
            for (int i = 0; i < list.toArray().length; i++) {
                if (!C18N.A0w(list, i).startsWith("av01")) {
                }
            }
        }
        String str = this.A0I;
        if (str != null) {
            return str.startsWith("av01");
        }
        String str2 = this.A0B;
        return str2 != null && str2.contains("codecs=\"av01");
    }

    public boolean A05() {
        String str = this.A0B;
        return str != null && str.contains(AbstractC50862Ofx.A00(149));
    }

    public boolean A06() {
        boolean zContains;
        List list = this.A0M;
        if (list != null) {
            for (int i = 0; i < list.toArray().length; i++) {
                if (C18N.A0w(list, i).startsWith("vp9") || C18N.A0w(list, i).startsWith("vp09")) {
                    return true;
                }
            }
        }
        String str = this.A0I;
        if (str != null) {
            if (!str.startsWith("vp9")) {
                zContains = str.startsWith("vp09");
            }
            return true;
        }
        String str2 = this.A0B;
        if (str2 != null) {
            zContains = str2.contains("codecs=\"vp");
        }
        return zContains;
    }

    public boolean equals(Object obj) {
        Uri uri;
        Uri uri2;
        String str;
        String str2;
        EnumC115985cs enumC115985cs;
        EnumC115985cs enumC115985cs2;
        if (this != obj) {
            if (obj instanceof C131986Jb) {
                C131986Jb c131986Jb = (C131986Jb) obj;
                if (this.A08 != c131986Jb.A08 || (((uri = this.A06) != (uri2 = c131986Jb.A06) && (uri == null || !uri.equals(uri2))) || (((str = this.A0K) != (str2 = c131986Jb.A0K) && (str == null || !str.equals(str2))) || ((enumC115985cs = this.A07) != (enumC115985cs2 = c131986Jb.A07) && (enumC115985cs == null || !enumC115985cs.equals(enumC115985cs2)))))) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A08.hashCode() * 31;
        String str = this.A0K;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Uri uri = this.A06;
        int iHashCode3 = (iHashCode2 + (uri != null ? uri.hashCode() : 0)) * 31;
        EnumC115985cs enumC115985cs = this.A07;
        return iHashCode3 + (enumC115985cs != null ? enumC115985cs.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Type: ");
        sb.append(this.A08);
        String str = this.A0K;
        if (str != null) {
            sb.append("\n\tId: ");
            sb.append(str);
        }
        Uri uri = this.A06;
        if (uri != null) {
            sb.append("\n\tUri: ");
            sb.append(uri);
        }
        String str2 = this.A0C;
        if (str2 != null) {
            sb.append("\n\tOrigin: ");
            sb.append(str2);
        }
        String str3 = this.A0D;
        if (str3 != null) {
            sb.append("\n\tSubOrigin: ");
            sb.append(str3);
        }
        String str4 = this.A0E;
        if (str4 != null) {
            sb.append("\n\tPrefetchOrigin: ");
            sb.append(str4);
        }
        sb.append("\n\tDashMPD: ");
        String str5 = this.A0B;
        sb.append(str5 == null ? "NULL" : Integer.valueOf(str5.length()));
        String str6 = this.A0I;
        if (str6 != null) {
            sb.append("\n\tCodec: ");
            sb.append(str6);
        }
        List list = this.A0M;
        if (list != null) {
            sb.append("\n\tCodecs: ");
            sb.append(list);
        }
        Uri uri2 = this.A05;
        if (uri2 != null) {
            sb.append("\n\tSubtitle: ");
            sb.append(uri2);
        }
        sb.append("\n\tliveLatency: ");
        sb.append(this.A03);
        sb.append("\n\tliveLatencyTolerance: ");
        sb.append(this.A04);
        sb.append("\n\tisSpherical: ");
        sb.append(this.A0T);
        sb.append("\n\tisSponsored: ");
        sb.append(this.A0U);
        sb.append("\n\tisAdBreak: ");
        sb.append(this.A0O);
        sb.append("\n\tisLiveTraceEnabled: ");
        sb.append(this.A0S);
        sb.append("\n\trenderMode: ");
        sb.append(this.A0G);
        sb.append("\n\tisBroadcast: ");
        sb.append(this.A0Q);
        sb.append("\n\tcontentType: ");
        sb.append(this.A07);
        sb.append("\n\tisAudioDataListenerEnabled: ");
        sb.append(this.A0P);
        sb.append("\n\tliveViewerCount: ");
        sb.append(this.A00);
        return sb.toString();
    }
}
