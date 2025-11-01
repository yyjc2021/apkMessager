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

/* renamed from: X.Tek */
/* loaded from: classes11.dex */
public final class C58904Tek implements InterfaceC44598KzI {
    public static final C58904Tek A00 = new C58904Tek();

    @Override // p000X.InterfaceC44598KzI
    public C36995Hgk ACB(Integer num) {
        S2E s2e;
        float f;
        int iA02 = C18P.A02(num);
        if (iA02 == 11) {
            s2e = S2E.A0i;
            f = 1.0f;
        } else {
            if (iA02 != 12) {
                return C58900Teg.A00.ACB(num);
            }
            s2e = S2E.A2P;
            f = 0.0f;
        }
        return new C36995Hgk(s2e, f);
    }

    @Override // p000X.InterfaceC44598KzI
    public ColorData AGp(S2E s2e) {
        int i;
        int i2;
        switch (AbstractC22359AkK.A03(s2e)) {
            case 0:
                i = -14931149;
                i2 = -3419431;
                return AbstractC36439HSu.A0K(i, i2);
            case 1:
                i = 2132552499;
                i2 = 1724633817;
                return AbstractC36439HSu.A0K(i, i2);
            case 2:
                i = -16777216;
                i2 = -16777216;
                return AbstractC36439HSu.A0K(i, i2);
            case 3:
            case 28:
            case 69:
            case 77:
            case 118:
            case 119:
            case 123:
            case 130:
            case 131:
            case 136:
            case 140:
            case 154:
            case 159:
            case 243:
            case 244:
                i = -1;
                i2 = -1;
                return AbstractC36439HSu.A0K(i, i2);
            case 4:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 92:
            case 101:
                i = 421276467;
                i2 = 436207615;
                return AbstractC36439HSu.A0K(i, i2);
            case 5:
            case 86:
            case 96:
                i = -13350828;
                i2 = -2169879;
                return AbstractC36439HSu.A0K(i, i2);
            case 6:
                i = -920329;
                i2 = -14141117;
                return AbstractC36439HSu.A0K(i, i2);
            case 7:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = -2169879;
                i2 = -13350828;
                return AbstractC36439HSu.A0K(i, i2);
            case 8:
                i = -920329;
                i2 = -15787746;
                return AbstractC36439HSu.A0K(i, i2);
            case 9:
                i = -1;
                i2 = -15787746;
                return AbstractC36439HSu.A0K(i, i2);
            case 10:
                i = -1307238105;
                i2 = -1307238105;
                return AbstractC36439HSu.A0K(i, i2);
            case 11:
                i = -3155;
                i2 = 2142198272;
                return AbstractC36439HSu.A0K(i, i2);
            case 12:
            case 16:
            case 18:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 74:
            case 75:
            case 76:
            case 88:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 94:
            case 112:
            case 135:
            case 139:
            case 142:
            case 148:
            case 149:
            case 160:
            case 189:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
            case 227:
            case 228:
            case 229:
            case 230:
            case 232:
            case 234:
            case 241:
            default:
                return C58900Teg.A00.AGp(s2e);
            case 13:
                i = -20041;
                i2 = 2141850142;
                return AbstractC36439HSu.A0K(i, i2);
            case 14:
                i = -5253121;
                i2 = 2130725817;
                return AbstractC36439HSu.A0K(i, i2);
            case 15:
                i = -1643537;
                i2 = -13943482;
                return AbstractC36439HSu.A0K(i, i2);
            case 17:
                i = -4590166;
                i2 = 2130738462;
                return AbstractC36439HSu.A0K(i, i2);
            case 19:
            case 64:
            case 126:
            case 134:
            case 138:
            case 152:
            case 157:
                i = -14931149;
                i2 = -1;
                return AbstractC36439HSu.A0K(i, i2);
            case 20:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case 89:
            case 114:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 144:
            case 183:
            case 195:
            case 236:
            case 237:
                i = -1;
                i2 = -14931149;
                return AbstractC36439HSu.A0K(i, i2);
            case 21:
            case 22:
            case 145:
            case 175:
            case 177:
            case 184:
            case 185:
            case 239:
                i = -16751392;
                i2 = -12081670;
                return AbstractC36439HSu.A0K(i, i2);
            case 23:
            case 111:
                i = -9996150;
                i2 = -8022620;
                return AbstractC36439HSu.A0K(i, i2);
            case 24:
            case 156:
            case 165:
            case 167:
            case 190:
                i = -3419431;
                i2 = -12166551;
                return AbstractC36439HSu.A0K(i, i2);
            case 25:
            case 188:
                i = -3419431;
                i2 = -3419431;
                return AbstractC36439HSu.A0K(i, i2);
            case 26:
                i = -1;
                i2 = -14141117;
                return AbstractC36439HSu.A0K(i, i2);
            case 27:
                i = -14931149;
                i2 = -12166551;
                return AbstractC36439HSu.A0K(i, i2);
            case 34:
                i = -920329;
                i2 = -14931149;
                return AbstractC36439HSu.A0K(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 422856788;
                i2 = 1712265502;
                return AbstractC36439HSu.A0K(i, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 110:
            case 180:
                i = -2169879;
                i2 = -12166551;
                return AbstractC36439HSu.A0K(i, i2);
            case 65:
                i = -3419431;
                i2 = -13350828;
                return AbstractC36439HSu.A0K(i, i2);
            case 66:
                i = 1058810675;
                i2 = 654311423;
                return AbstractC36439HSu.A0K(i, i2);
            case 67:
                i = -2169879;
                i2 = -14141117;
                return AbstractC36439HSu.A0K(i, i2);
            case 68:
                i = -16116969;
                i2 = -920329;
                return AbstractC36439HSu.A0K(i, i2);
            case 70:
                i = -8088413;
                i2 = -10654597;
                return AbstractC36439HSu.A0K(i, i2);
            case 71:
                i = -1711276033;
                i2 = -1711276033;
                return AbstractC36439HSu.A0K(i, i2);
            case 72:
                i = 859064404;
                i2 = -1727063778;
                return AbstractC36439HSu.A0K(i, i2);
            case 73:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                i = -2345156;
                i2 = -1024151;
                return AbstractC36439HSu.A0K(i, i2);
            case 78:
                i = 1073741823;
                i2 = 436207615;
                return AbstractC36439HSu.A0K(i, i2);
            case 79:
                i = 872415231;
                i2 = 352321535;
                return AbstractC36439HSu.A0K(i, i2);
            case 80:
                i = 654311423;
                i2 = 268435455;
                return AbstractC36439HSu.A0K(i, i2);
            case 81:
                i = 436207615;
                i2 = 184549375;
                return AbstractC36439HSu.A0K(i, i2);
            case 82:
                i = 218103807;
                i2 = 100663295;
                return AbstractC36439HSu.A0K(i, i2);
            case 83:
                i = -14931149;
                i2 = -920329;
                return AbstractC36439HSu.A0K(i, i2);
            case 84:
            case 105:
                i = 1929379839;
                i2 = 1914448691;
                return AbstractC36439HSu.A0K(i, i2);
            case 85:
            case 95:
            case 97:
            case 98:
            case 122:
            case 147:
            case 155:
                i = 16777215;
                i2 = 16777215;
                return AbstractC36439HSu.A0K(i, i2);
            case 87:
                i = 201326592;
                i2 = 436207615;
                return AbstractC36439HSu.A0K(i, i2);
            case 91:
                i = -9996150;
                i2 = -5786689;
                return AbstractC36439HSu.A0K(i, i2);
            case 93:
            case 132:
                i = 1276914483;
                i2 = 1291845631;
                return AbstractC36439HSu.A0K(i, i2);
            case 99:
                i = -3667416;
                i2 = -1024151;
                return AbstractC36439HSu.A0K(i, i2);
            case 100:
                i = -10535;
                i2 = 1727029097;
                return AbstractC36439HSu.A0K(i, i2);
            case 102:
                i = 639380275;
                i2 = 872415231;
                return AbstractC36439HSu.A0K(i, i2);
            case 103:
                i = 1291845631;
                i2 = 1291845631;
                return AbstractC36439HSu.A0K(i, i2);
            case 106:
            case 107:
                i = -1728053248;
                i2 = -1728053248;
                return AbstractC36439HSu.A0K(i, i2);
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                i = 204752980;
                i2 = -1727063778;
                return AbstractC36439HSu.A0K(i, i2);
            case 109:
            case 179:
                i = -8022620;
                i2 = -9996150;
                return AbstractC36439HSu.A0K(i, i2);
            case 113:
                i = 1929379839;
                i2 = 1929379839;
                return AbstractC36439HSu.A0K(i, i2);
            case 115:
                i = -16745186;
                i2 = -14101966;
                return AbstractC36439HSu.A0K(i, i2);
            case 116:
                i = -16751392;
                i2 = -16751392;
                return AbstractC36439HSu.A0K(i, i2);
            case 117:
                i = -1;
                i2 = -14338497;
                return AbstractC36439HSu.A0K(i, i2);
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 124:
            case 153:
            case 158:
                i = -16116969;
                i2 = -1;
                return AbstractC36439HSu.A0K(i, i2);
            case 121:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 151:
                i = -14931149;
                i2 = -14931149;
                return AbstractC36439HSu.A0K(i, i2);
            case 129:
                i = -2944720;
                i2 = -2944720;
                return AbstractC36439HSu.A0K(i, i2);
            case 133:
                i = -1509949441;
                i2 = -14931149;
                return AbstractC36439HSu.A0K(i, i2);
            case 137:
                i = 204752980;
                i2 = 856627486;
                return AbstractC36439HSu.A0K(i, i2);
            case 141:
                i = -1;
                i2 = 855638016;
                return AbstractC36439HSu.A0K(i, i2);
            case 143:
                i = 872415231;
                i2 = 872415231;
                return AbstractC36439HSu.A0K(i, i2);
            case 146:
                i = 167772160;
                i2 = 822083583;
                return AbstractC36439HSu.A0K(i, i2);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                i = -1643537;
                i2 = -15392473;
                return AbstractC36439HSu.A0K(i, i2);
            case 161:
                i = 872415231;
                i2 = 857022759;
                return AbstractC36439HSu.A0K(i, i2);
            case 162:
            case 163:
            case 164:
                i = -2944720;
                i2 = -295545;
                return AbstractC36439HSu.A0K(i, i2);
            case 166:
                i = 2144064217;
                i2 = 2135317097;
                return AbstractC36439HSu.A0K(i, i2);
            case 168:
            case 169:
            case 170:
                i = -16751392;
                i2 = -11818498;
                return AbstractC36439HSu.A0K(i, i2);
            case 171:
            case 172:
                i = -12166551;
                i2 = -3419431;
                return AbstractC36439HSu.A0K(i, i2);
            case 173:
                i = -1291845633;
                i2 = -1291845633;
                return AbstractC36439HSu.A0K(i, i2);
            case 174:
                i = 1913262871;
                i2 = 1913262871;
                return AbstractC36439HSu.A0K(i, i2);
            case 176:
            case 178:
                i = -5786689;
                i2 = -8022620;
                return AbstractC36439HSu.A0K(i, i2);
            case 181:
                i = -13350828;
                i2 = -3419431;
                return AbstractC36439HSu.A0K(i, i2);
            case 182:
                i = 1714702420;
                i2 = 1724633817;
                return AbstractC36439HSu.A0K(i, i2);
            case 186:
            case 187:
                i = 1711301856;
                i2 = 1715971578;
                return AbstractC36439HSu.A0K(i, i2);
            case 191:
                i = -920329;
                i2 = -10258294;
                return AbstractC36439HSu.A0K(i, i2);
            case 192:
                i = -394244;
                i2 = -12100758;
                return AbstractC36439HSu.A0K(i, i2);
            case 193:
                i = -1380880;
                i2 = -12890276;
                return AbstractC36439HSu.A0K(i, i2);
            case 194:
                i = -16752224;
                i2 = -8209946;
                return AbstractC36439HSu.A0K(i, i2);
            case 231:
            case 240:
                i = -14141117;
                i2 = -14141117;
                return AbstractC36439HSu.A0K(i, i2);
            case 233:
                i = -12081670;
                i2 = -12081670;
                return AbstractC36439HSu.A0K(i, i2);
            case 235:
                i = -14931149;
                i2 = -2169879;
                return AbstractC36439HSu.A0K(i, i2);
            case 238:
                i = -8022620;
                i2 = -5786689;
                return AbstractC36439HSu.A0K(i, i2);
            case 242:
                i = -15787746;
                i2 = -15787746;
                return AbstractC36439HSu.A0K(i, i2);
            case 245:
                i = 1728053247;
                i2 = 1728053247;
                return AbstractC36439HSu.A0K(i, i2);
            case 246:
                i = -5285376;
                i2 = -9166;
                return AbstractC36439HSu.A0K(i, i2);
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public int AIi(Integer num) {
        switch (C18P.A02(num)) {
            case 0:
            case 7:
            case 13:
            case 14:
            case 18:
            case 20:
            case 22:
            case 26:
            case 27:
            case 28:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                return 12;
            case 1:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            default:
                return C58900Teg.A00.AIi(num);
            case 2:
            case 3:
                return 16;
            case 10:
            case 16:
            case 29:
                return 8;
            case 11:
            case 15:
            case 17:
            case 30:
            case 32:
                return 4;
            case 12:
                return 24;
        }
    }

    @Override // p000X.InterfaceC44598KzI
    public boolean AUt(Integer num) {
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        if (iA0E == 0) {
            return true;
        }
        if (iA0E == 4 || iA0E == 5 || iA0E == 8) {
            return false;
        }
        return C58900Teg.A00.AUt(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DAz(Integer num) {
        return AbstractC56225RyY.A00(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public float DBZ(Integer num) {
        if (C18P.A02(num) == 5) {
            return 6.0f;
        }
        return C58900Teg.A00.DBZ(num);
    }

    @Override // p000X.InterfaceC44598KzI
    public C2I2 DGG(Integer num) {
        EnumC36999Hgo enumC36999Hgo;
        Integer num2;
        C36996Hgl c36996HglA0W;
        float f;
        float f2;
        float f3;
        switch (C18P.A02(num)) {
            case 0:
                enumC36999Hgo = EnumC36999Hgo.A07;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.04f);
                f = 15.0f;
                f2 = -0.02f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 1:
                enumC36999Hgo = EnumC36999Hgo.A05;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.04f);
                f = 15.0f;
                f2 = -0.02f;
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
                enumC36999Hgo = EnumC36999Hgo.A02;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(0.96f);
                f = 24.0f;
                f2 = 0.12f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 5:
                enumC36999Hgo = EnumC36999Hgo.A05;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.001f);
                f = 17.0f;
                f2 = 0.06f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 6:
                enumC36999Hgo = EnumC36999Hgo.A07;
                num2 = C0RG.A00;
                f3 = 1.1f;
                c36996HglA0W = AbstractC56224RyX.A0W(f3);
                f = 13.0f;
                f2 = -0.04f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 7:
                enumC36999Hgo = EnumC36999Hgo.A05;
                num2 = C0RG.A00;
                f3 = 1.06f;
                c36996HglA0W = AbstractC56224RyX.A0W(f3);
                f = 13.0f;
                f2 = -0.04f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 8:
            case 9:
                enumC36999Hgo = EnumC36999Hgo.A06;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(0.96f);
                f = 16.0f;
                f2 = -0.1f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 10:
                enumC36999Hgo = EnumC36999Hgo.A05;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(0.96f);
                f = 16.0f;
                f2 = -0.1f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 11:
                enumC36999Hgo = EnumC36999Hgo.A06;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.04f);
                f = 15.0f;
                f2 = -0.06f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 12:
                enumC36999Hgo = EnumC36999Hgo.A05;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.04f);
                f = 15.0f;
                f2 = -0.06f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            case 13:
                enumC36999Hgo = EnumC36999Hgo.A04;
                num2 = C0RG.A00;
                c36996HglA0W = AbstractC56224RyX.A0W(1.27f);
                f = 11.0f;
                f2 = -0.04f;
                return new C2I2(c36996HglA0W, num2, enumC36999Hgo, f, f2);
            default:
                return C58900Teg.A00.DGG(num);
        }
    }
}
