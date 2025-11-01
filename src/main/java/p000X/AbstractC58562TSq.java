package p000X;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Map;

/* renamed from: X.TSq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58562TSq {
    public final String A00;

    public AbstractC58562TSq(Object obj) {
        this.A00 = AnonymousClass001.A0Y(obj);
    }

    public static TC4 A00() {
        return new TC4(null, true);
    }

    public static TC4 A01(Object obj) {
        return new TC4(obj, false);
    }

    public static void A02(Map map, String str) {
        int i;
        if (map.containsKey(str)) {
            return;
        }
        C40738JQh c40738JQh = new C40738JQh();
        String str2 = str;
        char c = '\uffff';
        switch (str.hashCode()) {
            case -1536685117:
                if (str.equals("sans-serif")) {
                    c = 0;
                    break;
                }
                break;
            case -264127297:
                if (str.equals(AbstractC22351AkC.A00(14))) {
                    c = 1;
                    break;
                }
                break;
            case -245873053:
                if (str.equals(AbstractC36434HSp.A00(396))) {
                    c = 2;
                    break;
                }
                break;
            case 0:
                if (str.equals("")) {
                    c = 3;
                    break;
                }
                break;
            case 951357813:
                if (str.equals(AbstractC36434HSp.A00(395))) {
                    c = 4;
                    break;
                }
                break;
            case 960509580:
                if (str.equals(AbstractC36434HSp.A00(24))) {
                    c = 5;
                    break;
                }
                break;
            case 1034014621:
                if (str.equals("sans-serif-condensed")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
                c40738JQh.A01 = "Roboto";
                break;
            case 1:
                c40738JQh.A01 = "Roboto";
                i = 500;
                c40738JQh.A00 = Integer.valueOf(i);
                break;
            case 2:
                c40738JQh.A01 = "Roboto";
                i = 100;
                c40738JQh.A00 = Integer.valueOf(i);
                break;
            case 4:
                c40738JQh.A01 = "Roboto";
                i = 900;
                c40738JQh.A00 = Integer.valueOf(i);
                break;
            case 5:
                c40738JQh.A01 = "Roboto";
                i = MapboxConstants.ANIMATION_DURATION;
                c40738JQh.A00 = Integer.valueOf(i);
                break;
            case 6:
                str2 = "Roboto-condensed";
            default:
                c40738JQh.A01 = str2;
                break;
        }
        map.put(str, c40738JQh);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r2 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TC4 A03() {
        Integer numA00;
        if (!(this instanceof SMQ)) {
            if (this instanceof SMK) {
                return A01(Integer.valueOf((((SMK) this).A00.getStyle() & 1) != 0 ? 700 : 400));
            }
            return this instanceof SMH ? A01(null) : A00();
        }
        SMQ smq = (SMQ) this;
        Layout layout = smq.A01;
        boolean z = false;
        if (layout != null) {
            TextPaint textPaint = new TextPaint();
            textPaint.set(layout.getPaint());
            TypefaceSpan typefaceSpan = smq.A02;
            typefaceSpan.updateDrawState(textPaint);
            Typeface typeface = textPaint.getTypeface();
            boolean zIsFakeBoldText = textPaint.isFakeBoldText();
            if ((typeface == null && (typeface = typefaceSpan.getTypeface()) == null) || smq.A03 == null) {
                String family = typefaceSpan.getFamily();
                if (family != null && smq.A03 != null) {
                    Map map = TRc.A00;
                    A02(map, family);
                    C40738JQh c40738JQh = (C40738JQh) map.get(family);
                    if (c40738JQh != null) {
                        numA00 = c40738JQh.A00;
                    }
                }
                z = true;
            } else {
                numA00 = TRc.A00(smq.A00, typeface);
            }
            if ((numA00 == null || numA00.intValue() < 700) && zIsFakeBoldText) {
                numA00 = 700;
            }
            return new TC4(numA00, false);
        }
        return new TC4(null, z);
    }
}
