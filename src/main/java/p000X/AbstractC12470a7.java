package p000X;

import com.mapbox.mapboxsdk.C0424R;
import java.text.BreakIterator;

/* renamed from: X.0a7 */
/* loaded from: classes.dex */
public abstract class AbstractC12470a7 {
    public static boolean A01(int i) {
        if (i < 48) {
            return false;
        }
        if (i <= 57) {
            return true;
        }
        if (i < 65) {
            return false;
        }
        if (i > 70) {
            return i >= 97 && i <= 102;
        }
        return true;
    }

    public static boolean A02(int i) {
        if (i == 33 || i == 36 || i == 59 || i == 61) {
            return true;
        }
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
                return true;
            default:
                return false;
        }
    }

    public static boolean A03(int i) {
        int i2;
        boolean z;
        if (i >= 65) {
            if (i > 90) {
                if (i >= 97) {
                    i2 = 122;
                    if (i <= i2) {
                    }
                }
                z = false;
            }
            z = true;
        } else {
            if (i >= 48) {
                i2 = 57;
                if (i <= i2) {
                    z = true;
                }
            }
            z = false;
        }
        return z || i == 45 || i == 46 || i == 95 || i == 126;
    }

    public static void A00(String str, BreakIterator breakIterator) {
        int length = str.length();
        int iCurrent = breakIterator.current();
        if (iCurrent >= length || iCurrent == -1) {
            throw AnonymousClass001.A0L("Hex string must have 2 characters, found 0");
        }
        int iCodePointAt = str.codePointAt(iCurrent);
        if (!A01(iCodePointAt)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("First hex string character ", new String(new int[]{iCodePointAt}, 0, 1), " is not a valid hex digit"));
        }
        int next = breakIterator.next();
        if (next >= length || next == -1) {
            throw AnonymousClass001.A0L("Hex string must have 2 characters, found 1");
        }
        int iCodePointAt2 = str.codePointAt(next);
        if (!A01(iCodePointAt2)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0k("Second hex string character ", new String(new int[]{iCodePointAt2}, 0, 1), " is not a valid hex digit"));
        }
    }
}
