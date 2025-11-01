package p000X;

import android.text.TextUtils;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* renamed from: X.6Mc */
/* loaded from: classes4.dex */
public final class C132756Mc {
    public static final C132756Mc A0g = new C132756Mc(new C133136No());
    public int A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final int A0M;
    public final int A0N;
    public final int A0O;
    public final int A0P;
    public final int A0Q;
    public final long A0R;
    public final C133286Oe A0S;
    public final DrmInitData A0T;
    public final C6OY A0U;
    public final Object A0V;
    public final String A0W;
    public final String A0X;
    public final String A0Y;
    public final String A0Z;
    public final String A0a;
    public final String A0b;
    public final List A0c;
    public final List A0d;
    public final boolean A0e;
    public final byte[] A0f;

    /* JADX WARN: Removed duplicated region for block: B:134:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C132756Mc(C133136No c133136No) {
        C7ZW c7zw;
        String str;
        int i;
        String str2;
        this.A0Y = c133136No.A0W;
        String strA0K = Util.A0K(c133136No.A0Y);
        this.A0a = strA0K;
        List listM411of = c133136No.A0b;
        if (listM411of.isEmpty() && (str2 = c133136No.A0X) != null) {
            listM411of = ImmutableList.m411of((Object) new C7ZW(strA0K, str2));
        } else {
            if (!listM411of.isEmpty() && c133136No.A0X == null) {
                this.A0d = listM411of;
                Iterator it = listM411of.iterator();
                while (true) {
                    if (it.hasNext()) {
                        c7zw = (C7ZW) it.next();
                        if (TextUtils.equals(c7zw.A00, strA0K)) {
                            break;
                        }
                    } else {
                        c7zw = (C7ZW) C18N.A0p(listM411of);
                        break;
                    }
                }
                str = c7zw.A01;
                this.A0Z = str;
                this.A0M = c133136No.A0K;
                this.A0J = c133136No.A0H;
                int i2 = c133136No.A03;
                this.A04 = i2;
                int i3 = c133136No.A0G;
                this.A0I = i3;
                this.A05 = i3 != -1 ? i3 : i2;
                this.A0W = c133136No.A0U;
                this.A0U = c133136No.A0S;
                this.A0V = c133136No.A0T;
                this.A0X = c133136No.A0V;
                this.A0b = c133136No.A0Z;
                this.A0E = c133136No.A0C;
                this.A0F = c133136No.A0D;
                List list = c133136No.A0a;
                this.A0c = list == null ? Collections.emptyList() : list;
                DrmInitData drmInitData = c133136No.A0R;
                this.A0T = drmInitData;
                this.A0R = c133136No.A0P;
                this.A0e = c133136No.A0c;
                this.A0Q = c133136No.A0O;
                this.A0D = c133136No.A0B;
                this.A0A = c133136No.A08;
                this.A09 = c133136No.A07;
                this.A01 = c133136No.A00;
                int i4 = c133136No.A0I;
                this.A0K = i4 == -1 ? 0 : i4;
                float f = c133136No.A01;
                this.A02 = f == -1.0f ? 1.0f : f;
                this.A0f = c133136No.A0d;
                this.A0N = c133136No.A0L;
                this.A0S = c133136No.A0Q;
                this.A0G = c133136No.A0E;
                this.A06 = c133136No.A04;
                this.A0L = c133136No.A0J;
                this.A0H = c133136No.A0F;
                int i5 = c133136No.A09;
                this.A0B = i5 == -1 ? 0 : i5;
                int i6 = c133136No.A0A;
                this.A0C = i6 != -1 ? i6 : 0;
                this.A03 = c133136No.A02;
                this.A08 = c133136No.A06;
                this.A0O = c133136No.A0M;
                this.A0P = c133136No.A0N;
                i = c133136No.A05;
                if (i != 0 && drmInitData != null) {
                    this.A07 = 1;
                    return;
                }
                this.A07 = i;
            }
            if (!listM411of.isEmpty() || c133136No.A0X != null) {
                for (int i7 = 0; i7 < listM411of.size(); i7++) {
                    if (!((C7ZW) listM411of.get(i7)).A01.equals(c133136No.A0X)) {
                    }
                }
                AbstractC116205dI.A06(false);
                throw C0RU.createAndThrow();
            }
        }
        this.A0d = listM411of;
        str = c133136No.A0X;
        this.A0Z = str;
        this.A0M = c133136No.A0K;
        this.A0J = c133136No.A0H;
        int i22 = c133136No.A03;
        this.A04 = i22;
        int i32 = c133136No.A0G;
        this.A0I = i32;
        this.A05 = i32 != -1 ? i32 : i22;
        this.A0W = c133136No.A0U;
        this.A0U = c133136No.A0S;
        this.A0V = c133136No.A0T;
        this.A0X = c133136No.A0V;
        this.A0b = c133136No.A0Z;
        this.A0E = c133136No.A0C;
        this.A0F = c133136No.A0D;
        List list2 = c133136No.A0a;
        this.A0c = list2 == null ? Collections.emptyList() : list2;
        DrmInitData drmInitData2 = c133136No.A0R;
        this.A0T = drmInitData2;
        this.A0R = c133136No.A0P;
        this.A0e = c133136No.A0c;
        this.A0Q = c133136No.A0O;
        this.A0D = c133136No.A0B;
        this.A0A = c133136No.A08;
        this.A09 = c133136No.A07;
        this.A01 = c133136No.A00;
        int i42 = c133136No.A0I;
        this.A0K = i42 == -1 ? 0 : i42;
        float f2 = c133136No.A01;
        this.A02 = f2 == -1.0f ? 1.0f : f2;
        this.A0f = c133136No.A0d;
        this.A0N = c133136No.A0L;
        this.A0S = c133136No.A0Q;
        this.A0G = c133136No.A0E;
        this.A06 = c133136No.A04;
        this.A0L = c133136No.A0J;
        this.A0H = c133136No.A0F;
        int i52 = c133136No.A09;
        this.A0B = i52 == -1 ? 0 : i52;
        int i62 = c133136No.A0A;
        this.A0C = i62 != -1 ? i62 : 0;
        this.A03 = c133136No.A02;
        this.A08 = c133136No.A06;
        this.A0O = c133136No.A0M;
        this.A0P = c133136No.A0N;
        i = c133136No.A05;
        if (i != 0) {
        }
        this.A07 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:481:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(C132756Mc c132756Mc) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String strA0e;
        if (c132756Mc == null) {
            return StrictModeDI.empty;
        }
        Joiner joinerM405on = Joiner.m405on(',');
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("id=");
        sbA0k.append(c132756Mc.A0Y);
        sbA0k.append(", mimeType=");
        sbA0k.append(c132756Mc.A0b);
        String str = c132756Mc.A0X;
        if (str != null) {
            sbA0k.append(", container=");
            sbA0k.append(str);
        }
        int i6 = c132756Mc.A05;
        if (i6 != -1) {
            sbA0k.append(", bitrate=");
            sbA0k.append(i6);
        }
        String str2 = c132756Mc.A0W;
        if (str2 != null) {
            sbA0k.append(", codecs=");
            sbA0k.append(str2);
        }
        DrmInitData drmInitData = c132756Mc.A0T;
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i7 = 0; i7 < drmInitData.A00; i7++) {
                UUID uuid = drmInitData.A02[i7].A02;
                if (uuid.equals(AbstractC51151Ol2.A01)) {
                    strA0e = "cenc";
                } else if (uuid.equals(AbstractC51151Ol2.A00)) {
                    strA0e = "clearkey";
                } else if (uuid.equals(AbstractC51151Ol2.A02)) {
                    strA0e = "playready";
                } else if (uuid.equals(AbstractC51151Ol2.A04)) {
                    strA0e = "widevine";
                } else if (uuid.equals(AbstractC51151Ol2.A03)) {
                    strA0e = "universal";
                } else {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("unknown (");
                    sbA0k2.append(uuid);
                    strA0e = AnonymousClass001.A0e(")", sbA0k2);
                }
                linkedHashSet.add(strA0e);
            }
            sbA0k.append(", drm=[");
            joinerM405on.appendTo(sbA0k, linkedHashSet);
            sbA0k.append(']');
        }
        int i8 = c132756Mc.A0Q;
        if (i8 != -1 && (i5 = c132756Mc.A0D) != -1) {
            C18P.A1M(", res=", "x", sbA0k, i8, i5);
        }
        int i9 = c132756Mc.A0A;
        if (i9 != -1 && (i4 = c132756Mc.A09) != -1) {
            C18P.A1M(", decRes=", "x", sbA0k, i9, i4);
        }
        float f = c132756Mc.A02;
        double d = f;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sbA0k.append(", par=");
            sbA0k.append(String.format(Locale.US, "%.3f", Float.valueOf(f)));
        }
        C133286Oe c133286Oe = c132756Mc.A0S;
        if (c133286Oe != null && (((i = c133286Oe.A05) != -1 && c133286Oe.A01 != -1) || (c133286Oe.A03 != -1 && c133286Oe.A02 != -1 && c133286Oe.A04 != -1))) {
            sbA0k.append(AbstractC36434HSp.A00(62));
            int i10 = c133286Oe.A03;
            String str3 = (i10 == -1 || (i2 = c133286Oe.A02) == -1 || (i3 = c133286Oe.A04) == -1) ? "NA/NA/NA" : String.format(Locale.US, "%s/%s/%s", i10 != 6 ? i10 != 1 ? i10 != 2 ? AbstractC10760Rg.A0V("Undefined color space ", i10) : "BT601" : "BT709" : "BT2020", i2 != 1 ? i2 != 2 ? AbstractC10760Rg.A0V("Undefined color range ", i2) : "Limited range" : "Full range", C133286Oe.A03(i3));
            if (i != -1) {
                boolean z = c133286Oe.A01 != -1;
                sbA0k.append(AbstractC10760Rg.A0k(str3, "/", z ? AbstractC10760Rg.A0B(i, c133286Oe.A01, "/") : "NA/NA"));
            }
        }
        float f2 = c132756Mc.A01;
        if (f2 != -1.0f) {
            sbA0k.append(", fps=");
            sbA0k.append(f2);
        }
        int i11 = c132756Mc.A0G;
        if (i11 != -1) {
            sbA0k.append(", maxSubLayers=");
            sbA0k.append(i11);
        }
        int i12 = c132756Mc.A06;
        if (i12 != -1) {
            sbA0k.append(", channels=");
            sbA0k.append(i12);
        }
        int i13 = c132756Mc.A0L;
        if (i13 != -1) {
            sbA0k.append(", sample_rate=");
            sbA0k.append(i13);
        }
        String str4 = c132756Mc.A0a;
        if (str4 != null) {
            sbA0k.append(", language=");
            sbA0k.append(str4);
        }
        List list = c132756Mc.A0d;
        if (!list.isEmpty()) {
            sbA0k.append(", labels=[");
            joinerM405on.appendTo(sbA0k, AbstractC29301Ir.A04(new C51024Oii(0), list));
            sbA0k.append("]");
        }
        int i14 = c132756Mc.A0M;
        if (i14 != 0) {
            sbA0k.append(", selectionFlags=[");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if ((i14 & 4) != 0) {
                arrayListA0t.add("auto");
            }
            if ((i14 & 1) != 0) {
                arrayListA0t.add("default");
            }
            if ((i14 & 2) != 0) {
                arrayListA0t.add("forced");
            }
            joinerM405on.appendTo(sbA0k, arrayListA0t);
            sbA0k.append("]");
        }
        int i15 = c132756Mc.A0J;
        if (i15 != 0) {
            sbA0k.append(", roleFlags=[");
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if ((i15 & 1) != 0) {
                arrayListA0t2.add("main");
            }
            if ((i15 & 2) != 0) {
                arrayListA0t2.add("alt");
            }
            if ((i15 & 4) != 0) {
                arrayListA0t2.add("supplementary");
            }
            if ((i15 & 8) != 0) {
                arrayListA0t2.add("commentary");
            }
            if ((i15 & 16) != 0) {
                arrayListA0t2.add("dub");
            }
            if ((i15 & 32) != 0) {
                arrayListA0t2.add("emergency");
            }
            if ((i15 & 64) != 0) {
                arrayListA0t2.add("caption");
            }
            if ((i15 & 128) != 0) {
                arrayListA0t2.add("subtitle");
            }
            if ((i15 & 256) != 0) {
                arrayListA0t2.add("sign");
            }
            if ((i15 & 512) != 0) {
                arrayListA0t2.add("describes-video");
            }
            if ((i15 & 1024) != 0) {
                arrayListA0t2.add("describes-music");
            }
            if ((i15 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
                arrayListA0t2.add("enhanced-intelligibility");
            }
            if ((i15 & 4096) != 0) {
                arrayListA0t2.add("transcribes-dialog");
            }
            if ((i15 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                arrayListA0t2.add("easy-read");
            }
            if ((i15 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
                arrayListA0t2.add("trick-play");
            }
            if ((32768 & i15) != 0) {
                arrayListA0t2.add("auxiliary");
            }
            joinerM405on.appendTo(sbA0k, arrayListA0t2);
            sbA0k.append("]");
        }
        Object obj = c132756Mc.A0V;
        if (obj != null) {
            sbA0k.append(", customData=");
            sbA0k.append(obj);
        }
        if ((i15 & Constants.LOAD_RESULT_PGO) != 0) {
            sbA0k.append(", auxiliaryTrackType=");
            sbA0k.append("undefined");
        }
        return sbA0k.toString();
    }

    public boolean A01(C132756Mc c132756Mc) {
        List list = this.A0c;
        int size = list.size();
        List list2 = c132756Mc.A0c;
        if (size != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        int i;
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C132756Mc c132756Mc = (C132756Mc) obj;
                int i2 = this.A00;
                if ((i2 == 0 || (i = c132756Mc.A00) == 0 || i2 == i) && this.A0M == c132756Mc.A0M && this.A0J == c132756Mc.A0J && this.A04 == c132756Mc.A04 && this.A0I == c132756Mc.A0I && this.A0E == c132756Mc.A0E && this.A0R == c132756Mc.A0R && this.A0Q == c132756Mc.A0Q && this.A0D == c132756Mc.A0D && this.A0A == c132756Mc.A0A && this.A09 == c132756Mc.A09 && this.A0K == c132756Mc.A0K && this.A0N == c132756Mc.A0N && this.A0G == c132756Mc.A0G && this.A06 == c132756Mc.A06 && this.A0L == c132756Mc.A0L && this.A0H == c132756Mc.A0H && this.A0B == c132756Mc.A0B && this.A0C == c132756Mc.A0C && this.A03 == c132756Mc.A03 && this.A0O == c132756Mc.A0O && this.A0P == c132756Mc.A0P && this.A07 == c132756Mc.A07 && Float.compare(this.A01, c132756Mc.A01) == 0 && Float.compare(this.A02, c132756Mc.A02) == 0 && AbstractC57752iI.A00(this.A0Y, c132756Mc.A0Y) && AbstractC57752iI.A00(this.A0Z, c132756Mc.A0Z) && this.A0d.equals(c132756Mc.A0d) && AbstractC57752iI.A00(this.A0W, c132756Mc.A0W) && AbstractC57752iI.A00(this.A0X, c132756Mc.A0X) && AbstractC57752iI.A00(this.A0b, c132756Mc.A0b) && AbstractC57752iI.A00(this.A0a, c132756Mc.A0a) && Arrays.equals(this.A0f, c132756Mc.A0f) && AbstractC57752iI.A00(this.A0U, c132756Mc.A0U) && AbstractC57752iI.A00(this.A0S, c132756Mc.A0S) && AbstractC57752iI.A00(this.A0T, c132756Mc.A0T) && A01(c132756Mc) && AbstractC57752iI.A00(this.A0V, c132756Mc.A0V)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iA01 = ((((((((((((((((((((C18N.A01((C18N.A01((((((((((((((((((((((((((((((((((((((527 + C18P.A05(this.A0Y)) * 31) + C18P.A05(this.A0Z)) * 31) + this.A0d.hashCode()) * 31) + C18P.A05(this.A0a)) * 31) + this.A0M) * 31) + this.A0J) * 31 * 31) + this.A04) * 31) + this.A0I) * 31) + C18P.A05(this.A0W)) * 31) + AnonymousClass001.A00(this.A0U)) * 31) + AnonymousClass001.A00(this.A0V)) * 31) + C18P.A05(this.A0X)) * 31) + AbstractC93734aB.A04(this.A0b)) * 31) + this.A0E) * 31) + ((int) this.A0R)) * 31) + this.A0Q) * 31) + this.A0D) * 31) + this.A0A) * 31) + this.A09) * 31, this.A01) + this.A0K) * 31, this.A02) + this.A0N) * 31) + this.A0G) * 31) + this.A06) * 31) + this.A0L) * 31) + this.A0H) * 31) + this.A0B) * 31) + this.A0C) * 31) + this.A03) * 31) + this.A0O) * 31) + this.A0P) * 31) + this.A07;
        this.A00 = iA01;
        return iA01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Format(");
        sbA0k.append(this.A0Y);
        sbA0k.append(", ");
        sbA0k.append(this.A0Z);
        sbA0k.append(", ");
        sbA0k.append(this.A0X);
        sbA0k.append(", ");
        sbA0k.append(this.A0b);
        sbA0k.append(", ");
        sbA0k.append(this.A0W);
        sbA0k.append(", ");
        sbA0k.append(this.A05);
        sbA0k.append(", ");
        sbA0k.append(this.A0a);
        sbA0k.append(", [");
        sbA0k.append(this.A0Q);
        sbA0k.append(", ");
        sbA0k.append(this.A0D);
        sbA0k.append(", ");
        sbA0k.append(this.A01);
        sbA0k.append(", ");
        sbA0k.append(this.A0S);
        sbA0k.append("], [");
        sbA0k.append(this.A06);
        sbA0k.append(", ");
        sbA0k.append(this.A0L);
        return AnonymousClass001.A0e("])", sbA0k);
    }
}
