package p000X;

import android.graphics.Color;
import android.widget.ImageView;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.text.NumberFormat;
import java.text.ParseException;

/* renamed from: X.Aql, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22737Aql {
    public static final ThreadLocal A04 = new LBT("#%");
    public static final ThreadLocal A02 = new LBT("#px");
    public static final ThreadLocal A00 = new LBT("#dp");
    public static final ThreadLocal A03 = new LBT("#sp");
    public static final ThreadLocal A01 = new LBT("#");

    public static final float A00(float f) {
        return Math.round(f * ((HY0.A0D == null ? HY0.A00() : HY0.A0D).A00.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static final float A01(String str) {
        C24750yX.A0G(str, 0);
        try {
            return ((NumberFormat) A04.get()).parse(str).floatValue() * 100.0f;
        } catch (ParseException e) {
            throw new C39712Ith(AbstractC10760Rg.A0Z("can't parse pixel value: ", str), e);
        }
    }

    public static final float A02(String str) {
        ThreadLocal threadLocal;
        C24750yX.A0G(str, 0);
        try {
            if (str.endsWith("dp")) {
                threadLocal = A00;
            } else {
                if (str.endsWith("px")) {
                    return ((NumberFormat) A02.get()).parse(str).floatValue();
                }
                if (str.endsWith("sp")) {
                    return Math.round(((NumberFormat) A03.get()).parse(str).floatValue() * (HY0.A0D == null ? HY0.A00() : HY0.A0D).A00.getResources().getDisplayMetrics().scaledDensity);
                }
                if (str.endsWith("%")) {
                    return A01(str);
                }
                threadLocal = A01;
            }
            return A00(((NumberFormat) threadLocal.get()).parse(str).floatValue());
        } catch (NumberFormatException e) {
            throw new C39712Ith(AbstractC10760Rg.A0Z("can't parse pixel value: ", str), e);
        } catch (ParseException e2) {
            throw new C39712Ith(AbstractC10760Rg.A0Z("can't parse pixel value: ", str), e2);
        }
    }

    public static final float A03(String str) throws C39712Ith {
        try {
            return ((NumberFormat) A03.get()).parse(str).floatValue();
        } catch (ParseException e) {
            throw new C39712Ith(AbstractC10760Rg.A0Z("can't parse scaled pixel value: ", str), e);
        }
    }

    public static final int A04(String str) throws C39712Ith {
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException e) {
            throw new C39712Ith(AbstractC10760Rg.A0Z("can't parse color value: ", str), e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final int A05(String str) throws C39712Ith {
        switch (str.hashCode()) {
            case -1078030475:
                if (str.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM)) {
                    return 2;
                }
                break;
            case 3154575:
                if (str.equals("full")) {
                    return 0;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    return 1;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    return 3;
                }
                break;
        }
        throw AbstractC22357AkI.A0g("Can't parse unknown datetime format: ", str);
    }

    public static final int A06(String str) throws C39712Ith {
        int iHashCode = str.hashCode();
        if (iHashCode != -1364013995) {
            if (iHashCode != 100571) {
                if (iHashCode == 109757538 && str.equals("start")) {
                    return 8388611;
                }
            } else if (str.equals("end")) {
                return 8388613;
            }
        } else if (str.equals("center")) {
            return 1;
        }
        throw AbstractC22357AkI.A0g("can't parse unknown textAlign: ", str);
    }

    public static final int A07(String str) throws C39712Ith {
        int iHashCode = str.hashCode();
        if (iHashCode != 3212) {
            if (iHashCode != 3592) {
                if (iHashCode == 3677 && str.equals("sp")) {
                    return 2;
                }
            } else if (str.equals("px")) {
                return 0;
            }
        } else if (str.equals("dp")) {
            return 1;
        }
        throw AbstractC22357AkI.A0g("can't parse unknown textUniSize: ", str);
    }

    public static final int A08(String str, int i) {
        return (str == null || str.length() == 0) ? i : A04(str);
    }

    public static final ImageView.ScaleType A09(String str) throws C39712Ith {
        C24750yX.A0G(str, 0);
        int iHashCode = str.hashCode();
        if (iHashCode != -1881872635) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && str.equals("contain")) {
                    return ImageView.ScaleType.FIT_CENTER;
                }
            } else if (str.equals("cover")) {
                return ImageView.ScaleType.CENTER_CROP;
            }
        } else if (str.equals("stretch")) {
            return ImageView.ScaleType.FIT_XY;
        }
        throw AbstractC22357AkI.A0g("can't parse unknown scaleType: ", str);
    }

    public static final C22960AuX A0A(String str) throws NumberFormatException {
        float fA02;
        Integer num;
        if ("auto".equalsIgnoreCase(str)) {
            C22960AuX c22960AuX = C22960AuX.A02;
            C24750yX.A0F(c22960AuX);
            return c22960AuX;
        }
        if (str.endsWith("%")) {
            fA02 = Float.parseFloat(C24750yX.A05(str, 0, str.length() - 1));
            num = C0RG.A01;
        } else {
            fA02 = A02(str);
            num = C0RG.A00;
        }
        return new C22960AuX(num, fA02);
    }
}
