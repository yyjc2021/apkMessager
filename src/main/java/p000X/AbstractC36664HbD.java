package p000X;

import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;

/* renamed from: X.HbD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36664HbD {
    public static final Typeface A00(Typeface typeface, C36828Hdx c36828Hdx, int i, boolean z) {
        try {
            if (c36828Hdx == null) {
                return AbstractC51271Op5.A03(typeface, i, z);
            }
            List list = c36828Hdx.A06;
            EnumC99964le enumC99964le = EnumC99964le.A04;
            if (list.contains(enumC99964le)) {
                c36828Hdx.A05.add(new FontVariationAxis(enumC99964le.tag, i));
            }
            c36828Hdx.A00 = i;
            EnumC99964le enumC99964le2 = EnumC99964le.A02;
            if (list.contains(enumC99964le2)) {
                c36828Hdx.A05.add(new FontVariationAxis(enumC99964le2.tag, AbstractC36438HSt.A03(z ? 1 : 0)));
            }
            c36828Hdx.A03 = z;
            return C36828Hdx.A00(c36828Hdx);
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        if (r7.equals("normal") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r7.equals("italic") != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Typeface A01(Typeface typeface, C36828Hdx c36828Hdx, String str) {
        int weight = typeface != null ? typeface.getWeight() : 400;
        int i = 400;
        int i2 = weight > 400 ? weight - 400 : 0;
        switch (str.hashCode()) {
            case -1178781136:
                break;
            case -1078030475:
                if (str.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM)) {
                    i = 500;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            case -1039745817:
                break;
            case 3029637:
                if (str.equals("bold")) {
                    i = 700;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            case 99152071:
                if (str.equals("heavy")) {
                    i = 800;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            case 102970646:
                if (str.equals("light")) {
                    i = MapboxConstants.ANIMATION_DURATION;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            case 1223860979:
                if (str.equals("semibold")) {
                    i = 600;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            case 1734741290:
                if (str.equals("bold_italic")) {
                    i = 700;
                    return A00(typeface, c36828Hdx, Math.min(i + i2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true);
                }
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
            default:
                throw AbstractC22357AkI.A0g("Can't parse unknown typeface: ", str);
        }
    }
}
