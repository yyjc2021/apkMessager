package p000X;

import android.text.Layout;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes8.dex */
public final class IVH extends AbstractC63432tz {
    public static final Layout.Alignment A07 = Layout.Alignment.ALIGN_NORMAL;
    public static final EnumC49722Gy A08 = EnumC49722Gy.A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC49722Gy A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A06;

    public IVH() {
        super("FigTextComponent");
        this.A00 = Integer.MAX_VALUE;
        this.A01 = Integer.MIN_VALUE;
        this.A03 = A07;
        this.A05 = A08;
    }

    public static C38394IJr A05(C41681s6 c41681s6) {
        IVH ivh = new IVH();
        C38394IJr c38394IJr = new C38394IJr(ivh, c41681s6, 0, 0);
        c38394IJr.A03 = new String[]{"fbUserSession", "text", "type"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c38394IJr.A02 = bitSetA1D;
        c38394IJr.A00 = ivh;
        c38394IJr.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38394IJr;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        FbUserSession fbUserSession = this.A04;
        CharSequence charSequence = this.A06;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A00;
        EnumC49722Gy enumC49722Gy = this.A05;
        Layout.Alignment alignment = this.A03;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC165617oR.A1X(enumC49722Gy, 14, alignment);
        switch (i2) {
            case 0:
                i = C01942._name_removed__res_0x7f1f0488;
                break;
            case 1:
                i = C01942._name_removed__res_0x7f1f0489;
                break;
            case 2:
                i = C01942._name_removed__res_0x7f1f0484;
                break;
            case 3:
                i = C01942._name_removed__res_0x7f1f0486;
                break;
            case 4:
            case 12:
                i = C01942._name_removed__res_0x7f1f045d;
                break;
            case 5:
            case 13:
                i = C01942._name_removed__res_0x7f1f0462;
                break;
            case 6:
            case 14:
                i = C01942._name_removed__res_0x7f1f045e;
                break;
            case 7:
            case 11:
            case 25:
                i = C01942._name_removed__res_0x7f1f046f;
                break;
            case 8:
            case 17:
                i = C01942._name_removed__res_0x7f1f046a;
                break;
            case 9:
            case 18:
                i = C01942._name_removed__res_0x7f1f046e;
                break;
            case 10:
            case 24:
                i = C01942._name_removed__res_0x7f1f046b;
                break;
            case 15:
                i = C01942._name_removed__res_0x7f1f0463;
                break;
            case 16:
                i = C01942._name_removed__res_0x7f1f045b;
                break;
            case 19:
            case 20:
                i = C01942._name_removed__res_0x7f1f0468;
                break;
            case 21:
                i = C01942._name_removed__res_0x7f1f0465;
                break;
            case 22:
                i = C01942._name_removed__res_0x7f1f0467;
                break;
            case 23:
                i = C01942._name_removed__res_0x7f1f046d;
                break;
            case 26:
                i = C01942._name_removed__res_0x7f1f0469;
                break;
            case 27:
                i = C01942._name_removed__res_0x7f1f0478;
                break;
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = C01942._name_removed__res_0x7f1f047d;
                break;
            case 29:
                i = C01942._name_removed__res_0x7f1f0477;
                break;
            case 30:
                i = C01942._name_removed__res_0x7f1f0479;
                break;
            case 31:
                i = C01942._name_removed__res_0x7f1f047e;
                break;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = C01942._name_removed__res_0x7f1f047b;
                break;
            case 34:
                i = C01942._name_removed__res_0x7f1f047a;
                break;
            default:
                switch (i2) {
                    case 100:
                        i = C01942._name_removed__res_0x7f1f042e;
                        break;
                    case 101:
                        i = C01942._name_removed__res_0x7f1f042f;
                        break;
                    case 102:
                        i = C01942._name_removed__res_0x7f1f0430;
                        break;
                    case 103:
                        i = C01942._name_removed__res_0x7f1f042d;
                        break;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                        i = C01942._name_removed__res_0x7f1f042c;
                        break;
                    case 105:
                        i = C01942._name_removed__res_0x7f1f042b;
                        break;
                    case 106:
                        i = C01942._name_removed__res_0x7f1f0428;
                        break;
                    case 107:
                        i = C01942._name_removed__res_0x7f1f0429;
                        break;
                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                        i = C01942._name_removed__res_0x7f1f042a;
                        break;
                    case 109:
                        i = C01942._name_removed__res_0x7f1f0427;
                        break;
                    case 110:
                        i = C01942._name_removed__res_0x7f1f0426;
                        break;
                    case 111:
                        i = C01942._name_removed__res_0x7f1f0425;
                        break;
                    case 112:
                        i = C01942._name_removed__res_0x7f1f043c;
                        break;
                    case 113:
                        i = C01942._name_removed__res_0x7f1f043d;
                        break;
                    case 114:
                        i = C01942._name_removed__res_0x7f1f043e;
                        break;
                    case 115:
                        i = C01942._name_removed__res_0x7f1f043b;
                        break;
                    case 116:
                        i = C01942._name_removed__res_0x7f1f043a;
                        break;
                    case 117:
                        i = C01942._name_removed__res_0x7f1f0439;
                        break;
                    case 118:
                        i = C01942._name_removed__res_0x7f1f0436;
                        break;
                    case 119:
                        i = C01942._name_removed__res_0x7f1f0437;
                        break;
                    case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                        i = C01942._name_removed__res_0x7f1f0438;
                        break;
                    case 121:
                        i = C01942._name_removed__res_0x7f1f0435;
                        break;
                    case 122:
                        i = C01942._name_removed__res_0x7f1f0434;
                        break;
                    case 123:
                        i = C01942._name_removed__res_0x7f1f0433;
                        break;
                    case 124:
                        i = C01942._name_removed__res_0x7f1f0449;
                        break;
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                        i = C01942._name_removed__res_0x7f1f044a;
                        break;
                    case 126:
                        i = C01942._name_removed__res_0x7f1f044b;
                        break;
                    case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                        i = C01942._name_removed__res_0x7f1f0448;
                        break;
                    case 128:
                        i = C01942._name_removed__res_0x7f1f0447;
                        break;
                    case 129:
                        i = C01942._name_removed__res_0x7f1f0446;
                        break;
                    case 130:
                        i = C01942._name_removed__res_0x7f1f0443;
                        break;
                    case 131:
                        i = C01942._name_removed__res_0x7f1f0444;
                        break;
                    case 132:
                        i = C01942._name_removed__res_0x7f1f0445;
                        break;
                    case 133:
                        i = C01942._name_removed__res_0x7f1f0442;
                        break;
                    case 134:
                        i = C01942._name_removed__res_0x7f1f0441;
                        break;
                    case 135:
                        i = C01942._name_removed__res_0x7f1f0440;
                        break;
                    case 136:
                        i = C01942._name_removed__res_0x7f1f0456;
                        break;
                    case 137:
                        i = C01942._name_removed__res_0x7f1f0457;
                        break;
                    case 138:
                        i = C01942._name_removed__res_0x7f1f0458;
                        break;
                    case 139:
                        i = C01942._name_removed__res_0x7f1f0455;
                        break;
                    case 140:
                        i = C01942._name_removed__res_0x7f1f0454;
                        break;
                    case 141:
                        i = C01942._name_removed__res_0x7f1f0453;
                        break;
                    case 142:
                        i = C01942._name_removed__res_0x7f1f0450;
                        break;
                    case 143:
                        i = C01942._name_removed__res_0x7f1f0451;
                        break;
                    case 144:
                        i = C01942._name_removed__res_0x7f1f0452;
                        break;
                    case 145:
                        i = C01942._name_removed__res_0x7f1f044f;
                        break;
                    case 146:
                        i = C01942._name_removed__res_0x7f1f044e;
                        break;
                    case 147:
                        i = C01942._name_removed__res_0x7f1f044d;
                        break;
                    case 148:
                        i = C01942._name_removed__res_0x7f1f03ea;
                        break;
                    case 149:
                        i = C01942._name_removed__res_0x7f1f03eb;
                        break;
                    case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                        i = C01942._name_removed__res_0x7f1f03ec;
                        break;
                    case 151:
                        i = C01942._name_removed__res_0x7f1f03ed;
                        break;
                    case 152:
                        i = C01942._name_removed__res_0x7f1f03d6;
                        break;
                    case 153:
                        i = C01942._name_removed__res_0x7f1f03e8;
                        break;
                    case 154:
                        i = C01942._name_removed__res_0x7f1f03e4;
                        break;
                    case 155:
                        i = C01942._name_removed__res_0x7f1f03e5;
                        break;
                    case 156:
                        i = C01942._name_removed__res_0x7f1f03ee;
                        break;
                    case 157:
                        i = C01942._name_removed__res_0x7f1f03e6;
                        break;
                    case 158:
                        i = C01942._name_removed__res_0x7f1f03e9;
                        break;
                    case 159:
                        i = C01942._name_removed__res_0x7f1f03e7;
                        break;
                    case 160:
                        i = C01942._name_removed__res_0x7f1f03df;
                        break;
                    case 161:
                        i = C01942._name_removed__res_0x7f1f03e0;
                        break;
                    case 162:
                        i = C01942._name_removed__res_0x7f1f03e1;
                        break;
                    case 163:
                        i = C01942._name_removed__res_0x7f1f03e2;
                        break;
                    case 164:
                        i = C01942._name_removed__res_0x7f1f03d8;
                        break;
                    case 165:
                        i = C01942._name_removed__res_0x7f1f03dd;
                        break;
                    case 166:
                        i = C01942._name_removed__res_0x7f1f03d9;
                        break;
                    case 167:
                        i = C01942._name_removed__res_0x7f1f03da;
                        break;
                    case 168:
                        i = C01942._name_removed__res_0x7f1f03e3;
                        break;
                    case 169:
                        i = C01942._name_removed__res_0x7f1f03db;
                        break;
                    case 170:
                        i = C01942._name_removed__res_0x7f1f03de;
                        break;
                    case 171:
                        i = C01942._name_removed__res_0x7f1f03dc;
                        break;
                    case 172:
                        i = C01942._name_removed__res_0x7f1f0404;
                        break;
                    case 173:
                        i = C01942._name_removed__res_0x7f1f0405;
                        break;
                    case 174:
                        i = C01942._name_removed__res_0x7f1f0406;
                        break;
                    case 175:
                        i = C01942._name_removed__res_0x7f1f0407;
                        break;
                    case 176:
                        i = C01942._name_removed__res_0x7f1f03f0;
                        break;
                    case 177:
                        i = C01942._name_removed__res_0x7f1f0402;
                        break;
                    case 178:
                        i = C01942._name_removed__res_0x7f1f03fe;
                        break;
                    case 179:
                        i = C01942._name_removed__res_0x7f1f03ff;
                        break;
                    case 180:
                        i = C01942._name_removed__res_0x7f1f0408;
                        break;
                    case 181:
                        i = C01942._name_removed__res_0x7f1f0400;
                        break;
                    case 182:
                        i = C01942._name_removed__res_0x7f1f0403;
                        break;
                    case 183:
                        i = C01942._name_removed__res_0x7f1f0401;
                        break;
                    case 184:
                        i = C01942._name_removed__res_0x7f1f03f9;
                        break;
                    case 185:
                        i = C01942._name_removed__res_0x7f1f03fa;
                        break;
                    case 186:
                        i = C01942._name_removed__res_0x7f1f03fb;
                        break;
                    case 187:
                        i = C01942._name_removed__res_0x7f1f03fc;
                        break;
                    case 188:
                        i = C01942._name_removed__res_0x7f1f03f2;
                        break;
                    case 189:
                        i = C01942._name_removed__res_0x7f1f03f7;
                        break;
                    case 190:
                        i = C01942._name_removed__res_0x7f1f03f3;
                        break;
                    case 191:
                        i = C01942._name_removed__res_0x7f1f03f4;
                        break;
                    case 192:
                        i = C01942._name_removed__res_0x7f1f03fd;
                        break;
                    case 193:
                        i = C01942._name_removed__res_0x7f1f03f5;
                        break;
                    case 194:
                        i = C01942._name_removed__res_0x7f1f03f8;
                        break;
                    case 195:
                        i = C01942._name_removed__res_0x7f1f03f6;
                        break;
                    case 196:
                        i = C01942._name_removed__res_0x7f1f041e;
                        break;
                    case 197:
                        i = C01942._name_removed__res_0x7f1f041f;
                        break;
                    case 198:
                        i = C01942._name_removed__res_0x7f1f0420;
                        break;
                    case 199:
                        i = C01942._name_removed__res_0x7f1f0421;
                        break;
                    case 200:
                        i = C01942._name_removed__res_0x7f1f040a;
                        break;
                    case 201:
                        i = C01942._name_removed__res_0x7f1f041c;
                        break;
                    case 202:
                        i = C01942._name_removed__res_0x7f1f0418;
                        break;
                    case 203:
                        i = C01942._name_removed__res_0x7f1f0419;
                        break;
                    case 204:
                        i = C01942._name_removed__res_0x7f1f0422;
                        break;
                    case 205:
                        i = C01942._name_removed__res_0x7f1f041a;
                        break;
                    default:
                        throw AnonymousClass001.A0L("Invalid input text style.");
                }
        }
        C38669IUk c38669IUk = new C38669IUk();
        C38303IGe c38303IGe = new C38303IGe(c38669IUk, c41681s6, 0, i);
        String[] strArr = {"fbUserSession", "text"};
        c38303IGe.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38303IGe.A02 = bitSetA1D;
        c38303IGe.A00 = c38669IUk;
        c38303IGe.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38669IUk.A0N = fbUserSession;
        bitSetA1D.set(0);
        c38669IUk.A0Q = charSequence;
        bitSetA1D.set(1);
        c38669IUk.A0M = null;
        c38669IUk.A0E = i3;
        c38669IUk.A0B = i4;
        c38669IUk.A0D = -1;
        c38669IUk.A0A = -1;
        c38669IUk.A0R = false;
        c38669IUk.A04 = 1.0f;
        c38669IUk.A0P = enumC49722Gy;
        c38669IUk.A0L = alignment;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 2);
        c38303IGe.A0D();
        C38669IUk c38669IUk2 = c38303IGe.A00;
        C24750yX.A0C(c38669IUk2);
        return c38669IUk2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Float fValueOf = Float.valueOf(-1.0f);
        FbUserSession fbUserSession = this.A04;
        Integer numA0r = AbstractC22354AkF.A0r();
        return new Object[]{0, false, null, false, null, fValueOf, fbUserSession, false, false, numA0r, Integer.valueOf(this.A00), numA0r, Integer.valueOf(this.A01), Float.valueOf(1.0f), this.A06, this.A03, null, 0, Integer.valueOf(this.A02), this.A05};
    }
}
