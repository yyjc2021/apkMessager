package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HTR extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2107$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HTR(int i, Object obj, Object obj2) {
        super(0);
        this.f2107$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C52292Tj A00(InterfaceC76643fi interfaceC76643fi, C3OZ c3oz) {
        C4E1 c4e1 = c3oz.A05;
        C2EG c2egA01 = c4e1.A01();
        C2EF c2ef = (C2EF) c4e1.A06.getValue();
        C4HZ c4hz = c3oz.A03;
        return new C52292Tj(interfaceC76643fi, c2ef, c3oz.A02, c2egA01, c4hz.AVH(), c4hz.AVI(), null, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:451:0x025a, code lost:
    
        if (r3 == null) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x055d, code lost:
    
        if (r3 == null) goto L539;
     */
    /* JADX WARN: Removed duplicated region for block: B:409:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0221  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Context contextA02;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object obj;
        ZonePolicy zonePolicy;
        String stringExtra;
        C1GB c1gbA2N;
        switch (this.f2107$t) {
            case 0:
                ((Function1) this.A01).invoke(null);
                AbstractC165617oR.A1Z((Function1) this.A00, true);
                return C0Es.A00;
            case 1:
                C479229a c479229a = (C479229a) this.A00;
                String strA08 = AbstractC480029j.A08(c479229a, R.string._name_removed__res_0x7f14000a);
                JV7 jv7 = ((ILJ) this.A01).A00.A0G;
                int iA02 = C41601rw.A02.A02(jv7.A00);
                long jA0A = AbstractC165637oT.A0A(13.0f);
                C41681s6 c41681s6 = c479229a.A06;
                Typeface typefaceA01 = C41966Jsb.A01(jv7.A00, C41922Jrn.A05, c41681s6);
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, strA08, 0);
                c2imA0h.A2z(null);
                c2imA0h.A2o(iA02);
                AbstractC165637oT.A1D(c479229a, c2imA0h, 0, jA0A);
                AbstractC165647oU.A0r(typefaceA01, c479229a, c2imA0h, jA04);
                c2imA0h.A30(null);
                AbstractC165647oU.A18(c2imA0h, false);
                AbstractC22361AkM.A1M(c479229a, c2imA0h, jA04);
                c2imA0h.A2S();
                AbstractC165637oT.A1I(c2imA0h, false);
                return AbstractC165607oQ.A0i(null, c2imA0h);
            case 2:
                C2H4 c2h4 = (C2H4) this.A00;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
                C38488INh c38488INh = (C38488INh) this.A01;
                C41681s6 c41681s62 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                c2h4A0V.A00((C1GB) c38488INh.A05.invoke(C18N.A0p(c38488INh.A03)));
                C1H4 c1h4 = c38488INh.A02;
                if (c1h4 != null) {
                    c2h4A0V.A00(c1h4);
                }
                return C2H5.A0F(c41681s62, c2h4A0V, c29xA00);
            case 3:
                C2H4 c2h42 = (C2H4) this.A00;
                C29Y c29y2 = C29X.A02;
                C29X c29xA002 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
                C38495INo c38495INo = (C38495INo) this.A01;
                C41681s6 c41681s63 = c2h42.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                C29X c29xA003 = C61672qw.A00(AbstractC22361AkM.A0I(C61672qw.A00(null, C0RG.A00, 100.0f, 0)), C0RG.A0C, 0.0f, 1);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                Integer num = c38495INo.A02;
                if (num != null) {
                    int iIntValue = num.intValue();
                    List list = c38495INo.A05;
                    if (iIntValue < list.size()) {
                        c1gbA2N = (C1GB) c38495INo.A07.invoke(list.get(iIntValue));
                    } else {
                        String str = c38495INo.A04;
                        if (str != null) {
                            JV7 jv72 = c38495INo.A00.A0G;
                            int iA00 = JV7.A00(jv72, EnumC41571rt.A20);
                            long jA0A2 = AbstractC165637oT.A0A(15.0f);
                            C41681s6 c41681s65 = c2h4A0V3.A00;
                            Typeface typefaceA00 = C41966Jsb.A00(jv72.A00, C41922Jrn.A05, c41681s65);
                            C29X c29xA0N = AbstractC22362AkN.A0N(null, 8.0d, 0);
                            long jA042 = AbstractC165617oR.A04();
                            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s65, str, 0, iA00);
                            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 0, jA0A2);
                            AbstractC165647oU.A0r(typefaceA00, c2h4A0V3, c2imA0Y, jA042);
                            c2imA0Y.A30(null);
                            AbstractC165647oU.A18(c2imA0Y, false);
                            AbstractC22361AkM.A1M(c2h4A0V3, c2imA0Y, jA042);
                            c2imA0Y.A2Z(0.0f);
                            AbstractC165637oT.A1I(c2imA0Y, false);
                            c2imA0Y.A2y(null);
                            AbstractC49322Fi.A00(c2imA0Y, c29xA0N);
                            c1gbA2N = c2imA0Y.A2N();
                        }
                    }
                    c2h4A0V3.A00(c1gbA2N);
                }
                NG9 ng9 = c38495INo.A00;
                C41681s6 c41681s66 = c2h4A0V3.A00;
                boolean z = c38495INo.A0A;
                long jA06 = AbstractC165617oR.A06();
                C24750yX.A0G(ng9, 0);
                JV7 jv73 = ng9.A0G;
                int i = C01892.fb_ic_chevron_right_outline_24;
                if (z) {
                    i = C01892.fb_ic_chevron_left_outline_24;
                }
                c2h4A0V3.A00(AbstractC41926Jrr.A03(ng9, c41681s66, Integer.valueOf(JV7.A00(jv73, EnumC41571rt.A1x)), null, 90.0f, i, jA06, jA06));
                c2h4A0V2.A00(C2H5.A0X(c41681s64, c2h4A0V3, c29xA003));
                C1H4 c1h42 = c38495INo.A01;
                if (c1h42 != null) {
                    c2h4A0V2.A00(c1h42);
                }
                return C2H5.A0F(c41681s63, c2h4A0V2, c29xA002);
            case 4:
                C38560IQb c38560IQb = (C38560IQb) this.A01;
                if (c38560IQb.A04 && c38560IQb.A01.length() == 0) {
                    AnonymousClass001.A09().post(new KU9(c38560IQb, (C479229a) this.A00));
                }
                return AbstractC165627oS.A0S(2);
            case 5:
                C46831MRw c46831MRw = (C46831MRw) this.A01;
                Intent intent = (Intent) c46831MRw.A01.get();
                boolean z2 = false;
                if (intent != null && intent.getBooleanExtra(AbstractC44809L6o.A00(80), true)) {
                    Intent intent2 = (Intent) c46831MRw.A01.get();
                    if (intent2 == null || (stringExtra = intent2.getStringExtra(ECE.A00(103))) == null) {
                        zonePolicy = ZonePolicy.A03;
                        if (zonePolicy == ZonePolicy.A03) {
                            z2 = true;
                        }
                    } else {
                        ZonePolicy[] zonePolicyArrValues = ZonePolicy.values();
                        int length = zonePolicyArrValues.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            zonePolicy = zonePolicyArrValues[i2];
                            if (C24750yX.areEqual(zonePolicy.name(), stringExtra)) {
                                if (zonePolicy == ZonePolicy.A03) {
                                }
                            }
                        }
                        zonePolicy = ZonePolicy.A03;
                        if (zonePolicy == ZonePolicy.A03) {
                        }
                    }
                }
                if (!z2) {
                    return new C49096NgS();
                }
                NOT not = (NOT) this.A00;
                String str2 = c46831MRw.A00;
                if (str2 == null) {
                    str2 = "";
                }
                return new C49097NgT(not, str2);
            case 6:
                Object obj2 = this.A00;
                obj = obj2;
                if (obj2 == null) {
                    Context context = AbstractC47483Mis.A00;
                    return new C48699NLj(Nh5.A07, (Nh5) this.A01, AbstractC47074Mbs.A00());
                }
                return obj;
            case 7:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null) {
                    Object objInvoke = function0.invoke();
                    obj = objInvoke;
                    break;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
            case 8:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                C24750yX.A0G(anonymousClass473, 0);
                Object objA05 = C1C7.A05(anonymousClass473, 131779);
                C24750yX.A0C(objA05);
                return objA05;
            case 9:
                JKY jky = ((ILS) this.A01).A02;
                InterfaceC09780Mr interfaceC09780Mr = ((J7O) this.A00).A00;
                C24750yX.A0G(interfaceC09780Mr, 0);
                K5G k5g = jky.A00;
                K5G.A00(C41656JlF.A00(k5g.A04, interfaceC09780Mr), k5g);
                return C0Es.A00;
            case 10:
                ((C2JG) this.A01).A03(this.A00);
                return C0Es.A00;
            case 11:
                return Boolean.valueOf(C24750yX.areEqual(AbstractC22352AkD.A0n(this.A00), ((C38460IMf) this.A01).A04));
            case 12:
                return Boolean.valueOf(C24750yX.areEqual(((C03G) this.A00).element, ((C38480IMz) this.A01).A04));
            case 13:
                ((C95214d3) AbstractC165617oR.A0o(this.A00)).A0E(((INJ) this.A01).A04);
                return C0Es.A00;
            case 14:
            case 15:
                ((C8HY) this.A01).A02((A26) this.A00);
                return C0Es.A00;
            case 16:
                ((InterfaceC50452OTi) this.A00).Bvm((FbUserSession) this.A01);
                return C0Es.A00;
            case 17:
                JWR jwr = (JWR) this.A01;
                C24750yX.A0G(this.A00, 0);
                C37876HzS c37876HzSA00 = jwr.A00();
                C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, 0, "editor_native_launch_data_fetch_end");
                C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, 0, (short) 3);
                return C0Es.A00;
            case 18:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 19:
                C38590IRg c38590IRg = (C38590IRg) this.A01;
                C41681s6 c41681s67 = ((C479229a) this.A00).A06;
                int iIntValue2 = c38590IRg.A02.A02.intValue();
                if (iIntValue2 != 0) {
                    contextA02 = c41681s67.A0C;
                    if (iIntValue2 != 1) {
                        C24750yX.A0C(contextA02);
                    } else {
                        C24750yX.A0C(contextA02);
                        contextA02 = AbstractC41929Jru.A01(contextA02);
                    }
                } else {
                    contextA02 = AbstractC41929Jru.A02(C41681s6.A00(c41681s67));
                }
                C24750yX.A0G(contextA02, 0);
                return AbstractC36437HSs.A0e(contextA02);
            case 20:
                C37131Hj2 c37131Hj2 = (C37131Hj2) this.A00;
                c37131Hj2.A05.setColor(0);
                c37131Hj2.A06.setColor(0);
                c37131Hj2.A02 = 0.0f;
                c37131Hj2.A00 = 0.0f;
                c37131Hj2.A04 = 0;
                c37131Hj2.A01 = 0.0f;
                c37131Hj2.A03 = 0;
                C40256J6t c40256J6t = ((C25258BtE) this.A01).A07;
                if (c40256J6t != null) {
                    c40256J6t.A00 = null;
                }
                return C0Es.A00;
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return C38569IQk.A05((C38569IQk) this.A01);
            case 25:
                ((C32081Xy) this.A01).A00++;
                ((Runnable) this.A00).run();
                return C0Es.A00;
            case 26:
                C40837JUo c40837JUo = AbstractC40582JJy.A01;
                AbstractC165607oQ.A1O(((C479229a) this.A00).A06);
                AbstractC40582JJy.A04.getValue();
                throw AnonymousClass001.A0R("getInteractiveForegroundAttrs");
            case 27:
                Map map = (Map) ((K94) this.A00).A00.getValue();
                C3OZ c3oz = (C3OZ) this.A01;
                LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map);
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entry = (Map.Entry) itA12.next();
                    linkedHashMapA10.put(entry.getKey(), A00((InterfaceC76643fi) entry.getValue(), c3oz));
                }
                return new C52792Wy(linkedHashMapA10);
            case 28:
                return C05A.A0E();
            case 29:
                return A00((InterfaceC76643fi) ((K94) this.A00).A01.getValue(), (C3OZ) this.A01);
            case 30:
                return A00(((K94) this.A00).BER(), (C3OZ) this.A01);
            case 31:
                if (!((C24074BZv) this.A01).A00.isEmpty()) {
                    ((C120855mo) this.A00).A02(C0RG.A00, 0, 0);
                }
                return C0Es.A00;
            case 32:
                ((C03G) this.A01).element = ((Function0) this.A00).invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C76933hh c76933hh = ((C43238KbP) AbstractC22352AkD.A0n(this.A01)).A00;
                C0RO c0ro = (C0RO) this.A00;
                C24750yX.A0G(c0ro, 0);
                c76933hh.A00 = c0ro;
                return null;
            case 34:
                C76933hh c76933hh2 = ((C43240KbR) AbstractC22352AkD.A0n(this.A01)).A00;
                C0RO c0ro2 = (C0RO) this.A00;
                C24750yX.A0G(c0ro2, 0);
                c76933hh2.A00 = c0ro2;
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C76933hh c76933hh3 = ((C43241KbS) AbstractC22352AkD.A0n(this.A01)).A00;
                C0RO c0ro3 = (C0RO) this.A00;
                C24750yX.A0G(c0ro3, 0);
                c76933hh3.A00 = c0ro3;
                return null;
            case 36:
                C76933hh c76933hh4 = ((C43242KbT) AbstractC22352AkD.A0n(this.A01)).A00;
                C0RO c0ro4 = (C0RO) this.A00;
                C24750yX.A0G(c0ro4, 0);
                c76933hh4.A00 = c0ro4;
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C45441zC c45441zC = (C45441zC) this.A00;
                C22518Amw c22518Amw = new C22518Amw((Function1) this.A01, 0);
                C24750yX.A0G(c45441zC, 1);
                C38395IJs c38395IJs = new C38395IJs(((Function1) c22518Amw.A00).invoke(c45441zC.A00));
                c45441zC.A01.add(new C42477K9b(0, c38395IJs, c45441zC, c22518Amw));
                return c38395IJs;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((LiveData) this.A00).removeObserver((Observer) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C40889JWs c40889JWs = (C40889JWs) this.A00;
                c40889JWs.A02 = new C22399Akz(this.A01, 0);
                return AbstractC22352AkD.A0K(new C36442HSy(c40889JWs, 10));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((Lifecycle) this.A00).removeObserver((LifecycleObserver) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Lifecycle lifecycle = (Lifecycle) this.A00;
                LifecycleObserver lifecycleObserver = (LifecycleObserver) this.A01;
                lifecycle.addObserver(lifecycleObserver);
                return AbstractC22352AkD.A0K(new HTR(40, lifecycle, lifecycleObserver));
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Object objA0M = ((C479229a) this.A00).A06.A0M(C4N1.class);
                obj = objA0M;
                if (objA0M == null) {
                    C36791HdL c36791HdL = ((C38493INm) this.A01).A04.A03;
                    if (c36791HdL != null) {
                        return c36791HdL.A05;
                    }
                    return null;
                }
                return obj;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Object objA0M2 = ((C479229a) this.A01).A06.A0M(InterfaceC140006gt.class);
                obj = objA0M2;
                if (objA0M2 == null) {
                    C4N1 c4n1 = (C4N1) AbstractC22352AkD.A0n(this.A00);
                    if (c4n1 != null) {
                        return ((C139996gs) C272118f.A01(49371)).A02(c4n1);
                    }
                    return null;
                }
                return obj;
            case 44:
                C36791HdL c36791HdL2 = ((C38493INm) this.A01).A04.A03;
                if (c36791HdL2 != null) {
                    Object obj3 = c36791HdL2.A07;
                    obj = obj3;
                    break;
                }
                AbstractC480329m.A00((C479229a) this.A00);
                return new C36943Hft();
            case 45:
                AnonymousClass050 anonymousClass050 = ((C479229a) this.A00).A06.A03.A01;
                boolean z3 = anonymousClass050.A0O;
                obj = anonymousClass050;
                if (false != z3) {
                    return AnonymousClass050.A00(null, anonymousClass050, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
                }
                return obj;
            case 46:
                long j = ((BtZ) this.A01).A01;
                int iA022 = AnonymousClass001.A1O((j > AbstractC36437HSs.A0P() ? 1 : (j == AbstractC36437HSs.A0P() ? 0 : -1))) ? -1 : AbstractC22356AkH.A02((C479229a) this.A00, j);
                C40133J1x c40133J1x = new C40133J1x();
                c40133J1x.A00 = iA022;
                return c40133J1x;
            case 47:
                TypedArray typedArrayA03 = ((C479229a) this.A00).A06.A03(0, new int[]{android.R.attr.textColorHighlight});
                C24750yX.A0C(typedArrayA03);
                try {
                    int color = typedArrayA03.getColor(0, 0);
                    typedArrayA03.recycle();
                    return Integer.valueOf(color);
                } catch (Throwable th) {
                    typedArrayA03.recycle();
                    throw th;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AnonymousClass050 anonymousClass0502 = ((C479229a) this.A00).A06.A03.A01;
                boolean z4 = ((C22828AsM) this.A01).A06;
                boolean z5 = anonymousClass0502.A0O;
                obj = anonymousClass0502;
                if (z4 != z5) {
                    return AnonymousClass050.A00(null, anonymousClass0502, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, z4, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
                }
                return obj;
            case 49:
                return new IFG(AbstractC22356AkH.A02((C479229a) this.A00, ((C22828AsM) this.A01).A01), 0);
        }
    }
}
