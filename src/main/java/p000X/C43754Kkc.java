package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.errorreporting.field.ReportFieldString;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkc */
/* loaded from: classes8.dex */
public final class C43754Kkc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2570$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43754Kkc(int i, Object obj, Object obj2) {
        super(0);
        this.f2570$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C43754Kkc A00(Object obj, Object obj2, int i) {
        return new C43754Kkc(i, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x046a  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        ShapeDrawable shapeDrawableA0G;
        Paint paint;
        C479229a c479229a;
        EnumC40033Iyx enumC40033Iyx;
        C41780JnQ c41780JnQ;
        Function1 function1;
        Object string;
        ViewModel viewModel;
        C4D0 viewModelScope;
        Object obj;
        int i;
        C2JG c2jg;
        Object obj2;
        int i2;
        String str;
        C141626jv c141626jvA00;
        ClipboardManager clipboardManager;
        Function0 function0;
        boolean zA1a;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        switch (this.f2570$t) {
            case 0:
                return Float.valueOf(AbstractC22358AkJ.A01((C479229a) this.A00, ((IRM) this.A01).A03));
            case 1:
                Function1 function12 = ((INS) this.A01).A03;
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                function12.invoke(c36894Hf4.A01().toString());
                c36894Hf4.A03();
                return C0Es.A00;
            case 2:
                function1 = ((INS) this.A01).A04;
                string = ((C36894Hf4) this.A00).A01().toString();
                function1.invoke(string);
                return C0Es.A00;
            case 3:
                viewModel = (ViewModel) this.A01;
                viewModelScope = ViewModelKt.getViewModelScope(viewModel);
                obj = this.A00;
                i = 14;
                C36564HYr.A00(obj, viewModel, viewModelScope, i);
                return C0Es.A00;
            case 4:
                viewModel = (ViewModel) this.A01;
                viewModelScope = ViewModelKt.getViewModelScope(viewModel);
                obj = this.A00;
                i = 15;
                C36564HYr.A00(obj, viewModel, viewModelScope, i);
                return C0Es.A00;
            case 5:
                ((ImagineVideoViewModel) this.A01).A0N((Function0) this.A00);
                return C0Es.A00;
            case 6:
            case 7:
            case 11:
            case 14:
            case 15:
            case 16:
            case 21:
            default:
                Function0 function02 = (Function0) this.A00;
                if (function02 != null && (objInvoke = function02.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
            case 8:
                ((C36894Hf4) this.A00).A03();
                AbstractC22352AkD.A1R(this.A01);
                return C0Es.A00;
            case 9:
                c2jg = (C2JG) this.A01;
                obj2 = this.A00;
                i2 = 27;
                c2jg.A05(C43986Kod.A00(obj2, i2));
                return C0Es.A00;
            case 10:
                C36894Hf4 c36894Hf42 = (C36894Hf4) this.A00;
                c36894Hf42.A03();
                String strA0r = AbstractC93744aC.A0r(c36894Hf42.A01());
                if (strA0r.length() > 0) {
                    ((IND) this.A01).A04.invoke(strA0r);
                    c36894Hf42.A02();
                }
                return C0Es.A00;
            case 12:
                Fragment fragment = (Fragment) this.A01;
                Fragment fragment2 = fragment.mParentFragment;
                C24750yX.A0K(fragment2, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                C37463HrA c37463HrAA0J = ((C39651Isf) fragment2).A0J();
                Fragment fragment3 = fragment.mParentFragment;
                C24750yX.A0K(fragment3, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                String str2 = ((JTZ) ((C39651Isf) fragment3).A02.getValue()).A03;
                Fragment fragment4 = fragment.mParentFragment;
                C24750yX.A0K(fragment4, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                c37463HrAA0J.A08(str2, ((JTZ) ((C39651Isf) fragment4).A02.getValue()).A04, ((J9Y) this.A00).A00);
                return C0Es.A00;
            case 13:
                C38511IOe c38511IOe = (C38511IOe) this.A01;
                long j = C38511IOe.A02;
                c38511IOe.A01.invoke(this.A00, c38511IOe.A00);
                return C0Es.A00;
            case 17:
                c2jg = (C2JG) this.A01;
                obj2 = this.A00;
                i2 = 37;
                c2jg.A05(C43986Kod.A00(obj2, i2));
                return C0Es.A00;
            case 18:
                C36894Hf4 c36894Hf43 = (C36894Hf4) this.A00;
                c36894Hf43.A03();
                String strA0r2 = AbstractC93744aC.A0r(c36894Hf43.A01());
                IRR irr = (IRR) this.A01;
                long j2 = IRR.A05;
                function1 = irr.A03;
                string = new C39587Ird(EnumC40032Iyw.A2R, EnumC40033Iyx.A02, C0RG.A1G, strA0r2, strA0r2);
                function1.invoke(string);
                return C0Es.A00;
            case 19:
                IRR irr2 = (IRR) this.A01;
                long j3 = IRR.A05;
                Function1 function13 = irr2.A03;
                C39585Irb c39585Irb = (C39585Irb) this.A00;
                function13.invoke(c39585Irb);
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = irr2.A01;
                str = c39585Irb.A00;
                C24750yX.A0G(str, 0);
                c141626jvA00 = AbstractC41826JoJ.A00(deterministicThreadAIViewModel.A02.A01);
                c141626jvA00.A04(EnumC40018Iyh.A09, "101");
                c141626jvA00.A04(EnumC40018Iyh.A05, str);
                c141626jvA00.A03();
                return C0Es.A00;
            case 20:
                IRR irr3 = (IRR) this.A01;
                long j4 = IRR.A05;
                DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = irr3.A01;
                str = ((C39585Irb) this.A00).A00;
                C24750yX.A0G(str, 0);
                c141626jvA00 = AbstractC41826JoJ.A02(deterministicThreadAIViewModel2.A02.A01, true);
                c141626jvA00.A04(EnumC40018Iyh.A09, "101");
                c141626jvA00.A04(EnumC40018Iyh.A05, str);
                c141626jvA00.A03();
                return C0Es.A00;
            case 22:
                C37462Hr8 c37462Hr8 = ((IKL) this.A01).A00;
                MetaAIPsiConversationModel metaAIPsiConversationModel = (MetaAIPsiConversationModel) this.A00;
                C24750yX.A0G(metaAIPsiConversationModel, 0);
                String str3 = ((MetaAIPsiQueryModel) c37462Hr8.A02.getValue()).A00;
                if (str3 == null) {
                    str3 = "";
                }
                C39591Irh c39591Irh = new C39591Irh();
                c39591Irh.A01 = str3;
                c39591Irh.A00 = metaAIPsiConversationModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C37462Hr8.A00(c39591Irh, c37462Hr8);
                return C0Es.A00;
            case 23:
                C479229a c479229a2 = (C479229a) this.A00;
                IL7 il7 = (IL7) this.A01;
                C41681s6 c41681s6 = c479229a2.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                Function0 function03 = il7.A01;
                c2h4A0V.A00(function03 != null ? (C1GB) function03.invoke() : null);
                return AbstractC165617oR.A0H((C1GB) il7.A00.invoke(), c41681s6, c2h4A0V);
            case 24:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function1 = (Function1) this.A01;
                string = this.A00;
                function1.invoke(string);
                return C0Es.A00;
            case 25:
            case 26:
                function1 = ((C41778JnO) this.A00).A0A;
                string = ((IOZ) this.A01).A01;
                function1.invoke(string);
                return C0Es.A00;
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C479229a c479229a3 = (C479229a) this.A01;
                EnumC40032Iyw enumC40032Iyw = (EnumC40032Iyw) this.A00;
                C24750yX.A0I(c479229a3, enumC40032Iyw);
                return AbstractC42038JuL.A09(c479229a3, enumC40032Iyw, null, null);
            case 28:
                ((C38454ILz) this.A01).A00.A00.A02((Drawable) this.A00);
                return C43742KkQ.A00(9);
            case 29:
                AbstractC22352AkD.A1R(this.A00);
                ((KP3) this.A01).A04 = null;
                return C0Es.A00;
            case 30:
                KP3 kp3 = (KP3) this.A01;
                kp3.A00.A05((Function1) this.A00);
                kp3.A03.A0U();
                return C0Es.A00;
            case 31:
                function0 = ((C41781JnR) this.A00).A09;
                if (function0 == null) {
                    KP3.A01((KP3) this.A01, null);
                    zA1a = true;
                    return Boolean.valueOf(zA1a);
                }
                zA1a = AbstractC165627oS.A1a(function0);
                return Boolean.valueOf(zA1a);
            case 32:
                Function1 function14 = ((C42777KKy) this.A00).A03;
                Object obj3 = this.A01;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.meta.foa.cds.bottomsheet.FoaGenericContainer");
                return function14.invoke(obj3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((C41781JnR) this.A00).A09;
                if (function0 == null) {
                    KP3 kp32 = ((C41969Jsg) this.A01).A03;
                    if (kp32 != null) {
                        KP3.A01(kp32, null);
                    }
                    zA1a = true;
                    return Boolean.valueOf(zA1a);
                }
                zA1a = AbstractC165627oS.A1a(function0);
                return Boolean.valueOf(zA1a);
            case 34:
                shapeDrawableA0G = AbstractC22358AkJ.A0G();
                paint = shapeDrawableA0G.getPaint();
                c479229a = (C479229a) this.A00;
                enumC40033Iyx = EnumC40033Iyx.A31;
                IPL ipl = (IPL) this.A01;
                Integer num = IPL.A06;
                c41780JnQ = ipl.A00;
                paint.setColor(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, c41780JnQ == null ? c41780JnQ.A04 : null));
                return shapeDrawableA0G;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                shapeDrawableA0G = AbstractC22358AkJ.A0G();
                paint = shapeDrawableA0G.getPaint();
                c479229a = (C479229a) this.A00;
                enumC40033Iyx = EnumC40033Iyx.A31;
                IPM ipm = (IPM) this.A01;
                Integer num2 = IPM.A06;
                c41780JnQ = ipm.A00;
                paint.setColor(AbstractC42038JuL.A03(c479229a, enumC40033Iyx, c41780JnQ == null ? c41780JnQ.A04 : null));
                return shapeDrawableA0G;
            case 36:
                C479229a c479229a4 = (C479229a) this.A00;
                EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A1m;
                EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2I;
                Drawable drawableA0A = AbstractC42038JuL.A0A(c479229a4, enumC40032Iyw2, enumC40033Iyx2);
                IPM ipm2 = (IPM) this.A01;
                Integer num3 = IPM.A06;
                C41780JnQ c41780JnQ2 = ipm2.A00;
                drawableA0A.setTint(AbstractC42038JuL.A03(c479229a4, enumC40033Iyx2, c41780JnQ2 != null ? c41780JnQ2.A04 : null));
                return drawableA0A;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C38504INx c38504INx = (C38504INx) this.A01;
                C479229a c479229a5 = (C479229a) this.A00;
                int iA03 = AbstractC42038JuL.A03(c479229a5, c38504INx.A0B ? EnumC40033Iyx.A3I : EnumC40033Iyx.A0H, null);
                int iA00 = (int) AbstractC42038JuL.A00(c479229a5, EnumC40024Iyo.A0N);
                GradientDrawable gradientDrawableA0Q = AbstractC36438HSt.A0Q();
                gradientDrawableA0Q.setColor(iA03);
                gradientDrawableA0Q.setCornerRadius(AbstractC165637oT.A05(c479229a5, iA00));
                return gradientDrawableA0Q;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                IRQ irq = (IRQ) this.A01;
                if (!irq.A0F) {
                    return null;
                }
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC42311tU.A00();
                if (AnonymousClass001.A01(c1075453g.A00) <= 0) {
                    return null;
                }
                Function1 function15 = irq.A0C;
                AbstractC42311tU.A00();
                function15.invoke(c1075453g.A00);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC42311tU.A00();
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                IRQ irq2 = (IRQ) this.A01;
                C479229a c479229a6 = (C479229a) this.A00;
                String strA08 = AbstractC480029j.A08(c479229a6, 2132031735);
                SpannableString spannableStringValueOf = SpannableString.valueOf(strA08);
                spannableStringValueOf.setSpan(new C37195HkD(c479229a6, irq2), 0, strA08.length(), 34);
                return SpannableString.valueOf(new SpannableStringBuilder().append((CharSequence) AbstractC480029j.A08(c479229a6, 2132026776)).append((CharSequence) " ").append((CharSequence) spannableStringValueOf));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return AnonymousClass016.A01(A00(this.A00, this.A01, 42));
            case 44:
                ((View) this.A01).setKeepScreenOn(false);
                ((JPF) this.A00).A00 = null;
                return C0Es.A00;
            case 45:
                Context context = ((C479229a) this.A00).A06.A0C;
                INU inu = (INU) this.A01;
                return new C39595Irl(context, inu, inu.A06).A00();
            case 46:
                C141626jv c141626jvA002 = AbstractC41826JoJ.A00(IRO.A07);
                AbstractC41143Jcs.A01(c141626jvA002, "copy");
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                AbstractC41144Jct.A00(interfaceC881248q, c141626jvA002);
                c141626jvA002.A03();
                Object systemService = interfaceC881248q.AgU().A0C.getSystemService("clipboard");
                if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("code text", ((IRO) this.A01).A02.A00));
                }
                AbstractC189058vW abstractC189058vW = ((IRO) this.A01).A01;
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(0, 60, "rich_response_code_copy");
                }
                return C0Es.A00;
            case 47:
                C141626jv c141626jvA003 = AbstractC41826JoJ.A00(IRO.A07);
                AbstractC41143Jcs.A01(c141626jvA003, "see_more");
                C479229a c479229a7 = (C479229a) this.A00;
                AbstractC41144Jct.A00(c479229a7, c141626jvA003);
                c141626jvA003.A03();
                IRO iro = (IRO) this.A01;
                AbstractC189058vW abstractC189058vW2 = iro.A01;
                if (abstractC189058vW2 != null) {
                    abstractC189058vW2.A00(0, 60, "rich_response_code_open_cta");
                }
                JV0 jv0 = C39657Isl.A02;
                Context contextA00 = C41681s6.A00(c479229a7.A06);
                AnonymousClass473 anonymousClass473 = iro.A00;
                KOQ koq = iro.A02;
                boolean zA0E = AbstractC42038JuL.A0E(c479229a7, EnumC40025Iyp.A0O);
                C18P.A1I(anonymousClass473, koq);
                JAD jad = new JAD();
                jad.A00 = anonymousClass473;
                jad.A02 = koq;
                jad.A01 = abstractC189058vW2;
                jad.A03 = zA0E;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jv0.A00(contextA00, jad);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C141626jv c141626jvA004 = AbstractC41826JoJ.A00(C38576IQs.A05);
                AbstractC41143Jcs.A01(c141626jvA004, "map");
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A00;
                AbstractC41144Jct.A00(interfaceC881248q2, c141626jvA004);
                c141626jvA004.A03();
                C38576IQs.A05(interfaceC881248q2.AgU(), (C38576IQs) this.A01);
                return C0Es.A00;
            case 49:
                Context context2 = ((C479229a) this.A00).A06.A0C;
                IQC iqc = (IQC) this.A01;
                return new C39597Irn(context2, iqc, iqc.A07).A00();
        }
    }
}
