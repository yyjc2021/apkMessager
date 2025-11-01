package p000X;

import android.content.Context;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R$style.C01942;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;

/* loaded from: classes8.dex */
public final class KPS implements InterfaceC44803L6i {
    public final C273418w A00;
    public final C33331bj A01;

    public KPS(Context context) {
        this.A00 = AbstractC22354AkF.A0U(context);
        C33291be c33291be = new C33291be();
        c33291be.A01 = Integer.valueOf(C01942._name_removed__res_0x7f1f023b);
        c33291be.A00 = Integer.valueOf(C01942._name_removed__res_0x7f1f023a);
        this.A01 = c33291be.A00();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0016, code lost:
    
        if (r4 != false) goto L149;
     */
    @Override // p000X.InterfaceC44637Kzw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int AGo(Object obj, boolean z) {
        EnumC40033Iyx enumC40033Iyx = (EnumC40033Iyx) obj;
        switch (AbstractC22359AkK.A03(enumC40033Iyx)) {
            case 0:
            case 1:
            case 10:
            case 73:
            case 208:
            case 209:
                return AbstractC165627oS.A0o(this.A00).B7S();
            case 2:
            case 3:
            case 9:
            case 45:
            case 52:
            case 126:
            case 142:
            case 148:
                return AbstractC165627oS.A0o(this.A00).BCT();
            case 6:
            case 16:
            case 51:
                return AbstractC165627oS.A0o(this.A00).BOd();
            case 7:
            case 17:
            case 31:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 53:
            case 170:
            case 196:
                return AbstractC165627oS.A0o(this.A00).B7L();
            case 8:
            case 14:
            case 164:
            case 207:
            case 227:
                return AbstractC165627oS.A0o(this.A00).BCJ();
            case 12:
                return AbstractC165627oS.A0o(this.A00).BIN();
            case 18:
                return AbstractC165627oS.A0o(this.A00).B5o();
            case 21:
            case 83:
            case 119:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return AbstractC165627oS.A0o(this.A00).BHB();
            case 23:
                return AbstractC165627oS.A0o(this.A00).Ak6();
            case 27:
            case 28:
                return AbstractC165627oS.A0o(this.A00).Aoq();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC165627oS.A0o(this.A00).Ak8();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 66:
                if (!z) {
                    return AbstractC165627oS.A0o(this.A00).BOc();
                }
                return AbstractC165627oS.A0o(this.A00).B7V();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return AbstractC165627oS.A0o(this.A00).BCK();
            case 44:
                return AbstractC165627oS.A0o(this.A00).BPB();
            case 54:
                return AbstractC165627oS.A0o(this.A00).Abd();
            case 55:
            case 57:
                return -16089857;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return -1081700711;
            case 58:
            case 198:
                return 16777215;
            case 62:
                return AbstractC165627oS.A0o(this.A00).BMz();
            case 72:
            case 168:
                return AbstractC165627oS.A0o(this.A00).Ab7();
            case 74:
                return AbstractC165627oS.A0o(this.A00).BCP();
            case 75:
            case 197:
            case 232:
                return AbstractC165627oS.A0o(this.A00).Aw9();
            case 76:
                return AbstractC165627oS.A0o(this.A00).Aj9();
            case 77:
                return AbstractC165627oS.A0o(this.A00).AvD();
            case 78:
                return AbstractC165627oS.A0o(this.A00).BGL();
            case 79:
                return AbstractC165627oS.A0o(this.A00).AfC();
            case 80:
                return AbstractC165627oS.A0o(this.A00).B0M();
            case 81:
                return AbstractC165627oS.A0o(this.A00).B2i();
            case 82:
                return AbstractC165627oS.A0o(this.A00).B3P();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 94:
                return !z ? 167772160 : 704643071;
            case 114:
                return AbstractC165627oS.A0o(this.A00).Ajl();
            case 115:
                return AbstractC165627oS.A0o(this.A00).Amk();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return !z ? -920329 : -14737633;
            case 128:
            case 149:
            case 173:
                return AbstractC165627oS.A0o(this.A00).BCk();
            case 140:
                return !z ? -16777216 : -1;
            case 141:
                return !z ? 184549376 : 201326591;
            case 147:
                return -16226561;
            case 151:
                if (z) {
                    return AbstractC165627oS.A0o(this.A00).AlR();
                }
                return AbstractC165627oS.A0o(this.A00).B7V();
            case 157:
                return -1;
            case 165:
                if (z) {
                    return 3816773;
                }
                return AbstractC165627oS.A0o(this.A00).BHB();
            case 195:
                if (z) {
                    return AbstractC165627oS.A0o(this.A00).AeB();
                }
                return AbstractC165627oS.A0o(this.A00).B7V();
            case 199:
            case 220:
                return AbstractC165627oS.A0o(this.A00).Aiy();
            case 200:
                return AbstractC165627oS.A0o(this.A00).Aj1();
            case 201:
            case 222:
                return AbstractC165627oS.A0o(this.A00).Aiz();
            case 202:
            case 218:
                return AbstractC165627oS.A0o(this.A00).Aj0();
            case 203:
            case 224:
                return AbstractC165627oS.A0o(this.A00).Aj3();
            case 210:
                return AbstractC165627oS.A0o(this.A00).Az7();
            case 211:
                return AbstractC165627oS.A0o(this.A00).BEO();
            case 212:
                return AbstractC165627oS.A0o(this.A00).AqZ();
            case 213:
                return AbstractC165627oS.A0o(this.A00).Axd();
            case 214:
                return AbstractC165627oS.A0o(this.A00).AcW();
            case 215:
                return AbstractC165627oS.A0o(this.A00).B8D();
            case 216:
                return AbstractC165627oS.A0o(this.A00).Arn();
            case 217:
                break;
            case 219:
                return AbstractC165627oS.A0o(this.A00).Aj2();
            case 221:
                return AbstractC165627oS.A0o(this.A00).Aiv();
            case 223:
                return AbstractC165627oS.A0o(this.A00).Aiw();
            case 226:
                return AbstractC165627oS.A0o(this.A00).Aix();
            case 229:
                return AbstractC165627oS.A0o(this.A00).AWt();
            default:
                return C41837JqI.A00.AGo(enumC40033Iyx, z);
        }
    }

    @Override // p000X.InterfaceC44637Kzw
    public /* bridge */ /* synthetic */ float AIg(Object obj) {
        EnumC40024Iyo enumC40024Iyo = (EnumC40024Iyo) obj;
        C24750yX.A0G(enumC40024Iyo, 0);
        C4EY c4eyA00 = C41051qp.A00(C0RG.A00);
        switch (enumC40024Iyo.ordinal()) {
            case 3:
            case 6:
            case 21:
            case 25:
                return 10.0f;
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 22:
            case 23:
            case 24:
            case 27:
            case 28:
            default:
                return C41837JqI.A00.AIg(enumC40024Iyo);
            case 7:
                return c4eyA00.AIj(C0RG.A0Y);
            case 11:
                return 18.0f;
            case 13:
                return 20.0f;
            case 16:
                return 999.0f;
            case 17:
                return 22.0f;
            case 18:
            case 19:
            case 20:
            case 29:
                return 12.0f;
            case 26:
                return 2.0f;
        }
    }

    @Override // p000X.InterfaceC44803L6i
    public long AQA(Integer num) {
        C24750yX.A0G(num, 0);
        return C41837JqI.A00.AQA(num);
    }

    @Override // p000X.InterfaceC44637Kzw
    public /* bridge */ /* synthetic */ boolean AUs(Object obj) {
        EnumC40025Iyp enumC40025Iyp = (EnumC40025Iyp) obj;
        int iA03 = AbstractC22359AkK.A03(enumC40025Iyp);
        if (iA03 == 1 || iA03 == 41 || iA03 == 42) {
            return true;
        }
        return C41837JqI.A00.AUs(enumC40025Iyp);
    }

    @Override // p000X.InterfaceC44803L6i
    public float Cf8(EnumC39837Ivi enumC39837Ivi, boolean z) {
        int iA0D = AbstractC36436HSr.A0D(enumC39837Ivi, 0);
        if (iA0D == 0) {
            return !z ? 0.04f : 0.05f;
        }
        if (iA0D == 1) {
            return !z ? 0.17f : 0.2f;
        }
        if (iA0D != 2) {
            return C41837JqI.A00.Cf8(enumC39837Ivi, z);
        }
        return 0.9f;
    }

    @Override // p000X.InterfaceC44637Kzw
    public /* bridge */ /* synthetic */ float DAv(Object obj) {
        EnumC40029Iyt enumC40029Iyt = (EnumC40029Iyt) obj;
        C24750yX.A0G(enumC40029Iyt, 0);
        C41051qp.A00(C0RG.A00);
        switch (enumC40029Iyt.ordinal()) {
            case 5:
            case 18:
                return 32.0f;
            case 6:
            case 27:
                return 24.0f;
            case 8:
            case 9:
            case 34:
                return 52.0f;
            case 10:
            case 11:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return 36.0f;
            case 15:
            case 16:
                return 20.0f;
            case 17:
                return 16.0f;
            case 24:
            case 25:
                return 40.0f;
            case 26:
                return 0.5f;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC49822Hj.A03(C29T.A09).textSizeSp;
            case 57:
                return 42.0f;
            case 58:
                return 28.0f;
            case 79:
            case 85:
                return 60.0f;
            case 80:
            case 86:
                return 72.0f;
            case 81:
            case 87:
                return 84.0f;
            case 82:
                return 90.0f;
            case 83:
                return 128.0f;
            case 84:
                return 150.0f;
            default:
                return C41837JqI.A00.DAv(enumC40029Iyt);
        }
    }

    @Override // p000X.InterfaceC44637Kzw
    public /* bridge */ /* synthetic */ float DBW(Object obj) {
        EnumC40030Iyu enumC40030Iyu = (EnumC40030Iyu) obj;
        C24750yX.A0G(enumC40030Iyu, 0);
        Integer num = C0RG.A00;
        C4EY c4eyA00 = C41051qp.A00(num);
        switch (enumC40030Iyu.ordinal()) {
            case 8:
            case 11:
                break;
            case 9:
            case 15:
                num = C0RG.A0Y;
                break;
            case 10:
            case 12:
            case 20:
            case 21:
            case 22:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return C41837JqI.A00.DBW(enumC40030Iyu);
            case 13:
            case 14:
            case 16:
            case 17:
                return 0.0f;
            case 18:
            case 19:
                return 3.0f;
            case 23:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return 16.0f;
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return 4.0f;
            case 25:
                num = C0RG.A01;
                break;
            case 26:
                num = C0RG.A0C;
                break;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return 12.0f;
            case 34:
                return 6.0f;
        }
        return c4eyA00.DBY(num);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC44637Kzw
    public /* bridge */ /* synthetic */ C2I2 DGH(Object obj) {
        C2I2 c2i2DGF;
        EnumC40028Iys enumC40028Iys = (EnumC40028Iys) obj;
        C24750yX.A0G(enumC40028Iys, 0);
        Integer num = C0RG.A00;
        C4EY c4eyA00 = C41051qp.A00(num);
        switch (enumC40028Iys.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 8:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 46:
            case 58:
                num = C0RG.A0C;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 4:
            case 5:
            case 7:
            case 10:
            case 11:
            case 12:
            case 13:
            case 16:
            case 20:
            case 23:
            case 28:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
            case 51:
            case 53:
            case 54:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            default:
                c2i2DGF = C41837JqI.A00.DGH(enumC40028Iys);
                break;
            case 6:
            case 14:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 45:
            case 47:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 55:
            case 57:
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 9:
                num = C0RG.A0N;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 15:
            case 31:
                num = C0RG.A0u;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 17:
            case 52:
                num = C0RG.A15;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 18:
            case 26:
                num = C0RG.A03;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 19:
            case 22:
            case 25:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
                num = C0RG.A01;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 24:
            case 27:
                num = C0RG.A1G;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case 36:
                num = C0RG.A06;
                c2i2DGF = c4eyA00.DGF(num);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                num = C0RG.A04;
                c2i2DGF = c4eyA00.DGF(num);
                break;
        }
        return c2i2DGF == null ? C41837JqI.A00.DGH(enumC40028Iys) : c2i2DGF;
    }
}
