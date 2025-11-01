package p000X;

import android.content.Context;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6rt */
/* loaded from: classes4.dex */
public final class C146086rt {
    public C168337u4 A00(final Context context, FbUserSession fbUserSession, C62082rd c62082rd, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C144716pH c144716pH, C5OA c5oa, C6BA c6ba, C4H5 c4h5, C47E c47e, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, InterfaceC22138AgO interfaceC22138AgO, C143536nK c143536nK, InterfaceC164637mW interfaceC164637mW, MailboxThreadSourceKey mailboxThreadSourceKey, InterfaceC90084Ig interfaceC90084Ig, C144736pJ c144736pJ, EA0 ea0, boolean z) {
        ThreadThemeInfo threadThemeInfo;
        C149256xQ c149256xQ;
        InterfaceC22071Af7 c159807eP;
        Function1 c187458rp;
        C140626hx c140626hx;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata;
        C5OA c5oa2 = c5oa;
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(mailboxThreadSourceKey, 3);
        C24750yX.A0G(fbUserSession, 4);
        C24750yX.A0G(interfaceC90084Ig, 5);
        C24750yX.A0G(c4h5, 6);
        C24750yX.A0G(c47e, 7);
        C24750yX.A0G(c143536nK, 9);
        C24750yX.A0G(interfaceC164637mW, 11);
        C24750yX.A0G(c62082rd, 12);
        C24750yX.A0G(abstractC90674Kz, 15);
        C24750yX.A0G(interfaceC875945w, 16);
        C24750yX.A0G(heterogeneousMap, 17);
        C24750yX.A0G(interfaceC22138AgO, 19);
        AbstractC272018e.A05(68731);
        if (c5oa == null) {
            C56762gV c56762gV = InterfaceC56752gU.A00;
            c5oa2 = new C5OA(C56762gV.A00);
        }
        AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        if (threadViewAiBotParamsMetadata2 == null || (threadThemeInfo = threadViewAiBotParamsMetadata2.A01) == null) {
            threadThemeInfo = c5oa2.A00;
        }
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        ThreadViewColorScheme threadViewColorSchemeA00 = (threadViewAiBotParamsMetadata3 == null || !threadViewAiBotParamsMetadata3.A0Q || (threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289)) == null || threadViewAiBotParamsMetadata.A0g) ? (ThreadViewColorScheme) AbstractC272018e.A07(context, 66153) : ((C84443wC) C272118f.A01(68315)).A00();
        InterfaceC147926v3 interfaceC147926v3A00 = ((C147916v2) C1C7.A02(null, fbUserSession, 65996)).A00(threadKey);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C186688qS(26, fbUserSession, c144736pJ));
        C61Y c61y = ((C1279961d) C1C7.A02(null, fbUserSession, 69468)).Aid(threadKey).A01;
        C147956v6 c147956v6 = new C147956v6(threadViewColorSchemeA00, threadThemeInfo);
        C148036vE c148036vE = new C148036vE(context, fbUserSession, c62082rd, abstractC90674Kz, threadKey, c6ba, c4h5, c47e, interfaceC875945w, heterogeneousMap, new C148026vD(), interfaceC22138AgO, c143536nK, mailboxThreadSourceKey, c147956v6, interfaceC90084Ig, c147956v6.AqR(context).isEmpty() ? null : c144736pJ, interfaceC147926v3A00, c61y, c0k4A00, AbstractC148016vC.A01(fbUserSession, threadKey));
        C148066vH c148066vH = new C148066vH(context, fbUserSession, threadViewColorSchemeA00, (threadKey.A1H() || threadKey.A18()) ? new C165817ol(threadKey) : C148056vG.A00, AnonymousClass016.A00(num, new C186688qS(27, fbUserSession, threadKey)), threadKey.A18());
        final C84613wW c84613wW = new C84613wW(EnumC84603wV.A02, threadViewColorSchemeA00, threadThemeInfo);
        InterfaceC44803L6i interfaceC44803L6i = new InterfaceC44803L6i(context, c84613wW) { // from class: X.6vJ
            public final C273418w A00;
            public final InterfaceC22259Aif A01;
            public final C33331bj A02;

            {
                this.A01 = c84613wW;
                this.A00 = C273318u.A01(context, 66203);
                C33291be c33291be = new C33291be();
                c33291be.A01 = Integer.valueOf(C01942._name_removed__res_0x7f1f023b);
                c33291be.A00 = Integer.valueOf(C01942._name_removed__res_0x7f1f023a);
                this.A02 = c33291be.A00();
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
            
                if (r5 != false) goto L14;
             */
            @Override // p000X.InterfaceC44637Kzw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ int AGo(Object obj, boolean z2) {
                EnumC40033Iyx enumC40033Iyx = (EnumC40033Iyx) obj;
                C24750yX.A0G(enumC40033Iyx, 0);
                switch (enumC40033Iyx.ordinal()) {
                    case 0:
                    case 208:
                        return this.A01.B2I(C0RG.A01);
                    case 1:
                    case 209:
                        return this.A01.B2I(C0RG.A00);
                    case 2:
                    case 3:
                    case 9:
                    case 45:
                    case 52:
                    case 126:
                    case 142:
                    case 148:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BCT();
                    case 6:
                    case 16:
                    case 51:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BOd();
                    case 7:
                    case 17:
                    case 31:
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    case 53:
                    case 170:
                    case 196:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B7L();
                    case 8:
                    case 14:
                    case 207:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BCJ();
                    case 10:
                    case 73:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B7S();
                    case 12:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BIN();
                    case 18:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B5o();
                    case 21:
                    case 83:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BHB();
                    case 23:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Ak6();
                    case 27:
                    case 28:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aoq();
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Ak8();
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    case 66:
                        if (!z2) {
                            return ((MigColorScheme) C273418w.A0D(this.A00)).BOc();
                        }
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B7V();
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BCK();
                    case 44:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BPB();
                    case 54:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Abd();
                    case 55:
                    case 57:
                        return -16089857;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        return -1081700711;
                    case 58:
                    case 198:
                        return 16777215;
                    case 62:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BMz();
                    case 72:
                    case 168:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Ab7();
                    case 74:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BCP();
                    case 75:
                    case 197:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aw9();
                    case 76:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aj9();
                    case 77:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).AvD();
                    case 78:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BGL();
                    case 79:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).AfC();
                    case 80:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B0M();
                    case 81:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B2i();
                    case 82:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B3P();
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    case 94:
                        return !z2 ? 167772160 : 704643071;
                    case 114:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Ajl();
                    case 115:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Amk();
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                        return !z2 ? -920329 : -14737633;
                    case 128:
                    case 149:
                    case 173:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BCk();
                    case 140:
                        return !z2 ? -16777216 : -1;
                    case 141:
                        return !z2 ? 184549376 : 201326591;
                    case 147:
                        return -16226561;
                    case 151:
                        if (z2) {
                            return ((MigColorScheme) C273418w.A0D(this.A00)).AlR();
                        }
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B7V();
                    case 157:
                        return -1;
                    case 195:
                        if (z2) {
                            return ((MigColorScheme) C273418w.A0D(this.A00)).AeB();
                        }
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B7V();
                    case 199:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aiy();
                    case 200:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aj1();
                    case 201:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aiz();
                    case 202:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aj0();
                    case 203:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aj3();
                    case 210:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Az7();
                    case 211:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BEO();
                    case 212:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).AqZ();
                    case 213:
                    case 222:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Axd();
                    case 214:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).AcW();
                    case 215:
                    case 218:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).B8D();
                    case 216:
                    case 224:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Arn();
                    case 217:
                        break;
                    case 219:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Agg();
                    case 220:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).AlZ();
                    case 221:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).BFb();
                    case 223:
                        return ((MigColorScheme) C273418w.A0D(this.A00)).Aw7();
                    case 230:
                        return this.A01.AcU(EnumC84603wV.A02, C0RG.A01);
                    case 231:
                        return this.A01.AcU(EnumC84603wV.A02, C0RG.A00);
                    default:
                        return C41837JqI.A00.AGo(enumC40033Iyx, z2);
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
            public long AQA(Integer num2) {
                C24750yX.A0G(num2, 0);
                return C41837JqI.A00.AQA(num2);
            }

            @Override // p000X.InterfaceC44637Kzw
            public /* bridge */ /* synthetic */ boolean AUs(Object obj) {
                EnumC40025Iyp enumC40025Iyp = (EnumC40025Iyp) obj;
                C24750yX.A0G(enumC40025Iyp, 0);
                int iOrdinal = enumC40025Iyp.ordinal();
                if (iOrdinal == 1 || iOrdinal == 41 || iOrdinal == 42) {
                    return true;
                }
                return C41837JqI.A00.AUs(enumC40025Iyp);
            }

            @Override // p000X.InterfaceC44803L6i
            public float Cf8(EnumC39837Ivi enumC39837Ivi, boolean z2) {
                C24750yX.A0G(enumC39837Ivi, 0);
                int iOrdinal = enumC39837Ivi.ordinal();
                if (iOrdinal == 0) {
                    return !z2 ? 0.04f : 0.05f;
                }
                if (iOrdinal == 1) {
                    return !z2 ? 0.17f : 0.2f;
                }
                if (iOrdinal != 2) {
                    return C41837JqI.A00.Cf8(enumC39837Ivi, z2);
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
                    default:
                        return C41837JqI.A00.DAv(enumC40029Iyt);
                }
            }

            @Override // p000X.InterfaceC44637Kzw
            public /* bridge */ /* synthetic */ float DBW(Object obj) {
                EnumC40030Iyu enumC40030Iyu = (EnumC40030Iyu) obj;
                C24750yX.A0G(enumC40030Iyu, 0);
                Integer num2 = C0RG.A00;
                C4EY c4eyA00 = C41051qp.A00(num2);
                switch (enumC40030Iyu.ordinal()) {
                    case 8:
                    case 11:
                        break;
                    case 9:
                    case 15:
                        num2 = C0RG.A0Y;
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
                        num2 = C0RG.A01;
                        break;
                    case 26:
                        num2 = C0RG.A0C;
                        break;
                    case 32:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        return 12.0f;
                    case 34:
                        return 6.0f;
                }
                return c4eyA00.DBY(num2);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // p000X.InterfaceC44637Kzw
            public /* bridge */ /* synthetic */ C2I2 DGH(Object obj) {
                C2I2 c2i2DGF;
                EnumC40028Iys enumC40028Iys = (EnumC40028Iys) obj;
                C24750yX.A0G(enumC40028Iys, 0);
                Integer num2 = C0RG.A00;
                C4EY c4eyA00 = C41051qp.A00(num2);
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
                        num2 = C0RG.A0C;
                        c2i2DGF = c4eyA00.DGF(num2);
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
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 9:
                        num2 = C0RG.A0N;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 15:
                    case 31:
                        num2 = C0RG.A0u;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 17:
                    case 52:
                        num2 = C0RG.A15;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 18:
                    case 26:
                        num2 = C0RG.A03;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 19:
                    case 22:
                    case 25:
                    case 29:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    case 44:
                        num2 = C0RG.A01;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 24:
                    case 27:
                        num2 = C0RG.A1G;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case 36:
                        num2 = C0RG.A06;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        num2 = C0RG.A04;
                        c2i2DGF = c4eyA00.DGF(num2);
                        break;
                }
                return c2i2DGF == null ? C41837JqI.A00.DGH(enumC40028Iys) : c2i2DGF;
            }
        };
        if (threadKey.A15()) {
            if (z) {
                c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, interfaceC44803L6i);
                c159807eP = new C159807eP();
                c187458rp = C21795AaW.A00;
            } else {
                c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, interfaceC44803L6i);
                c159807eP = C150406zI.A04;
                c187458rp = new C187458rp(fbUserSession, 32);
            }
        } else if (threadKey.A1D()) {
            c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, null);
            c159807eP = new C159797eO();
            c187458rp = C21794AaV.A00;
        } else if (threadKey.A13()) {
            C272118f.A01(68489);
            c149256xQ = new C165777oh(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, C165767og.A00(fbUserSession, false));
            c159807eP = AMW.A06;
            c187458rp = new C187458rp(fbUserSession, 31);
        } else {
            if (threadKey.A14()) {
                C272118f.A01(68489);
                c140626hx = new C140626hx(new C165777oh(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, C165767og.A00(fbUserSession, false)), AMW.A06, new C187458rp(fbUserSession, 31));
                C78D.A00(c140626hx);
                return c140626hx.A07();
            }
            if (threadKey.A06 == C2M9.A0Q) {
                c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, null);
                c159807eP = C150406zI.A04;
                c187458rp = C21797AaY.A00;
            } else if (threadKey.A1S() && z) {
                c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, interfaceC44803L6i);
                c159807eP = new C159807eP();
                c187458rp = C21796AaX.A00;
            } else {
                c149256xQ = new C149256xQ(c144716pH, c148066vH, interfaceC164637mW, c148036vE, ea0, interfaceC44803L6i);
                c159807eP = C150406zI.A04;
                c187458rp = new C187458rp(fbUserSession, 33);
            }
        }
        c140626hx = new C140626hx(c149256xQ, c159807eP, c187458rp);
        return c140626hx.A07();
    }
}
