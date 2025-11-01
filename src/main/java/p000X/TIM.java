package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.model.ImagineSource;

/* loaded from: classes11.dex */
public abstract class TIM {
    public static final EnumC56836SXz A00(ImagineSource imagineSource) {
        switch (AbstractC22359AkK.A03(imagineSource)) {
            case 0:
                return EnumC56836SXz.A0F;
            case 1:
                return EnumC56836SXz.A0i;
            case 2:
                return EnumC56836SXz.A0g;
            case 3:
                return EnumC56836SXz.A0O;
            case 4:
            case 6:
            case 7:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 21:
            case 80:
                return EnumC56836SXz.A0X;
            case 5:
                return EnumC56836SXz.A0a;
            case 8:
            case 9:
                return EnumC56836SXz.A0e;
            case 17:
                return EnumC56836SXz.A0b;
            case 18:
                return EnumC56836SXz.A0Z;
            case 19:
                return EnumC56836SXz.A0c;
            case 20:
                return EnumC56836SXz.A0V;
            case 22:
                return EnumC56836SXz.A0w;
            case 23:
            case 24:
                return EnumC56836SXz.A09;
            case 25:
                return EnumC56836SXz.A0C;
            case 26:
            case 28:
            case 30:
            case 31:
            case 32:
            case 34:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 52:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
                return EnumC56836SXz.A0l;
            case 27:
                return EnumC56836SXz.A0o;
            case 29:
                return EnumC56836SXz.A0r;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return EnumC56836SXz.A0s;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return EnumC56836SXz.A0E;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return EnumC56836SXz.A07;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 84:
            case 86:
                return EnumC56836SXz.A0y;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return EnumC56836SXz.A0B;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return EnumC56836SXz.A01;
            case 44:
                return EnumC56836SXz.A05;
            case 45:
                return EnumC56836SXz.A06;
            case 46:
                return EnumC56836SXz.A0K;
            case 47:
                return EnumC56836SXz.A0H;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return EnumC56836SXz.A0G;
            case 49:
                return EnumC56836SXz.A0t;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return EnumC56836SXz.A0u;
            case 51:
                return EnumC56836SXz.A0J;
            case 53:
            case 54:
                return EnumC56836SXz.A02;
            case 55:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 81:
            case 82:
            case 83:
                return EnumC56836SXz.A0x;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return EnumC56836SXz.A0n;
            case 57:
                return EnumC56836SXz.A0v;
            case 58:
                return EnumC56836SXz.A04;
            case 59:
                return EnumC56836SXz.A03;
            case 60:
                return EnumC56836SXz.A0Q;
            case 61:
                return EnumC56836SXz.A0q;
            case 62:
                return EnumC56836SXz.A0P;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return EnumC56836SXz.A0p;
            case 64:
                return EnumC56836SXz.A0z;
            case 68:
                return EnumC56836SXz.A0N;
            case 85:
                return EnumC56836SXz.A0W;
            default:
                throw C18N.A16();
        }
    }

    public static final String A01(ImagineSource imagineSource) {
        C24750yX.A0G(imagineSource, 0);
        return A00(imagineSource).toString();
    }
}
