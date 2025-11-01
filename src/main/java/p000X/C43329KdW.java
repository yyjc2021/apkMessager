package p000X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIAskMetaAiViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.PromptSheetAIViewModel;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.voicecard.nux.impl.p131fb.fragment.FbMetaAIVoiceNuxFragment;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.KdW */
/* loaded from: classes8.dex */
public final class C43329KdW extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2519$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43329KdW(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2519$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C43329KdW c43329KdW) {
        C0AX.A01(obj);
        return c43329KdW.A01;
    }

    public static Object A01(Object obj, C43329KdW c43329KdW, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C43261Kbq c43261Kbq = new C43261Kbq(obj, i);
        c43329KdW.A00 = 1;
        return interfaceC12090Wz.collect(c43261Kbq, c43329KdW);
    }

    public static void A02(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C43329KdW(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        switch (this.f2519$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                break;
            case 1:
                obj2 = this.A01;
                i = 1;
                break;
            case 2:
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = null;
                i = 8;
                break;
            case 9:
                obj2 = null;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                i = 14;
                break;
            case 15:
                obj2 = this.A01;
                i = 15;
                break;
            case 16:
                obj2 = this.A01;
                i = 16;
                break;
            case 17:
                obj2 = null;
                i = 17;
                break;
            case 18:
                obj2 = null;
                i = 18;
                break;
            case 19:
                obj2 = null;
                i = 19;
                break;
            case 20:
                obj2 = this.A01;
                i = 20;
                break;
            case 21:
                obj2 = this.A01;
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i = 22;
                break;
            case 23:
                obj2 = this.A01;
                i = 23;
                break;
            case 24:
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj2 = this.A01;
                i = 25;
                break;
            case 26:
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj2 = this.A01;
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i = 28;
                break;
            case 29:
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj2 = this.A01;
                i = 30;
                break;
            case 31:
                obj2 = this.A01;
                i = 31;
                break;
            case 32:
                obj2 = this.A01;
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A01;
                i = 33;
                break;
            case 34:
                obj2 = this.A01;
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                i = 35;
                break;
            case 36:
                obj2 = this.A01;
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A01;
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A01;
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A01;
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A01;
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A01;
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A01;
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                i = 43;
                break;
            case 44:
                obj2 = this.A01;
                i = 44;
                break;
            case 45:
                obj2 = this.A01;
                i = 45;
                break;
            case 46:
                obj2 = this.A01;
                i = 46;
                break;
            case 47:
                obj2 = this.A01;
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A01;
                i = 48;
                break;
            default:
                obj2 = this.A01;
                i = 49;
                break;
        }
        return new C43329KdW(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43329KdW) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:668:0x0579 A[PHI: r1
      0x0579: PHI (r1v30 X.0AY) = (r1v31 X.0AY), (r1v32 X.0AY) binds: [B:663:0x055d, B:667:0x0576] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:671:0x0594 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        Object objA00;
        int i;
        Fragment fragment;
        Lifecycle lifecycleA0R;
        Lifecycle.State state;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        QuickPerformanceLogger quickPerformanceLogger;
        Object value;
        C41755Jn0 c41755Jn0;
        C42023Ju0 c42023Ju0A0J;
        AbstractC39424Ioo abstractC39424Ioo;
        Object objA03 = obj;
        switch (this.f2519$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C39651Isf c39651Isf = (C39651Isf) A00(objA03, this);
                    if (A01(c39651Isf, this, c39651Isf.A0J().A07, 13) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 1:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                i = 1;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 0;
                C43329KdW c43329KdW = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC39424Ioo abstractC39424Ioo2 = (AbstractC39424Ioo) A00(objA03, this);
                c42023Ju0A0J = C42023Ju0.A00(null, null, AbstractC36435HSq.A1E(abstractC39424Ioo2.A02), null, null, null, C24750yX.A07(C41775JnL.A00(null, abstractC39424Ioo2.requireContext().getString(2132026387), C0RG.A01, C18N.A0t(abstractC39424Ioo2.requireContext(), 2132026387), C36628Had.A00(abstractC39424Ioo2, 44))), 16777087, 0L, false, false, false, false);
                abstractC39424Ioo = abstractC39424Ioo2;
                abstractC39424Ioo.A0G(c42023Ju0A0J);
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                i = 1;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i2 = 2;
                C43329KdW c43329KdW2 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C39650Ise c39650Ise = (C39650Ise) A00(objA03, this);
                c42023Ju0A0J = c39650Ise.A0J();
                abstractC39424Ioo = c39650Ise;
                abstractC39424Ioo.A0G(c42023Ju0A0J);
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                i = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i2 = 4;
                C43329KdW c43329KdW22 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW22, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                C0AY c0ay3 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C39650Ise c39650Ise2 = (C39650Ise) A00(objA03, this);
                    C37463HrA c37463HrA = c39650Ise2.A00;
                    if (c37463HrA == null) {
                        C24750yX.A0O("feedbackViewModel");
                        throw C0RU.createAndThrow();
                    }
                    if (A01(c39650Ise2, this, c37463HrA.A07, 15) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 7:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                i = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 6;
                C43329KdW c43329KdW222 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                throw AbstractC36436HSr.A0o();
            case 9:
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA03);
                    throw AnonymousClass001.A0R("getLifecycleOwner");
                }
                if (i9 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                DeterministicThreadAIAskMetaAiViewModel deterministicThreadAIAskMetaAiViewModel = (DeterministicThreadAIAskMetaAiViewModel) A00(objA03, this);
                this.A00 = 1;
                objA00 = DeterministicThreadAIAskMetaAiViewModel.A00(deterministicThreadAIAskMetaAiViewModel, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) A00(objA03, this);
                this.A00 = 1;
                objA00 = DeterministicThreadAIViewModel.A01(deterministicThreadAIViewModel, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                DeterministicThreadAIViewModel deterministicThreadAIViewModel2 = (DeterministicThreadAIViewModel) A00(objA03, this);
                C0WC c0wc = deterministicThreadAIViewModel2.A05;
                do {
                    value = c0wc.getValue();
                    c41755Jn0 = (C41755Jn0) value;
                } while (!c0wc.AH4(value, C41755Jn0.A00(new C39584Ira(new C41765JnA(null, null, null, null, null, null)), c41755Jn0.A01, c41755Jn0.A02, false)));
                this.A00 = 1;
                objA00 = DeterministicThreadAIViewModel.A01(deterministicThreadAIViewModel2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                PromptSheetAIViewModel promptSheetAIViewModel = (PromptSheetAIViewModel) A00(objA03, this);
                this.A00 = 1;
                objA00 = PromptSheetAIViewModel.A00(promptSheetAIViewModel, promptSheetAIViewModel, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    PromptSheetAIViewModel promptSheetAIViewModel2 = (PromptSheetAIViewModel) A00(objA03, this);
                    this.A00 = 1;
                    C40203J4r c40203J4r = promptSheetAIViewModel2.A03;
                    if (!c40203J4r.A02.get() && (quickPerformanceLogger = c40203J4r.A00) != null) {
                        quickPerformanceLogger.markerPoint(325717184, "loading");
                    }
                    Object objEmit = promptSheetAIViewModel2.A06.emit(C39582IrY.A00, this);
                    if (objEmit != c0ay) {
                        objEmit = C0Es.A00;
                    }
                    if (objEmit == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA03);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA03);
                }
                PromptSheetAIViewModel promptSheetAIViewModel3 = (PromptSheetAIViewModel) this.A01;
                this.A00 = 2;
                objA00 = PromptSheetAIViewModel.A00(promptSheetAIViewModel3, promptSheetAIViewModel3, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                C0AY c0ay4 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C39636IsQ c39636IsQ = (C39636IsQ) A00(objA03, this);
                    if (A01(c39636IsQ, this, ((C37462Hr8) c39636IsQ.A00.getValue()).A03, 20) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 16:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                i = 1;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i2 = 15;
                C43329KdW c43329KdW2222 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW2222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 17:
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA03);
                    throw AbstractC36436HSr.A0o();
                }
                if (i17 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                throw AbstractC22352AkD.A0t();
            case 18:
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA03);
                    throw AnonymousClass001.A0R("getLifecycleOwner");
                }
                if (i18 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                try {
                    try {
                        C24750yX.A0K(AbstractC93754aD.A0n(C41069Jbe.class), "null cannot be cast to non-null type com.meta.metaai.stopgeneration.graphql.model.MetaAIStopGenerationMutation.BuilderForThreadIdentifier");
                        throw AnonymousClass001.A0R("threadIdentifier");
                    } catch (Exception e) {
                        if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                            throw AnonymousClass001.A0U(e);
                        }
                        throw e;
                    }
                } catch (Exception unused) {
                    throw AnonymousClass001.A0R("_uiState");
                }
            case 20:
                C0AY c0ay5 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C39628IsI c39628IsI = (C39628IsI) A00(objA03, this);
                    if (A01(c39628IsI, this, ((C37465HrF) c39628IsI.A01.getValue()).A0C, 21) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 21:
                C0AY c0ay6 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C39655Isj c39655Isj = (C39655Isj) A00(objA03, this);
                    C37465HrF c37465HrF = c39655Isj.A03;
                    if (c37465HrF == null) {
                        C24750yX.A0O("nuxViewModel");
                        throw C0RU.createAndThrow();
                    }
                    if (A01(c39655Isj, this, c37465HrF.A0C, 22) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 22:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                AbstractC41978Jt9 abstractC41978Jt9 = (AbstractC41978Jt9) A00(objA03, this);
                Fragment fragmentA00 = C41969Jsg.A00(abstractC41978Jt9);
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C43329KdW c43329KdW3 = new C43329KdW(abstractC41978Jt9, null, 21);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state2, c43329KdW3, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 == 1) {
                        C0AX.A01(objA03);
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C37465HrF c37465HrF2 = (C37465HrF) A00(objA03, this);
                MetaAINuxRepository metaAINuxRepository = c37465HrF2.A06;
                EnumC39908Iwr enumC39908Iwr = c37465HrF2.A07;
                this.A00 = 1;
                objA03 = metaAINuxRepository.A03(enumC39908Iwr, this);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                C37465HrF c37465HrF3 = (C37465HrF) this.A01;
                if (!AnonymousClass001.A1U(objA03)) {
                    c37465HrF3.A0D();
                    C0WC c0wc2 = c37465HrF3.A0B;
                    C41903JrO.A00(C39675It3.A00, (C41903JrO) c0wc2.getValue(), c0wc2);
                    if (!c37465HrF3.A0E) {
                        MetaAINuxRepository metaAINuxRepository2 = c37465HrF3.A06;
                        EnumC39908Iwr enumC39908Iwr2 = c37465HrF3.A07;
                        this.A00 = 3;
                        objA00 = MetaAINuxRepository.A01(metaAINuxRepository2, enumC39908Iwr2, this);
                    }
                    return C0Es.A00;
                }
                C0WC c0wc3 = c37465HrF3.A0B;
                C41903JrO c41903JrO = (C41903JrO) c0wc3.getValue();
                C39674It2 c39674It2 = new C39674It2();
                c39674It2.A00 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41903JrO.A00(c39674It2, c41903JrO, c0wc3);
                MetaAINuxRepository metaAINuxRepository3 = c37465HrF3.A06;
                EnumC39908Iwr enumC39908Iwr3 = c37465HrF3.A07;
                this.A00 = 2;
                objA00 = MetaAINuxRepository.A01(metaAINuxRepository3, enumC39908Iwr3, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 24:
            case 25:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C37465HrF c37465HrF4 = (C37465HrF) A00(objA03, this);
                MetaAINuxRepository metaAINuxRepository4 = c37465HrF4.A06;
                EnumC39908Iwr enumC39908Iwr4 = c37465HrF4.A07;
                this.A00 = 1;
                objA00 = MetaAINuxRepository.A01(metaAINuxRepository4, enumC39908Iwr4, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                JTa jTa = (JTa) A00(objA03, this);
                if (jTa.A00 == null) {
                    C42882KPe c42882KPe = new C42882KPe(jTa);
                    jTa.A00 = c42882KPe;
                    jTa.A02.A7y(c42882KPe);
                }
                return C0Es.A00;
            case 27:
                C0AY c0ay7 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C39423Ion c39423Ion = (C39423Ion) A00(objA03, this);
                    if (A01(c39423Ion, this, AbstractC36437HSs.A0v(c39423Ion).A07, 23) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 28:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                i = 1;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 27;
                C43329KdW c43329KdW22222 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW22222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 29:
                C0AY c0ay8 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C39425Iop c39425Iop = (C39425Iop) A00(objA03, this);
                    if (A01(c39425Iop, this, ((TaskViewModel) c39425Iop.A01.getValue()).A07, 24) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 30:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                i = 1;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 29;
                C43329KdW c43329KdW222222 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW222222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                TaskViewModel taskViewModel = (TaskViewModel) A00(objA03, this);
                this.A00 = 1;
                objA00 = TaskViewModel.A04(taskViewModel, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 32:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                TaskViewModel taskViewModel2 = (TaskViewModel) A00(objA03, this);
                this.A00 = 1;
                objA00 = TaskViewModel.A05(taskViewModel2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                TaskViewModel taskViewModel3 = (TaskViewModel) A00(objA03, this);
                String str = taskViewModel3.A04.A0B;
                if (str != null) {
                    C40945JZa c40945JZaA00 = TaskViewModel.A00(taskViewModel3);
                    if (C24750yX.areEqual(c40945JZaA00.A03, str)) {
                        this.A00 = 1;
                        objA00 = TaskViewModel.A03(c40945JZaA00, taskViewModel3, this);
                        if (objA00 == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C25859CHf c25859CHf = (C25859CHf) A00(objA03, this);
                this.A00 = 1;
                c25859CHf.A03 = true;
                if (AbstractC08530Ft.A00(c25859CHf.requireContext(), "android.permission.RECORD_AUDIO") == 0) {
                    C25859CHf.A04(c25859CHf, true);
                    objA00 = C0Es.A00;
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                objA00 = c25859CHf.A06.A00(c25859CHf, this, C43982KoZ.A00(c25859CHf, 19));
                if (objA00 != c0ay) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay9 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C25859CHf c25859CHf2 = (C25859CHf) A00(objA03, this);
                    C0WF c0wf = AbstractC22355AkG.A0l(c25859CHf2).A0X;
                    C22418AlI c22418AlI = new C22418AlI(c25859CHf2, 49);
                    this.A00 = 1;
                    if (c0wf.collect(c22418AlI, this) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 36:
                c0ay = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C25859CHf c25859CHf3 = (C25859CHf) A00(objA03, this);
                InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf3).A0X, 15));
                C22418AlI c22418AlI2 = new C22418AlI(c25859CHf3, 50);
                this.A00 = 1;
                objA00 = interfaceC17500kWA01.collect(c22418AlI2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C25859CHf c25859CHf4 = (C25859CHf) A00(objA03, this);
                InterfaceC17500kW interfaceC17500kWA012 = AbstractC07440Ax.A01(new C36447HTf(AbstractC22355AkG.A0l(c25859CHf4).A0X, 16));
                C43261Kbq c43261Kbq = new C43261Kbq(c25859CHf4, 26);
                this.A00 = 1;
                objA00 = interfaceC17500kWA012.collect(c43261Kbq, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(objA03, this);
                Lifecycle lifecycleA0R2 = AbstractC36436HSr.A0R(fragment2);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C36564HYr c36564HYr = new C36564HYr(fragment2, null, 33);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R2, state3, c36564HYr, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C25859CHf c25859CHf5 = (C25859CHf) A00(objA03, this);
                InterfaceC17500kW interfaceC17500kW = AbstractC22355AkG.A0l(c25859CHf5).A0S;
                C43246KbY c43246KbY = new C43246KbY(c25859CHf5, 23);
                this.A00 = 1;
                objA00 = interfaceC17500kW.collect(c43246KbY, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                int i37 = this.A00;
                i = 1;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA03, this);
                lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i2 = 39;
                C43329KdW c43329KdW2222222 = new C43329KdW(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43329KdW2222222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay10 = C0AY.A02;
                int i38 = this.A00;
                if (i38 == 0) {
                    FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment = (FbMetaAIVoiceNuxFragment) A00(objA03, this);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C0WF c0wf2 = ((C23152Ay4) fbMetaAIVoiceNuxFragment.A08.getValue()).A09;
                    C22418AlI c22418AlI3 = new C22418AlI(fbMetaAIVoiceNuxFragment, 51);
                    this.A00 = 1;
                    if (c0wf2.collect(c22418AlI3, this) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i39 = this.A00;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A00(objA03, this);
                Lifecycle.State state4 = Lifecycle.State.STARTED;
                C43329KdW c43329KdW4 = new C43329KdW(fragment3, null, 41);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state4, c43329KdW4, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay11 = C0AY.A02;
                int i40 = this.A00;
                if (i40 == 0) {
                    C23152Ay4 c23152Ay4 = (C23152Ay4) A00(objA03, this);
                    C0WC c0wc4 = c23152Ay4.A07;
                    if (c0wc4.getValue() != CKS.A04) {
                        if (c0wc4.getValue() == CKS.A07) {
                            C23152Ay4.A01(c23152Ay4);
                        }
                        return C0Es.A00;
                    }
                    C41803Jns.A00(c23152Ay4.A01, null, null, c23152Ay4.A03, null, null, 1, 38, Integer.MIN_VALUE);
                    if (A01(c23152Ay4, this, c23152Ay4.A08, 30) == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23152Ay4 c23152Ay42 = (C23152Ay4) A00(objA03, this);
                Application application = c23152Ay42.A00;
                AnonymousClass473 anonymousClass473 = c23152Ay42.A02;
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23152Ay42);
                C24750yX.A0I(application, anonymousClass473);
                AtomicReference atomicReference = D2Q.A00;
                if (atomicReference.get() == null) {
                    C26198CYe c26198CYe = (C26198CYe) AbstractC29061Hl.A06(anonymousClass473, 82584);
                    c26198CYe.A01(application, viewModelScope);
                    atomicReference.set(C0BB.A01(new C22372AkY(47, null), c26198CYe.A08, c26198CYe.A09));
                }
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i41 = this.A00;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C23152Ay4 c23152Ay43 = (C23152Ay4) A00(objA03, this);
                FbMetaAIVoiceNuxFragment fbMetaAIVoiceNuxFragment2 = (FbMetaAIVoiceNuxFragment) c23152Ay43.A06.get();
                if (fbMetaAIVoiceNuxFragment2 == null) {
                    c23152Ay43.A05 = false;
                    C23152Ay4.A00(c23152Ay43);
                    c23152Ay43.A03.A03(c23152Ay43.A01, false);
                    return C0Es.A00;
                }
                C41803Jns.A00(c23152Ay43.A01, EnumC77263iL.A01, null, c23152Ay43.A03, null, null, 1, 63, Integer.MIN_VALUE);
                C43982KoZ c43982KoZA00 = C43982KoZ.A00(c23152Ay43, 28);
                this.A00 = 1;
                objA00 = fbMetaAIVoiceNuxFragment2.A04.A00(fbMetaAIVoiceNuxFragment2, this, C43982KoZ.A00(c43982KoZA00, 27));
                if (objA00 != c0ay) {
                }
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 46:
                C0AY c0ay12 = C0AY.A02;
                int i42 = this.A00;
                if (i42 == 0) {
                    C23152Ay4 c23152Ay44 = (C23152Ay4) A00(objA03, this);
                    C0WF c0wf3 = c23152Ay44.A0A;
                    C22418AlI c22418AlI4 = new C22418AlI(c23152Ay44, 52);
                    this.A00 = 1;
                    if (c0wf3.collect(c22418AlI4, this) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                }
                throw AbstractC22352AkD.A0t();
            case 47:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((WriteSuggestionsRepository) A00(objA03, this)).A03.A07();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((WriteSuggestionsRepository) A00(objA03, this)).A03.A06();
                return C0Es.A00;
        }
    }
}
