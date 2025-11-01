package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HUP extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2123$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HUP(int i, Object obj, Object obj2) {
        super(0);
        this.f2123$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static HUP A00(Object obj, Object obj2, int i) {
        return new HUP(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final AbstractC40091J0f A01() {
        C39391IoH c39391IoH;
        if (((EnumC39726Itv) this.A00).ordinal() != 0) {
            throw C18N.A16();
        }
        C479229a c479229a = (C479229a) this.A01;
        InterfaceC44222Kt4 interfaceC44222Kt4A03 = AbstractC41986JtH.A03(c479229a);
        Integer num = C0RG.A0F;
        C24750yX.A0I(interfaceC44222Kt4A03, num);
        int iAIi = S27.A00(AbstractC41928Jrt.A03(interfaceC44222Kt4A03)).AIi(num);
        Integer num2 = C0RG.A00;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC44222Kt4A03, num2);
        if (S27.A00(AbstractC41928Jrt.A03(interfaceC44222Kt4A03)).AUt(num2)) {
            long jA05 = AbstractC22352AkD.A05(iAIi);
            float fA01 = AbstractC22358AkJ.A01(c479229a, jA05);
            float fA012 = AbstractC22358AkJ.A01(c479229a, jA05);
            int iA01 = AbstractC41928Jrt.A01(S2E.A2F, interfaceC44222Kt4A03);
            int iA012 = AbstractC41928Jrt.A01(S2E.A0c, interfaceC44222Kt4A03);
            C39392IoI c39392IoI = new C39392IoI();
            c39392IoI.A00 = fA01;
            c39392IoI.A01 = fA012;
            c39392IoI.A03 = iA01;
            c39392IoI.A02 = iA012;
            c39391IoH = c39392IoI;
        } else {
            Integer num3 = C0RG.A03;
            C24750yX.A0G(interfaceC44222Kt4A03, 0);
            C36995Hgk c36995HgkACB = AbstractC41928Jrt.A02(interfaceC44222Kt4A03, num3, zA0Q ? 1 : 0).ACB(num3);
            float fA05 = AbstractC165637oT.A05(c479229a, iAIi);
            int iA013 = AbstractC41928Jrt.A01((S2E) c36995HgkACB.A01, interfaceC44222Kt4A03);
            float fA052 = AbstractC165637oT.A05(c479229a, c36995HgkACB.A00);
            C39391IoH c39391IoH2 = new C39391IoH();
            c39391IoH2.A01 = fA05;
            c39391IoH2.A02 = iA013;
            c39391IoH2.A00 = fA052;
            c39391IoH = c39391IoH2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39391IoH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        C41870Jqq c41870Jqq;
        String str;
        C2H4 c2h4;
        Object objA0M;
        C41968Jsf c41968Jsf;
        Context contextA00;
        JA9 ja9;
        C43748KkW c43748KkWA00;
        int i;
        INM inm;
        Function0 function0;
        L00 l00;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f2123$t) {
            case 0:
                Context context = ((C479229a) this.A00).A06.A0C;
                Drawable drawable = context.getDrawable(((C38520IOn) this.A01).A00);
                Object objInvoke = null;
                if (drawable != null) {
                    Resources resourcesA0F = C18N.A0F(context);
                    C53V c53vA00 = C53U.A00(AbstractC165637oT.A05(r5, r1.A02.cornerRadiusDp));
                    Drawable drawableA00 = C112685Pw.A00(resourcesA0F, drawable);
                    C112685Pw.A02(drawableA00, null, c53vA00);
                    return drawableA00;
                }
                return objInvoke;
            case 1:
                HVG hvg = new HVG(((C38520IOn) this.A01).A01);
                hvg.D3p(AbstractC165637oT.A05((C479229a) this.A00, r1.A02.cornerRadiusDp));
                hvg.A04(C0RG.A01);
                return hvg;
            case 2:
                IQE iqe = (IQE) this.A01;
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                MigColorScheme migColorScheme = iqe.A05;
                C24750yX.A0C(c41681s6.A0E);
                C62O c62oA0j = AbstractC36438HSt.A0j();
                c62oA0j.setShape(0);
                c62oA0j.setCornerRadius(r2.A01(18.0f));
                c62oA0j.setColor(migColorScheme.BCJ());
                return c62oA0j;
            case 3:
                String string = AbstractC165607oQ.A09(((C479229a) this.A00).A06).getString(2132018500);
                C29T c29t = C29T.A05;
                C29V c29v = C29V.A09;
                IQE iqe2 = (IQE) this.A01;
                long j = IQE.A08;
                MigColorScheme migColorScheme2 = iqe2.A05;
                C29Y c29y = C29X.A02;
                return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0T(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1)), AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC22352AkD.A05(EnumC45451zD.A07.A00())), 1), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme2, null, string, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
            case 4:
                return Integer.valueOf(((C24658BjL) this.A01).A01 == -1 ? AbstractC1732086v.A01(AbstractC22353AkE.A0A(this.A00)) : 0);
            case 5:
                Object objA05 = C273318u.A05((Context) this.A00, 114849);
                C58915Tev c58915Tev = (C58915Tev) this.A01;
                C30288EGs c30288EGs = (C30288EGs) objA05;
                c30288EGs.A07 = c58915Tev;
                c30288EGs.A08 = c58915Tev;
                c30288EGs.A0F = true;
                c30288EGs.A09 = EnumC30325EIh.HORIZONTAL;
                return c30288EGs;
            case 6:
                C6IC c6ic = ((C8uC) this.A01).A04;
                if (c6ic != null) {
                    c6ic.A0B((AbstractC1521779z) this.A00);
                }
                return C0Es.A00;
            case 7:
                C8uC c8uC = (C8uC) this.A01;
                C6IC c6ic2 = c8uC.A04;
                if (c6ic2 != null) {
                    c6ic2.Cm7((AbstractC1521779z) this.A00);
                }
                return AbstractC22352AkD.A0K(A00(this.A00, c8uC, 6));
            case 8:
                return new HUT((C2JG) this.A00, (C8uC) this.A01);
            case 9:
                C9NT c9nt = (C9NT) this.A01;
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                C62O c62oA0j2 = AbstractC36438HSt.A0j();
                c62oA0j2.setColor(((AO0) c9nt.A05).A00.AbH());
                c62oA0j2.setCornerRadius(contextA09.getResources().getDimension(C01882._name_removed__res_0x7f190014));
                return c62oA0j2;
            case 10:
            case 11:
                AbstractC22352AkD.A1R(this.A00);
                synchronized (((C40744JQn) this.A01).A01) {
                }
                return C0Es.A00;
            case 12:
                if (((C36645Hau) this.A01).A01 != null) {
                    ((C479229a) this.A00).AgU().A0M(AbstractC40089J0d.class);
                }
                return C0Es.A00;
            case 13:
                HYK hyk = (HYK) this.A01;
                C41681s6 c41681s62 = ((C479229a) this.A00).A06;
                Object objA0M2 = c41681s62.A0M(ContextChain.class);
                SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
                SparseArray sparseArray = hyk.A00;
                Boolean boolA0g = C18N.A0g();
                if (sparseArray != null) {
                    int size = sparseArray.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        sparseArrayA0f.put(sparseArray.keyAt(i2), sparseArray.valueAt(i2));
                    }
                }
                if (!hyk.A04) {
                    sparseArrayA0f.put(R.id._name_removed__res_0x7f0b023a, boolA0g);
                }
                C41761sE c41761sE = c41681s62.A03;
                if (!c41761sE.A01.A0O) {
                    sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0241, boolA0g);
                }
                if (objA0M2 != null) {
                    sparseArrayA0f.put(R.id._name_removed__res_0x7f0b023b, objA0M2);
                }
                sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0246, c41761sE);
                HYD hyd = hyk.A01;
                HYP hyp = new HYP(hyd, C36704Hbr.A00);
                InterfaceC44480KxM interfaceC44480KxM = hyk.A02;
                sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0244, boolA0g);
                if (sparseArray != null) {
                    Object obj = sparseArray.get(R.id._name_removed__res_0x7f0b024a);
                    if ((obj instanceof L00) && (l00 = (L00) obj) != null) {
                        int andIncrement = AbstractC36715Hc3.A01.getAndIncrement();
                        l00.ASO(5, andIncrement);
                        l00.ASH(5, andIncrement, "instance", andIncrement);
                    }
                }
                sparseArrayA0f.put(R.id._name_removed__res_0x7f0b024b, new HYI());
                return HYL.A02(c41681s62.A0C, sparseArrayA0f, hyp, interfaceC44480KxM, hyd.A03);
            case 14:
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A01;
                EnumC39901Iwk enumC39901Iwk = (EnumC39901Iwk) this.A00;
                MDCoreDeltaHandlingOrchestrator.A03(mDCoreDeltaHandlingOrchestrator, enumC39901Iwk.value, C36646Hav.A00(mDCoreDeltaHandlingOrchestrator, enumC39901Iwk, 6), C43852KmO.A00, true);
                return C0Es.A00;
            case 15:
                AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) this.A01;
                JP3 jp3 = anchoredDraggableState.A09;
                Object obj2 = this.A00;
                float fA01 = AnchoredDraggableState.A01(anchoredDraggableState).A01(obj2);
                if (!Float.isNaN(fA01)) {
                    AnchoredDraggableState anchoredDraggableState2 = jp3.A00;
                    anchoredDraggableState2.A02.Cz8(fA01);
                    anchoredDraggableState2.A01.Cz8(0.0f);
                    anchoredDraggableState.A05.D60(null);
                }
                anchoredDraggableState.A04.D60(obj2);
                return C0Es.A00;
            case 16:
                JYC jyc = (JYC) this.A01;
                if (AbstractC165627oS.A1Z(EnumC39778Iul.A04, jyc.A03.A0D)) {
                    AbstractC22363AkO.A1Z(jyc, (C4D0) this.A00, 38);
                }
                return AnonymousClass001.A0K();
            case 17:
                return ((Function1) this.A00).invoke(this.A01);
            case 18:
                return new IOT((C1GB) this.A01, (C1GB) AbstractC22353AkE.A0t(this.A00));
            case 19:
                return new JYY(A01());
            case 20:
                return ((JPE) this.A01).A00;
            case 21:
                return Boolean.valueOf(IRL.A06((IRL) this.A01));
            case 22:
                return Boolean.valueOf(IRL.A07((IRL) this.A01));
            case 23:
                return new C42757KKe((C2JG) this.A00, ((IRL) this.A01).A02);
            case 24:
                return new JSS((Context) this.A00, new C36857HeS(this.A01, 3));
            case 25:
                ((C2JG) this.A00).A02();
                JSS jss = (JSS) this.A01;
                jss.A01.post(new KQZ(jss));
                return C0Es.A00;
            case 26:
                C41870Jqq.A01("deduped_common_profiles");
                return AbstractC41131Jcg.A00(((IK9) this.A01).A00.A03);
            case 27:
                Context context2 = (Context) this.A01;
                C41968Jsf c41968Jsf2 = (C41968Jsf) this.A00;
                c41968Jsf2.A04(context2, "NATIVE_LOGIN_FORM", null, null, A00(c41968Jsf2, context2, 27));
                return C0Es.A00;
            case 28:
                ((C38481INa) this.A01).A03.invoke();
                ((C2JG) this.A00).A05(C43855KmR.A00);
                return C0Es.A00;
            case 29:
                AbstractC22352AkD.A1T(this.A01);
                ((C2JG) this.A00).A02();
                return C0Es.A00;
            case 30:
                return AbstractC22352AkD.A0V(JGM.A00((C42776KKx) this.A00), AbstractC93754aD.A1b(C40301J8w.class, this.A01), null);
            case 31:
                Activity activityA00 = C41968Jsf.A00((Context) this.A00);
                if (!(activityA00 instanceof FragmentActivity)) {
                    return null;
                }
                activityA00.finish();
                return null;
            case 32:
                C479229a c479229a = (C479229a) this.A00;
                Object objA0M3 = c479229a.A06.A0M(C41870Jqq.class);
                if (objA0M3 == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC41129Jce.A01(c479229a, (C41870Jqq) objA0M3);
                function0 = ((IP6) this.A01).A02;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C479229a c479229a2 = (C479229a) this.A00;
                Object objA0M4 = c479229a2.A06.A0M(C41968Jsf.class);
                if (objA0M4 == null) {
                    throw AnonymousClass001.A0O();
                }
                Context contextA002 = AbstractC480329m.A00(c479229a2);
                IP6 ip6 = (IP6) this.A01;
                ((C41968Jsf) objA0M4).A03(contextA002, ip6.A00, null, A00(c479229a2, ip6, 32));
                function0 = ip6.A01;
                function0.invoke();
                return C0Es.A00;
            case 34:
                c2h4 = (C2H4) this.A00;
                C41681s6 c41681s63 = c2h4.A00;
                objA0M = c41681s63.A0M(C41870Jqq.class);
                if (objA0M == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C41870Jqq.A01("aymh_single_profile_login_clicked");
                IMK imk = (IMK) this.A01;
                imk.A03.invoke();
                Object objA0M5 = c41681s63.A0M(C41968Jsf.class);
                if (objA0M5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c41968Jsf = (C41968Jsf) objA0M5;
                contextA00 = AbstractC480329m.A00(c2h4);
                ja9 = imk.A01;
                c43748KkWA00 = C43748KkW.A00(imk, 19);
                i = 38;
                inm = imk;
                c41968Jsf.A03(contextA00, ja9, c43748KkWA00, new HU8(i, objA0M, c2h4, inm));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c2h4 = (C2H4) this.A00;
                C41681s6 c41681s64 = c2h4.A00;
                objA0M = c41681s64.A0M(C41870Jqq.class);
                if (objA0M == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                INM inm2 = (INM) this.A01;
                inm2.A03.invoke();
                AbstractC41131Jcg.A01(AbstractC480329m.A00(c2h4));
                Object objA0M6 = c41681s64.A0M(C41968Jsf.class);
                if (objA0M6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c41968Jsf = (C41968Jsf) objA0M6;
                contextA00 = AbstractC480329m.A00(c2h4);
                ja9 = inm2.A01;
                c43748KkWA00 = C43748KkW.A00(inm2, 20);
                i = 39;
                inm = inm2;
                c41968Jsf.A03(contextA00, ja9, c43748KkWA00, new HU8(i, objA0M, c2h4, inm));
                return C0Es.A00;
            case 36:
                ((IML) this.A01).A02.invoke(EnumC39779Ium.A04);
                c41870Jqq = (C41870Jqq) this.A00;
                str = "login_contactpoint_focus";
                c41870Jqq.A02(str, "", C05A.A0E());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((IML) this.A01).A02.invoke(EnumC39779Ium.A03);
                c41870Jqq = (C41870Jqq) this.A00;
                str = "login_password_focus";
                c41870Jqq.A02(str, "", C05A.A0E());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C52886Pv8) this.A00).A02();
                ((ViewGroup) this.A01).removeAllViews();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                D2H d2h = D2H.A00;
                C24750yX.A0C(d2h);
                return new ViewOnAttachStateChangeListenerC54165QxU(contextA0A, d2h);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C2JG c2jg = (C2JG) this.A00;
                boolean zA1Y = AbstractC165627oS.A1Y(c2jg);
                C38414IKl c38414IKl = (C38414IKl) this.A01;
                if (!zA1Y) {
                    return c38414IKl.A00;
                }
                IF8 if8 = c38414IKl.A00;
                KFZ kfz = new KFZ(c2jg, c38414IKl);
                C38284IEt c38284IEt = if8.A06;
                String str2 = if8.A08;
                String str3 = if8.A09;
                String str4 = if8.A0A;
                String str5 = if8.A07;
                boolean z = if8.A0E;
                boolean z2 = if8.A0D;
                EnumC25903CJb enumC25903CJb = if8.A05;
                int i3 = if8.A02;
                int i4 = if8.A01;
                int i5 = if8.A00;
                Function1 function1 = if8.A0C;
                Uri uri = if8.A03;
                Function1 function12 = if8.A0B;
                C18O.A1P(str2, 1, enumC25903CJb);
                return new IF8(uri, kfz, enumC25903CJb, c38284IEt, str2, str3, str4, str5, function1, function12, i3, i4, i5, z, z2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return C18N.A0g();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C38533IPa(C29X.A02, null, new C41766JnB(false, true, false, false, false, false), (List) this.A00, AbstractC36435HSq.A1L(this.A01, 3));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 46:
            case 47:
            default:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 44:
                C37464HrD c37464HrD = ((IKB) this.A01).A00;
                String str6 = ((JAL) this.A00).A01;
                if (str6 == null) {
                    str6 = "";
                }
                c37464HrD.A02.A00(C39435Ioz.A00);
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C22550AnU(c37464HrD, str6, null, 48), AbstractC36435HSq.A1O(c37464HrD), 2);
                return C0Es.A00;
            case 45:
                C37464HrD c37464HrD2 = ((IKB) this.A01).A00;
                Object obj3 = this.A00;
                C24750yX.A0G(obj3, 0);
                c37464HrD2.A02.A00(C39435Ioz.A00);
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C36497HVq(obj3, c37464HrD2, (InterfaceC09350Kg) null, 25), AbstractC36435HSq.A1O(c37464HrD2), 2);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                DAK dak = (DAK) this.A01;
                Object obj4 = this.A00;
                D5U d5u = dak.A00;
                dak.A00 = D5U.A00(null, d5u.A01, AbstractC061104s.A01(obj4, d5u.A02), d5u.A03);
                dak.A01 = null;
                dak.A04.removeCallbacks(dak.A07);
                if (dak.A02) {
                    DAK.A01(dak);
                }
                return C0Es.A00;
            case 49:
                return new C27550CxI((Context) this.A00, (AnonymousClass473) this.A01);
        }
    }
}
