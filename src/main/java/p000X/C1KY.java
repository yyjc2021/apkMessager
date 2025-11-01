package p000X;

import android.os.Build;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.io.IOException;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.legacy.MediaCodecVideoDecoder;

/* renamed from: X.1KY */
/* loaded from: classes2.dex */
public final class C1KY {
    public static C1KY A09;
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public C0GE A07;
    public final C29591Ka A08;

    /* JADX WARN: Code restructure failed: missing block: B:196:0x0142, code lost:
    
        if (r3.A04 == 0) goto L188;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0289  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1KY() throws IOException {
        boolean z;
        C1KZ c1kz;
        boolean z2;
        C29591Ka c29591Ka;
        int[] iArr;
        int iA00;
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr2;
        this.A00 = "N/A";
        this.A01 = "others";
        this.A06 = false;
        this.A02 = false;
        this.A03 = false;
        this.A04 = false;
        this.A05 = false;
        if (A01()) {
            C29591Ka c29591Ka2 = new C1KZ().A00;
            if (c29591Ka2.A07) {
                c29591Ka2.A02 = c29591Ka2.A03 + c29591Ka2.A00 + c29591Ka2.A06;
                c29591Ka2.A0B = c29591Ka2.A0A;
            }
            this.A08 = c29591Ka2;
            return;
        }
        C0GE c0ge = new C0GE();
        this.A07 = c0ge;
        String str = c0ge.A00;
        this.A00 = str;
        this.A01 = c0ge.A01;
        String str2 = Build.BRAND;
        if (!"samsung".equals(str2)) {
            z = "samsung".equals(Build.MANUFACTURER);
        }
        this.A06 = z;
        this.A02 = "google".equals(str2);
        this.A03 = "huawei".equals(str2.toLowerCase(Locale.US)) || "HONOR".equals(str2);
        this.A04 = "lge".equals(str2);
        this.A05 = "mos".equals(Build.DEVICE);
        if (str.equals("msm8952") && AbstractC29601Kb.A00() == 6) {
            str = "msm8956";
        }
        this.A00 = str;
        String str3 = this.A01;
        if ("qualcomm".equals(str3)) {
            c1kz = new C1KZ();
            z2 = true;
            int i5 = 4;
            if ("kona".equals(str) || "lahaina".equals(str)) {
                c1kz = new C1KZ();
                C29591Ka c29591Ka3 = c1kz.A00;
                c29591Ka3.A06 = 1;
                c29591Ka3.A0D = new int[]{844800, 2841600};
                c29591Ka3.A08 = true;
                c1kz.A00(new int[]{710400, 2419200}, 3, 4);
                iArr2 = new int[]{300000, 1804800};
            } else if ("lito".equals(str)) {
                c1kz = new C1KZ();
                C29591Ka c29591Ka4 = c1kz.A00;
                c29591Ka4.A06 = 1;
                c29591Ka4.A0D = new int[]{806400, 2400000};
                c29591Ka4.A08 = true;
                i5 = 6;
                c1kz.A00(new int[]{652800, 2208000}, 1, 6);
                iArr2 = new int[]{300000, 1804800};
            } else if ("msmnile".equals(str)) {
                c1kz = new C1KZ();
                C29591Ka c29591Ka5 = c1kz.A00;
                c29591Ka5.A06 = 1;
                c29591Ka5.A0D = new int[]{825600, 2841600};
                c29591Ka5.A08 = true;
                c1kz.A00(new int[]{710400, 2419200}, 3, 4);
                iArr2 = new int[]{300000, 1785600};
            } else if ("msm8994".equals(str)) {
                c1kz.A00(new int[]{384000, 1958400}, 4, 4);
                iArr2 = new int[]{384000, 1555200};
            } else if ("msm8956".equals(str)) {
                c1kz.A00(new int[]{400000, 1804800}, 2, 4);
                iArr2 = new int[]{400000, 1401600};
            } else {
                if ("msm8992".equals(str)) {
                    c1kz.A00(new int[]{384000, 1824000}, 2, 4);
                    iArr2 = new int[]{384000, 1440000};
                }
                c1kz = new C1KZ();
                iA00 = AbstractC29601Kb.A00();
                if (iA00 > 0) {
                    if (iA00 == 1) {
                        int[] iArrA02 = AbstractC29601Kb.A02(0);
                        C29591Ka c29591Ka6 = c1kz.A00;
                        c29591Ka6.A02 = 1;
                        c29591Ka6.A0B = iArrA02;
                    } else {
                        int i6 = iA00 - 1;
                        int i7 = 1;
                        int[] iArrA022 = AbstractC29601Kb.A02(0);
                        int i8 = i6 - 1;
                        int[] iArrA023 = AbstractC29601Kb.A02(i6);
                        while (i7 < i8) {
                            if (iArrA022[0] < 0) {
                                iArrA022 = AbstractC29601Kb.A02(i7);
                                i7++;
                            } else if (iArrA023[0] >= 0) {
                                break;
                            }
                            if (iArrA023[0] < 0) {
                                iArrA023 = AbstractC29601Kb.A02(i8);
                                i8--;
                            }
                        }
                        int i9 = iArrA022[0];
                        int i10 = iArrA023[0];
                        if (i9 < 0) {
                            iArrA023 = i10 < 0 ? new int[]{-1, -1} : iArrA023;
                            C29591Ka c29591Ka7 = c1kz.A00;
                            c29591Ka7.A02 = iA00;
                            c29591Ka7.A0B = iArrA023;
                        } else if (i10 < 0 || (i = iArrA022[1]) == (i2 = iArrA023[1])) {
                            C29591Ka c29591Ka8 = c1kz.A00;
                            c29591Ka8.A02 = iA00;
                            c29591Ka8.A0B = iArrA022;
                        } else {
                            int i11 = iA00 / 2;
                            if (i > i2) {
                                int i12 = iA00 / 2;
                                int i13 = 0;
                                if (i7 - 1 <= i8 + 1) {
                                    i13 = i12;
                                    i12 = 0;
                                }
                                int[] iArr3 = {i12, i13};
                                c1kz = new C1KZ();
                                c1kz.A00(iArrA022, i11, iArr3[0]);
                                c1kz.A01(iArrA023, i11, iArr3[1]);
                            } else {
                                int i14 = iA00 / 2;
                                int i15 = 0;
                                if (i8 + 1 <= i7 - 1) {
                                    i15 = i14;
                                    i14 = 0;
                                }
                                int[] iArr4 = {i14, i15};
                                c1kz = new C1KZ();
                                c1kz.A00(iArrA023, i11, iArr4[0]);
                                c1kz.A01(iArrA022, i11, iArr4[1]);
                            }
                        }
                    }
                }
            }
            c1kz.A01(iArr2, i5, 0);
            c29591Ka = c1kz.A00;
            c29591Ka.A09 = z2;
        } else if ("samsung".equals(str3)) {
            c1kz = new C1KZ();
            iA00 = AbstractC29601Kb.A00();
            if (iA00 > 0) {
            }
        } else {
            if ("mediatek".equals(str3)) {
                c1kz = new C1KZ();
                if ("mt6797".equals(str)) {
                    c1kz = new C1KZ();
                    C29591Ka c29591Ka9 = c1kz.A00;
                    c29591Ka9.A06 = 2;
                    c29591Ka9.A0D = new int[]{338000, 2314000};
                    c29591Ka9.A08 = true;
                    c1kz.A00(new int[]{325000, 1846000}, 4, 4);
                    iArr = new int[]{221000, 1391000};
                } else if ("mt6771".equals(str)) {
                    c1kz.A00(new int[]{793000, 1989000}, 4, 4);
                    iArr = new int[]{793000, 1989000};
                }
                c1kz.A01(iArr, 4, 0);
                c1kz.A00.A09 = true;
            } else if (!"hisilicon".equals(str3) && "google".equals(str3) && "tensor g3".equals(str)) {
                c1kz = new C1KZ();
                int[] iArr5 = {MediaCodecVideoDecoder.DEQUEUE_INPUT_TIMEOUT, 2914000};
                z2 = true;
                c29591Ka = c1kz.A00;
                c29591Ka.A06 = 1;
                c29591Ka.A0D = iArr5;
                c29591Ka.A08 = true;
                c1kz.A00(new int[]{402000, 2367000}, 4, 4);
                c1kz.A01(new int[]{324000, 1704000}, 4, 0);
                c29591Ka.A09 = z2;
            }
            c1kz = new C1KZ();
            iA00 = AbstractC29601Kb.A00();
            if (iA00 > 0) {
            }
        }
        C29591Ka c29591Ka10 = c1kz.A00;
        boolean z3 = c29591Ka10.A07;
        if (z3) {
            c29591Ka10.A02 = c29591Ka10.A03 + c29591Ka10.A00 + c29591Ka10.A06;
            c29591Ka10.A0B = c29591Ka10.A0A;
        }
        this.A08 = c29591Ka10;
        String str4 = this.A00;
        if (!z3) {
            return;
        }
        int i16 = c29591Ka10.A02;
        if (i16 == 10) {
            if (str4.startsWith("mt")) {
                c29591Ka10.A03 = 2;
                c29591Ka10.A05 = 4;
                c29591Ka10.A00 = 4;
                if (c29591Ka10.A04 == 0) {
                    i3 = 6;
                    c29591Ka10.A01 = i3;
                    return;
                } else {
                    i4 = 8;
                    c29591Ka10.A04 = i4;
                    return;
                }
            }
            return;
        }
        if (i16 == 8) {
            if (!str4.equals("exynos7885")) {
                return;
            }
            i3 = 2;
            c29591Ka10.A03 = 2;
            i4 = 6;
        } else {
            if (i16 != 6 || !str4.startsWith("exynos")) {
                return;
            }
            i3 = 2;
            c29591Ka10.A03 = 2;
            i4 = 4;
        }
        c29591Ka10.A00 = i4;
    }

    public static synchronized C1KY A00() {
        C1KY c1ky;
        c1ky = A09;
        if (c1ky == null) {
            c1ky = new C1KY();
            A09 = c1ky;
        }
        return c1ky;
    }

    public static boolean A01() {
        String str;
        try {
            str = Build.FINGERPRINT;
        } catch (Error | Exception unused) {
        }
        if (str.startsWith("generic") || str.startsWith(XplatRemoteAsset.UNKNOWN) || Build.MODEL.contains("google_sdk")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("Emulator") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
            return true;
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("chip_name", this.A00);
            String str = this.A01;
            jSONObjectA15.put("chip_vendor", str);
            jSONObjectA15.put("platform_qualcomm", "qualcomm".equals(str));
            jSONObjectA15.put("platform_samsung", "samsung".equals(str));
            jSONObjectA15.put("platform_mediatek", "mediatek".equals(str));
            jSONObjectA15.put("platform_spreadtrum", AnonymousClass000.A00(146).equals(str));
            jSONObjectA15.put("platform_hisilicon", "hisilicon".equals(str));
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
