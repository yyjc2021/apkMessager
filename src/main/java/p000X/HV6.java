package p000X;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HV6 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2127$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HV6(Object obj, int i) {
        super(1);
        this.f2127$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, HV6 hv6) {
        C24750yX.A0G(obj, 0);
        return hv6.A00;
    }

    private final void A01(C4b5 c4b5) {
        C38565IQg c38565IQg = (C38565IQg) A00(c4b5, this);
        Function1 function1 = c38565IQg.A0E;
        boolean z = !c38565IQg.A09.booleanValue();
        View viewA00 = c4b5.A00();
        J32 j32 = new J32();
        j32.A01 = z;
        j32.A00 = viewA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(j32);
    }

    /* JADX WARN: Removed duplicated region for block: B:362:0x0385 A[PHI: r0
      0x0385: PHI (r0v135 X.4Gn) = (r0v117 X.4Gn), (r0v136 X.4Gn) binds: [B:321:0x0250, B:361:0x0383] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0517  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
        boolean z;
        C208549vb c208549vb;
        MX4 mx4A00;
        MX4 mx4A002;
        C2JG c2jg;
        Function1 function1;
        C89744Gn c89744Gn;
        String str;
        FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity;
        C56272fF c56272fF;
        int i;
        BTF btfA00;
        switch (this.f2127$t) {
            case 0:
                C42028Ju8 c42028Ju8 = (C42028Ju8) C273418w.A0D(((J2r) AbstractC165617oR.A0o(this.A00)).A01);
                AvatarScubaLoggerParams avatarScubaLoggerParams = c42028Ju8.A01;
                c42028Ju8.A0C("avatar_home_quest_card", avatarScubaLoggerParams.A01, avatarScubaLoggerParams.A00);
                return C0Es.A00;
            case 1:
                C40979Ja9.A00((C40979Ja9) this.A00, (BTQ) obj);
                return C0Es.A00;
            case 2:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                C40233J5w c40233J5w = (C40233J5w) this.A00;
                synchronized (C273418w.A0D(c40233J5w.A05)) {
                    J7T j7t = (J7T) C273418w.A0D(c40233J5w.A05);
                    BTQ btq = (BTQ) j7t.A03.get();
                    if (btq != null) {
                        C273418w.A0G(j7t.A01);
                        boolean zA1X = C18N.A1X(C1CO.A0B(j7t.A00, 0), 36317483248202331L);
                        C273418w.A0G(j7t.A02);
                        List list2 = (List) btq.A01;
                        if (zA1X) {
                            C24750yX.A0G(list2, 0);
                            btfA00 = C41009Jag.A00(list2, list);
                            List list3 = (List) btfA00.A01;
                            ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                            Iterator it = list3.iterator();
                            while (it.hasNext()) {
                                arrayListA1R.add(((C36550HYd) it.next()).A02);
                            }
                            ArrayList<J46> arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj2 : list) {
                                if (!arrayListA1R.contains(((J46) obj2).A02)) {
                                    arrayListA0t.add(obj2);
                                }
                            }
                            if (!arrayListA0t.isEmpty()) {
                                ArrayList arrayListA0v = AnonymousClass001.A0v(list3);
                                for (J46 j46 : arrayListA0t) {
                                    C36550HYd c36550HYd = new C36550HYd(j46.A01, j46.A02);
                                    int i2 = j46.A00;
                                    C24750yX.A0G(arrayListA0v, 0);
                                    if (i2 > AnonymousClass001.A05(arrayListA0v) || i2 < 0) {
                                        arrayListA0v.add(c36550HYd);
                                    } else {
                                        arrayListA0v.add(i2, c36550HYd);
                                    }
                                }
                                btfA00 = new BTF(btfA00.A00 + arrayListA0t.size(), 1, arrayListA0v);
                            }
                        } else {
                            btfA00 = C41009Jag.A00(list2, list);
                        }
                        if (btfA00.A00 > 0) {
                            List list4 = (List) btfA00.A01;
                            TriState triState = (TriState) btq.A00;
                            ThreadKey threadKey = (ThreadKey) btq.A02;
                            C24750yX.A0G(triState, 0);
                            C18P.A1I(list4, threadKey);
                            j7t.A00(new BTQ(triState, threadKey, list4));
                        }
                    }
                }
                return C0Es.A00;
            case 3:
            case 5:
                MX4 mx4 = (MX4) obj;
                C41598JkE c41598JkE = (C41598JkE) A00(mx4, this);
                synchronized (c41598JkE) {
                    c41598JkE.A01 = mx4;
                    mx4A002 = C41598JkE.A00(c41598JkE);
                }
                return mx4A002;
            case 4:
                MX4 mx42 = (MX4) obj;
                C41598JkE c41598JkE2 = (C41598JkE) this.A00;
                C24750yX.A0F(mx42);
                synchronized (c41598JkE2) {
                    C24750yX.A0G(mx42, 0);
                    c41598JkE2.A00 = mx42;
                    mx4A00 = C41598JkE.A00(c41598JkE2);
                }
                return mx4A00;
            case 6:
                AbstractC48709NLw abstractC48709NLw = (AbstractC48709NLw) obj;
                boolean z2 = false;
                C24750yX.A0G(abstractC48709NLw, 0);
                if (abstractC48709NLw.A04()) {
                    List<AbstractC48709NLw> list5 = abstractC48709NLw.A04;
                    List list6 = (List) this.A00;
                    for (AbstractC48709NLw abstractC48709NLw2 : list5) {
                        if (!abstractC48709NLw2.A05()) {
                            list6.add(abstractC48709NLw2);
                        }
                    }
                } else {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 7:
                ((Dialog) this.A00).dismiss();
                return C0Es.A00;
            case 8:
                c89744Gn = ((I0n) A00(obj, this)).A00;
                if (c89744Gn != null) {
                    c89744Gn.A00(obj);
                }
                return C0Es.A00;
            case 9:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C38585IRb c38585IRb = (C38585IRb) this.A00;
                c49412Fr.A01(Boolean.valueOf(c38585IRb.A03), false, C43347Kdv.A00);
                c49412Fr.A01(Boolean.valueOf(c38585IRb.A04), AnonymousClass001.A0K(), C43348Kdw.A00);
                c49412Fr.A01(c38585IRb.A01, null, C43349Kdx.A00);
                c49412Fr.A01(c38585IRb.A00, null, C43350Kdy.A00);
                c49412Fr.A02(new HTW(c38585IRb, 23), new Object[]{c38585IRb.A02});
                c49412Fr.A02(new HTW(c38585IRb, 24), AbstractC93744aC.A1a(c38585IRb.A05));
                return C0Es.A00;
            case 10:
                ((AbstractC41993JtO) this.A00).A06();
                return C0Es.A00;
            case 11:
                c56272fF = (C56272fF) this.A00;
                i = c56272fF.A00 + 1;
                c56272fF.A00 = i;
                return C0Es.A00;
            case 12:
                c56272fF = (C56272fF) this.A00;
                i = c56272fF.A00 - 1;
                c56272fF.A00 = i;
                return C0Es.A00;
            case 13:
            case 24:
                c89744Gn = (C89744Gn) A00(obj, this);
                c89744Gn.A00(obj);
                return C0Es.A00;
            case 14:
                A01((C4b5) obj);
                return C0Es.A00;
            case 15:
            case 18:
                AbstractC165637oT.A1C((C27632Cyy) obj);
                return C0Es.A00;
            case 16:
                c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                z = true;
                if (C18N.A1X(C41868Jqo.A00(), 72341886513454933L)) {
                    AbstractC41812Jo5.A02(c208549vb.A00(), C0RG.A0u);
                }
                return Boolean.valueOf(z);
            case 17:
                c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                z = true;
                ((C89744Gn) this.A00).A00(new Object[]{c208549vb}[0]);
                if (C18N.A1X(C41868Jqo.A00(), 72341886513454933L)) {
                }
                return Boolean.valueOf(z);
            case 19:
                ((C40952JZh) this.A00).A00.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 20:
                C38697IVm.A07((C41681s6) this.A00, AnonymousClass001.A01(obj));
                return C0Es.A00;
            case 21:
                return Integer.valueOf(((List) A00(obj, this)).indexOf(obj));
            case 22:
                ((C37940I1k) this.A00).A00.A07();
                return C0Es.A00;
            case 23:
                c89744Gn = (C89744Gn) A00(obj, this);
                if (c89744Gn != null) {
                }
                return C0Es.A00;
            case 25:
                Closeable closeable = (Closeable) obj;
                C24750yX.A0G(closeable, 0);
                C41652JlB c41652JlB = C41652JlB.A02;
                C37127Hiy c37127Hiy = (C37127Hiy) this.A00;
                C24750yX.A0G(c37127Hiy, 0);
                Handler handler = C41652JlB.A00;
                RunnableC43196Kae runnableC43196Kae = c37127Hiy.A0O;
                handler.removeCallbacks(runnableC43196Kae);
                C41652JlB.A01.A01(runnableC43196Kae);
                closeable.close();
                return C0Es.A00;
            case 26:
                String str2 = (String) obj;
                C24750yX.A0G(str2, 0);
                if (str2.length() == 0 && C18N.A1X((InterfaceC90164Io) this.A00, 36313016482535840L)) {
                    return null;
                }
                return C0C4.A04(str2);
            case 27:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                AbstractC165607oQ.A1G(context, "In order to use Image Live Editing, you must allow your app to 'Display over other apps' and restart the app", 1);
                throw AnonymousClass001.A0R("runtimePermissionsUtil$delegate");
            case 28:
                C53G c53g = (C53G) obj;
                c53g.A06((Drawable) A00(c53g, this));
                return C0Es.A00;
            case 29:
                Reference reference = (Reference) obj;
                C24750yX.A0G(reference, 0);
                if (!C24750yX.areEqual(reference.get(), this.A00)) {
                    z = false;
                    if (reference.get() == null) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 30:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("liveEditor");
            case 31:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                HT4 ht4 = abstractC1519679d != null ? (HT4) abstractC1519679d.A03 : null;
                if (ht4 == null) {
                    C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
                    return FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator<E> it2 = AbstractC165607oQ.A0x(ht4, I3G.class, 442623877, 254233427).iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    C24750yX.A0F(ht4A0V);
                    C24750yX.A0G(ht4A0V, 0);
                    int intValue = ht4A0V.getIntValue(-867317389);
                    int intValue2 = ht4A0V.getIntValue(-1190848239);
                    boolean booleanValue = ht4A0V.getBooleanValue(1801232370);
                    HT4 ht4A0J = C18N.A0J(ht4A0V, I3F.class, 495863035, 857052008);
                    String strName = null;
                    String strA0o = ht4A0J != null ? ht4A0J.A0o() : null;
                    int intValue3 = ht4A0V.getIntValue(159753693);
                    String strA0t = ht4A0V.A0t(-213906314);
                    TreeJNI treeJNIA0L = ht4A0V.A0L(818126556, I3E.class, 1188894014);
                    SwitcherCategorizedNotifMap switcherCategorizedNotifMap = treeJNIA0L != null ? new SwitcherCategorizedNotifMap(treeJNIA0L.getIntValue(94623771), 0, 0, 0, 0, treeJNIA0L.getIntValue(-602415628), treeJNIA0L.getIntValue(-683001118), treeJNIA0L.getIntValue(102974396), 0) : new SwitcherCategorizedNotifMap(0, 0, 0, 0, 0, 0, 0, 0, 0);
                    EnumC52227Pgq enumC52227Pgq = (EnumC52227Pgq) ht4A0V.A0h(EnumC52227Pgq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 2087769546);
                    if (enumC52227Pgq != null) {
                        strName = enumC52227Pgq.name();
                    }
                    arrayListA0t2.add(new FxCalAccountWithSwitcherInfo("", "", "", "", strA0t, "", strA0o, "", strName, switcherCategorizedNotifMap, intValue, 0, intValue2, intValue3, 0, booleanValue, false, false));
                }
                C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
                return new FxCalAccountLinkageInfoForSwitcher(arrayListA0t2, C2WR.A0B, System.currentTimeMillis());
            case 32:
                fBGamingDMAOptoutSheetActivity = (FBGamingDMAOptoutSheetActivity) this.A00;
                if (fBGamingDMAOptoutSheetActivity.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                String strA0v = C18N.A0v(C1CO.A08(), 36874038040854814L);
                if (strA0v != null && strA0v.length() != 0) {
                    ((C06I) C272118f.A01(3)).A02().A0B(fBGamingDMAOptoutSheetActivity, new Intent("android.intent.action.VIEW", C0C4.A04(strA0v)));
                    ((FbFragmentActivity) this.A00).finish();
                    return C0Es.A00;
                }
                fBGamingDMAOptoutSheetActivity.finish();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity2 = (FBGamingDMAOptoutSheetActivity) this.A00;
                if (fBGamingDMAOptoutSheetActivity2.A00 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                try {
                    C1BN.A0A();
                    String strA0v2 = C18N.A0v(C1CO.A08(), 36883379547080127L);
                    if (strA0v2 == null || strA0v2.length() == 0) {
                        new Exception("Null or Empty string for unconnected games URL");
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW", C0C4.A04(strA0v2));
                        if (C18N.A1X((C4A5) C273418w.A0D(AbstractC48587NBc.A00), 72341225088293519L)) {
                            intent.setComponent(new ComponentName(fBGamingDMAOptoutSheetActivity2, "com.facebook.dma.dmabrowser.lite.DMASecureBrowserActivity"));
                            fBGamingDMAOptoutSheetActivity2.startActivity(intent);
                        } else {
                            ((C06I) C273418w.A0D(AbstractC48587NBc.A01)).A02().A0B(fBGamingDMAOptoutSheetActivity2, intent);
                        }
                    }
                } catch (Exception unused) {
                }
                fBGamingDMAOptoutSheetActivity2.finish();
                return C0Es.A00;
            case 34:
                FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity3 = (FBGamingDMAOptoutSheetActivity) this.A00;
                ((MXX) AbstractC93744aC.A0c(fBGamingDMAOptoutSheetActivity3, 1, 132784)).A00(new C42436K7m(fBGamingDMAOptoutSheetActivity3, (C46797MQj) AbstractC93744aC.A0c(fBGamingDMAOptoutSheetActivity3, 1, 131234)), "gaming_opted_out_bottomsheet", true);
                ((FbFragmentActivity) this.A00).finish();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                fBGamingDMAOptoutSheetActivity = (FBGamingDMAOptoutSheetActivity) this.A00;
                if (fBGamingDMAOptoutSheetActivity.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                String strA0v3 = C18N.A0v(C1CO.A08(), 36883379547145664L);
                if (strA0v3 != null && strA0v3.length() != 0) {
                    ((C06I) C272118f.A01(3)).A06().A0F(ECE.A00(310)).A0B(fBGamingDMAOptoutSheetActivity, new Intent("android.intent.action.VIEW", C0C4.A04(strA0v3)));
                    ((FbFragmentActivity) this.A00).finish();
                    return C0Es.A00;
                }
                fBGamingDMAOptoutSheetActivity.finish();
                return C0Es.A00;
            case 36:
                boolean zA1U = AnonymousClass001.A1U(obj);
                GamingLoginNativeToSFragment gamingLoginNativeToSFragment = (GamingLoginNativeToSFragment) this.A00;
                GamingLoginNativeToSFragment.A04(gamingLoginNativeToSFragment);
                if (!zA1U) {
                    C133746Pz c133746Pz = gamingLoginNativeToSFragment.A0G;
                    if (c133746Pz == null) {
                        str = "toaster";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC165617oR.A1T(c133746Pz, 2132023194);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(obj, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                ((C2JG) this.A00).A03(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C44871L9k c44871L9k = (C44871L9k) obj;
                if (c44871L9k == null) {
                    return null;
                }
                Object objA00 = c44871L9k.A00();
                C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.String");
                Object objA01 = c44871L9k.A01();
                C24750yX.A0K(objA01, AbstractC44809L6o.A00(0));
                List list7 = c44871L9k.A00;
                try {
                    return ((C08Q) this.A00).invoke(objA00, objA01, list7.get(2), list7.get(3));
                } catch (IOException | Exception unused2) {
                    break;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                I26 i26 = (I26) A00(obj, this);
                InterfaceC44247KtT interfaceC44247KtT = i26.A02;
                if (interfaceC44247KtT != null) {
                    interfaceC44247KtT.Bvh();
                }
                c89744Gn = i26.A03;
                if (c89744Gn != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C42497K9v c42497K9v = (C42497K9v) obj;
                IQA iqa = (IQA) A00(c42497K9v, this);
                I26 i262 = iqa.A00;
                if (i262 != null) {
                    I2C.A00(i262).A0K();
                    i262.A01 = EnumC39900Iwj.A03;
                    CallerContext callerContext = IQA.A08;
                    C24750yX.A0C(callerContext);
                    C1GB c1gbA02 = i262.A02(callerContext);
                    if (c1gbA02 != null) {
                        c42497K9v.A01.add(c1gbA02);
                    }
                }
                I26 i263 = iqa.A01;
                if (i263 != null) {
                    I2C.A00(i263).A0K();
                    i263.A01 = EnumC39900Iwj.A03;
                    CallerContext callerContext2 = IQA.A08;
                    C24750yX.A0C(callerContext2);
                    C1GB c1gbA022 = i263.A02(callerContext2);
                    if (c1gbA022 != null) {
                        c42497K9v.A01.add(c1gbA022);
                    }
                }
                return C0Es.A00;
            case 44:
                C2H4 c2h4 = (C2H4) obj;
                Iterator it3 = ((Iterable) ((C03G) A00(c2h4, this)).element).iterator();
                while (it3.hasNext()) {
                    AbstractC22357AkI.A1J(c2h4, it3);
                }
                return C0Es.A00;
            case 45:
                c2jg = (C2JG) this.A00;
                function1 = C43829Km1.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 46:
                C24980BoX c24980BoX = (C24980BoX) this.A00;
                c24980BoX.A02.invoke(c24980BoX.A00, c24980BoX.A01);
                return C0Es.A00;
            case 47:
                c2jg = (C2JG) this.A00;
                function1 = C43830Km2.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C92444Ty c92444Ty = (C92444Ty) obj;
                Function1 function12 = (Function1) A00(c92444Ty, this);
                Exception exc = c92444Ty.A01;
                C24750yX.A0B(exc);
                function12.invoke(exc);
                return C0Es.A00;
            case 49:
                return this.A00;
        }
    }
}
