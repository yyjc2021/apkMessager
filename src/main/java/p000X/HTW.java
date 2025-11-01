package p000X;

import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p002ui.layout.SubcomposeSlotReusePolicy;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.fbpay.w3c.CardDetails;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HTW extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2110$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HTW(Object obj, int i) {
        super(2);
        this.f2110$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(Object obj, Object obj2, HTW htw) {
        RecentTabsActivity recentTabsActivity;
        String strOptString;
        String str = (String) obj2;
        String str2 = (String) obj;
        C24750yX.A0G(str, 0);
        if (C18N.A1X(NEG.A00(), 36320962173551656L)) {
            recentTabsActivity = (RecentTabsActivity) htw.A00;
            if (!str.equals(recentTabsActivity.A04)) {
                try {
                    AbstractC47072Mbq.A00().CjT(str);
                    C46113Lqe c46113LqeAXU = AbstractC47072Mbq.A00().AXU();
                    if (c46113LqeAXU != null) {
                        RecentTabsActivity.A1D((RecentTabsActivity) htw.A00, c46113LqeAXU);
                    }
                    String strBKk = AbstractC47072Mbq.A00().BKk();
                    if (strBKk.length() > 0) {
                        JSONArray jSONArray = new JSONArray(strBKk);
                        int length = jSONArray.length();
                        strOptString = "";
                        for (int i = 0; i < length; i++) {
                            strOptString = C18N.A18(jSONArray.getString(i)).optString("adid", "");
                            if (strOptString.length() > 0) {
                                break;
                            }
                        }
                    } else {
                        strOptString = "";
                    }
                    recentTabsActivity = (RecentTabsActivity) htw.A00;
                    recentTabsActivity.A06.A03(str, RecentTabsActivity.A1B(recentTabsActivity, str), AbstractC47072Mbq.A00().BHb(), strOptString, str2);
                } catch (Exception unused) {
                    recentTabsActivity = (RecentTabsActivity) htw.A00;
                    recentTabsActivity.A06.A03(str, RecentTabsActivity.A1B(recentTabsActivity, str), AbstractC47072Mbq.A00().BHb(), "", str2);
                }
            }
        }
        recentTabsActivity.finish();
        return C0Es.A00;
    }

    public static Object A01(Object obj, Object obj2, HTW htw) {
        CardDetails cardDetails = (CardDetails) obj2;
        MHM mhm = (MHM) obj;
        C24750yX.A0G(cardDetails, 0);
        C45166LUi c45166LUi = (C45166LUi) htw.A00;
        NG9 ng9 = c45166LUi.A00;
        BTP btp = ng9.A07.A0A.A01;
        LinkedHashMap linkedHashMapA05 = C05A.A05(NQ7.A04(cardDetails), NQ7.A05(cardDetails));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA05);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (((CharSequence) entryA13.getValue()).length() > 0) {
                AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
            }
        }
        NHF.A00(mhm, ng9, btp, AbstractC12100Xa.A0m(linkedHashMapA10.keySet()));
        N4R.A01(ng9, cardDetails);
        NHC.A01(null, EnumC46598MHg.A07, ng9, null, cardDetails, new HTW(ng9, 14));
        c45166LUi.A05();
        return C0Es.A00;
    }

    public static Object A02(Object obj, Object obj2, HTW htw) {
        int[] iArr = (int[]) obj2;
        int[] iArr2 = (int[]) obj;
        C24750yX.A0F(iArr);
        int i = ((C42626KEv) htw.A00).A00;
        int i2 = iArr[0];
        if (i2 >= 8000) {
            i2 = ((i2 - 8000) * 4) + 8000;
        }
        int iA0D = AbstractC36435HSq.A0D(i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, iArr[1]);
        if (iA0D >= 5000) {
            iA0D = ((iA0D - 5000) * 3) + 5000;
        }
        int i3 = i2 + iA0D;
        C24750yX.A0F(iArr2);
        int i4 = iArr2[0];
        if (i4 >= 8000) {
            i4 = ((i4 - 8000) * 4) + 8000;
        }
        int iA0D2 = AbstractC36435HSq.A0D(i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, iArr2[1]);
        if (iA0D2 >= 5000) {
            iA0D2 = ((iA0D2 - 5000) * 3) + 5000;
        }
        return Integer.valueOf(i3 - (i4 + iA0D2));
    }

    @NeverInline
    public static Object A03(Object obj, HTW htw) {
        C24750yX.A0G(obj, 1);
        return htw.A00;
    }

    public static Object A04(Object obj, HTW htw) {
        C45251ym c45251ym = (C45251ym) obj;
        C37560Hst c37560Hst = (C37560Hst) A03(c45251ym, htw);
        if (c37560Hst.A01 != null) {
            throw AnonymousClass001.A0T(C18M.A00(841));
        }
        c37560Hst.A01 = c45251ym;
        if (c45251ym.A00 == null) {
            C65182xJ c65182xJ = new C65182xJ(AbstractC93734aB.A0B(c45251ym), null);
            ECG.A1A(c65182xJ, -1, -2);
            c65182xJ.setVisibility(8);
            if (c45251ym.A00 != null) {
                throw AnonymousClass001.A0P("The sticky header view is already initialized.");
            }
            c45251ym.addView(c65182xJ);
            c45251ym.A00 = c65182xJ;
        }
        RecyclerView recyclerView = c45251ym.A04;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        c37560Hst.A00 = abstractC882949k;
        if (abstractC882949k == null) {
            throw AnonymousClass001.A0T(C18M.A00(290));
        }
        recyclerView.A1J(c37560Hst);
        return new C2K7(new C22450Alq(c37560Hst, 4));
    }

    private final void A05(C58734Tbl c58734Tbl) {
        TLB tlb = (TLB) this.A00;
        C58602TZa c58602TZa = c58734Tbl.A0A;
        if (c58602TZa == null) {
            SubcomposeSlotReusePolicy subcomposeSlotReusePolicy = tlb.A01;
            c58602TZa = new C58602TZa();
            c58602TZa.A0E = c58734Tbl;
            c58602TZa.A0D = subcomposeSlotReusePolicy;
            C42121sv c42121sv = AbstractC42111su.A01;
            c58602TZa.A05 = new C42121sv(6);
            c58602TZa.A07 = new C42121sv(6);
            c58602TZa.A0B = new C58718TbV(c58602TZa);
            c58602TZa.A0A = new C58711TbN(c58602TZa);
            c58602TZa.A06 = new C42121sv(6);
            C51394OsQ c51394OsQ = QBE.A00;
            C51394OsQ c51394OsQ2 = new C51394OsQ();
            C51394OsQ.A03(c51394OsQ2, 6);
            C55007RWq c55007RWq = new C55007RWq();
            c55007RWq.A00 = c51394OsQ2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c58602TZa.A0C = c55007RWq;
            c58602TZa.A04 = new C42121sv(6);
            c58602TZa.A09 = new C59779TxW(new Object[16]);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c58734Tbl.A0A = c58602TZa;
        }
        tlb.A00 = c58602TZa;
        if (c58602TZa == null) {
            throw AnonymousClass001.A0L("SubcomposeLayoutState is not attached to SubcomposeLayout");
        }
        c58602TZa.A06();
        C58602TZa c58602TZa2 = tlb.A00;
        if (c58602TZa2 == null) {
            throw AnonymousClass001.A0L("SubcomposeLayoutState is not attached to SubcomposeLayout");
        }
        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = tlb.A01;
        if (c58602TZa2.A0D != subcomposeSlotReusePolicy2) {
            c58602TZa2.A0D = subcomposeSlotReusePolicy2;
            C58602TZa.A04(c58602TZa2, false);
            C58734Tbl.A0C(c58602TZa2.A0E, false, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00f9 A[PHI: r12
      0x00f9: PHI (r12v14 X.0Sg) = (r12v10 X.0Sg), (r12v15 X.0Sg) binds: [B:184:0x00ee, B:172:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03a6  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        float fA00;
        float f;
        Function0 c56252Rz4;
        Function2 function2;
        int i2;
        C37392HpU c37392HpU;
        C2TT c2ttA0X;
        int i3;
        JLG jlg;
        InterfaceC10960Sg interfaceC10960Sg;
        C27484Cvt c27484Cvt;
        switch (this.f2110$t) {
            case 0:
                UCC ucc = (UCC) obj;
                UCC uccA00 = (UCB) obj2;
                if (uccA00 instanceof S89) {
                    Function3 function3 = ((S89) uccA00).A00;
                    C24750yX.A0K(function3, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                    C07260Aa.A04(function3, 3);
                    C58641TaE c58641TaE = UCC.A00;
                    InterfaceC10960Sg interfaceC10960Sg2 = (InterfaceC10960Sg) this.A00;
                    uccA00 = TNd.A00(interfaceC10960Sg2, (UCC) function3.invoke(c58641TaE, interfaceC10960Sg2, AbstractC93734aB.A10()));
                }
                return ucc.DEr(uccA00);
            case 1:
                AndroidContentCaptureManager.A03((AndroidContentCaptureManager) this.A00, (C58572TUr) obj2, AnonymousClass001.A01(obj));
                return C0Es.A00;
            case 2:
            case 7:
                AbstractC58758TcA abstractC58758TcA = (AbstractC58758TcA) obj;
                fA00 = C18N.A00(obj2);
                f = Float.NaN;
                for (AbstractC57232SjJ abstractC57232SjJ : (AbstractC57232SjJ[]) this.A00) {
                    float fA03 = abstractC58758TcA.A03(abstractC57232SjJ);
                    if (Float.isNaN(f) || true == C18O.A1T((fA03 > f ? 1 : (fA03 == f ? 0 : -1)))) {
                        f = fA03;
                    }
                }
                if (!Float.isNaN(f)) {
                    fA00 = f;
                }
                return Float.valueOf(fA00);
            case 3:
            case 8:
                AbstractC58758TcA abstractC58758TcA2 = (AbstractC58758TcA) obj;
                fA00 = C18N.A00(obj2);
                f = Float.NaN;
                for (AbstractC57232SjJ abstractC57232SjJ2 : (AbstractC57232SjJ[]) this.A00) {
                    float fA032 = abstractC58758TcA2.A03(abstractC57232SjJ2);
                    if (Float.isNaN(f) || false == C18O.A1T((fA032 > f ? 1 : (fA032 == f ? 0 : -1)))) {
                        f = fA032;
                    }
                }
                if (!Float.isNaN(f)) {
                }
                return Float.valueOf(fA00);
            case 4:
                THR thr = (THR) obj2;
                C58602TZa c58602TZa = ((TLB) this.A00).A00;
                if (c58602TZa == null) {
                    throw AnonymousClass001.A0L("SubcomposeLayoutState is not attached to SubcomposeLayout");
                }
                c58602TZa.A08 = thr;
                return C0Es.A00;
            case 5:
                C58734Tbl c58734Tbl = (C58734Tbl) obj;
                Function2 function22 = (Function2) obj2;
                C58602TZa c58602TZa2 = ((TLB) this.A00).A00;
                if (c58602TZa2 == null) {
                    throw AnonymousClass001.A0L("SubcomposeLayoutState is not attached to SubcomposeLayout");
                }
                c58734Tbl.D19(new S7A(c58602TZa2, function22));
                return C0Es.A00;
            case 6:
                A05((C58734Tbl) obj);
                return C0Es.A00;
            case 9:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                if (interfaceC10960Sg.D7k(iA01 & 1, AbstractC93754aD.A1U(iA01 & 3, 2))) {
                    ((AbstractC56363S3h) this.A00).A04(interfaceC10960Sg, 0);
                } else {
                    interfaceC10960Sg.DB8();
                }
                return C0Es.A00;
            case 10:
                AbstractC36482HUz abstractC36482HUzA0o = AbstractC36437HSs.A0o(obj2);
                C38584IRa c38584IRa = (C38584IRa) this.A00;
                AnonymousClass899 anonymousClass899 = c38584IRa.A04;
                C131276Fw c131276Fw = anonymousClass899.A00;
                C6J9 c6j9 = c38584IRa.A02;
                String str = c6j9.A03.A0u;
                PlayerOrigin playerOrigin = c38584IRa.A01;
                C167227rv c167227rvA07 = c131276Fw.A07(playerOrigin, str);
                abstractC36482HUzA0o.A0T(c38584IRa.A00, playerOrigin, c167227rvA07, c6j9, c38584IRa.A03, null, anonymousClass899);
                c167227rvA07.A0D.put(BKBloksSubtitlePlugin.class, AbstractC93734aB.A1C(abstractC36482HUzA0o));
                c56252Rz4 = new C56252Rz4(abstractC36482HUzA0o, 38);
                return new C2K7(c56252Rz4);
            case 11:
                ((C22I) this.A00).A05(new C93844aN(obj));
                return C0Es.A00;
            case 12:
                return A00(obj2, obj, this);
            case 13:
                C46812MRc c46812MRc = (C46812MRc) obj;
                C24750yX.A0G(c46812MRc, 0);
                if (c46812MRc.A01 == null) {
                    NG9 ng9 = (NG9) this.A00;
                    C48372N0p c48372N0p = ng9.A0O;
                    if (c48372N0p == null) {
                        Mb1.A00(ng9);
                    } else {
                        c48372N0p.A01();
                    }
                }
                return C0Es.A00;
            case 14:
                C46812MRc c46812MRc2 = (C46812MRc) obj;
                CardDetails cardDetails = (CardDetails) obj2;
                C24750yX.A0I(c46812MRc2, cardDetails);
                String str2 = (String) c46812MRc2.A00;
                NE6 ne6 = new NE6(cardDetails);
                ne6.A0B = str2;
                CardDetails cardDetails2 = new CardDetails(ne6);
                NG9 ng92 = (NG9) this.A00;
                Integer num = C0RG.A00;
                N4U.A00(ng92, new BTK(EnumC99524kr.A06, num, num), cardDetails2, num);
                return C0Es.A00;
            case 15:
                return A01(obj2, obj, this);
            case 16:
                Set set = (Set) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, set);
                C37755Hwv c37755Hwv = (C37755Hwv) this.A00;
                c37755Hwv.A00 = set;
                c37755Hwv.A01 = zA1a;
                return C0Es.A00;
            case 17:
                C24750yX.A0I(obj, obj2);
                function2 = (Function2) this.A00;
                return function2.invoke(obj, obj2);
            case 18:
            case 19:
            default:
                C24750yX.A0I(obj, obj2);
                ((Function2) this.A00).invoke(obj, obj2);
                return C0Es.A00;
            case 20:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if ((AnonymousClass001.A01(obj2) & 3) != 2 || !interfaceC10960Sg.BEM()) {
                    ((Function2) this.A00).invoke(interfaceC10960Sg, AbstractC93734aB.A10());
                }
                return C0Es.A00;
            case 21:
                throw AnonymousClass001.A0R("getStart");
            case 22:
                return A02(obj2, obj, this);
            case 23:
                C37392HpU c37392HpU2 = (C37392HpU) obj2;
                c37392HpU2.A00 = ((C38585IRb) A03(c37392HpU2, this)).A02;
                i2 = 23;
                c37392HpU = c37392HpU2;
                c56252Rz4 = new C50366OOc(c37392HpU, i2);
                return new C2K7(c56252Rz4);
            case 24:
                C37392HpU c37392HpU3 = (C37392HpU) obj2;
                c37392HpU3.setEnabled(((C38585IRb) A03(c37392HpU3, this)).A05);
                c37392HpU3.setOnCheckedChangeListener(c37392HpU3);
                if (!c37392HpU3.isEnabled()) {
                    c37392HpU3.setAlpha(0.4f);
                }
                i2 = 24;
                c37392HpU = c37392HpU3;
                c56252Rz4 = new C50366OOc(c37392HpU, i2);
                return new C2K7(c56252Rz4);
            case 25:
                C23018AvX c23018AvX = (C23018AvX) obj2;
                C24750yX.A0G(c23018AvX, 1);
                BtW btW = (BtW) this.A00;
                int iA02 = (btW.A05 ? 1 : 0) | AbstractC36437HSs.A02(btW.A06 ? 1 : 0) | AbstractC36437HSs.A03(btW.A03 ? 1 : 0) | (btW.A04 ? 8 : 0);
                if ((c23018AvX.A01 & iA02) == 0) {
                    c23018AvX.A01 = iA02;
                    c23018AvX.A02 = true;
                    c23018AvX.invalidateSelf();
                }
                i = 17;
                c2ttA0X = c23018AvX;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 26:
                View view = (View) obj2;
                C24750yX.A0G(view, 1);
                view.setHorizontalScrollBarEnabled(false);
                i = 18;
                c2ttA0X = view;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 27:
                C37313HnJ c37313HnJ = (C37313HnJ) obj2;
                BtZ btZ = (BtZ) A03(c37313HnJ, this);
                JLD jld = btZ.A02;
                if (jld != null) {
                    jld.A00 = c37313HnJ;
                }
                i = 19;
                c2ttA0X = btZ;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 28:
                C6G9 c6g9 = (C6G9) obj2;
                C6G6 c6g6 = (C6G6) A03(c6g9, this);
                c6g9.A00((c6g6.A07 ? 1 : 0) | AbstractC36437HSs.A02(c6g6.A08 ? 1 : 0) | AbstractC36437HSs.A03(c6g6.A05 ? 1 : 0) | (c6g6.A06 ? 8 : 0));
                i = 26;
                c2ttA0X = c6g9;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 29:
                NestedScrollView nestedScrollView = (NestedScrollView) obj2;
                Function3 function32 = ((C22828AsM) A03(nestedScrollView, this)).A05;
                if (function32 != null) {
                    nestedScrollView.A0B = new C48874NcV(function32, 0);
                }
                i = 27;
                c2ttA0X = nestedScrollView;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 30:
                LithoScrollView lithoScrollView = (LithoScrollView) obj2;
                Function2 function23 = ((C22828AsM) A03(lithoScrollView, this)).A04;
                lithoScrollView.A02 = function23 != null ? new C43244KbV(function23) : null;
                i = 28;
                c2ttA0X = lithoScrollView;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 31:
                LithoScrollView lithoScrollView2 = (LithoScrollView) obj2;
                C22828AsM c22828AsM = (C22828AsM) A03(lithoScrollView2, this);
                JLH jlh = c22828AsM.A03;
                if (jlh != null) {
                    jlh.A00 = lithoScrollView2;
                }
                i = 29;
                c2ttA0X = c22828AsM;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 32:
                View view2 = (View) obj2;
                view2.setVerticalScrollBarEnabled(((C22828AsM) A03(view2, this)).A08);
                i = 30;
                c2ttA0X = view2;
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ProgressBar progressBar = (ProgressBar) obj2;
                C24750yX.A0G(progressBar, 1);
                Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
                C1072051u c1072051u = (C1072051u) this.A00;
                Drawable drawable = c1072051u.A01;
                if (drawable != null) {
                    progressBar.setIndeterminateDrawable(drawable);
                }
                if (progressBar.getIndeterminateDrawable() != null && (i3 = c1072051u.A00) != 0) {
                    progressBar.getIndeterminateDrawable().mutate().setColorFilter(C7AU.A00(C0RG.A05, i3));
                }
                c56252Rz4 = new L8D(16, progressBar, indeterminateDrawable, c1072051u);
                return new C2K7(c56252Rz4);
            case 34:
                i = 33;
                c2ttA0X = AbstractC22360AkL.A0X(obj2);
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 34;
                c2ttA0X = AbstractC22360AkL.A0X(obj2);
                c56252Rz4 = new C36442HSy(c2ttA0X, i);
                return new C2K7(c56252Rz4);
            case 36:
                C2TT c2ttA0X2 = AbstractC22360AkL.A0X(obj2);
                C52202Sz c52202Sz = (C52202Sz) this.A00;
                c52202Sz.A0C.Bka(c2ttA0X2);
                c56252Rz4 = new C22532AnB(3, c2ttA0X2, c52202Sz);
                return new C2K7(c56252Rz4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                EditText editText = (EditText) obj;
                String str3 = (String) obj2;
                C24750yX.A0I(editText, str3);
                C27484Cvt c27484Cvt2 = new C27484Cvt();
                c27484Cvt2.A00 = editText;
                c27484Cvt2.A01 = str3;
                c27484Cvt = c27484Cvt2;
                ((C89744Gn) this.A00).A00(c27484Cvt);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                EditText editText2 = (EditText) obj;
                String str4 = (String) obj2;
                C24750yX.A0I(editText2, str4);
                C206739rG c206739rG = new C206739rG();
                c206739rG.A00 = editText2;
                c206739rG.A01 = str4;
                c27484Cvt = c206739rG;
                ((C89744Gn) this.A00).A00(c27484Cvt);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int iA012 = AnonymousClass001.A01(obj);
                int iA013 = AnonymousClass001.A01(obj2);
                C127395zN c127395zN = new C127395zN();
                c127395zN.A01 = iA012;
                c127395zN.A00 = iA013;
                c27484Cvt = c127395zN;
                ((C89744Gn) this.A00).A00(c27484Cvt);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                KeyEvent keyEvent = (KeyEvent) obj;
                AbstractC22352AkD.A1P(obj2);
                C24750yX.A0G(keyEvent, 0);
                JLG jlg2 = new JLG();
                jlg2.A00 = keyEvent;
                jlg = jlg2;
                Object objA00 = ((C89744Gn) this.A00).A00(jlg);
                C24750yX.A0K(objA00, C18M.A00(1));
                return objA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                KeyEvent keyEvent2 = (KeyEvent) obj;
                AbstractC22352AkD.A1P(obj2);
                C24750yX.A0G(keyEvent2, 0);
                JLF jlf = new JLF();
                jlf.A00 = keyEvent2;
                jlg = jlf;
                Object objA002 = ((C89744Gn) this.A00).A00(jlg);
                C24750yX.A0K(objA002, C18M.A00(1));
                return objA002;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                EditorInfo editorInfo = (EditorInfo) obj2;
                C24750yX.A0G(editorInfo, 1);
                C80A c80a = new C80A();
                c80a.A01 = (InputConnection) obj;
                c80a.A00 = editorInfo;
                Object objA003 = ((C89744Gn) this.A00).A00(c80a);
                if (objA003 instanceof InputConnection) {
                    return objA003;
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                NestedScrollView nestedScrollView2 = (NestedScrollView) obj;
                MotionEvent motionEvent = (MotionEvent) obj2;
                C24750yX.A0I(nestedScrollView2, motionEvent);
                return Boolean.valueOf(((InterfaceC44262Ktj) this.A00).C9k(motionEvent, nestedScrollView2));
            case 44:
                View view3 = (View) obj;
                ((InterfaceC44629Kzn) this.A00).CS0(view3, AbstractC22360AkL.A06(obj2, view3));
                return C0Es.A00;
            case 45:
                return ((C38595IRm) A03(obj2, this)).A09.invoke(Integer.valueOf(AnonymousClass001.A01(obj)), obj2);
            case 46:
                C24750yX.A0I(obj, obj2);
                function2 = ((C38595IRm) this.A00).A0A;
                return function2.invoke(obj, obj2);
            case 47:
                C24750yX.A0I(obj, obj2);
                return ((C38595IRm) this.A00).A0B.invoke(obj, obj2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C2TT c2ttA0X3 = AbstractC22360AkL.A0X(obj2);
                c2ttA0X3.A19((C4K7) this.A00);
                return new C2K7(new C22450Alq(c2ttA0X3, 3));
            case 49:
                return A04(obj2, this);
        }
    }
}
