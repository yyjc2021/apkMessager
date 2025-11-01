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
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.Teg */
/* loaded from: classes11.dex */
public final class C58900Teg implements InterfaceC44598KzI {
    public static final C58900Teg A00 = new C58900Teg();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        S2E s2e;
        S2E s2e2;
        switch (C18P.A02(num)) {
            case 0:
            case 1:
            case 3:
            case 10:
                s2e = S2E.A2T;
                return new C36995Hgk(s2e, 0.0f);
            case 2:
                s2e = S2E.A1v;
                return new C36995Hgk(s2e, 0.0f);
            case 4:
                s2e2 = S2E.A2Y;
                return new C36995Hgk(s2e2, 1.0f);
            case 5:
                s2e2 = S2E.A2f;
                return new C36995Hgk(s2e2, 1.0f);
            case 6:
                s2e2 = S2E.A2l;
                return new C36995Hgk(s2e2, 1.0f);
            case 7:
                s2e = S2E.A2Q;
                return new C36995Hgk(s2e, 0.0f);
            case 8:
                s2e = S2E.A2R;
                return new C36995Hgk(s2e, 0.0f);
            case 9:
                s2e = S2E.A2S;
                return new C36995Hgk(s2e, 0.0f);
            case 11:
            case 12:
                s2e2 = S2E.A0i;
                return new C36995Hgk(s2e2, 1.0f);
            case 13:
                s2e2 = S2E.A1W;
                return new C36995Hgk(s2e2, 1.0f);
            case 14:
                s2e2 = S2E.A0Q;
                return new C36995Hgk(s2e2, 1.0f);
            default:
                throw C18N.A16();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = -15392473;
        int i8 = -1643537;
        int i9 = -920329;
        switch (AbstractC22359AkK.A03(s2e)) {
            case 0:
            case 64:
            case 68:
            case 126:
            case 134:
            case 138:
            case 152:
            case 157:
            case 181:
            case 235:
                return AbstractC36439HSu.A0K(-16116969, -920329);
            case 1:
                i = 2131366679;
                i2 = 1727132919;
                return AbstractC36439HSu.A0K(i, i2);
            case 2:
                i8 = -16777216;
                return AbstractC56224RyX.A0V(i8);
            case 3:
            case 69:
            case 118:
            case 130:
            case 131:
            case 136:
            case 140:
            case 185:
            case 186:
            case 191:
            case 192:
            case 234:
            case 243:
            case 244:
                return AbstractC56224RyX.A0V(-1);
            case 4:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 101:
                i3 = 420090647;
                return AbstractC36439HSu.A0K(i3, 436207615);
            case 5:
            case 86:
            case 96:
                return AbstractC36439HSu.A0K(-13285291, -2235672);
            case 6:
                return AbstractC36439HSu.A0K(-920329, -13943482);
            case 7:
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 67:
            case 110:
            case 180:
                i4 = -12759204;
                return AbstractC36439HSu.A0K(-2235672, i4);
            case 8:
            case 20:
            case 28:
            case 89:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 199:
            case 236:
            case 237:
                return AbstractC36439HSu.A0K(i9, -16116969);
            case 9:
            case 144:
                return AbstractC36439HSu.A0K(-1, -16116969);
            case 10:
                i8 = -1307238105;
                return AbstractC56224RyX.A0V(i8);
            case 11:
                i = -201595;
                i2 = -10670588;
                return AbstractC36439HSu.A0K(i, i2);
            case 12:
                i = -5260860;
                i2 = -12298652;
                return AbstractC36439HSu.A0K(i, i2);
            case 13:
                i = -72474;
                i2 = -8715760;
                return AbstractC36439HSu.A0K(i, i2);
            case 14:
                i = -2364161;
                i2 = -16502889;
                return AbstractC36439HSu.A0K(i, i2);
            case 15:
                i7 = -13943482;
                return AbstractC36439HSu.A0K(i8, i7);
            case 16:
                i = -5000962;
                i2 = -12253271;
                return AbstractC36439HSu.A0K(i, i2);
            case 17:
                i = -3868487;
                i2 = -16169953;
                return AbstractC36439HSu.A0K(i, i2);
            case 18:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 49:
            case 85:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 95:
            case 122:
            case 137:
            case 155:
            case 241:
                return AbstractC56224RyX.A0V(16777215);
            case 19:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 124:
            case 153:
            case 158:
                return AbstractC36439HSu.A0K(-16116969, -1);
            case 21:
            case 145:
            case 175:
            case 177:
            case 184:
            case 188:
            case 239:
                return AbstractC36439HSu.A0K(-16751392, -16743685);
            case 22:
            case 168:
            case 169:
            case 170:
            case 194:
                return AbstractC36439HSu.A0K(-16751392, -11818498);
            case 23:
            case 91:
                return AbstractC36439HSu.A0K(-10654597, -5984068);
            case 25:
            case 113:
            case 173:
                i8 = -3353637;
                return AbstractC56224RyX.A0V(i8);
            case 26:
            case 117:
                return AbstractC36439HSu.A0K(-1, -14338497);
            case 27:
                return AbstractC36439HSu.A0K(-14338497, -920329);
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 114:
            case 183:
                return AbstractC36439HSu.A0K(-1, -15392473);
            case 30:
                i = -3545601;
                i2 = -16694347;
                return AbstractC36439HSu.A0K(i, i2);
            case 31:
                i = -5900656;
                i2 = -15967964;
                return AbstractC36439HSu.A0K(i, i2);
            case 32:
                i = -2105345;
                i2 = -10811176;
                return AbstractC36439HSu.A0K(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = -6033178;
                i2 = -16231074;
                return AbstractC36439HSu.A0K(i, i2);
            case 34:
            case 146:
            case 148:
            case 198:
            case 208:
                return AbstractC36439HSu.A0K(-920329, -14931149);
            case 36:
            case 147:
            case 161:
            case 195:
                return AbstractC36439HSu.A0K(872415231, 857022759);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i5 = -3419431;
                return AbstractC36439HSu.A0K(-14931149, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i4 = -12298652;
                return AbstractC36439HSu.A0K(-2235672, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i8 = -6894593;
                return AbstractC56224RyX.A0V(i8);
            case 44:
                i8 = -10111746;
                return AbstractC56224RyX.A0V(i8);
            case 45:
                return AbstractC56224RyX.A0V(-16743685);
            case 46:
            case 116:
                return AbstractC56224RyX.A0V(-16751392);
            case 47:
                i8 = -15890906;
                return AbstractC56224RyX.A0V(i8);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i8 = -16290519;
                return AbstractC56224RyX.A0V(i8);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                i8 = -154551;
                return AbstractC56224RyX.A0V(i8);
            case 51:
                i8 = -489961;
                return AbstractC56224RyX.A0V(i8);
            case 52:
                i8 = -1689421;
                return AbstractC56224RyX.A0V(i8);
            case 53:
                i8 = -4185452;
                return AbstractC56224RyX.A0V(i8);
            case 54:
                i8 = -8826113;
                return AbstractC56224RyX.A0V(i8);
            case 55:
                i8 = -9756931;
                return AbstractC56224RyX.A0V(i8);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                i8 = -38793;
                return AbstractC56224RyX.A0V(i8);
            case 57:
                i8 = -706225;
                return AbstractC56224RyX.A0V(i8);
            case 58:
                i8 = -14826567;
                return AbstractC56224RyX.A0V(i8);
            case 59:
                i8 = -16405334;
                return AbstractC56224RyX.A0V(i8);
            case 60:
                i8 = -5613057;
                return AbstractC56224RyX.A0V(i8);
            case 61:
                i8 = -6742535;
                return AbstractC56224RyX.A0V(i8);
            case 62:
                i8 = -274941;
                return AbstractC56224RyX.A0V(i8);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                i8 = -1462520;
                return AbstractC56224RyX.A0V(i8);
            case 65:
            case 66:
            case 176:
            case 178:
                i6 = -6904140;
                return AbstractC36439HSu.A0K(i6, -10654597);
            case 70:
            case 179:
            case 182:
            case 190:
                i6 = -8088413;
                return AbstractC36439HSu.A0K(i6, -10654597);
            case 71:
                i8 = -1711276033;
                return AbstractC56224RyX.A0V(i8);
            case 72:
                i8 = 503976727;
                return AbstractC56224RyX.A0V(i8);
            case 73:
            case 99:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 162:
            case 163:
            case 164:
                i7 = -295545;
                i8 = -2944720;
                return AbstractC36439HSu.A0K(i8, i7);
            case 74:
                i = -2169879;
                i2 = -13350828;
                return AbstractC36439HSu.A0K(i, i2);
            case 75:
                return AbstractC36439HSu.A0K(-15173646, -1);
            case 76:
                i = -12166551;
                i2 = -2169879;
                return AbstractC36439HSu.A0K(i, i2);
            case 77:
            case 83:
                i7 = -4208688;
                i8 = -13943482;
                return AbstractC36439HSu.A0K(i8, i7);
            case 78:
                i3 = 1067757756;
                return AbstractC36439HSu.A0K(i3, 436207615);
            case 79:
                i = 866431164;
                i2 = 352321535;
                return AbstractC36439HSu.A0K(i, i2);
            case 80:
                i = 648327356;
                i2 = 268435455;
                return AbstractC36439HSu.A0K(i, i2);
            case 81:
                i = 430223548;
                i2 = 184549375;
                return AbstractC36439HSu.A0K(i, i2);
            case 82:
                i = 212119740;
                i2 = 100663295;
                return AbstractC36439HSu.A0K(i, i2);
            case 84:
            case 105:
                i = 1929379839;
                i2 = 1913262871;
                return AbstractC36439HSu.A0K(i, i2);
            case 87:
            case 196:
                i3 = 201326592;
                return AbstractC36439HSu.A0K(i3, 436207615);
            case 88:
                i8 = 419430400;
                return AbstractC56224RyX.A0V(i8);
            case 92:
                i = 420090647;
                i2 = 435287287;
                return AbstractC36439HSu.A0K(i, i2);
            case 93:
                i = 1275728663;
                i2 = 1291845631;
                return AbstractC36439HSu.A0K(i, i2);
            case 94:
                i8 = -16089857;
                return AbstractC56224RyX.A0V(i8);
            case 97:
                i = -2364161;
                i2 = -13943482;
                return AbstractC36439HSu.A0K(i, i2);
            case 98:
                return AbstractC36439HSu.A0K(-16751392, -1);
            case 100:
                i = -10021;
                i2 = 1727757703;
                return AbstractC36439HSu.A0K(i, i2);
            case 102:
                return AbstractC36439HSu.A0K(638194455, 872415231);
            case 103:
                i8 = 1291845631;
                return AbstractC56224RyX.A0V(i8);
            case 106:
                i8 = -1308622848;
                return AbstractC56224RyX.A0V(i8);
            case 107:
                i8 = -1728053248;
                return AbstractC56224RyX.A0V(i8);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                i8 = 671748887;
                return AbstractC56224RyX.A0V(i8);
            case 109:
            case 111:
            case 171:
            case 172:
                return AbstractC36439HSu.A0K(-10654597, -6904140);
            case 112:
                i = 2132552499;
                i2 = 1291845631;
                return AbstractC36439HSu.A0K(i, i2);
            case 115:
                i = -15434967;
                i2 = -12796894;
                return AbstractC36439HSu.A0K(i, i2);
            case 119:
            case 123:
            case 154:
            case 159:
                return AbstractC56224RyX.A0V(-920329);
            case 121:
            case 135:
            case 139:
                return AbstractC56224RyX.A0V(-14931149);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 151:
            case 242:
                return AbstractC56224RyX.A0V(-16116969);
            case 129:
                i8 = -2944720;
                return AbstractC56224RyX.A0V(i8);
            case 132:
                i = 1275728663;
                i2 = 1290925303;
                return AbstractC36439HSu.A0K(i, i2);
            case 133:
                i9 = -1510869769;
                return AbstractC36439HSu.A0K(i9, -16116969);
            case 141:
                return AbstractC36439HSu.A0K(-1, 856298263);
            case 142:
            case 209:
                return AbstractC36439HSu.A0K(-2235672, -14931149);
            case 143:
                return AbstractC56224RyX.A0V(872415231);
            case 149:
                return AbstractC36439HSu.A0K(-1643537, -14338497);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return AbstractC36439HSu.A0K(i8, i7);
            case 156:
            case 165:
            case 167:
                i7 = -12298652;
                i8 = -3353637;
                return AbstractC36439HSu.A0K(i8, i7);
            case 160:
                i5 = -5260860;
                return AbstractC36439HSu.A0K(-14931149, i5);
            case 166:
                i = 2144130011;
                i2 = 2135184996;
                return AbstractC36439HSu.A0K(i, i2);
            case 174:
                i8 = 1912602624;
                return AbstractC56224RyX.A0V(i8);
            case 187:
                i8 = -5253121;
                return AbstractC56224RyX.A0V(i8);
            case 189:
                i = -1380880;
                i2 = -9404535;
                return AbstractC36439HSu.A0K(i, i2);
            case 193:
                return AbstractC56224RyX.A0V(i8);
            case 197:
                i = -1247745;
                i2 = -16775100;
                return AbstractC36439HSu.A0K(i, i2);
            case 200:
                i = -2294570;
                i2 = -16771576;
                return AbstractC36439HSu.A0K(i, i2);
            case 201:
                i = -3356;
                i2 = -14219519;
                return AbstractC36439HSu.A0K(i, i2);
            case 202:
                i = -723969;
                i2 = -15203778;
                return AbstractC36439HSu.A0K(i, i2);
            case 203:
                i = -3850;
                i2 = -13893364;
                return AbstractC36439HSu.A0K(i, i2);
            case 204:
                i = -2622216;
                i2 = -16706532;
                return AbstractC36439HSu.A0K(i, i2);
            case 205:
                i = -133446;
                i2 = -14546174;
                return AbstractC36439HSu.A0K(i, i2);
            case 206:
            case 223:
                return AbstractC36439HSu.A0K(-16492597, -16743685);
            case 207:
                i = -3545601;
                i2 = -16769419;
                return AbstractC36439HSu.A0K(i, i2);
            case 210:
                i = -5900656;
                i2 = -16437224;
                return AbstractC36439HSu.A0K(i, i2);
            case 211:
                i = -9287;
                i2 = -11659768;
                return AbstractC36439HSu.A0K(i, i2);
            case 212:
                i = -2105345;
                i2 = -13564293;
                return AbstractC36439HSu.A0K(i, i2);
            case 213:
                i = -206363;
                i2 = -11009506;
                return AbstractC36439HSu.A0K(i, i2);
            case 214:
                i = -6033178;
                i2 = -16372424;
                return AbstractC36439HSu.A0K(i, i2);
            case 215:
                i = -7862;
                i2 = -12247549;
                return AbstractC36439HSu.A0K(i, i2);
            case 216:
            case 224:
                i = -11640721;
                i2 = -9140587;
                return AbstractC36439HSu.A0K(i, i2);
            case 217:
            case 225:
                i = -16290519;
                i2 = -16017121;
                return AbstractC36439HSu.A0K(i, i2);
            case 218:
            case 226:
                i = -6209788;
                i2 = -2727680;
                return AbstractC36439HSu.A0K(i, i2);
            case 219:
            case 227:
                i = -9756931;
                i2 = -8033025;
                return AbstractC36439HSu.A0K(i, i2);
            case 220:
            case 228:
                i = -4519868;
                i2 = -642200;
                return AbstractC36439HSu.A0K(i, i2);
            case 221:
            case 229:
                i = -15767441;
                i2 = -15953261;
                return AbstractC36439HSu.A0K(i, i2);
            case 222:
            case 230:
                i = -7712767;
                i2 = -4950272;
                return AbstractC36439HSu.A0K(i, i2);
            case 231:
            case 240:
                return AbstractC56224RyX.A0V(-14338497);
            case 232:
                i8 = -14141117;
                return AbstractC56224RyX.A0V(i8);
            case 233:
                return AbstractC56224RyX.A0V(-11818498);
            case 238:
                i = -8088413;
                i2 = -9140587;
                return AbstractC36439HSu.A0K(i, i2);
            case 245:
                i8 = 1728053247;
                return AbstractC56224RyX.A0V(i8);
            case 246:
                i = -6922749;
                i2 = -2713596;
                return AbstractC36439HSu.A0K(i, i2);
            case 247:
                i = -14833055;
                i2 = -14565277;
                return AbstractC36439HSu.A0K(i, i2);
            case 248:
                i8 = -7543191;
                return AbstractC56224RyX.A0V(i8);
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        switch (AbstractC36436HSr.A0E(num, 0)) {
            case 0:
            case 6:
            case 7:
            case 13:
            case 14:
            case 16:
            case 18:
            case 20:
            case 21:
            case 22:
            case 26:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                return 16;
            case 1:
                return SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            case 2:
            case 3:
            case 9:
            case 23:
            case 31:
                return 24;
            case 4:
                return 22;
            case 5:
                return 18;
            case 8:
            case 12:
                return 32;
            case 10:
            case 15:
            case 19:
            case 30:
                return 8;
            case 11:
                return 4;
            case 17:
            case 24:
            case 27:
            case 29:
                return 12;
            case 25:
                return 0;
            case 32:
                return 20;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        switch (AbstractC36436HSr.A0E(num, 0)) {
            case 0:
            case 1:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
            case 5:
            case 24:
                return 28.0f;
            case 1:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return 2.0f;
            case 2:
            case 8:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return 44.0f;
            case 3:
            case 27:
                return 36.0f;
            case 4:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return 32.0f;
            case 6:
                return 70.0f;
            case 7:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return 60.0f;
            case 9:
                return 14.0f;
            case 10:
            case 30:
                return 48.0f;
            case 11:
                return 77.0f;
            case 12:
                return 360.0f;
            case 13:
                return 280.0f;
            case 14:
                return 0.0f;
            case 15:
                return 10.0f;
            case 16:
                return 112.0f;
            case 17:
                return 12.0f;
            case 18:
                return 132.0f;
            case 19:
                return 16.0f;
            case 20:
                return 18.0f;
            case 22:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 20.0f;
            case 23:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return 24.0f;
            case 25:
                return 30.0f;
            case 28:
                return 4.0f;
            case 29:
                return 40.0f;
            case 31:
                return 52.0f;
            case 32:
                return 56.0f;
            case 34:
                return 72.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return 8.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return 22.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return 5.0f;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
            case 3:
            case 4:
            case 7:
            case 14:
            case 19:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 54:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            case 67:
            case 83:
            case 95:
                return 12.0f;
            case 1:
            case 2:
            case 11:
            case 16:
            case 21:
            case 22:
            case 27:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 52:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 64:
            case 68:
            case 69:
            case 73:
            case 77:
            case 78:
            case 81:
            case 82:
            case 87:
            case 89:
            case 91:
            case 92:
            case 93:
                return 16.0f;
            case 5:
            case 10:
            case 12:
            case 17:
            case 20:
            case 28:
            case 51:
            case 57:
            case 74:
                return 8.0f;
            case 6:
            case 9:
            case 15:
            case 58:
            case 84:
            case 85:
            case 96:
                return 6.0f;
            case 8:
            case 18:
            case 30:
            case 86:
                return 4.0f;
            case 13:
            case 24:
            case 26:
            case 55:
            case 60:
            case 72:
            case 76:
            case 79:
            case 80:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return 20.0f;
            case 23:
            case 25:
            case 66:
                return 24.0f;
            case 29:
                return 75.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 53:
                return 0.0f;
            case 36:
            case 46:
                return 52.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 36.0f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return 5.0f;
            case 47:
                return 44.0f;
            case 59:
            case 75:
            case 88:
                return 14.0f;
            case 70:
                return 18.0f;
            case 71:
                return 60.0f;
            case 94:
                return 9.0f;
            case 97:
            case 98:
                return 10.0f;
            default:
                throw C18N.A16();
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        EnumC36999Hgo enumC36999Hgo;
        Integer num2;
        C36996Hgl c36996HglA0W;
        float f;
        float f2;
        switch (C18P.A02(num)) {
            case 0:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0002f);
                f = 15.6f;
                f2 = 0.09f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 1:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0002f);
                f = 15.6f;
                f2 = 0.09f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 2:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0C;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 48.0f;
                f2 = 0.9f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 3:
            case 4:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0C;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 24.0f;
                f2 = 0.9f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 5:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0C;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 17.1f;
                f2 = 0.43f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 6:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 13.5f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 7:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 13.0f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 8:
            case 9:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 15.2f;
                f2 = 0.3f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 10:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 15.2f;
                f2 = 0.3f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 11:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 13.5f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 12:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A0N;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 13.5f;
                f2 = 0.0f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 13:
                enumC36999Hgo = EnumC36999Hgo.A08;
                num2 = C0RG.A01;
                c36996HglA0W = AbstractC56224RyX.A0W(1.0001f);
                f = 11.1f;
                f2 = 0.44f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            default:
                throw C18N.A16();
        }
    }
}
