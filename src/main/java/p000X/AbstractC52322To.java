package p000X;

import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.2To, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC52322To {
    public static final Integer A00(C2TI c2ti) {
        int i;
        if (c2ti == null) {
            return null;
        }
        switch (c2ti.ordinal()) {
            case 1:
                i = 201;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 12:
            case 24:
            case 26:
            case 27:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                return null;
            case 7:
                i = 23;
                break;
            case 8:
                i = 24;
                break;
            case 9:
                i = 20;
                break;
            case 10:
                i = 17;
                break;
            case 11:
                i = 18;
                break;
            case 13:
                i = 19;
                break;
            case 14:
                i = 21;
                break;
            case 15:
                i = 22;
                break;
            case 16:
                i = 26;
                break;
            case 17:
                i = 152;
                break;
            case 18:
                i = 153;
                break;
            case 19:
                i = MapboxConstants.ANIMATION_DURATION_SHORT;
                break;
            case 20:
                i = 151;
                break;
            case 21:
                i = 154;
                break;
            case 22:
                i = 155;
                break;
            case 23:
                i = 6;
                break;
            case 25:
                i = 2;
                break;
            case 28:
                i = 5;
                break;
            case 30:
                i = 4;
                break;
            case 31:
                i = 1;
                break;
            case 32:
                i = 14;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 3;
                break;
            case 36:
                i = 16;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 15;
                break;
        }
        return Integer.valueOf(i);
    }
}
