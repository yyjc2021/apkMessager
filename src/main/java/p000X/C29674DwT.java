package p000X;

import android.animation.Animator;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwT */
/* loaded from: classes6.dex */
public final class C29674DwT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1504$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29674DwT(Object obj, int i) {
        super(0);
        this.f1504$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29674DwT(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0462  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        float fA01;
        float fA012;
        float fAkJ;
        boolean z;
        List list;
        Function0 function0;
        Object value;
        Object obj;
        FbUserSession fbUserSession;
        C25687C4h c25687C4h;
        KDA kda;
        CU1 cu1;
        C2M9 c2m9;
        switch (this.f1504$t) {
            case 0:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 1:
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                C23150Ay2 c23150Ay2 = (C23150Ay2) this.A00;
                C273418w.A0J(c23150Ay2.A04, C28534DcO.A00(c23150Ay2, 50), ((C1XT) C273418w.A0D(c23150Ay2.A05)).A04());
                return mutableLiveDataA0A;
            case 2:
                MutableLiveData mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                C23150Ay2 c23150Ay22 = (C23150Ay2) this.A00;
                C1XT c1xtA00 = C23150Ay2.A00(c23150Ay22);
                long jA00 = C273418w.A00(c23150Ay22.A02);
                long jA08 = AbstractC22360AkL.A08();
                C273418w.A0J(c23150Ay22.A04, C28534DcO.A00(c23150Ay22, 49), c1xtA00.A05(C1Vd.A00(AbstractC122695q1.A00, C1CO.A0A(c23150Ay22.A01), 100), jA00 - (jA08 * C1XP.A00(r5))));
                return mutableLiveDataA0A2;
            case 3:
                MutableLiveData mutableLiveDataA0A3 = AbstractC22352AkD.A0A();
                ((C23150Ay2) this.A00).A03();
                return mutableLiveDataA0A3;
            case 4:
                return ((C30761Pn) AbstractC29061Hl.A06(((TS7) this.A00).A00, 65851)).A02().A00.A02;
            case 5:
                return C18P.A0b(C1CO.A08(), 36326489792470140L);
            case 6:
                C27143Cpa c27143Cpa = (C27143Cpa) AbstractC22353AkE.A0u(this.A00, 82881);
                CTR ctr = c27143Cpa.A00;
                if (ctr != null) {
                    return ctr;
                }
                ((C0NX) C273418w.A0D(c27143Cpa.A01)).ACl("Use before init", 554568130).report();
                return null;
            case 7:
                Resources resourcesA0F = C18N.A0F(((C40282J8c) this.A00).A01.getContext());
                CV5 cv5 = new CV5();
                cv5.A05 = resourcesA0F;
                cv5.A04 = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
                cv5.A03 = cv5.A05.getDimensionPixelSize(2132344837);
                cv5.A02 = cv5.A05.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                cv5.A01 = cv5.A05.getDimensionPixelSize(C01882._name_removed__res_0x7f190094);
                cv5.A00 = cv5.A05.getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cv5;
            case 8:
                JVZ jvz = ((C39193IiO) this.A00).A02;
                if (jvz != null) {
                    jvz.A00();
                }
                return C0Es.A00;
            case 9:
                return AbstractC93754aD.A0e((View) this.A00, R.id._name_removed__res_0x7f0b1879);
            case 10:
                fA01 = !C18O.A1W(((C25007Boy) this.A00).A01.A01, EnumC25919CJr.A02) ? AbstractC165607oQ.A00() : 0.0f;
                return Float.valueOf(fA01);
            case 11:
                return AbstractC93734aB.A10();
            case 12:
                C37788HxU c37788HxU = (C37788HxU) this.A00;
                return AbstractC22361AkM.A0C(c37788HxU, c37788HxU.A03);
            case 13:
                C42041JuR c42041JuR = (C42041JuR) this.A00;
                c42041JuR.A0f();
                c42041JuR.A0g();
                return C0Es.A00;
            case 14:
                return Boolean.valueOf(((C40850JVc) C273418w.A0D(((C41883Jr4) this.A00).A00)).A00(C1BN.A02()));
            case 15:
                C24388Bez c24388Bez = (C24388Bez) this.A00;
                obj = c24388Bez.A02;
                fbUserSession = c24388Bez.A00;
                if (!(obj instanceof C4g)) {
                    function0 = ((C4g) obj).A02;
                    function0.invoke();
                    return C0Es.A00;
                }
                c25687C4h = (C25687C4h) obj;
                C24750yX.A0G(fbUserSession, 0);
                if (c25687C4h.A05 && (kda = c25687C4h.A01) != null && (c2m9 = (cu1 = kda.A0O).A01) != null) {
                    ((C131586Hi) C273418w.A0D(cu1.A00)).A02(c2m9, C0RG.A0N, C0RG.A0C, JEY.A00(cu1.A02), cu1.A03);
                }
                function0 = c25687C4h.A03;
                function0.invoke();
                return C0Es.A00;
            case 16:
                return ((C24971BoO) this.A00).A02;
            case 17:
                C24389Bf0 c24389Bf0 = (C24389Bf0) this.A00;
                obj = c24389Bf0.A02;
                fbUserSession = c24389Bf0.A00;
                if (!(obj instanceof C4g)) {
                }
                break;
            case 18:
                C24389Bf0 c24389Bf02 = (C24389Bf0) this.A00;
                C22685Apl c22685Apl = c24389Bf02.A01;
                Object obj2 = c22685Apl.A04;
                Integer num = C0RG.A00;
                AbstractC26204CYl abstractC26204CYl = c24389Bf02.A02;
                if (obj2 == num) {
                    BTP btp = (BTP) c22685Apl.A02;
                    if (abstractC26204CYl instanceof C4g) {
                        C4g c4g = (C4g) abstractC26204CYl;
                        C24750yX.A0G(btp, 1);
                        C27790D4i c27790D4i = (C27790D4i) C273418w.A0D(c4g.A01.A07);
                        C0VW.A00(null, EnumC25943CKp.A03, (C0VW) c27790D4i.A04);
                        AbstractC22352AkD.A1W(c27790D4i.A00, null, btp);
                        KDA kda2 = c4g.A00;
                        if (kda2 != null) {
                            kda2.D2o((Uri) ((BTR) btp.A01).A00, null, EnumC131556Ha.A04, C5VV.A04, C0RG.A01, ((BRZ) btp.A00).A00, C6HJ.MAGIC_MOD_RESTYLE.toString(), 6);
                        }
                        function0 = c4g.A02;
                    } else {
                        c25687C4h = (C25687C4h) abstractC26204CYl;
                        C24750yX.A0G(btp, 1);
                        c25687C4h.A02.A06(btp);
                        KDA kda3 = c25687C4h.A01;
                        if (kda3 != null) {
                            kda3.D2o((Uri) ((BTR) btp.A01).A00, null, EnumC131556Ha.A04, C5VV.A04, C0RG.A01, ((BRZ) btp.A00).A00, C6HJ.MAGIC_MOD_BACKDROP.toString(), 6);
                        }
                        function0 = c25687C4h.A03;
                    }
                } else if (abstractC26204CYl instanceof C4g) {
                    C4g c4g2 = (C4g) abstractC26204CYl;
                    C23104AxB c23104AxB = c4g2.A01;
                    KDA kda4 = c4g2.A00;
                    BQ2 bq2A00 = C27784D4a.A00(c23104AxB.A06);
                    if (bq2A00 != null && kda4 != null) {
                        kda4.D2k((Uri) bq2A00.A01.A00, null, bq2A00.A02, bq2A00.A03, null, bq2A00.A00);
                    }
                    ((C27364CtT) C273418w.A0D(c23104AxB.A03)).A04.D60(C17700kr.A00);
                    ((C27790D4i) C273418w.A0D(c23104AxB.A07)).A01();
                    function0 = c4g2.A02;
                } else {
                    C25687C4h c25687C4h2 = (C25687C4h) abstractC26204CYl;
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = c25687C4h2.A02;
                    KDA kda5 = c25687C4h2.A01;
                    BQ2 bq2A002 = C27784D4a.A00(magicModBackdropFragmentViewModel.A0B);
                    if (bq2A002 != null && kda5 != null) {
                        kda5.D2k((Uri) bq2A002.A01.A00, null, bq2A002.A02, bq2A002.A03, null, bq2A002.A00);
                    }
                    ((C27364CtT) C273418w.A0D(magicModBackdropFragmentViewModel.A07)).A04.D60(C17700kr.A00);
                    ((C27790D4i) C273418w.A0D(magicModBackdropFragmentViewModel.A0C)).A01();
                    function0 = c25687C4h2.A03;
                }
                function0.invoke();
                return C0Es.A00;
            case 19:
                C24614Bid c24614Bid = (C24614Bid) this.A00;
                obj = c24614Bid.A01;
                fbUserSession = c24614Bid.A00;
                if (!(obj instanceof C4g)) {
                }
                break;
            case 20:
                return ((C25120Bqn) this.A00).A03;
            case 21:
            case 26:
            case 27:
            case 28:
            default:
                ((Animator) this.A00).cancel();
                return C0Es.A00;
            case 22:
                C24683Bjk c24683Bjk = (C24683Bjk) this.A00;
                boolean z2 = c24683Bjk.A06;
                MigColorScheme migColorScheme = c24683Bjk.A03;
                return new C64X(z2 ? migColorScheme.AYk() : migColorScheme.Ak7());
            case 23:
                C24684Bjl c24684Bjl = (C24684Bjl) this.A00;
                obj = c24684Bjl.A04;
                fbUserSession = c24684Bjl.A01;
                if (!(obj instanceof C4g)) {
                }
                break;
            case 24:
                ((C24684Bjl) this.A00).A04.A01();
                return C0Es.A00;
            case 25:
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A01(InterfaceC84623wX.A08);
                if (((C25057Bpm) this.A00).A06) {
                    ((HTF) c53gA0E).A0A = new BPD(20, 2.0f, 1291845632);
                } else {
                    c53gA0E.A05 = new PorterDuffColorFilter(-872415232, PorterDuff.Mode.DARKEN);
                }
                return AbstractC22352AkD.A0G(c53gA0E);
            case 29:
            case 34:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return this.A00;
            case 31:
            case 36:
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MontageMagicModBackdropFragment montageMagicModBackdropFragment = (MontageMagicModBackdropFragment) this.A00;
                DOU dou = new DOU(montageMagicModBackdropFragment);
                Integer num2 = montageMagicModBackdropFragment.A05;
                Integer num3 = C0RG.A01;
                boolean zA1W = C18O.A1W(num2, num3);
                if (num2 == num3) {
                    z = C18N.A1X(C146646su.A00((C146646su) C273418w.A0D(montageMagicModBackdropFragment.A07)), 36324170511177060L);
                }
                Context applicationContext = AbstractC22354AkF.A02(montageMagicModBackdropFragment, 147843).getApplicationContext();
                C24750yX.A0K(applicationContext, "null cannot be cast to non-null type android.app.Application");
                Application application = (Application) applicationContext;
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(montageMagicModBackdropFragment.A09);
                Integer num4 = montageMagicModBackdropFragment.A05;
                KDA kda6 = montageMagicModBackdropFragment.A02;
                C18Q.A0W(application, fbUserSessionA0C, num4);
                C23170AyM c23170AyM = new C23170AyM(application);
                c23170AyM.A00 = application;
                c23170AyM.A01 = fbUserSessionA0C;
                c23170AyM.A04 = num4;
                c23170AyM.A05 = zA1W;
                c23170AyM.A06 = z;
                c23170AyM.A02 = kda6;
                c23170AyM.A03 = dou;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23170AyM;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C4g c4g3 = ((MontageMagicModRestyleFragment) this.A00).A03;
                if (c4g3 == null) {
                    C24750yX.A0O("viewDataBridge");
                    throw C0RU.createAndThrow();
                }
                C0WC c0wc = c4g3.A01.A0A;
                Integer num5 = (Integer) ((C22381Akh) c0wc.getValue()).A06;
                if (num5 == null) {
                    num5 = (Integer) ((C22381Akh) c0wc.getValue()).A05;
                }
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C22381Akh.A01(null, null, null, (C22381Akh) value, num5, null, null, 126, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                MontageMagicModRestyleFragment montageMagicModRestyleFragment = (MontageMagicModRestyleFragment) this.A00;
                DOV dov = new DOV(montageMagicModRestyleFragment);
                AbstractC272018e.A05(147843);
                Application applicationA07 = AbstractC22355AkG.A07(montageMagicModRestyleFragment);
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(montageMagicModRestyleFragment.A05);
                Integer num6 = C0RG.A00;
                KDA kda7 = montageMagicModRestyleFragment.A02;
                C18Q.A0W(applicationA07, fbUserSessionA0C2, num6);
                C23170AyM c23170AyM2 = new C23170AyM(applicationA07);
                c23170AyM2.A00 = applicationA07;
                c23170AyM2.A01 = fbUserSessionA0C2;
                c23170AyM2.A04 = num6;
                c23170AyM2.A05 = false;
                c23170AyM2.A06 = false;
                c23170AyM2.A02 = kda7;
                c23170AyM2.A03 = dov;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23170AyM2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) this.A00;
                C273418w.A0C(((C26934Clx) C273418w.A0D(magicModBackdropFragmentViewModel2.A08)).A00).markerEnd(457256751, (short) 2);
                KDA kda8 = magicModBackdropFragmentViewModel2.A0G;
                if (kda8 != null) {
                    kda8.A01();
                }
                function0 = magicModBackdropFragmentViewModel2.A0K;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((C23170AyM) this.A00).A03.C1C();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                RecyclerView recyclerViewA00 = ((C120855mo) this.A00).A00();
                if (recyclerViewA00 != null && (list = recyclerViewA00.A0S) != null) {
                    list.clear();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C26937Cm0((G3z) this.A00);
            case 44:
                try {
                    fA01 = AbstractC066207a.A01((float) ((MobileConfigUnsafeContext) C31991Xn.A01(((C66032ys) this.A00).A07)).AkJ(73184434551783564L), 0.5f, 0.95f);
                } catch (Exception unused) {
                    fA01 = 0.85f;
                }
                return Float.valueOf(fA01);
            case 45:
                try {
                    fA01 = AbstractC066207a.A01((float) ((MobileConfigUnsafeContext) C31991Xn.A01(((C66032ys) this.A00).A07)).AkJ(73184434551849101L), 1.0f, 1.5f);
                } catch (Exception unused2) {
                    fA01 = 1.1f;
                }
                return Float.valueOf(fA01);
            case 46:
                fA012 = 50.0f;
                C66032ys c66032ys = (C66032ys) this.A00;
                fAkJ = (float) ((MobileConfigUnsafeContext) C31991Xn.A01(c66032ys.A07)).AkJ(73184434551718027L);
                if (fAkJ > 0.0f && fAkJ < C18N.A00(c66032ys.A0C.getValue())) {
                    fA012 = fAkJ;
                }
                return Float.valueOf(fA012);
            case 47:
                fA012 = 100.0f;
                fAkJ = (float) ((MobileConfigUnsafeContext) C31991Xn.A01(((C66032ys) this.A00).A07)).AkJ(73184434551652490L);
                if (fAkJ > 0.0f && fAkJ <= 1000.0f) {
                    fA012 = fAkJ;
                }
                return Float.valueOf(fA012);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                fA012 = AbstractC066207a.A01(C18N.A0B(C31991Xn.A01(((C66032ys) this.A00).A07), 72621484598493849L), 0.0f, 60.0f);
                return Float.valueOf(fA012);
            case 49:
                AbstractC22352AkD.A1S(this.A00);
                return C0Es.A00;
        }
    }
}
