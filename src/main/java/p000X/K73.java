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

/* loaded from: classes8.dex */
public final class K73 implements InterfaceC44605KzP {
    public static final K73 A00 = new K73();

    @Override // p000X.InterfaceC44605KzP
    public Integer A8P(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C36995Hgk ACA(Integer num) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC44605KzP
    public ColorData AGr(EnumC41571rt enumC41571rt) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = -10131348;
        int i18 = -14939129;
        int i19 = -11987949;
        int i20 = -312252;
        int i21 = -5280;
        switch (AbstractC36436HSr.A0D(enumC41571rt, 0)) {
            case 0:
                i17 = -854793;
                i18 = -2052;
                return AbstractC36439HSu.A0K(i17, i18);
            case 1:
                return AbstractC36439HSu.A0K(-12676104, -14019039);
            case 2:
                return AbstractC36439HSu.A0K(-16737563, 0);
            case 3:
                i17 = -9062657;
                i18 = -2052;
                return AbstractC36439HSu.A0K(i17, i18);
            case 4:
                i17 = -7399905;
                i18 = -10674411;
                return AbstractC36439HSu.A0K(i17, i18);
            case 5:
                i17 = -16758644;
                i18 = -16559549;
                return AbstractC36439HSu.A0K(i17, i18);
            case 6:
                i = -15419240;
                return AbstractC36439HSu.A0K(-12967924, i);
            case 7:
                i17 = -14842372;
                i18 = -405760;
                return AbstractC36439HSu.A0K(i17, i18);
            case 8:
                return AbstractC36439HSu.A0K(-16104392, -16773332);
            case 9:
                i2 = -16763804;
                return AbstractC36439HSu.A0K(i2, -5280);
            case 10:
                i3 = -658945;
                return AbstractC36439HSu.A0K(i3, -16734841);
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
            case 111:
            case 112:
            case 132:
            case 133:
            case 143:
            case 145:
            case 158:
            case 159:
            case 199:
            case 234:
            case 273:
            case 274:
            case 291:
            default:
                return null;
            case 15:
                i17 = -15521735;
                i18 = -3118060;
                return AbstractC36439HSu.A0K(i17, i18);
            case 16:
                i17 = -15661820;
                i18 = -15593958;
                return AbstractC36439HSu.A0K(i17, i18);
            case 18:
                i17 = -16447476;
                i18 = -15858166;
                return AbstractC36439HSu.A0K(i17, i18);
            case 19:
                i17 = -986379;
                i18 = -6451;
                return AbstractC36439HSu.A0K(i17, i18);
            case 20:
                i17 = -16751723;
                i18 = -15055845;
                return AbstractC36439HSu.A0K(i17, i18);
            case 21:
                i17 = -6870242;
                i18 = -16447228;
                return AbstractC36439HSu.A0K(i17, i18);
            case 22:
                i17 = -14855394;
                i18 = -6870242;
                return AbstractC36439HSu.A0K(i17, i18);
            case 23:
                i17 = -33676;
                i18 = -2284748;
                return AbstractC36439HSu.A0K(i18, i17);
            case 24:
                i17 = -854793;
                i18 = -7255282;
                return AbstractC36439HSu.A0K(i17, i18);
            case 25:
                i17 = -3347;
                i18 = -852752;
                return AbstractC36439HSu.A0K(i17, i18);
            case 26:
                i17 = -15923453;
                i18 = -16769987;
                return AbstractC36439HSu.A0K(i17, i18);
            case 27:
                i17 = -16499854;
                i18 = -658945;
                return AbstractC36439HSu.A0K(i17, i18);
            case 28:
                i17 = -10217960;
                i18 = -13626354;
                return AbstractC36439HSu.A0K(i17, i18);
            case 29:
                i17 = -16744088;
                i18 = -9062657;
                return AbstractC36439HSu.A0K(i17, i18);
            case 30:
                i17 = -12314350;
                i18 = -9038309;
                return AbstractC36439HSu.A0K(i17, i18);
            case 31:
                i17 = -15200763;
                i18 = -1836320;
                return AbstractC36439HSu.A0K(i17, i18);
            case 32:
                i17 = -8966824;
                i18 = -1318145;
                return AbstractC36439HSu.A0K(i17, i18);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i17 = -16147;
                i18 = -38062;
                return AbstractC36439HSu.A0K(i17, i18);
            case 34:
                i3 = -7786139;
                return AbstractC36439HSu.A0K(i3, -16734841);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i17 = -15777955;
                i18 = -6949;
                return AbstractC36439HSu.A0K(i17, i18);
            case 36:
                i4 = -15911;
                return AbstractC36439HSu.A0K(-2059, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i5 = -6192128;
                return AbstractC36439HSu.A0K(i5, -2059);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i17 = -14652379;
                i18 = -7443;
                return AbstractC36439HSu.A0K(i17, i18);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i17 = -5423745;
                i18 = -6473869;
                return AbstractC36439HSu.A0K(i17, i18);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i6 = -7368041;
                return AbstractC36439HSu.A0K(-14018550, i6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i17 = -7786139;
                i18 = -14935758;
                return AbstractC36439HSu.A0K(i17, i18);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i17 = -10847210;
                i18 = -35666;
                return AbstractC36439HSu.A0K(i17, i18);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i17 = -11975512;
                i18 = -5492446;
                return AbstractC36439HSu.A0K(i17, i18);
            case 44:
                i17 = -10835969;
                i18 = -9038309;
                return AbstractC36439HSu.A0K(i17, i18);
            case 45:
                i17 = -7347510;
                i18 = -11513259;
                return AbstractC36439HSu.A0K(i17, i18);
            case 46:
                i3 = -1344224;
                return AbstractC36439HSu.A0K(i3, -16734841);
            case 47:
                i7 = -787713;
                return AbstractC36439HSu.A0K(-12501869, i7);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i19 = -8966824;
                return AbstractC36439HSu.A0K(-8555265, i19);
            case 49:
                i17 = -7255282;
                i18 = -2284748;
                return AbstractC36439HSu.A0K(i18, i17);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i17 = -16767155;
                i18 = -2066918;
                return AbstractC36439HSu.A0K(i17, i18);
            case 51:
                i17 = -381558;
                i18 = -40540;
                return AbstractC36439HSu.A0K(i17, i18);
            case 52:
                i6 = -14384340;
                return AbstractC36439HSu.A0K(-14018550, i6);
            case 53:
                return AbstractC36439HSu.A0K(i21, -16104392);
            case 54:
                i17 = -6737263;
                i18 = -10725422;
                return AbstractC36439HSu.A0K(i17, i18);
            case 55:
                return AbstractC36439HSu.A0K(-8555265, i19);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                i17 = -9559528;
                i18 = -15589616;
                return AbstractC36439HSu.A0K(i18, i17);
            case 57:
                i17 = -7682;
                i18 = -15858166;
                return AbstractC36439HSu.A0K(i17, i18);
            case 58:
                i17 = -13430257;
                i18 = -14019289;
                return AbstractC36439HSu.A0K(i17, i18);
            case 59:
                i17 = -3473302;
                i18 = -16738180;
                return AbstractC36439HSu.A0K(i17, i18);
            case 60:
                i17 = -14652379;
                i18 = -16732529;
                return AbstractC36439HSu.A0K(i17, i18);
            case 61:
                i8 = -11975512;
                return AbstractC36439HSu.A0K(i8, -16248305);
            case 62:
                i19 = -8983;
                return AbstractC36439HSu.A0K(-8555265, i19);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                i17 = -16756319;
                i18 = -16737563;
                return AbstractC36439HSu.A0K(i17, i18);
            case 64:
                i17 = -3544321;
                i18 = -720943;
                return AbstractC36439HSu.A0K(i17, i18);
            case 65:
                i17 = -16777216;
                i18 = -14384340;
                return AbstractC36439HSu.A0K(i17, i18);
            case 66:
                i17 = -16758644;
                i18 = -4311514;
                return AbstractC36439HSu.A0K(i17, i18);
            case 67:
                i17 = -16732529;
                i18 = -15266794;
                return AbstractC36439HSu.A0K(i17, i18);
            case 68:
                i17 = -15923453;
                return AbstractC36439HSu.A0K(i18, i17);
            case 69:
                i17 = -9199593;
                i18 = -9038309;
                return AbstractC36439HSu.A0K(i17, i18);
            case 70:
                i17 = -40540;
                i18 = -3544321;
                return AbstractC36439HSu.A0K(i17, i18);
            case 71:
            case 239:
                i18 = -16749994;
                return AbstractC36439HSu.A0K(i17, i18);
            case 72:
                i17 = -11835883;
                i18 = -10723742;
                return AbstractC36439HSu.A0K(i17, i18);
            case 73:
                i17 = -5384705;
                i18 = -12837842;
                return AbstractC36439HSu.A0K(i17, i18);
            case 74:
                i17 = -1907223;
                i18 = -45670;
                return AbstractC36439HSu.A0K(i17, i18);
            case 75:
                i17 = -10735346;
                i18 = -15727100;
                return AbstractC36439HSu.A0K(i17, i18);
            case 76:
                i8 = -38299;
                return AbstractC36439HSu.A0K(i8, -16248305);
            case 77:
                i17 = -33676;
                i18 = -16298894;
                return AbstractC36439HSu.A0K(i17, i18);
            case 78:
                i17 = -14342360;
                i18 = -460293;
                return AbstractC36439HSu.A0K(i17, i18);
            case 79:
                return AbstractC36439HSu.A0K(-16734841, -16298894);
            case 80:
                i9 = -3601;
                return AbstractC36439HSu.A0K(i9, -12501869);
            case 81:
                i17 = -11263426;
                i18 = -6451;
                return AbstractC36439HSu.A0K(i17, i18);
            case 82:
                i17 = -10835969;
                i18 = -2207324;
                return AbstractC36439HSu.A0K(i17, i18);
            case 83:
                i17 = -3020801;
                i18 = -10674411;
                return AbstractC36439HSu.A0K(i17, i18);
            case 84:
                i17 = -16775145;
                i18 = -12314350;
                return AbstractC36439HSu.A0K(i17, i18);
            case 85:
                i17 = -15583665;
                i18 = -15724527;
                return AbstractC36439HSu.A0K(i17, i18);
            case 86:
                i5 = -14935011;
                return AbstractC36439HSu.A0K(i5, -2059);
            case 87:
                i17 = -16147;
                i18 = -14925;
                return AbstractC36439HSu.A0K(i17, i18);
            case 88:
                i17 = -722434;
                i18 = -15419240;
                return AbstractC36439HSu.A0K(i17, i18);
            case 89:
                i17 = -3195605;
                i18 = -13620122;
                return AbstractC36439HSu.A0K(i17, i18);
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                i17 = -12171189;
                i18 = -16601604;
                return AbstractC36439HSu.A0K(i17, i18);
            case 91:
                i17 = -15201006;
                i18 = -12314350;
                return AbstractC36439HSu.A0K(i17, i18);
            case 92:
                i7 = -13523141;
                return AbstractC36439HSu.A0K(-12501869, i7);
            case 93:
                i17 = -10723742;
                i18 = -5154033;
                return AbstractC36439HSu.A0K(i17, i18);
            case 94:
                i17 = -9413628;
                i18 = -16747169;
                return AbstractC36439HSu.A0K(i17, i18);
            case 95:
                i17 = -10334200;
                i18 = -10674411;
                return AbstractC36439HSu.A0K(i17, i18);
            case 96:
                i17 = -1575937;
                i18 = -395265;
                return AbstractC36439HSu.A0K(i17, i18);
            case 97:
                i17 = -10217960;
                i18 = -15123688;
                return AbstractC36439HSu.A0K(i17, i18);
            case 98:
                i4 = -405760;
                return AbstractC36439HSu.A0K(-2059, i4);
            case 99:
                i17 = -15389932;
                i18 = -15419240;
                return AbstractC36439HSu.A0K(i17, i18);
            case 100:
                i17 = -1324;
                i18 = -16447476;
                return AbstractC36439HSu.A0K(i17, i18);
            case 101:
                i18 = -1313281;
                return AbstractC36439HSu.A0K(i18, i17);
            case 102:
                i17 = -14518488;
                i18 = -918536;
                return AbstractC36439HSu.A0K(i17, i18);
            case 103:
                i17 = -986379;
                i18 = -16737563;
                return AbstractC36439HSu.A0K(i17, i18);
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                i10 = -4311514;
                return AbstractC36439HSu.A0K(-16754813, i10);
            case 105:
                i17 = -16735247;
                i18 = -14384340;
                return AbstractC36439HSu.A0K(i18, i17);
            case 106:
                i17 = -10344631;
                i18 = -852752;
                return AbstractC36439HSu.A0K(i17, i18);
            case 107:
                i2 = -2066918;
                return AbstractC36439HSu.A0K(i2, -5280);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                i11 = -14191;
                return AbstractC36439HSu.A0K(-5280, i11);
            case 109:
                i17 = -16226561;
                i18 = -14842372;
                return AbstractC36439HSu.A0K(i17, i18);
            case 110:
                return AbstractC36439HSu.A0K(-368198, -14018550);
            case 113:
                i4 = -4741121;
                return AbstractC36439HSu.A0K(-2059, i4);
            case 114:
                i17 = -15911;
                i18 = -787713;
                return AbstractC36439HSu.A0K(i17, i18);
            case 115:
                i17 = -15055845;
                i18 = -8437234;
                return AbstractC36439HSu.A0K(i17, i18);
            case 116:
                i17 = -15777955;
                i18 = -173245;
                return AbstractC36439HSu.A0K(i17, i18);
            case 117:
                i17 = -2066918;
                i18 = -11513259;
                return AbstractC36439HSu.A0K(i17, i18);
            case 118:
                i17 = -7368041;
                i18 = -9473418;
                return AbstractC36439HSu.A0K(i17, i18);
            case 119:
                i17 = -1344224;
                return AbstractC36439HSu.A0K(i17, i18);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                i17 = -33181;
                i18 = -1324;
                return AbstractC36439HSu.A0K(i17, i18);
            case 121:
                i17 = -4646872;
                i18 = -658945;
                return AbstractC36439HSu.A0K(i17, i18);
            case 122:
                i17 = -16740651;
                i18 = -15589616;
                return AbstractC36439HSu.A0K(i17, i18);
            case 123:
                i17 = -16756319;
                i18 = -33676;
                return AbstractC36439HSu.A0K(i17, i18);
            case 124:
                i17 = -10735346;
                i18 = -16447228;
                return AbstractC36439HSu.A0K(i17, i18);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                i17 = -6270194;
                i18 = -15589616;
                return AbstractC36439HSu.A0K(i18, i17);
            case 126:
                i17 = -8971;
                i18 = -16512760;
                return AbstractC36439HSu.A0K(i17, i18);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                i17 = -4311514;
                i18 = -12403201;
                return AbstractC36439HSu.A0K(i17, i18);
            case 128:
                i17 = -10835969;
                i18 = -1575425;
                return AbstractC36439HSu.A0K(i17, i18);
            case 129:
                i17 = -10002204;
                i18 = -9559528;
                return AbstractC36439HSu.A0K(i17, i18);
            case 130:
                i17 = -16744088;
                i18 = -15783132;
                return AbstractC36439HSu.A0K(i17, i18);
            case 131:
                i17 = -15923453;
                i18 = -14925;
                return AbstractC36439HSu.A0K(i17, i18);
            case 134:
                i17 = -12701171;
                i18 = -13193152;
                return AbstractC36439HSu.A0K(i17, i18);
            case 135:
                i17 = -5492446;
                i18 = -14787039;
                return AbstractC36439HSu.A0K(i17, i18);
            case 136:
                return AbstractC36439HSu.A0K(-15589616, -11987949);
            case 137:
                i17 = -14873848;
                i18 = -8966824;
                return AbstractC36439HSu.A0K(i17, i18);
            case 138:
                i11 = -6870242;
                return AbstractC36439HSu.A0K(-5280, i11);
            case 139:
                i17 = -15521735;
                i18 = -1575425;
                return AbstractC36439HSu.A0K(i17, i18);
            case 140:
                i9 = -8091765;
                return AbstractC36439HSu.A0K(i9, -12501869);
            case 141:
                i12 = -1907223;
                return AbstractC36439HSu.A0K(i12, -16754813);
            case 142:
                i17 = -13421772;
                return AbstractC36439HSu.A0K(i18, i17);
            case 144:
                i12 = -14191;
                return AbstractC36439HSu.A0K(i12, -16754813);
            case 146:
                i17 = -26997;
                i18 = -15858166;
                return AbstractC36439HSu.A0K(i17, i18);
            case 147:
                i10 = -16737563;
                return AbstractC36439HSu.A0K(-16754813, i10);
            case 148:
                i = -14935011;
                return AbstractC36439HSu.A0K(-12967924, i);
            case 149:
                i17 = -16447476;
                i18 = -5196872;
                return AbstractC36439HSu.A0K(i17, i18);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return AbstractC36439HSu.A0K(-16248305, -787713);
            case 151:
            case 169:
                i20 = -8091765;
                return new ColorData(i20, i20);
            case 152:
            case 167:
                i20 = -14842372;
                return new ColorData(i20, i20);
            case 153:
            case 174:
                return new ColorData(i20, i20);
            case 154:
                i20 = -7835648;
                return new ColorData(i20, i20);
            case 155:
                i20 = -16226561;
                return new ColorData(i20, i20);
            case 156:
                i20 = -2284748;
                return new ColorData(i20, i20);
            case 157:
                i17 = -8437234;
                i18 = -2232834;
                return AbstractC36439HSu.A0K(i17, i18);
            case 160:
                i5 = -12600506;
                return AbstractC36439HSu.A0K(i5, -2059);
            case 161:
                i17 = -1094087;
                i18 = -13193152;
                return AbstractC36439HSu.A0K(i17, i18);
            case 162:
                i17 = -6648833;
                return AbstractC36439HSu.A0K(i18, i17);
            case 163:
                i18 = -16744088;
                return AbstractC36439HSu.A0K(i17, i18);
            case 164:
                i17 = -12043508;
                i18 = -10723742;
                return AbstractC36439HSu.A0K(i17, i18);
            case 165:
                i = -7202;
                return AbstractC36439HSu.A0K(-12967924, i);
            case 166:
                i17 = -8966824;
                i18 = -15661820;
                return AbstractC36439HSu.A0K(i17, i18);
            case 168:
                i17 = -1907223;
                i18 = -6497281;
                return AbstractC36439HSu.A0K(i17, i18);
            case 170:
                i20 = -13919691;
                return new ColorData(i20, i20);
            case 171:
                i21 = -722434;
                return AbstractC36439HSu.A0K(i21, -16104392);
            case 172:
                i17 = -7399905;
                i18 = -7835648;
                return AbstractC36439HSu.A0K(i18, i17);
            case 173:
                return new ColorData(-8555265, -8555265);
            case 175:
                i17 = -621016;
                i18 = -1837071;
                return AbstractC36439HSu.A0K(i17, i18);
            case 176:
                i17 = -15777955;
                i18 = -3195605;
                return AbstractC36439HSu.A0K(i17, i18);
            case 177:
                return AbstractC36439HSu.A0K(-13430257, -312252);
            case 178:
                i17 = -3612;
                i18 = -14855394;
                return AbstractC36439HSu.A0K(i17, i18);
            case 179:
                i17 = -15389932;
                i18 = -16447476;
                return AbstractC36439HSu.A0K(i17, i18);
            case 180:
                i17 = -6451;
                i18 = -1907223;
                return AbstractC36439HSu.A0K(i17, i18);
            case 181:
                i17 = -3601;
                i18 = -15724527;
                return AbstractC36439HSu.A0K(i17, i18);
            case 182:
                i17 = -14855394;
                i18 = -29480;
                return AbstractC36439HSu.A0K(i17, i18);
            case 183:
                i17 = -16751407;
                i18 = -14787039;
                return AbstractC36439HSu.A0K(i17, i18);
            case 184:
                i17 = -11317569;
                i18 = -3347;
                return AbstractC36439HSu.A0K(i17, i18);
            case 185:
                i17 = -33181;
                i18 = -12600506;
                return AbstractC36439HSu.A0K(i17, i18);
            case 186:
                i17 = -2503681;
                i18 = -7437825;
                return AbstractC36439HSu.A0K(i17, i18);
            case 187:
                i4 = -6192128;
                return AbstractC36439HSu.A0K(-2059, i4);
            case 188:
                i17 = -16747169;
                i18 = -33181;
                return AbstractC36439HSu.A0K(i17, i18);
            case 189:
                i17 = -15923453;
                i18 = -15583665;
                return AbstractC36439HSu.A0K(i17, i18);
            case 190:
                i13 = -7368041;
                return AbstractC36439HSu.A0K(-12676104, i13);
            case 191:
                i17 = -26997;
                i18 = -16773332;
                return AbstractC36439HSu.A0K(i17, i18);
            case 192:
                i17 = -10217960;
                i18 = -7437825;
                return AbstractC36439HSu.A0K(i17, i18);
            case 193:
                i17 = -15724527;
                i18 = -16499854;
                return AbstractC36439HSu.A0K(i17, i18);
            case 194:
                i17 = -16117240;
                i18 = -16559549;
                return AbstractC36439HSu.A0K(i17, i18);
            case 195:
                i17 = -4197448;
                i18 = -918536;
                return AbstractC36439HSu.A0K(i17, i18);
            case 196:
                i17 = -10725422;
                i18 = -6497281;
                return AbstractC36439HSu.A0K(i17, i18);
            case 197:
                i17 = -5492446;
                i18 = -3544321;
                return AbstractC36439HSu.A0K(i17, i18);
            case 198:
                i17 = -33676;
                i18 = -13193152;
                return AbstractC36439HSu.A0K(i17, i18);
            case 200:
                i17 = -15777955;
                i18 = -13523141;
                return AbstractC36439HSu.A0K(i17, i18);
            case 201:
                i17 = -4308084;
                i18 = -6270194;
                return AbstractC36439HSu.A0K(i17, i18);
            case 202:
                i17 = -9413628;
                i18 = -10674411;
                return AbstractC36439HSu.A0K(i18, i17);
            case 203:
                i = -3476028;
                return AbstractC36439HSu.A0K(-12967924, i);
            case 204:
                i17 = -6183767;
                i18 = -15419240;
                return AbstractC36439HSu.A0K(i17, i18);
            case 205:
                i17 = -3552047;
                i18 = -26754;
                return AbstractC36439HSu.A0K(i17, i18);
            case 206:
                i17 = -1512722;
                i18 = -7835648;
                return AbstractC36439HSu.A0K(i17, i18);
            case 207:
                i17 = -16747169;
                i18 = -3347;
                return AbstractC36439HSu.A0K(i17, i18);
            case 208:
                i17 = -12314350;
                i18 = -15661820;
                return AbstractC36439HSu.A0K(i17, i18);
            case 209:
                i17 = -14019039;
                i18 = -15462651;
                return AbstractC36439HSu.A0K(i17, i18);
            case 210:
                i17 = -16117240;
                i18 = -7786139;
                return AbstractC36439HSu.A0K(i17, i18);
            case 211:
                i17 = -16298894;
                i18 = -1512722;
                return AbstractC36439HSu.A0K(i17, i18);
            case 212:
                i17 = -16052202;
                i18 = -2207324;
                return AbstractC36439HSu.A0K(i17, i18);
            case 213:
                i14 = -26997;
                return AbstractC36439HSu.A0K(i14, -11987949);
            case 214:
                i17 = -26997;
                i18 = -4359;
                return AbstractC36439HSu.A0K(i17, i18);
            case 215:
                i17 = -38299;
                i18 = -16250871;
                return AbstractC36439HSu.A0K(i17, i18);
            case 216:
                i17 = -3195605;
                i18 = -14384340;
                return AbstractC36439HSu.A0K(i17, i18);
            case 217:
                i17 = -7399905;
                i18 = -918536;
                return AbstractC36439HSu.A0K(i17, i18);
            case 218:
                i17 = -7437825;
                i18 = -15783132;
                return AbstractC36439HSu.A0K(i17, i18);
            case 219:
                i14 = -10217960;
                return AbstractC36439HSu.A0K(i14, -11987949);
            case 220:
                return AbstractC36439HSu.A0K(-16104392, -14018550);
            case 221:
                return AbstractC36439HSu.A0K(0, -16248305);
            case 222:
                i17 = -15783132;
                i18 = -16767155;
                return AbstractC36439HSu.A0K(i17, i18);
            case 223:
                i17 = -43177;
                i18 = -16775145;
                return AbstractC36439HSu.A0K(i17, i18);
            case 224:
                i17 = -1313281;
                i18 = -12662873;
                return AbstractC36439HSu.A0K(i17, i18);
            case 225:
                return AbstractC36439HSu.A0K(-16754813, -1);
            case 226:
                return AbstractC36439HSu.A0K(-16248305, -16559549);
            case 227:
            case 230:
                i18 = -2284748;
                i17 = -43177;
                return AbstractC36439HSu.A0K(i18, i17);
            case 228:
            case 231:
            case 232:
            case 233:
                i17 = -405760;
                i18 = -7835648;
                return AbstractC36439HSu.A0K(i18, i17);
            case 229:
                i15 = -16226561;
                return AbstractC36439HSu.A0K(i15, -12676104);
            case 235:
                i16 = -6270194;
                return AbstractC36439HSu.A0K(i16, -16754813);
            case 236:
                i17 = -10334200;
                i18 = -3345690;
                return AbstractC36439HSu.A0K(i17, i18);
            case 237:
                i17 = -15858166;
                i18 = -173245;
                return AbstractC36439HSu.A0K(i17, i18);
            case 238:
                i17 = -12837842;
                i18 = -14384340;
                return AbstractC36439HSu.A0K(i17, i18);
            case 240:
                i8 = -10735346;
                return AbstractC36439HSu.A0K(i8, -16248305);
            case 241:
                i17 = -7742;
                i18 = -15589616;
                return AbstractC36439HSu.A0K(i18, i17);
            case 242:
                i17 = -13620122;
                i18 = -6497281;
                return AbstractC36439HSu.A0K(i17, i18);
            case 243:
                i17 = -16738180;
                i18 = -3118060;
                return AbstractC36439HSu.A0K(i17, i18);
            case 244:
                i17 = -7368041;
                i18 = -16767155;
                return AbstractC36439HSu.A0K(i17, i18);
            case 245:
                i17 = -16773332;
                i18 = -405760;
                return AbstractC36439HSu.A0K(i17, i18);
            case 246:
                i8 = -10674411;
                return AbstractC36439HSu.A0K(i8, -16248305);
            case 247:
                i17 = -6841697;
                i18 = -1575937;
                return AbstractC36439HSu.A0K(i17, i18);
            case 248:
                i17 = -6270194;
                i18 = -2284748;
                return AbstractC36439HSu.A0K(i18, i17);
            case 249:
                i17 = -16120049;
                i18 = -15727100;
                return AbstractC36439HSu.A0K(i17, i18);
            case 250:
                i17 = -2399;
                i18 = -4308084;
                return AbstractC36439HSu.A0K(i17, i18);
            case 251:
                i17 = -1094087;
                i18 = -7347510;
                return AbstractC36439HSu.A0K(i17, i18);
            case 252:
                i17 = -14019039;
                i18 = -16751407;
                return AbstractC36439HSu.A0K(i17, i18);
            case 253:
                return AbstractC36439HSu.A0K(-11987949, -312252);
            case 254:
                i17 = -16756319;
                i18 = -16250871;
                return AbstractC36439HSu.A0K(i17, i18);
            case 255:
                i17 = -14855394;
                i18 = -12701171;
                return AbstractC36439HSu.A0K(i17, i18);
            case 256:
                i4 = -15583665;
                return AbstractC36439HSu.A0K(-2059, i4);
            case 257:
                return AbstractC36439HSu.A0K(-1, -2059);
            case 258:
                i = -11952897;
                return AbstractC36439HSu.A0K(-12967924, i);
            case 259:
                return AbstractC36439HSu.A0K(-12501869, -11263426);
            case 260:
                i17 = -11952897;
                i18 = -15783132;
                return AbstractC36439HSu.A0K(i17, i18);
            case 261:
                return AbstractC36439HSu.A0K(-8555265, -5280);
            case 262:
                i17 = -7786139;
                i18 = -2887937;
                return AbstractC36439HSu.A0K(i17, i18);
            case 263:
                i17 = -16054270;
                i18 = -6319;
                return AbstractC36439HSu.A0K(i17, i18);
            case 264:
                i17 = -16753333;
                i18 = -16117240;
                return AbstractC36439HSu.A0K(i17, i18);
            case 265:
                i17 = -16749148;
                i18 = -13193152;
                return AbstractC36439HSu.A0K(i17, i18);
            case 266:
                i17 = -8437234;
                i18 = -12171189;
                return AbstractC36439HSu.A0K(i17, i18);
            case 267:
                i15 = -7434;
                return AbstractC36439HSu.A0K(i15, -12676104);
            case 268:
                i17 = -2066918;
                i18 = -1090895;
                return AbstractC36439HSu.A0K(i17, i18);
            case 269:
                i8 = -8624896;
                return AbstractC36439HSu.A0K(i8, -16248305);
            case 270:
                i17 = -16735247;
                return AbstractC36439HSu.A0K(i18, i17);
            case 271:
                i17 = -7742;
                i18 = -13159815;
                return AbstractC36439HSu.A0K(i17, i18);
            case 272:
                i17 = -14787039;
                i18 = -3612;
                return AbstractC36439HSu.A0K(i17, i18);
            case 275:
                return AbstractC36439HSu.A0K(-16734841, -10735346);
            case 276:
                i18 = -15593958;
                return AbstractC36439HSu.A0K(i18, i17);
            case 277:
                i17 = -14298266;
                i18 = -3020801;
                return AbstractC36439HSu.A0K(i17, i18);
            case 278:
                i17 = -38299;
                i18 = -1318145;
                return AbstractC36439HSu.A0K(i17, i18);
            case 279:
                i17 = -621016;
                i18 = -15655640;
                return AbstractC36439HSu.A0K(i17, i18);
            case 280:
                i17 = -13752820;
                i18 = -4067359;
                return AbstractC36439HSu.A0K(i17, i18);
            case 281:
                i17 = -14019039;
                i18 = -3552047;
                return AbstractC36439HSu.A0K(i17, i18);
            case 282:
                i16 = -7255282;
                return AbstractC36439HSu.A0K(i16, -16754813);
            case 283:
                i4 = -3118060;
                return AbstractC36439HSu.A0K(-2059, i4);
            case 284:
                i17 = -16751723;
                i18 = -16054270;
                return AbstractC36439HSu.A0K(i17, i18);
            case 285:
                i13 = -16751723;
                return AbstractC36439HSu.A0K(-12676104, i13);
            case 286:
                i17 = -1512722;
                i18 = -16751407;
                return AbstractC36439HSu.A0K(i17, i18);
            case 287:
                i17 = -722434;
                i18 = -13620122;
                return AbstractC36439HSu.A0K(i17, i18);
            case 288:
                return AbstractC36439HSu.A0K(-14018550, -33181);
            case 289:
                i17 = -9473418;
                i18 = -1836320;
                return AbstractC36439HSu.A0K(i17, i18);
            case 290:
                i17 = -7202;
                i18 = -16756319;
                return AbstractC36439HSu.A0K(i17, i18);
            case 292:
                i17 = -1907223;
                i18 = -12171189;
                return AbstractC36439HSu.A0K(i17, i18);
            case 293:
                i17 = -3091497;
                i18 = -395265;
                return AbstractC36439HSu.A0K(i17, i18);
            case 294:
                i21 = -1120513;
                return AbstractC36439HSu.A0K(i21, -16104392);
            case 295:
                i17 = -10002204;
                i18 = -16559549;
                return AbstractC36439HSu.A0K(i17, i18);
            case 296:
                i17 = -11975512;
                i18 = -16447228;
                return AbstractC36439HSu.A0K(i17, i18);
            case 297:
                return AbstractC36439HSu.A0K(-3195605, -14018550);
            case 298:
                i17 = -986379;
                i18 = -36665;
                return AbstractC36439HSu.A0K(i17, i18);
            case 299:
                i17 = -8487;
                i18 = -16751407;
                return AbstractC36439HSu.A0K(i17, i18);
        }
    }

    @Override // p000X.InterfaceC44605KzP
    public Integer AIh(EnumC40026Iyq enumC40026Iyq) {
        int iA03 = AbstractC22359AkK.A03(enumC40026Iyq);
        return (iA03 == 9 || iA03 == 12) ? 16 : null;
    }

    @Override // p000X.InterfaceC44605KzP
    public EnumC84963xC B4X() {
        return EnumC84963xC.A0R;
    }

    @Override // p000X.InterfaceC44605KzP
    public IF3 D7B(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DAy(EnumC40027Iyr enumC40027Iyr) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public Float DBX(EnumC40031Iyv enumC40031Iyv) {
        return null;
    }

    @Override // p000X.InterfaceC44605KzP
    public C2I2 DGE(EnumC39850Ivv enumC39850Ivv) {
        return null;
    }
}
