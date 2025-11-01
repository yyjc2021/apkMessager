package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.1qt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41091qt implements C4EY {
    public static final C41091qt A00 = new C41091qt();

    @Override // p000X.C4EY
    public C22576Anv A8N(Integer num) {
        float f;
        C24750yX.A0G(num, 0);
        float f2 = 0.2f;
        switch (num.intValue()) {
            case 1:
                f = 0.8f;
                f2 = -0.4f;
                break;
            case 2:
                return new C22576Anv(0.15f, 1.0f, 0.4f);
            case 3:
                return new C22576Anv(0.45f, 0.1f, 0.2f);
            case 4:
            default:
                return new C22576Anv(0.3f, 0.1f, 0.0f);
            case 5:
                return new C22576Anv(0.0f, 0.0f, 1.0f);
            case 6:
                return new C22576Anv(0.2f, 0.12f, 0.0f);
            case 7:
                f = 0.48f;
                break;
        }
        return new C22576Anv(f, f2, 0.3f);
    }

    @Override // p000X.C4EY
    public int A8O(Integer num) {
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
            case 1:
                return 0;
            case 2:
            case 3:
                return 800;
            case 4:
                return 400;
            case 5:
            case 6:
                return 350;
            case 7:
                return MapboxConstants.ANIMATION_DURATION;
            case 8:
                return 180;
            case 9:
                return 140;
            case 10:
            case 11:
            default:
                return 100;
            case 12:
                return 240;
            case 13:
                return 200;
        }
    }

    @Override // p000X.C4EY
    public ColorData AGq(EnumC41031qn enumC41031qn) {
        int i;
        int i2;
        switch (enumC41031qn.ordinal()) {
            case 0:
            case 28:
            case 158:
            case 160:
                i = -16089857;
                i2 = -12412161;
                return new ColorData(i, i2);
            case 1:
                i = -460293;
                i2 = -13421772;
                return new ColorData(i, i2);
            case 2:
            case 18:
                i = -1;
                i2 = -13421772;
                return new ColorData(i, i2);
            case 3:
            case 65:
                i = -16777216;
                i2 = -1;
                return new ColorData(i, i2);
            case 4:
            case 23:
            case 26:
            case 71:
                i = 2139524761;
                i2 = 2140905640;
                return new ColorData(i, i2);
            case 5:
                i = -1;
                i2 = -14342360;
                return new ColorData(i, i2);
            case 6:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 167772160;
                i2 = 771751935;
                return new ColorData(i, i2);
            case 7:
                i = -8091765;
                i2 = -8091765;
                return new ColorData(i, i2);
            case 8:
                i = 201326592;
                i2 = 436207615;
                return new ColorData(i, i2);
            case 9:
                i = -3091497;
                i2 = -10131348;
                return new ColorData(i, i2);
            case 10:
            case 13:
                i = -854793;
                i2 = -13421772;
                return new ColorData(i, i2);
            case 11:
                i = 642140235;
                i2 = 872415231;
                return new ColorData(i, i2);
            case 12:
            case 17:
            case 58:
                i = -1;
                i2 = -16777216;
                return new ColorData(i, i2);
            case 14:
                i = -460293;
                i2 = -14342360;
                return new ColorData(i, i2);
            case 15:
                i = 1711276032;
                i2 = -1728053248;
                return new ColorData(i, i2);
            case 16:
                i = -1712788754;
                i2 = 536870911;
                return new ColorData(i, i2);
            case 19:
                i = -854793;
                i2 = -16777216;
                return new ColorData(i, i2);
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 70:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
            case 140:
                i = -16226561;
                i2 = -16226561;
                return new ColorData(i, i2);
            case 21:
                i = -852752;
                i2 = -15389932;
                return new ColorData(i, i2);
            case 22:
            case 92:
                i = -16777216;
                i2 = 822083583;
                return new ColorData(i, i2);
            case 24:
                i = 506580038;
                i2 = 759551576;
                return new ColorData(i, i2);
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 113:
                i = -2284748;
                i2 = -2284748;
                return new ColorData(i, i2);
            case 27:
                i = -16748298;
                i2 = -12412161;
                return new ColorData(i, i2);
            case 29:
                i = -956696071;
                i2 = -970644187;
                return new ColorData(i, i2);
            case 30:
                i = -855638017;
                i2 = -872415232;
                return new ColorData(i, i2);
            case 31:
                i = -436207617;
                i2 = -872415232;
                return new ColorData(i, i2);
            case 32:
                i = Integer.MAX_VALUE;
                i2 = -1728053248;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 1291845631;
                i2 = 1493172224;
                return new ColorData(i, i2);
            case 34:
                i = -16773575;
                i2 = -13088923;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = -14384340;
                i2 = -14384340;
                return new ColorData(i, i2);
            case 36:
            case 67:
            case 69:
                i = 1442840576;
                i2 = 1442840576;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 145:
                i = -13513658;
                i2 = -12200360;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i = -1459617793;
                i2 = -1459617793;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 44:
            case 96:
            case 110:
            case 137:
            case 138:
            case 149:
            case 153:
                i = -1;
                i2 = -1;
                return new ColorData(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = -1313281;
                i2 = -16769987;
                return new ColorData(i, i2);
            case 45:
                i = 822083583;
                i2 = 822083583;
                return new ColorData(i, i2);
            case 46:
                i = -1907223;
                i2 = 436207615;
                return new ColorData(i, i2);
            case 47:
                i = -855638017;
                i2 = 654311423;
                return new ColorData(i, i2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = -1728053248;
                i2 = -1728053248;
                return new ColorData(i, i2);
            case 49:
            case 72:
            case 115:
                i = -1081700711;
                i2 = -1080319832;
                return new ColorData(i, i2);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i = -1459617793;
                i2 = 771751935;
                return new ColorData(i, i2);
            case 51:
            case 118:
            case 121:
            case 147:
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                i = -10131348;
                i2 = -5196872;
                return new ColorData(i, i2);
            case 52:
            case 117:
            case 148:
                i = -16250871;
                i2 = -1907223;
                return new ColorData(i, i2);
            case 53:
                i = -16226561;
                i2 = -10835969;
                return new ColorData(i, i2);
            case 54:
                i = -5154033;
                i2 = -621016;
                return new ColorData(i, i2);
            case 55:
                i = -4308084;
                i2 = -36665;
                return new ColorData(i, i2);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                i = -7835648;
                i2 = -3956736;
                return new ColorData(i, i2);
            case 57:
                i = -16744088;
                i2 = -15419240;
                return new ColorData(i, i2);
            case 59:
                i = 167772160;
                i2 = 268435455;
                return new ColorData(i, i2);
            case 60:
                i = 251658240;
                i2 = 352321535;
                return new ColorData(i, i2);
            case 61:
                i = 503316480;
                i2 = 603979775;
                return new ColorData(i, i2);
            case 62:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                i = 855638016;
                i2 = 822083583;
                return new ColorData(i, i2);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                i = 1442840576;
                i2 = 1241513983;
                return new ColorData(i, i2);
            case 64:
                i = 2130706432;
                i2 = 1845493759;
                return new ColorData(i, i2);
            case 66:
            case 111:
            case 142:
            case 155:
                i = -16777216;
                i2 = -16777216;
                return new ColorData(i, i2);
            case 68:
                i = 1610612736;
                i2 = 1610612736;
                return new ColorData(i, i2);
            case 73:
                i = -357922;
                i2 = -1667889;
                return new ColorData(i, i2);
            case 74:
                i = -36777;
                i2 = -1346722;
                return new ColorData(i, i2);
            case 75:
                i = -16721024;
                i2 = -15939719;
                return new ColorData(i, i2);
            case 76:
                i = -657931;
                i2 = -15856114;
                return new ColorData(i, i2);
            case 77:
                i = -921103;
                i2 = -15527149;
                return new ColorData(i, i2);
            case 78:
                i = -2039584;
                i2 = -14540254;
                return new ColorData(i, i2);
            case 79:
                i = -3355444;
                i2 = -13619152;
                return new ColorData(i, i2);
            case 80:
                i = -5723992;
                i2 = -11908534;
                return new ColorData(i, i2);
            case 81:
                i = -8421505;
                i2 = -9671572;
                return new ColorData(i, i2);
            case 82:
                i = -13523141;
                i2 = -13523141;
                return new ColorData(i, i2);
            case 83:
                i = -19712;
                i2 = -1332978;
                return new ColorData(i, i2);
            case 84:
                i = -16725761;
                i2 = -16725761;
                return new ColorData(i, i2);
            case 85:
                i = -45929;
                i2 = -1354605;
                return new ColorData(i, i2);
            case 86:
                i = -15127041;
                i2 = -14338325;
                return new ColorData(i, i2);
            case 87:
                i = -6196225;
                i2 = -6391573;
                return new ColorData(i, i2);
            case 88:
                i = -21888;
                i2 = -1333628;
                return new ColorData(i, i2);
            case 89:
                i = -6278145;
                i2 = -5683201;
                return new ColorData(i, i2);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                i = -50637;
                i2 = -46782;
                return new ColorData(i, i2);
            case 91:
                i = -52962;
                i2 = -1361366;
                return new ColorData(i, i2);
            case 93:
                i = -15090945;
                i2 = -14307349;
                return new ColorData(i, i2);
            case 94:
                i = -10055681;
                i2 = -9662741;
                return new ColorData(i, i2);
            case 95:
                i = 0;
                i2 = 0;
                return new ColorData(i, i2);
            case 97:
                i = -1291845633;
                i2 = -1291845633;
                return new ColorData(i, i2);
            case 98:
                i = -13590214;
                i2 = -13590214;
                return new ColorData(i, i2);
            case 99:
                i = -368198;
                i2 = -368198;
                return new ColorData(i, i2);
            case 100:
                i = -8555265;
                i2 = -8555265;
                return new ColorData(i, i2);
            case 101:
                i = -312252;
                i2 = -312252;
                return new ColorData(i, i2);
            case 102:
                i = -405760;
                i2 = -405760;
                return new ColorData(i, i2);
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            default:
                return C71283Po.A00.AGq(enumC41031qn);
            case 106:
                i = -10131348;
                i2 = -1;
                return new ColorData(i, i2);
            case 107:
                i = 167772160;
                i2 = 503316480;
                return new ColorData(i, i2);
            case 109:
                i = -13590214;
                i2 = -13523141;
                return new ColorData(i, i2);
            case 112:
                i = -8091765;
                i2 = -5196872;
                return new ColorData(i, i2);
            case 114:
            case 116:
            case 143:
                i = -5196872;
                i2 = -9473418;
                return new ColorData(i, i2);
            case 119:
                i = 1879048192;
                i2 = 1929379839;
                return new ColorData(i, i2);
            case 122:
                i = -16226561;
                i2 = -1512722;
                return new ColorData(i, i2);
            case 123:
                i = 642468943;
                i2 = 872415231;
                return new ColorData(i, i2);
            case 124:
            case 129:
                i = -16250871;
                i2 = -854793;
                return new ColorData(i, i2);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                i = -7368041;
                i2 = -8091765;
                return new ColorData(i, i2);
            case 126:
                i = -1;
                i2 = -12697534;
                return new ColorData(i, i2);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                i = -1313281;
                i2 = 857572860;
                return new ColorData(i, i2);
            case 128:
                i = -1;
                i2 = -11842481;
                return new ColorData(i, i2);
            case 130:
                i = -10131348;
                i2 = -8091765;
                return new ColorData(i, i2);
            case 131:
                i = -16250871;
                i2 = -1;
                return new ColorData(i, i2);
            case 132:
                i = -10131348;
                i2 = -7368041;
                return new ColorData(i, i2);
            case 133:
                i = -7368041;
                i2 = -1;
                return new ColorData(i, i2);
            case 134:
                i = -1;
                i2 = -16226561;
                return new ColorData(i, i2);
            case 135:
                i = -1512722;
                i2 = -7368041;
                return new ColorData(i, i2);
            case 136:
                i = -16226561;
                i2 = -5384705;
                return new ColorData(i, i2);
            case 139:
                i = -7368041;
                i2 = -9473418;
                return new ColorData(i, i2);
            case 141:
                i = -14787039;
                i2 = -7280758;
                return new ColorData(i, i2);
            case 144:
                i = -2284748;
                i2 = -312252;
                return new ColorData(i, i2);
            case 146:
                i = -16751407;
                i2 = -10835969;
                return new ColorData(i, i2);
            case 151:
                i = -1308622848;
                i2 = -1291845633;
                return new ColorData(i, i2);
            case 152:
                i = -855638017;
                i2 = -855638017;
                return new ColorData(i, i2);
            case 154:
                i = -11190017;
                i2 = -11122709;
                return new ColorData(i, i2);
            case 156:
                i = -10131348;
                i2 = -9473418;
                return new ColorData(i, i2);
            case 157:
                i = -657931;
                i2 = -9671572;
                return new ColorData(i, i2);
            case 159:
                i = -5723992;
                i2 = -9671572;
                return new ColorData(i, i2);
            case 161:
                i = -973078528;
                i2 = -956301313;
                return new ColorData(i, i2);
        }
    }

    @Override // p000X.C4EY
    public int AIj(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
                return 6;
            case 1:
                return 16;
            case 2:
                return 12;
            case 3:
                return 8;
            case 4:
                return 24;
            default:
                return 4;
        }
    }

    @Override // p000X.C4EY
    public float DBY(Integer num) {
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                return 16.0f;
            case 1:
                return 12.0f;
            case 2:
                return 8.0f;
            case 3:
                return 20.0f;
            case 4:
                return 4.0f;
            default:
                return 28.0f;
        }
    }

    @Override // p000X.C4EY
    public C2I2 DGF(Integer num) {
        Integer num2;
        C49932Hw c49932Hw;
        C24750yX.A0G(num, 0);
        int iIntValue = num.intValue();
        float f = 16.0f;
        EnumC49872Ho enumC49872Ho = EnumC49872Ho.A02;
        switch (iIntValue) {
            case 0:
                num2 = C0RG.A00;
                c49932Hw = new C49932Hw(18.0f);
                f = 14.0f;
                break;
            case 1:
                num2 = C0RG.A01;
                c49932Hw = new C49932Hw(18.0f);
                f = 14.0f;
                break;
            case 2:
                num2 = C0RG.A00;
                c49932Hw = new C49932Hw(16.0f);
                f = 12.0f;
                break;
            case 3:
            case 4:
                num2 = C0RG.A01;
                c49932Hw = new C49932Hw(16.0f);
                f = 12.0f;
                break;
            case 5:
                num2 = C0RG.A0N;
                c49932Hw = new C49932Hw(33.0f);
                f = 28.0f;
                break;
            case 6:
                num2 = C0RG.A0N;
                c49932Hw = new C49932Hw(28.0f);
                f = 24.0f;
                break;
            case 7:
                num2 = C0RG.A01;
                c49932Hw = new C49932Hw(24.0f);
                f = 20.0f;
                break;
            case 8:
                num2 = C0RG.A00;
                c49932Hw = new C49932Hw(20.0f);
                break;
            case 9:
                num2 = C0RG.A00;
                c49932Hw = new C49932Hw(18.0f);
                f = 12.0f;
                break;
            case 10:
                num2 = C0RG.A00;
                c49932Hw = new C49932Hw(16.0f);
                f = 10.0f;
                break;
            case 11:
            case 13:
            default:
                num2 = C0RG.A01;
                c49932Hw = new C49932Hw(20.0f);
                break;
            case 12:
                num2 = C0RG.A0N;
                c49932Hw = new C49932Hw(20.0f);
                break;
            case 14:
                num2 = C0RG.A0N;
                c49932Hw = new C49932Hw(18.0f);
                f = 14.0f;
                break;
        }
        return new C2I2(c49932Hw, num2, enumC49872Ho, f, 0.0f);
    }
}
