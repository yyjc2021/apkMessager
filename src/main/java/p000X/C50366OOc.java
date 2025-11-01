package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import com.facebook.orca.R;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.base.Functions$IdentityFunction;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.OOc */
/* loaded from: classes9.dex */
public final class C50366OOc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3051$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C50366OOc(Object obj, int i) {
        super(0);
        this.f3051$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C50366OOc(obj, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:452:0x03f7, code lost:
    
        if (r5 == null) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0418, code lost:
    
        if (r5 == null) goto L461;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x05b8: INVOKE (r0v3 ?? I:X.48c), (r5 I:X.1Cd) INTERFACE call: X.48c.Co4(X.1Cd):void A[Catch: all -> 0x05c4, MD:(X.1Cd):void (m)], block:B:537:0x05af */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x05ae: MONITOR_ENTER (r6 I:??[OBJECT, ARRAY]), block:B:536:0x05ae */
    /* JADX WARN: Removed duplicated region for block: B:442:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0427 A[PHI: r5
      0x0427: PHI (r5v15 java.lang.Object) = 
      (r5v18 java.lang.Object)
      (r5v19 java.lang.Object)
      (r5v20 java.lang.Object)
      (r5v21 java.lang.Object)
      (r5v22 java.lang.Object)
      (r5v23 java.lang.Object)
      (r5v24 java.lang.Object)
      (r5v25 java.lang.Object)
      (r5v26 java.lang.Object)
      (r5v27 java.lang.Object)
      (r5v28 java.lang.Object)
     binds: [B:460:0x0418, B:452:0x03f7, B:391:0x02ee, B:366:0x017e, B:352:0x010d, B:344:0x00f0, B:316:0x008d, B:318:0x0093, B:320:0x009d, B:322:0x00a3, B:328:0x00b5] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws Exception {
        C34086G4a c34086G4a;
        C28051Cd c28051CdCo4;
        LgY lgYA0w;
        boolean z;
        Number number;
        int iIntValue;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Object obj;
        try {
            switch (this.f3051$t) {
                case 0:
                    return AbstractC22355AkG.A0m(((Fragment) this.A00).requireArguments(), AbstractC36434HSp.A00(277));
                case 1:
                    return AbstractC29061Hl.A06(AbstractC165627oS.A0L().A05((Fragment) this.A00), 99114);
                case 2:
                    return new APP((AHX) this.A00);
                case 3:
                    return C18O.A0x("rawClickSource", ((M31) this.A00).A04.getValue());
                case 4:
                    M31 m31 = (M31) this.A00;
                    Intent intent = m31.A00.getIntent();
                    boolean zA1V = false;
                    if (intent != null && (extras3 = intent.getExtras()) != null) {
                        zA1V = AbstractC165627oS.A1V(extras3.getBoolean("BrowserLiteIntent.EXTRA_IS_AD_CLICK") ? 1 : 0);
                    }
                    if (zA1V) {
                        return "ad_click";
                    }
                    Intent intent2 = m31.A00.getIntent();
                    if (intent2 == null || (extras2 = intent2.getExtras()) == null) {
                        return "source_not_provided";
                    }
                    Object string = extras2.getString("iab_click_source");
                    obj = string;
                    return string == null ? "source_not_provided" : obj;
                case 5:
                    Intent intent3 = ((M31) this.A00).A00.getIntent();
                    if (intent3 == null || (extras = intent3.getExtras()) == null) {
                        return "source_not_provided";
                    }
                    Object string2 = extras.getString("iab_click_source");
                    obj = string2;
                    if (string2 == null) {
                        return "source_not_provided";
                    }
                    break;
                case 6:
                    return AbstractC165627oS.A0L().A03((Activity) this.A00);
                case 7:
                    return AbstractC165627oS.A0L().A05((Fragment) this.A00);
                case 8:
                    AbstractC272018e.A05(101085);
                    return new C148406vx(((CS4) this.A00).A00);
                case 9:
                    ((C48160Muu) C273418w.A0D(((J68) this.A00).A03)).A00 = false;
                    return C0Es.A00;
                case 10:
                    return new C46258LvA((C4GJ) AbstractC29061Hl.A06(((C30365EJx) this.A00).A00, 16585));
                case 11:
                    return Boolean.valueOf(((C141816kF) C273418w.A0D(((C41700Jm2) this.A00).A04)).A03());
                case 12:
                    FBCask fBCaskA0q = AbstractC44812L6r.A0q();
                    M1Y m1y = AbstractC47495Mj4.A00;
                    C24750yX.A0D(m1y);
                    File fileA04 = fBCaskA0q.A04(((CS5) this.A00).A00, m1y);
                    boolean zExists = fileA04.exists();
                    obj = fileA04;
                    if (!zExists) {
                        fileA04.mkdirs();
                        return fileA04;
                    }
                case 13:
                    Context context = ((C46466M2y) this.A00).A00;
                    C24750yX.A0G(context, 1);
                    MPU mpu = new MPU();
                    mpu.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mpu;
                case 14:
                    C48138MuQ c48138MuQ = (C48138MuQ) this.A00;
                    C50225OHl c50225OHl = (C50225OHl) C273418w.A0D(c48138MuQ.A01);
                    C50224OHk c50224OHk = (C50224OHk) C273418w.A0D(c48138MuQ.A03);
                    C50223OHj c50223OHj = (C50223OHj) C273418w.A0D(c48138MuQ.A02);
                    C18Q.A0W(c50225OHl, c50224OHk, c50223OHj);
                    InterfaceC12750aj interfaceC12750ajA00 = C95274dB.A00((InterfaceC12750aj) c50225OHl);
                    C50221OHh c50221OHh = new C50221OHh();
                    c50221OHh.A00 = C50368OOe.A01(interfaceC12750ajA00, 19);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C95274dB c95274dB = new C95274dB();
                    c95274dB.A00 = c50221OHh;
                    c95274dB.A01 = false;
                    InterfaceC12750aj interfaceC12750ajA002 = C95274dB.A00((InterfaceC12750aj) c50224OHk);
                    InterfaceC12750aj interfaceC12750ajA003 = C95274dB.A00((InterfaceC12750aj) c50223OHj);
                    MT9 mt9 = new MT9();
                    mt9.A01 = c95274dB;
                    mt9.A02 = interfaceC12750ajA002;
                    mt9.A00 = interfaceC12750ajA003;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mt9;
                case 15:
                    C50225OHl c50225OHl2 = (C50225OHl) this.A00;
                    C48368N0l c48368N0l = (C48368N0l) C273418w.A0D(c50225OHl2.A02);
                    C48629NDd c48629NDd = (C48629NDd) C273418w.A0D(c50225OHl2.A03);
                    AbstractC48235Mx0 abstractC48235Mx0 = (AbstractC48235Mx0) C273418w.A0D(c50225OHl2.A04);
                    C46755MOj c46755MOj = (C46755MOj) C273418w.A0D(c50225OHl2.A01);
                    Object objA0D = C273418w.A0D(c50225OHl2.A00);
                    AbstractC22363AkO.A1U(c48368N0l, c48629NDd, abstractC48235Mx0, c46755MOj);
                    C24750yX.A0G(objA0D, 5);
                    N0Y n0y = new N0Y();
                    n0y.A00 = c48368N0l;
                    n0y.A01 = c48629NDd;
                    n0y.A04 = abstractC48235Mx0;
                    Context contextA0A = ECF.A0A(c46755MOj.A00);
                    C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45501Lex.class, TreeWithGraphQL.class, "FBFBPayShareableContactInfoQuery", null, "fbandroid", C50314OLw.A00, 979952279, 0, 1350803309L, 1350803309L, false, true));
                    AbstractC93754aD.A1B(c84793wtA0F, false);
                    n0y.A03 = new C49870O1w(new C49872O1y(C49872O1y.A03, L7T.A00(AbstractC119455kA.A00(AbstractC93744aC.A0T(AbstractC93754aD.A0N(contextA0A), c84793wtA0F)), c46755MOj, 15)), new C36872Heh(new C36872Heh(n0y, 23), 19));
                    try {
                        Object objA0s = AbstractC36438HSt.A0s(N5H.class);
                        C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.facebookpay.hub.address.graphql.FBPayAddressQuery.BuilderForPaymentType");
                        C49391NnI c49391NnI = (C49391NnI) objA0s;
                        c49391NnI.A01.A06("payment_type", "FBPAY_HUB");
                        n0y.A02 = new C49870O1w(M7R.A00(null, C95914eP.A0D().A00.A01, c49391NnI.ACR(), new O44(10), Functions$IdentityFunction.INSTANCE), new C36872Heh(C50387OPx.A00, 19));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n0y;
                    } catch (Exception e) {
                        if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e);
                        }
                        throw e;
                    }
                case 16:
                    try {
                        ((Drawable) this.A00).invalidateSelf();
                    } catch (ArrayIndexOutOfBoundsException | NullPointerException unused) {
                        ((Drawable) this.A00).invalidateSelf();
                    }
                    return C0Es.A00;
                case 17:
                    N2E n2e = (N2E) this.A00;
                    return Integer.valueOf(C18N.A07(n2e.A01, AnonymousClass002.A03(n2e.A02, C18N.A06(n2e.A00))));
                case 18:
                    return new KR2((I04) this.A00);
                case 19:
                    AbstractC48709NLw abstractC48709NLw = (AbstractC48709NLw) this.A00;
                    EnumC46594MHc enumC46594MHc = (EnumC46594MHc) abstractC48709NLw.A07.getValue();
                    int iOrdinal = enumC46594MHc.ordinal();
                    obj = enumC46594MHc;
                    if (iOrdinal <= 1) {
                        AbstractC48709NLw abstractC48709NLwA03 = abstractC48709NLw.A03();
                        obj = enumC46594MHc;
                        if (abstractC48709NLwA03 != null) {
                            EnumC46594MHc enumC46594MHc2 = (EnumC46594MHc) abstractC48709NLwA03.A05.getValue();
                            obj = enumC46594MHc;
                            if (enumC46594MHc2 != null) {
                                int iOrdinal2 = enumC46594MHc2.ordinal();
                                obj = enumC46594MHc;
                                if (iOrdinal2 > iOrdinal) {
                                    if (iOrdinal2 <= 1) {
                                        AbstractC48709NLw abstractC48709NLw2 = (AbstractC48709NLw) abstractC48709NLwA03.A06.getValue();
                                        obj = enumC46594MHc;
                                        if ((abstractC48709NLw2 != null ? abstractC48709NLw2.A02 : null) == C0RG.A01) {
                                        }
                                    }
                                    return enumC46594MHc2;
                                }
                            }
                        }
                    }
                case 20:
                    AbstractC48709NLw abstractC48709NLw3 = (AbstractC48709NLw) this.A00;
                    Object objA02 = AbstractC48709NLw.A02((EnumC46594MHc) abstractC48709NLw3.A05.getValue(), abstractC48709NLw3);
                    obj = objA02;
                    if (objA02 == null) {
                        throw AnonymousClass001.A0T("Unable to find system?");
                    }
                case 21:
                    AbstractC48709NLw abstractC48709NLw4 = (AbstractC48709NLw) this.A00;
                    if (!(abstractC48709NLw4 instanceof C45234LaM)) {
                        if (abstractC48709NLw4 instanceof C45233LaL) {
                            C1GB c1gb = (C1GB) abstractC48709NLw4.A03;
                            String simpleName = c1gb.getSimpleName();
                            C24750yX.A0C(simpleName);
                            Locale locale = Locale.US;
                            C24750yX.A0D(locale);
                            String strA0u = AbstractC44810L6p.A0u(locale, simpleName);
                            if (!C24750yX.A0W("FDS", 1, strA0u)) {
                                return C24750yX.A0W("FIG", 1, strA0u) ? EnumC46594MHc.A05 : C24750yX.A0W("GEO", 1, strA0u) ? EnumC46594MHc.A06 : AbstractC47147MdA.A00(c1gb.getClass(), null);
                            }
                            if (C24750yX.A0W("FDSTHEME", 1, strA0u)) {
                                return EnumC46594MHc.A02;
                            }
                        } else if (abstractC48709NLw4 instanceof LaR) {
                            Object obj2 = abstractC48709NLw4.A03;
                            View view = (View) obj2;
                            Object tag = view.getTag(R.id._name_removed__res_0x7f0b0254);
                            if (!(tag instanceof Integer) || (number = (Number) tag) == null || 1 > (iIntValue = number.intValue()) || iIntValue >= 14) {
                                return AbstractC47147MdA.A00(obj2.getClass(), (String) view.getTag(R.id._name_removed__res_0x7f0b1870));
                            }
                        }
                        return EnumC46594MHc.A04;
                    }
                    return AbstractC47147MdA.A00(abstractC48709NLw4.A03.getClass(), null);
                case 22:
                    AbstractC48709NLw abstractC48709NLw5 = (AbstractC48709NLw) this.A00;
                    if (abstractC48709NLw5.A05()) {
                        AbstractC48709NLw abstractC48709NLwA032 = abstractC48709NLw5.A03();
                        z = true;
                        if (abstractC48709NLwA032 != null && !C18P.A1Z(abstractC48709NLwA032.A08)) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                case 23:
                    ((C37392HpU) this.A00).A00 = null;
                    return C0Es.A00;
                case 24:
                    CompoundButton compoundButton = (CompoundButton) this.A00;
                    compoundButton.setEnabled(true);
                    compoundButton.setOnCheckedChangeListener(null);
                    compoundButton.setAlpha(1.0f);
                    return C0Es.A00;
                case 25:
                    ((C37105Hic) this.A00).stop();
                    return C0Es.A00;
                case 26:
                    C37228Hks c37228Hks = (C37228Hks) this.A00;
                    if (c37228Hks != null) {
                        IXI ixi = c37228Hks.A00;
                        ixi.A00 = 0.0f;
                        ixi.A02 = true;
                        ixi.invalidateSelf();
                    }
                    return C0Es.A00;
                case 27:
                    return C38569IQk.A06((C38569IQk) this.A00);
                case 28:
                case 29:
                default:
                    C47716Mn1 c47716Mn1 = ((C50909Ogp) this.A00).A0E;
                    if (c47716Mn1 != null) {
                        c47716Mn1.A00.A0D.BpA();
                    }
                    return C0Es.A00;
                case 30:
                    return this.A00;
                case 31:
                    ((Drawable) this.A00).invalidateSelf();
                    return C0Es.A00;
                case 32:
                    throw AnonymousClass001.A0R("sharedPreferences$delegate");
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    C45907LmD c45907LmD = (C45907LmD) this.A00;
                    C45869LlY c45869LlYA10 = c45907LmD.A10();
                    if (c45869LlYA10 != null && (lgYA0w = c45869LlYA10.A0w()) != null) {
                        Object objA0t = lgYA0w.A0t(-428647082);
                        obj = objA0t;
                        break;
                    }
                    C45591LgW c45591LgWA0y = c45907LmD.A0y();
                    if (c45591LgWA0y != null) {
                        return c45591LgWA0y.A0t(-428647082);
                    }
                    return null;
                case 34:
                    C45907LmD c45907LmD2 = (C45907LmD) this.A00;
                    C45869LlY c45869LlYA102 = c45907LmD2.A10();
                    if (c45869LlYA102 != null) {
                        Object objA0t2 = c45869LlYA102.A0t(132835675);
                        obj = objA0t2;
                        break;
                    }
                    C45869LlY c45869LlYA103 = c45907LmD2.A10();
                    if (c45869LlYA103 != null) {
                        return c45869LlYA103.A0l();
                    }
                    return null;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    C45592LgX c45592LgXA0z = ((C45907LmD) this.A00).A0z();
                    return (c45592LgXA0z == null || c45592LgXA0z.A0t(1331805594) == null) ? EnumC46568MFv.A02 : EnumC46568MFv.A04;
                case 36:
                    return ((C19p) this.A00).A05;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    return this.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    C3OZ c3oz = (C3OZ) this.A00;
                    return c3oz.A04.AW3(c3oz.A00);
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    C3OZ c3oz2 = (C3OZ) this.A00;
                    return c3oz2.A04.AW3(c3oz2.A01);
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    return new K94((C3OZ) this.A00);
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    return new C34944Ghx((InspirationSproutSurfaceDiskStorage) this.A00);
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    C54058QnI c54058QnI = (C54058QnI) this.A00;
                    if (!c54058QnI.A00) {
                        C54058QnI.A04(c54058QnI);
                    }
                    return c54058QnI.A01;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    C54058QnI c54058QnI2 = (C54058QnI) this.A00;
                    if (!c54058QnI2.A00) {
                        C54058QnI.A04(c54058QnI2);
                    }
                    return c54058QnI2.A02;
                case 44:
                    C48626NDa c48626NDa = (C48626NDa) this.A00;
                    String strA0q = AbstractC93754aD.A0q(C273418w.A0B(c48626NDa.A02), C18N.A0T(((C58452jb) C273418w.A0D(c48626NDa.A03)).A01));
                    if (strA0q.length() != 0) {
                        try {
                            Object objA0N = ((C47P) C273418w.A0D(c48626NDa.A01)).A0N(new M34(), strA0q);
                            if (objA0N != null) {
                                return objA0N;
                            }
                        } catch (IOException unused2) {
                            return AbstractC165607oQ.A1B();
                        }
                    }
                    return AbstractC165607oQ.A1B();
                case 45:
                    throw AnonymousClass001.A0R("fbScopedPrefKeyFactory$delegate");
                case 46:
                    C34086G4a c34086G4a2 = (C34086G4a) this.A00;
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) c34086G4a2.A00;
                    if (fbUserSessionImpl.A04) {
                        return AnonymousClass001.A0w();
                    }
                    List<List> listA00 = C34086G4a.A00(C273418w.A0B(c34086G4a2.A02).BGH(C18O.A0K(AbstractC48516N8h.A00(fbUserSessionImpl.A00), "clicked_tabs")));
                    int iA00 = C03S.A00(AnonymousClass177.A1Q(listA00, 10));
                    if (iA00 < 16) {
                        iA00 = 16;
                    }
                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                    for (List list : listA00) {
                        C18N.A1N(C18O.A0c(C18N.A0w(list, 0)), linkedHashMapA0s, Integer.parseInt(C18N.A0w(list, 1)));
                    }
                    return C05A.A04(linkedHashMapA0s);
                case 47:
                    C34086G4a c34086G4a3 = (C34086G4a) this.A00;
                    FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) c34086G4a3.A00;
                    if (fbUserSessionImpl2.A04) {
                        return AnonymousClass001.A0w();
                    }
                    List<List> listA002 = C34086G4a.A00(C273418w.A0B(c34086G4a3.A02).BGH(C18O.A0K(AbstractC48516N8h.A00(fbUserSessionImpl2.A00), "tab_last_clicked_timestamps")));
                    int iA002 = C03S.A00(AnonymousClass177.A1Q(listA002, 10));
                    if (iA002 < 16) {
                        iA002 = 16;
                    }
                    LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(iA002);
                    for (List list2 : listA002) {
                        linkedHashMapA0s2.put(C18O.A0c(C18N.A0w(list2, 0)), C18O.A0c(C18N.A0w(list2, 1)));
                    }
                    return C05A.A04(linkedHashMapA0s2);
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    ((InterfaceC877046k) this.A00).AAO();
                    return C0Es.A00;
                case 49:
                    C76933hh c76933hh = new C76933hh((C0RO) this.A00);
                    C43238KbP c43238KbP = new C43238KbP();
                    c43238KbP.A00 = c76933hh;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c43238KbP;
            }
        } catch (NumberFormatException | IllegalArgumentException unused3) {
            HashMap mapA0w = AnonymousClass001.A0w();
            synchronized (c34086G4a) {
                mapA0w.clear();
                C48c c48cA0A = C273418w.A0A(c34086G4a.A02);
                c48cA0A.Co4(c28051CdCo4);
                c48cA0A.commit();
                return AnonymousClass001.A0w();
            }
        }
    }
}
