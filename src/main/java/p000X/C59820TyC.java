package p000X;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyC */
/* loaded from: classes11.dex */
public final class C59820TyC implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3433$t;

    public C59820TyC(int i) {
        this.f3433$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0642 A[PHI: r1 r2
      0x0642: PHI (r1v51 X.U9A) = (r1v46 X.U9A), (r1v47 X.U9A), (r1v48 X.U9A), (r1v49 X.U9A), (r1v50 X.U9A), (r1v52 X.U9A) binds: [B:680:0x0640, B:676:0x0631, B:672:0x0622, B:668:0x0613, B:664:0x0604, B:660:0x05f5] A[DONT_GENERATE, DONT_INLINE]
      0x0642: PHI (r2v25 java.lang.Object) = 
      (r2v20 java.lang.Object)
      (r2v21 java.lang.Object)
      (r2v22 java.lang.Object)
      (r2v23 java.lang.Object)
      (r2v24 java.lang.Object)
      (r2v26 java.lang.Object)
     binds: [B:680:0x0640, B:676:0x0631, B:672:0x0622, B:668:0x0613, B:664:0x0604, B:660:0x05f5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Object obj2;
        U9A u9a;
        long jA0O;
        long jA00;
        C0Es c0Es;
        C58447TGg c58447TGg;
        switch (this.f3433$t) {
            case 0:
                return S40.A00(C18N.A00(obj));
            case 1:
                return S40.A00(AnonymousClass001.A01(obj));
            case 2:
                return Integer.valueOf((int) ((S40) obj).A00);
            case 3:
                return S40.A00(((C59565TsU) obj).A00);
            case 4:
                float f = ((S40) obj).A00;
                C59565TsU c59565TsU = new C59565TsU();
                c59565TsU.A00 = f;
                c58447TGg = c59565TsU;
                break;
            case 5:
                long j = ((TGL) obj).A00;
                float fA00 = AbstractC36440HSv.A00(j);
                float fA03 = AbstractC56224RyX.A03(j);
                C56378S3x c56378S3x = new C56378S3x();
                c56378S3x.A00 = fA00;
                c56378S3x.A01 = fA03;
                return c56378S3x;
            case 6:
                C56378S3x c56378S3x2 = (C56378S3x) obj;
                long jA0O2 = AbstractC56225RyY.A0O(c56378S3x2.A00, c56378S3x2.A01);
                TGL tgl = new TGL();
                tgl.A00 = jA0O2;
                c58447TGg = tgl;
                break;
            case 7:
                long j2 = ((TMv) obj).A00;
                float fA002 = AbstractC36440HSv.A00(j2);
                float fA032 = AbstractC56224RyX.A03(j2);
                C56378S3x c56378S3x3 = new C56378S3x();
                c56378S3x3.A00 = fA002;
                c56378S3x3.A01 = fA032;
                return c56378S3x3;
            case 8:
                C56378S3x c56378S3x4 = (C56378S3x) obj;
                long jA0O3 = AbstractC56225RyY.A0O(c56378S3x4.A00, c56378S3x4.A01);
                TMv tMv = new TMv();
                tMv.A00 = jA0O3;
                c58447TGg = tMv;
                break;
            case 9:
                long j3 = ((C58570TUn) obj).A00;
                float fA003 = AbstractC36440HSv.A00(j3);
                float fA033 = AbstractC56224RyX.A03(j3);
                C56378S3x c56378S3x5 = new C56378S3x();
                c56378S3x5.A00 = fA003;
                c56378S3x5.A01 = fA033;
                return c56378S3x5;
            case 10:
                C56378S3x c56378S3x6 = (C56378S3x) obj;
                return new C58570TUn(AbstractC56225RyY.A0O(c56378S3x6.A00, c56378S3x6.A01));
            case 11:
                long j4 = ((C58542TMw) obj).A00;
                float fA0A = AbstractC56224RyX.A0A(j4);
                float fA07 = AbstractC36437HSs.A07(j4);
                C56378S3x c56378S3x7 = new C56378S3x();
                c56378S3x7.A00 = fA0A;
                c56378S3x7.A01 = fA07;
                return c56378S3x7;
            case 12:
                C56378S3x c56378S3x8 = (C56378S3x) obj;
                long jA0J = AbstractC56224RyX.A0J(Math.round(c56378S3x8.A00), Math.round(c56378S3x8.A01));
                C58542TMw c58542TMw = new C58542TMw();
                c58542TMw.A00 = jA0J;
                c58447TGg = c58542TMw;
                break;
            case 13:
                long j5 = ((TGM) obj).A00;
                float fA0A2 = AbstractC56224RyX.A0A(j5);
                float fA072 = AbstractC36437HSs.A07(j5);
                C56378S3x c56378S3x9 = new C56378S3x();
                c56378S3x9.A00 = fA0A2;
                c56378S3x9.A01 = fA072;
                return c56378S3x9;
            case 14:
                C56378S3x c56378S3x10 = (C56378S3x) obj;
                int iRound = Math.round(c56378S3x10.A00);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c56378S3x10.A01);
                return new TGM(AbstractC56224RyX.A0K(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 15:
                TNO tno = (TNO) obj;
                float f2 = tno.A01;
                float f3 = tno.A03;
                float f4 = tno.A02;
                float f5 = tno.A00;
                C56380S3z c56380S3z = new C56380S3z();
                c56380S3z.A00 = f2;
                c56380S3z.A01 = f3;
                c56380S3z.A02 = f4;
                c56380S3z.A03 = f5;
                return c56380S3z;
            case 16:
                C56380S3z c56380S3z2 = (C56380S3z) obj;
                return new TNO(c56380S3z2.A00, c56380S3z2.A01, c56380S3z2.A02, c56380S3z2.A03);
            case 17:
                return Float.valueOf(((S40) obj).A00);
            case 18:
            case 25:
            case 26:
            case 30:
            case 32:
            case 34:
                return C0Es.A00;
            case 19:
                AbstractC57346Slm abstractC57346Slm = AbstractC57346Slm.$redex_init_class;
                S52 s52 = (S52) ((InterfaceC60064U5z) obj);
                Context context = (Context) TUZ.A05(AndroidCompositionLocals_androidKt.A01, s52);
                InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A05(TRj.A00, s52);
                C57310Sky c57310Sky = (C57310Sky) TUZ.A05(AbstractC57741SuP.A00, s52);
                if (c57310Sky == null) {
                    return null;
                }
                long j6 = c57310Sky.A00;
                UBB ubb = c57310Sky.A01;
                C58583TYf c58583TYf = new C58583TYf();
                c58583TYf.A01 = context;
                c58583TYf.A03 = interfaceC60178UCi;
                c58583TYf.A00 = j6;
                c58583TYf.A02 = ubb;
                c58447TGg = c58583TYf;
                break;
            case 20:
                ((InterfaceC60094U7o) obj).Cvk(T9h.A0Q, C58444TGd.A02);
                return C0Es.A00;
            case 21:
                return new C58593TYq(AnonymousClass001.A01(obj));
            case 22:
                return !((Context) TUZ.A05(AndroidCompositionLocals_androidKt.A01, (S52) ((InterfaceC60064U5z) obj))).getPackageManager().hasSystemFeature("android.software.leanback") ? TKW.A01 : T8Q.A00;
            case 23:
                return AnonymousClass001.A0K();
            case 24:
                return Boolean.valueOf(!AnonymousClass001.A1P(((C57329SlT) obj).A01, 2));
            case 27:
                throw AnonymousClass001.A0R("setName");
            case 28:
                throw AnonymousClass001.A0R("setName");
            case 29:
                throw AnonymousClass001.A0R("setName");
            case 31:
            case 64:
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                List list = (List) obj;
                U9A u9a2 = LazyListState.A0O;
                return new LazyListState(TZH.A01(), AbstractC93754aD.A06(list, 0), AbstractC93754aD.A06(list, 1));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                TS6 ts6 = T9h.A0L;
                C0Es c0Es2 = C0Es.A00;
                ((InterfaceC60094U7o) obj).Cvk(ts6, c0Es2);
                return c0Es2;
            case 36:
                return new C58626TZz((Map) obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                synchronized (TWG.A08) {
                    List list2 = TWG.A03;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        ((Function1) list2.get(i)).invoke(obj);
                    }
                    c0Es = C0Es.A00;
                }
                return c0Es;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C58531TMa c58531TMa = TWG.A05;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj3 = list3.get(0);
                U9A u9a3 = AbstractC58515TKk.A0C;
                C58741Tbs c58741Tbs = null;
                C58741Tbs c58741Tbs2 = (C24750yX.areEqual(obj3, false) || obj3 == null) ? null : (C58741Tbs) u9a3.CsR(obj3);
                Object objA0f = AbstractC56224RyX.A0f(list3);
                C58741Tbs c58741Tbs3 = (C24750yX.areEqual(objA0f, false) || objA0f == null) ? null : (C58741Tbs) u9a3.CsR(objA0f);
                Object obj4 = list3.get(2);
                C58741Tbs c58741Tbs4 = (C24750yX.areEqual(obj4, false) || obj4 == null) ? null : (C58741Tbs) u9a3.CsR(obj4);
                Object obj5 = list3.get(3);
                if (!C24750yX.areEqual(obj5, false) && obj5 != null) {
                    c58741Tbs = (C58741Tbs) u9a3.CsR(obj5);
                }
                TFq tFq = new TFq();
                tFq.A03 = c58741Tbs2;
                tFq.A00 = c58741Tbs3;
                tFq.A01 = c58741Tbs4;
                tFq.A02 = c58741Tbs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tFq;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list4 = (List) obj;
                Object objA0f2 = AbstractC56224RyX.A0f(list4);
                List list5 = (C18O.A1Y(objA0f2, false) || objA0f2 == null) ? null : (List) AbstractC58515TKk.A01.CsR(objA0f2);
                Object obj6 = list4.get(0);
                String str = obj6 != null ? (String) obj6 : null;
                C24750yX.A0F(str);
                return new C59557TsM(list5, str);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0K(obj, AnonymousClass000.A00(15));
                int iA01 = AnonymousClass001.A01(obj);
                TGU tgu = new TGU();
                tgu.A00 = iA01;
                c58447TGg = tgu;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list6 = (List) obj;
                float fA004 = C18N.A00(C18N.A0p(list6));
                float fA005 = C18N.A00(AbstractC56224RyX.A0f(list6));
                TMz tMz = new TMz();
                tMz.A00 = fA004;
                tMz.A01 = fA005;
                c58447TGg = tMz;
                break;
            case 44:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list7 = (List) obj;
                C58446TGf c58446TGf = C58446TGf.A02;
                Object obj7 = list7.get(0);
                C57306Skt[] c57306SktArr = C58567TSv.A02;
                UC2 uc2 = AbstractC58515TKk.A0M;
                C24750yX.areEqual(obj7, false);
                C58567TSv c58567TSv = obj7 != null ? (C58567TSv) uc2.CsR(obj7) : null;
                C24750yX.A0F(c58567TSv);
                long j7 = c58567TSv.A00;
                Object objA0f3 = AbstractC56224RyX.A0f(list7);
                C24750yX.areEqual(objA0f3, false);
                C58567TSv c58567TSv2 = objA0f3 != null ? (C58567TSv) uc2.CsR(objA0f3) : null;
                C24750yX.A0F(c58567TSv2);
                long j8 = c58567TSv2.A00;
                C58446TGf c58446TGf2 = new C58446TGf();
                c58446TGf2.A00 = j7;
                c58446TGf2.A01 = j8;
                c58447TGg = c58446TGf2;
                break;
            case 45:
                C24750yX.A0K(obj, AnonymousClass000.A00(15));
                return new C59566TsV(AnonymousClass001.A01(obj));
            case 46:
                C24750yX.A0K(obj, AbstractC76793hO.A00(0));
                float fA006 = C18N.A00(obj);
                C57304Skr c57304Skr = new C57304Skr();
                c57304Skr.A00 = fA006;
                c58447TGg = c57304Skr;
                break;
            case 47:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list8 = (List) obj;
                Object objA0p = C18N.A0p(list8);
                Number number = objA0p != null ? (Number) objA0p : null;
                C24750yX.A0F(number);
                int iIntValue = number.intValue();
                Object objA0f4 = AbstractC56224RyX.A0f(list8);
                Number number2 = objA0f4 != null ? (Number) objA0f4 : null;
                C24750yX.A0F(number2);
                int iIntValue2 = number2.intValue();
                if (iIntValue < 0 || iIntValue2 < 0) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("start and end cannot be negative. [start: ", ", end: ", ']', iIntValue, iIntValue2));
                }
                long jA0K = AbstractC56224RyX.A0K(iIntValue, iIntValue2);
                TGT tgt = new TGT();
                tgt.A00 = jA0K;
                c58447TGg = tgt;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list9 = (List) obj;
                C58449TGk c58449TGk = C58449TGk.A03;
                Object obj8 = list9.get(0);
                long j9 = TVs.A01;
                UC2 uc22 = AbstractC58515TKk.A0K;
                C24750yX.areEqual(obj8, false);
                TVs tVs = obj8 != null ? (TVs) uc22.CsR(obj8) : null;
                C24750yX.A0F(tVs);
                long j10 = tVs.A00;
                Object objA0f5 = AbstractC56224RyX.A0f(list9);
                UC2 uc23 = AbstractC58515TKk.A0L;
                C24750yX.areEqual(objA0f5, false);
                C58570TUn c58570TUn = objA0f5 != null ? (C58570TUn) uc23.CsR(objA0f5) : null;
                C24750yX.A0F(c58570TUn);
                long j11 = c58570TUn.A00;
                Object obj9 = list9.get(2);
                Number number3 = obj9 != null ? (Number) obj9 : null;
                C24750yX.A0F(number3);
                float fFloatValue = number3.floatValue();
                C58449TGk c58449TGk2 = new C58449TGk();
                c58449TGk2.A01 = j10;
                c58449TGk2.A02 = j11;
                c58449TGk2.A00 = fFloatValue;
                c58447TGg = c58449TGk2;
                break;
            case 49:
                if (C18O.A1Y(obj, false)) {
                    jA00 = C58567TSv.A01;
                } else {
                    C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                    List list10 = (List) obj;
                    Object obj10 = list10.get(0);
                    Number number4 = obj10 != null ? (Number) obj10 : null;
                    C24750yX.A0F(number4);
                    float fFloatValue2 = number4.floatValue();
                    Object objA0f6 = AbstractC56224RyX.A0f(list10);
                    C57306Skt c57306Skt = objA0f6 != null ? (C57306Skt) objA0f6 : null;
                    C24750yX.A0F(c57306Skt);
                    jA00 = AbstractC58470THr.A00(fFloatValue2, c57306Skt.A00);
                }
                C58567TSv c58567TSv3 = new C58567TSv();
                c58567TSv3.A00 = jA00;
                c58447TGg = c58567TSv3;
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj11 = list11.get(0);
                TFq tFq2 = null;
                String str2 = obj11 != null ? (String) obj11 : null;
                C24750yX.A0F(str2);
                Object objA0f7 = AbstractC56224RyX.A0f(list11);
                U9A u9a4 = AbstractC58515TKk.A0G;
                if (!C18O.A1Y(objA0f7, false) && objA0f7 != null) {
                    tFq2 = (TFq) u9a4.CsR(objA0f7);
                }
                S8B s8b = new S8B();
                s8b.A01 = str2;
                s8b.A00 = tFq2;
                c58447TGg = s8b;
                break;
            case 51:
                if (C18O.A1Y(obj, false)) {
                    jA0O = 9205357640488583168L;
                } else {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    List list12 = (List) obj;
                    Object obj12 = list12.get(0);
                    Number number5 = obj12 != null ? (Number) obj12 : null;
                    C24750yX.A0F(number5);
                    float fFloatValue3 = number5.floatValue();
                    Object objA0f8 = AbstractC56224RyX.A0f(list12);
                    Number number6 = objA0f8 != null ? (Number) objA0f8 : null;
                    C24750yX.A0F(number6);
                    jA0O = AbstractC56225RyY.A0O(fFloatValue3, number6.floatValue());
                }
                return new C58570TUn(jA0O);
            case 52:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list13 = (List) obj;
                ArrayList arrayListA0r = C18O.A0r(list13);
                int size2 = list13.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Object obj13 = list13.get(i2);
                    U9A u9a5 = AbstractC58515TKk.A09;
                    Object objCsR = null;
                    if (!C18O.A1Y(obj13, false) && obj13 != null) {
                        objCsR = u9a5.CsR(obj13);
                    }
                    C24750yX.A0F(objCsR);
                    arrayListA0r.add(objCsR);
                }
                C59749Twk c59749Twk = new C59749Twk();
                c59749Twk.A01 = arrayListA0r;
                c59749Twk.A00 = arrayListA0r.size();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59749Twk;
            case 53:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list14 = (List) obj;
                ArrayList arrayListA0r2 = C18O.A0r(list14);
                int size3 = list14.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj14 = list14.get(i3);
                    U9A u9a6 = AbstractC58515TKk.A02;
                    Object objCsR2 = null;
                    if (!C18O.A1Y(obj14, false) && obj14 != null) {
                        objCsR2 = u9a6.CsR(obj14);
                    }
                    C24750yX.A0F(objCsR2);
                    arrayListA0r2.add(objCsR2);
                }
                return arrayListA0r2;
            case 54:
                C24750yX.A0K(obj, C18M.A00(5));
                String str3 = (String) obj;
                Locale localeForLanguageTag = Locale.forLanguageTag(str3);
                if (C24750yX.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", AbstractC10760Rg.A0k("The language tag ", str3, " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'."));
                }
                C57303Skq c57303Skq = new C57303Skq();
                c57303Skq.A00 = localeForLanguageTag;
                c58447TGg = c57303Skq;
                break;
            case 55:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list15 = (List) obj;
                Object obj15 = list15.get(0);
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                objCsR = null;
                Object objCsR3 = null;
                SUQ suq = obj15 != null ? (SUQ) obj15 : null;
                C24750yX.A0F(suq);
                Object obj16 = list15.get(2);
                Number number7 = obj16 != null ? (Number) obj16 : null;
                C24750yX.A0F(number7);
                int iIntValue3 = number7.intValue();
                Object obj17 = list15.get(3);
                Number number8 = obj17 != null ? (Number) obj17 : null;
                C24750yX.A0F(number8);
                int iIntValue4 = number8.intValue();
                Object obj18 = list15.get(4);
                String str4 = obj18 != null ? (String) obj18 : null;
                C24750yX.A0F(str4);
                switch (suq.ordinal()) {
                    case 0:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A0A;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                            objCsR3 = u9a.CsR(obj2);
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 1:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A0C;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 2:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A0J;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 3:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A0I;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 4:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A07;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 5:
                        obj2 = list15.get(1);
                        u9a = AbstractC58515TKk.A04;
                        if (!C24750yX.areEqual(obj2, false) && obj2 != null) {
                        }
                        C24750yX.A0F(objCsR3);
                        return new TSL(objCsR3, str4, iIntValue3, iIntValue4);
                    case 6:
                        Object obj19 = list15.get(1);
                        String str5 = obj19 != null ? (String) obj19 : null;
                        C24750yX.A0F(str5);
                        C58738Tbp c58738Tbp = new C58738Tbp();
                        c58738Tbp.A00 = str5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new TSL(c58738Tbp, str4, iIntValue3, iIntValue4);
                    default:
                        throw C18N.A16();
                }
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                String str6 = obj != null ? (String) obj : null;
                C24750yX.A0F(str6);
                S8C s8c = new S8C();
                s8c.A00 = str6;
                c58447TGg = s8c;
                break;
            case 57:
                String str7 = obj != null ? (String) obj : null;
                C24750yX.A0F(str7);
                C58739Tbq c58739Tbq = new C58739Tbq();
                c58739Tbq.A00 = str7;
                c58447TGg = c58739Tbq;
                break;
            case 58:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj20 = list16.get(0);
                TFq tFq3 = null;
                String str8 = obj20 != null ? (String) obj20 : null;
                C24750yX.A0F(str8);
                Object objA0f9 = AbstractC56224RyX.A0f(list16);
                U9A u9a7 = AbstractC58515TKk.A0G;
                if (!C18O.A1Y(objA0f9, false) && objA0f9 != null) {
                    tFq3 = (TFq) u9a7.CsR(objA0f9);
                }
                S8A s8a = new S8A();
                s8a.A01 = str8;
                s8a.A00 = tFq3;
                c58447TGg = s8a;
                break;
            case 59:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list17 = (List) obj;
                Object obj21 = list17.get(0);
                C58447TGg c58447TGg2 = null;
                TGJ tgj = obj21 != null ? (TGJ) obj21 : null;
                C24750yX.A0F(tgj);
                int i4 = tgj.A00;
                Object objA0f10 = AbstractC56224RyX.A0f(list17);
                TGK tgk = objA0f10 != null ? (TGK) objA0f10 : null;
                C24750yX.A0F(tgk);
                int i5 = tgk.A00;
                Object obj22 = list17.get(2);
                C57306Skt[] c57306SktArr2 = C58567TSv.A02;
                UC2 uc24 = AbstractC58515TKk.A0M;
                C24750yX.areEqual(obj22, false);
                C58567TSv c58567TSv4 = obj22 != null ? (C58567TSv) uc24.CsR(obj22) : null;
                C24750yX.A0F(c58567TSv4);
                long j12 = c58567TSv4.A00;
                Object obj23 = list17.get(3);
                C58446TGf c58446TGf3 = C58446TGf.A02;
                C58446TGf c58446TGf4 = (C24750yX.areEqual(obj23, false) || obj23 == null) ? null : (C58446TGf) AbstractC58515TKk.A0F.CsR(obj23);
                Object obj24 = list17.get(4);
                C53587QQa c53587QQa = (C24750yX.areEqual(obj24, false) || obj24 == null) ? null : (C53587QQa) T9D.A01.CsR(obj24);
                Object obj25 = list17.get(5);
                C53595QQn c53595QQn = (C24750yX.areEqual(obj25, false) || obj25 == null) ? null : (C53595QQn) AbstractC58515TKk.A06.CsR(obj25);
                Object obj26 = list17.get(6);
                TGI tgi = (C24750yX.areEqual(obj26, false) || obj26 == null) ? null : (TGI) T9D.A00.CsR(obj26);
                C24750yX.A0F(tgi);
                int i6 = tgi.A00;
                Object obj27 = list17.get(7);
                TGH tgh = obj27 != null ? (TGH) obj27 : null;
                C24750yX.A0F(tgh);
                int i7 = tgh.A00;
                Object obj28 = list17.get(8);
                U9A u9a8 = T9D.A02;
                if (!C24750yX.areEqual(obj28, false) && obj28 != null) {
                    c58447TGg2 = (C58447TGg) u9a8.CsR(obj28);
                }
                return new C58740Tbr(c53587QQa, c53595QQn, c58446TGf4, c58447TGg2, i4, i5, i6, i7, j12);
            case 60:
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list18 = (List) obj;
                Object obj29 = list18.get(0);
                long j13 = TVs.A01;
                UC2 uc25 = AbstractC58515TKk.A0K;
                C24750yX.areEqual(obj29, false);
                TVs tVs2 = obj29 != null ? (TVs) uc25.CsR(obj29) : null;
                C24750yX.A0F(tVs2);
                long j14 = tVs2.A00;
                Object objA0f11 = AbstractC56224RyX.A0f(list18);
                C57306Skt[] c57306SktArr3 = C58567TSv.A02;
                UC2 uc26 = AbstractC58515TKk.A0M;
                C24750yX.areEqual(objA0f11, false);
                C58567TSv c58567TSv5 = objA0f11 != null ? (C58567TSv) uc26.CsR(objA0f11) : null;
                C24750yX.A0F(c58567TSv5);
                long j15 = c58567TSv5.A00;
                Object obj30 = list18.get(2);
                C59566TsV c59566TsV = (C24750yX.areEqual(obj30, false) || obj30 == null) ? null : (C59566TsV) AbstractC58515TKk.A05.CsR(obj30);
                Object obj31 = list18.get(3);
                C57301Sko c57301Sko = obj31 != null ? (C57301Sko) obj31 : null;
                Object obj32 = list18.get(4);
                C57302Skp c57302Skp = obj32 != null ? (C57302Skp) obj32 : null;
                Object obj33 = list18.get(6);
                String str9 = obj33 != null ? (String) obj33 : null;
                Object obj34 = list18.get(7);
                C24750yX.areEqual(obj34, false);
                C58567TSv c58567TSv6 = obj34 != null ? (C58567TSv) uc26.CsR(obj34) : null;
                C24750yX.A0F(c58567TSv6);
                long j16 = c58567TSv6.A00;
                Object obj35 = list18.get(8);
                C57304Skr c57304Skr2 = (C24750yX.areEqual(obj35, false) || obj35 == null) ? null : (C57304Skr) AbstractC58515TKk.A03.CsR(obj35);
                Object obj36 = list18.get(9);
                TMz tMz2 = (C24750yX.areEqual(obj36, false) || obj36 == null) ? null : (TMz) AbstractC58515TKk.A0E.CsR(obj36);
                Object obj37 = list18.get(10);
                C59749Twk c59749Twk2 = C59749Twk.A02;
                C59749Twk c59749Twk3 = (C24750yX.areEqual(obj37, false) || obj37 == null) ? null : (C59749Twk) AbstractC58515TKk.A08.CsR(obj37);
                Object obj38 = list18.get(11);
                C24750yX.areEqual(obj38, false);
                TVs tVs3 = obj38 != null ? (TVs) uc25.CsR(obj38) : null;
                C24750yX.A0F(tVs3);
                long j17 = tVs3.A00;
                Object obj39 = list18.get(12);
                TGU tgu2 = (C24750yX.areEqual(obj39, false) || obj39 == null) ? null : (TGU) AbstractC58515TKk.A0D.CsR(obj39);
                Object obj40 = list18.get(13);
                C58449TGk c58449TGk3 = C58449TGk.A03;
                return new C58741Tbs((C24750yX.areEqual(obj40, false) || obj40 == null) ? null : (C58449TGk) AbstractC58515TKk.A0B.CsR(obj40), null, null, c57301Sko, c57302Skp, c59566TsV, c59749Twk3, c57304Skr2, tgu2, C58555TNz.A00(j14), tMz2, str9, j15, j16, j17);
            case 61:
                C24750yX.A0K(obj, AnonymousClass000.A00(15));
                int iA012 = AnonymousClass001.A01(obj);
                TGI tgi2 = new TGI();
                tgi2.A00 = iA012;
                c58447TGg = tgi2;
                break;
            case 62:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list19 = (List) obj;
                Object objA0p2 = C18N.A0p(list19);
                C57305Sks c57305Sks = objA0p2 != null ? (C57305Sks) objA0p2 : null;
                C24750yX.A0F(c57305Sks);
                int i8 = c57305Sks.A00;
                Object objA0f12 = AbstractC56224RyX.A0f(list19);
                Boolean bool = objA0f12 != null ? (Boolean) objA0f12 : null;
                C24750yX.A0F(bool);
                boolean zBooleanValue = bool.booleanValue();
                C58447TGg c58447TGg3 = new C58447TGg();
                c58447TGg3.A00 = i8;
                c58447TGg3.A01 = zBooleanValue;
                c58447TGg = c58447TGg3;
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C24750yX.A0K(obj, AbstractC44809L6o.A00(1));
                List list20 = (List) obj;
                Object obj41 = list20.get(0);
                TGT tgt2 = null;
                C59557TsM c59557TsM = (C24750yX.areEqual(obj41, false) || obj41 == null) ? null : (C59557TsM) AbstractC58515TKk.A00.CsR(obj41);
                C24750yX.A0F(c59557TsM);
                Object objA0f13 = AbstractC56224RyX.A0f(list20);
                U9A u9a9 = AbstractC58515TKk.A0H;
                if (!C24750yX.areEqual(objA0f13, false) && objA0f13 != null) {
                    tgt2 = (TGT) u9a9.CsR(objA0f13);
                }
                C24750yX.A0F(tgt2);
                long j18 = tgt2.A00;
                C58445TGe c58445TGe = new C58445TGe();
                c58445TGe.A01 = c59557TsM;
                c58445TGe.A00 = AbstractC57420Smy.A00(j18, c59557TsM.A00.length());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c58445TGe;
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58447TGg;
    }
}
