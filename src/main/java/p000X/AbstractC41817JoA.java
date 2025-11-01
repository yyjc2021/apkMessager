package p000X;

import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.JoA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41817JoA {
    public static final int A00(C6HV c6hv) {
        if (c6hv == null) {
            return 999;
        }
        switch (c6hv.ordinal()) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
                return 0;
            case 12:
            case 14:
                return 5;
            case 13:
                return 7;
            case 31:
            case 32:
                return 2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return 16;
            case 69:
                return 26;
            default:
                return 999;
        }
    }

    public static final int A01(C6HV c6hv, boolean z) {
        if (c6hv != null) {
            switch (c6hv.ordinal()) {
                case 1:
                case 12:
                case 13:
                case 14:
                    return !z ? 0 : 998;
                case 2:
                case 3:
                case 31:
                case 32:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case 69:
                    return z ? 1 : 998;
            }
        }
        return 999;
    }

    public static void A02(C62112rg c62112rg, C6HV c6hv, boolean z) {
        c62112rg.A69("major_entry_point", Integer.valueOf(A00(c6hv)));
        c62112rg.A69("minor_entry_point", Integer.valueOf(A01(c6hv, z)));
    }
}
