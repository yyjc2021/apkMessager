package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcBotCreationProfileBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsBotFilterBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.UgcInsightsTimeFilterBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlz */
/* loaded from: classes6.dex */
public final class C29037Dlz extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1457$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29037Dlz(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1457$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C29037Dlz c29037Dlz) {
        C0AX.A01(obj);
        return c29037Dlz.A01;
    }

    @NeverInline
    public static void A01(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C29037Dlz(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C29037Dlz(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f1457$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29037Dlz) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:565:0x029a A[PHI: r4 r10
      0x029a: PHI (r4v44 java.util.List) = (r4v48 java.util.List), (r4v50 java.util.List) binds: [B:564:0x0298, B:562:0x0294] A[DONT_GENERATE, DONT_INLINE]
      0x029a: PHI (r10v10 X.BSQ) = (r10v15 X.BSQ), (r10v17 X.BSQ) binds: [B:564:0x0298, B:562:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:567:0x02a0 A[PHI: r4 r10
      0x02a0: PHI (r4v47 java.util.List) = (r4v44 java.util.List), (r4v48 java.util.List) binds: [B:566:0x029e, B:564:0x0298] A[DONT_GENERATE, DONT_INLINE]
      0x02a0: PHI (r10v14 X.BSQ) = (r10v10 X.BSQ), (r10v15 X.BSQ) binds: [B:566:0x029e, B:564:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0804 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:881:0x0a51 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        int i;
        Fragment fragment;
        Lifecycle.State state;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        int i3;
        C0WF c0wf;
        Function2 c29037Dlz;
        InterfaceC09350Kg interfaceC09350Kg2;
        int i4;
        B5G b5g;
        Object value;
        DKF dkf;
        String str;
        InterfaceC17500kW interfaceC17500kWA00;
        InterfaceC17470kT c22376Akc;
        int i5;
        Object objA00;
        Object objCollect;
        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel;
        InterfaceC09350Kg interfaceC09350Kg3;
        int i6;
        RecyclerView recyclerView;
        String str2;
        Object value2;
        C22456Alw c22456Alw;
        String str3;
        Object value3;
        C22456Alw c22456Alw2;
        Object value4;
        Object value5;
        C22456Alw c22456Alw3;
        Object value6;
        BSa bSa;
        String str4;
        BRM brm;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z;
        String str9;
        Object value7;
        BSa bSa2;
        String str10;
        Object value8;
        C23960BSx c23960BSx;
        BSQ bsq;
        List list;
        List list2;
        Object value9;
        C22456Alw c22456AlwA00;
        B6C b6c;
        Object objA07 = obj;
        switch (this.f1457$t) {
            case 0:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(objA07, this);
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C22672ApY c22672ApY = new C22672ApY(fragment2, null, 49);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22672ApY, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C28420DaC c28420DaC = (C28420DaC) A00(objA07, this);
                    C0WF c0wf2 = ((C23103AxA) c28420DaC.A0A.getValue()).A07;
                    C22412AlC c22412AlCA00 = C22412AlC.A00(c28420DaC, 9);
                    this.A00 = 1;
                    if (c0wf2.collect(c22412AlCA00, this) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                throw AbstractC22352AkD.A0t();
            case 2:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C28420DaC c28420DaC2 = (C28420DaC) A00(objA07, this);
                LifecycleOwner lifecycleOwner = c28420DaC2.A02;
                Lifecycle.State state3 = Lifecycle.State.RESUMED;
                C29037Dlz c29037Dlz2 = new C29037Dlz(c28420DaC2, null, 1);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state3, c29037Dlz2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23103AxA c23103AxA = (C23103AxA) A00(objA07, this);
                if (c23103AxA.A05 == null) {
                    ParodyRepository parodyRepository = c23103AxA.A03;
                    AbstractC22353AkE.A17(c23103AxA.A00);
                    ThreadKey threadKey = c23103AxA.A04;
                    C29967E3i c29967E3iA00 = C29967E3i.A00(c23103AxA, 25);
                    C24750yX.A0G(threadKey, 2);
                    C32246F7x c32246F7x = (C32246F7x) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 66655);
                    Executor executorA1F = AbstractC93734aB.A1F(16437);
                    MailboxFutureImpl mailboxFutureImplA00 = c32246F7x.A00(ThreadKey.A00(threadKey.A06), threadKey.A0w());
                    parodyRepository.A01 = mailboxFutureImplA00;
                    mailboxFutureImplA00.addResultCallback(executorA1F, new C22388Ako((Function1) c29967E3iA00, 29));
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay3 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objA07);
                    this.A00 = 1;
                    if (AbstractC22357AkI.A0m(this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                C23103AxA c23103AxA2 = (C23103AxA) this.A01;
                AbstractC42681u7.A02(null, null, new C29037Dlz(c23103AxA2, null, 3), ViewModelKt.getViewModelScope(c23103AxA2), 3);
                C23103AxA.A00(c23103AxA2);
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = ((InterfaceC30131E9r) A00(objA07, this)).Ahw();
                if (metaAiRsysSdkRealTimeSessionAhw != null) {
                    this.A00 = 1;
                    objA00 = metaAiRsysSdkRealTimeSessionAhw.A00(null, this);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                i3 = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                UgcBotCreationProfileBottomSheetFragment ugcBotCreationProfileBottomSheetFragment = (UgcBotCreationProfileBottomSheetFragment) A00(objA07, this);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                c0wf = AbstractC22353AkE.A0Z(ugcBotCreationProfileBottomSheetFragment.A03).A0G;
                interfaceC09350Kg3 = null;
                i6 = 12;
                b6c = ugcBotCreationProfileBottomSheetFragment;
                c29037Dlz = new C29038Dm0(b6c, interfaceC09350Kg3, i6);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                i = 1;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 6;
                C29037Dlz c29037Dlz3 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz3, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i3 = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B58 b58 = (B58) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(b58.A04).A0b;
                interfaceC09350Kg3 = null;
                i6 = 13;
                b6c = b58;
                c29037Dlz = new C29038Dm0(b6c, interfaceC09350Kg3, i6);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                i = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 8;
                C29037Dlz c29037Dlz32 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz32, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) A00(objA07, this);
                this.A00 = 1;
                objA00 = AiBotCreationViewModel.A0A(aiBotCreationViewModel, true);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                i3 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) A00(objA07, this);
                c0wf = aiBotCreationViewModel2.A08.A03;
                interfaceC09350Kg3 = null;
                i6 = 21;
                b6c = aiBotCreationViewModel2;
                c29037Dlz = new C29038Dm0(b6c, interfaceC09350Kg3, i6);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 == 1) {
                        C0AX.A01(objA07);
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotCreationViewModel aiBotCreationViewModel3 = (AiBotCreationViewModel) A00(objA07, this);
                C0WC c0wc = aiBotCreationViewModel3.A0G;
                C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
                if (c22456AlwA0Y == null || (str3 = c22456AlwA0Y.A0G) == null) {
                    do {
                        value2 = c0wc.getValue();
                        c22456Alw = (C22456Alw) value2;
                    } while (!c0wc.AH4(value2, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, aiBotCreationViewModel3.A00.getApplicationContext().getString(2132022293), null, null, -65537, 1, false, false, false, false, false, false, false) : null));
                } else {
                    EZI eziA02 = AiBotCreationViewModel.A02(null, aiBotCreationViewModel3, str3);
                    if (eziA02 == null) {
                        do {
                            value5 = c0wc.getValue();
                            c22456Alw3 = (C22456Alw) value5;
                        } while (!c0wc.AH4(value5, c22456Alw3 != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw3, null, null, null, null, null, null, null, "Unable to fetch AI details", null, null, -65537, 1, false, false, false, false, false, false, false) : null));
                    } else {
                        do {
                            value3 = c0wc.getValue();
                            c22456Alw2 = (C22456Alw) value3;
                        } while (!c0wc.AH4(value3, c22456Alw2 != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw2, null, null, null, null, null, null, null, null, null, null, -32769, 1, true, false, false, false, false, false, false) : null));
                        C0WC c0wc2 = aiBotCreationViewModel3.A0N;
                        do {
                            value4 = c0wc2.getValue();
                        } while (!BSa.A00((BSa) value4, value4, c0wc2));
                        C26186CWx c26186CWx = aiBotCreationViewModel3.A08;
                        Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel3);
                        this.A00 = 1;
                        objA07 = c26186CWx.A02.A07(contextA00, c26186CWx.A00, eziA02, this);
                        if (objA07 == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
                C23959BSw c23959BSw = (C23959BSw) objA07;
                AiBotCreationViewModel aiBotCreationViewModel4 = (AiBotCreationViewModel) this.A01;
                C0WC c0wc3 = aiBotCreationViewModel4.A0N;
                do {
                    value6 = c0wc3.getValue();
                    bSa = (BSa) value6;
                    str4 = c23959BSw.A02;
                    brm = (BRM) c23959BSw.A00;
                    str5 = brm.A08;
                    str6 = brm.A07;
                    str7 = brm.A03;
                    str8 = brm.A05;
                    z = c23959BSw.A06;
                    str9 = c23959BSw.A04;
                } while (!c0wc3.AH4(value6, new BSa(str4, str4, str5, str6, str7, str8, bSa.A04, bSa.A08, str9, z)));
                C0WC c0wc4 = aiBotCreationViewModel4.A0W;
                do {
                    value7 = c0wc4.getValue();
                    bSa2 = (BSa) value7;
                    str10 = brm.A04;
                } while (!c0wc4.AH4(value7, new BSa(str4, str10, str5, str6, str7, bSa2.A06, bSa2.A04, bSa2.A08, str9, z)));
                C0WC c0wc5 = aiBotCreationViewModel4.A0P;
                do {
                    value8 = c0wc5.getValue();
                    c23960BSx = (C23960BSx) value8;
                    BTE bte = brm.A01;
                    if (bte != null) {
                        bsq = (BSQ) bte.A00;
                        list = (List) bte.A01;
                        if (list != null) {
                            list2 = (List) bte.A01;
                            if (list2 == null) {
                                list2 = C17700kr.A00;
                            }
                        }
                        return C0Es.A00;
                    }
                    bsq = null;
                    list = C17700kr.A00;
                    if (bte != null) {
                    }
                    return C0Es.A00;
                } while (!c0wc5.AH4(value8, C23960BSx.A00(bsq, c23960BSx.A00, str4, str10, c23960BSx.A05, str9, list, list2, c23960BSx.A08, c23960BSx.A09, z)));
                C0WC c0wc6 = aiBotCreationViewModel4.A0G;
                do {
                    value9 = c0wc6.getValue();
                    C22456Alw c22456Alw4 = (C22456Alw) value9;
                    if (c22456Alw4 != null) {
                        String str11 = c23959BSw.A03;
                        String str12 = brm.A02;
                        BTM btm = new BTM(str4, str12, null);
                        BTM btm2 = new BTM(str4, str12, null);
                        String str13 = brm.A06;
                        C22381Akh c22381Akh = brm.A00;
                        EnumC25983CMd enumC25983CMd = (EnumC25983CMd) c22381Akh.A06;
                        Map map = (Map) c22381Akh.A01;
                        String strA04 = AiBotCreationViewModel.A04(enumC25983CMd, map);
                        if (strA04 == null) {
                            strA04 = "";
                        }
                        c22456AlwA00 = C22456Alw.A00(null, null, c22381Akh, new C22454Alu(strA04, (String) null, (List) c22381Akh.A00, (List) null, (List) null, (List) c22381Akh.A02, (List) null, map, 472), btm, btm2, c22456Alw4, str4, str4, null, str11, str11, str13, str13, str9, null, aiBotCreationViewModel4.A0H(), -362492, 1, z, false, false, false, false, false, false);
                    } else {
                        c22456AlwA00 = null;
                    }
                } while (!c0wc6.AH4(value9, c22456AlwA00));
                this.A00 = 2;
                objA00 = AiBotCreationViewModel.A09(aiBotCreationViewModel4, str6, str8, this, true);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 13:
                C0AY c0ay4 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C23341B4m c23341B4m = (C23341B4m) A00(objA07, this);
                    C23341B4m.A06(c23341B4m);
                    long jA0B = C18N.A0B(C1CO.A05(AbstractC165607oQ.A0C(c23341B4m.A0i)), 72621686458811190L);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jA0B) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                C23341B4m c23341B4m2 = (C23341B4m) this.A01;
                C23341B4m.A06(c23341B4m2);
                if (C18N.A1X(AbstractC93734aB.A0o(AbstractC165607oQ.A0C(c23341B4m2.A0i), 0), 72340211481973254L) && !c23341B4m2.A0Q.getBoolean(C18O.A0k(AbstractC22361AkM.A0a(c23341B4m2), 72903161438666978L), false)) {
                    C23181AyZ c23181AyZ = c23341B4m2.A0B;
                    if (c23181AyZ == null) {
                        str2 = "previewAdapter";
                    } else if (c23181AyZ.A06.size() > 1 && !c23341B4m2.A0K && (recyclerView = c23341B4m2.A05) != null && recyclerView.computeHorizontalScrollOffset() == 0) {
                        c23341B4m2.A0K = true;
                        C51553OvL c51553OvL = c23341B4m2.A04;
                        if (c51553OvL == null) {
                            str2 = "snapHelper";
                        } else {
                            c51553OvL.A04(null);
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                Fragment fragment3 = (Fragment) this.A01;
                Lifecycle.State state4 = Lifecycle.State.RESUMED;
                C29038Dm0 c29038Dm0 = new C29038Dm0(c03gA0x, fragment3, null, 28);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state4, c29038Dm0, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23330B3z c23330B3z = (C23330B3z) A00(objA07, this);
                C0WF c0wf3 = ((C23143Axu) c23330B3z.A0J.getValue()).A0F;
                C29061DmW c29061DmW = new C29061DmW(c23330B3z, 0);
                this.A00 = 1;
                objA00 = C0B1.A00(this, c29061DmW, c0wf3);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                i3 = 1;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B6C b6c2 = (B6C) A00(objA07, this);
                c0wf = AbstractC22355AkG.A0Q(b6c2).A0K;
                interfaceC09350Kg3 = null;
                i6 = 31;
                b6c = b6c2;
                c29037Dlz = new C29038Dm0(b6c, interfaceC09350Kg3, i6);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                i3 = 1;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B6C b6c3 = (B6C) A00(objA07, this);
                c0wf = AbstractC22355AkG.A0Q(b6c3).A0I;
                interfaceC09350Kg3 = null;
                i6 = 32;
                b6c = b6c3;
                c29037Dlz = new C29038Dm0(b6c, interfaceC09350Kg3, i6);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                i3 = 1;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C0AX.A01(objA07);
                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                B6C b6c4 = (B6C) this.A01;
                c0wf = AbstractC22355AkG.A0Q(b6c4).A0J;
                c29037Dlz = new C22938AuA(c03gA0x2, b6c4, null, 5);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B6C b6c5 = (B6C) A00(objA07, this);
                InterfaceC17500kW interfaceC17500kW = AbstractC22355AkG.A0Q(b6c5).A0D;
                C22412AlC c22412AlCA002 = C22412AlC.A00(b6c5, 10);
                this.A00 = 1;
                objA00 = interfaceC17500kW.collect(c22412AlCA002, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                Fragment fragment4 = (Fragment) A00(objA07, this);
                Lifecycle.State state5 = Lifecycle.State.STARTED;
                C29038Dm0 c29038Dm02 = new C29038Dm0(fragment4, null, 33);
                this.A00 = 1;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment4, state5, c29038Dm02, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23143Axu c23143Axu = (C23143Axu) A00(objA07, this);
                C0BC c0bcA01 = C29057DmO.A01(c23143Axu, c23143Axu.A0A.A0X, c23143Axu.A0E, 2);
                C22412AlC c22412AlCA003 = C22412AlC.A00(c23143Axu, 11);
                this.A00 = 1;
                objA00 = c0bcA01.collect(c22412AlCA003, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23156Ay8 c23156Ay8 = (C23156Ay8) A00(objA07, this);
                this.A00 = 1;
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) C273418w.A0D(c23156Ay8.A04);
                AiThreadIdentifier aiThreadIdentifier = c23156Ay8.A07;
                C24750yX.A0G(aiThreadIdentifier, 0);
                interfaceC17500kWA00 = new C07400Ar(aiThreadIdentifier.A00() ? new C22561Ang(aiThreadIdentifier, aiBotImmersiveRepository, null, 19) : new C29025Dln(aiBotImmersiveRepository, AbstractC93734aB.A15(aiThreadIdentifier.A00), null, 0, true));
                i5 = 13;
                aiBotImmersivePreviewTabViewModel = c23156Ay8;
                c22376Akc = C22412AlC.A00(aiBotImmersivePreviewTabViewModel, i5);
                objCollect = interfaceC17500kWA00.collect(c22376Akc, this);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23156Ay8 c23156Ay82 = (C23156Ay8) A00(objA07, this);
                this.A00 = 1;
                objCollect = C0BB.A00(new C29058DmQ(c23156Ay82, null, 0), c23156Ay82.A0B.A0X, c23156Ay82.A0F, c23156Ay82.A0H).collect(new C43246KbY(c23156Ay82, 0), this);
                if (objCollect == c0ay) {
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23156Ay8 c23156Ay83 = (C23156Ay8) A00(objA07, this);
                this.A00 = 1;
                interfaceC17500kWA00 = AbstractC07440Ax.A01(new C22479AmJ(c23156Ay83.A0F, 2));
                i5 = 16;
                aiBotImmersivePreviewTabViewModel = c23156Ay83;
                c22376Akc = C22412AlC.A00(aiBotImmersivePreviewTabViewModel, i5);
                objCollect = interfaceC17500kWA00.collect(c22376Akc, this);
                if (objCollect == c0ay) {
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23156Ay8 c23156Ay84 = (C23156Ay8) A00(objA07, this);
                AiBotImmersiveRepository aiBotImmersiveRepository2 = (AiBotImmersiveRepository) C273418w.A0D(c23156Ay84.A04);
                String strA15 = AbstractC93734aB.A15(C23156Ay8.A01(c23156Ay84).A03);
                Set set = aiBotImmersiveRepository2.A09;
                if (set.contains(strA15)) {
                    C07400Ar c07400Ar = new C07400Ar(new C29025Dln(aiBotImmersiveRepository2, strA15, null, 0, false));
                    set.remove(strA15);
                    C22412AlC c22412AlCA004 = C22412AlC.A00(c23156Ay84, 14);
                    this.A00 = 1;
                    objA00 = c07400Ar.collect(c22412AlCA004, this);
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 26:
                C0AY c0ay5 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C0AX.A01(objA07);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 10000L) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                ((C2JG) this.A01).A05(C29769DyC.A00);
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B4l b4l = (B4l) A00(objA07, this);
                InterfaceC17500kW interfaceC17500kW2 = AbstractC22356AkH.A0Q(b4l).A0B;
                C22412AlC c22412AlCA005 = C22412AlC.A00(b4l, 18);
                this.A00 = 1;
                objA00 = interfaceC17500kW2.collect(c22412AlCA005, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                i = 1;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.STARTED;
                interfaceC09350Kg = null;
                i2 = 27;
                C29037Dlz c29037Dlz322 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz322, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = (AiBotImmersivePreviewTabViewModel) A00(objA07, this);
                this.A00 = 1;
                objA00 = AiBotImmersivePreviewTabViewModel.A00(aiBotImmersivePreviewTabViewModel2, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel3 = (AiBotImmersivePreviewTabViewModel) A00(objA07, this);
                this.A00 = 1;
                interfaceC17500kWA00 = C0G6.A00(new C36497HVq(aiBotImmersivePreviewTabViewModel3.A09.getValue(), null, 32));
                i5 = 19;
                aiBotImmersivePreviewTabViewModel = aiBotImmersivePreviewTabViewModel3;
                c22376Akc = C22412AlC.A00(aiBotImmersivePreviewTabViewModel, i5);
                objCollect = interfaceC17500kWA00.collect(c22376Akc, this);
                if (objCollect == c0ay) {
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                int i37 = this.A00;
                if (i37 != 0) {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel4 = (AiBotImmersivePreviewTabViewModel) A00(objA07, this);
                C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel4.A06();
                if (c23924BRbA06 != null) {
                    AiBotImmersiveRepository aiBotImmersiveRepository3 = aiBotImmersivePreviewTabViewModel4.A07;
                    boolean zA1I = AbstractC22357AkI.A0P(aiBotImmersivePreviewTabViewModel4.A03).A1I(aiBotImmersivePreviewTabViewModel4.A02, c23924BRbA06.A0B);
                    C2ON c2on = aiBotImmersivePreviewTabViewModel4.A01;
                    boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel4);
                    this.A00 = 1;
                    C0WC c0wc7 = aiBotImmersiveRepository3.A0B;
                    BTP btp = (BTP) c0wc7.getValue();
                    String str14 = btp.A02;
                    if (str14 != null) {
                        List listA01 = AiBotImmersiveRepository.A01(aiBotImmersiveRepository3, (List) btp.A00);
                        AbstractC22357AkI.A0O(aiBotImmersiveRepository3.A03).A0J(AbstractC136606an.A00(c2on).toString(), zA05);
                        AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(aiBotImmersiveRepository3.A03), "loading", 283782262);
                        do {
                            value = c0wc7.getValue();
                            dkf = DKF.A00;
                            str = ((BTP) value).A02;
                            C24750yX.A0I(dkf, listA01);
                        } while (!c0wc7.AH4(value, new BTP(dkf, str, listA01)));
                        AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = aiBotImmersiveRepository3.A05;
                        Context context = FbInjector.A02;
                        C24750yX.A0C(context);
                        FbUserSession fbUserSession = aiBotImmersiveRepository3.A00;
                        String str15 = aiBotImmersiveRepository3.A06;
                        AbstractC93764aE.A13(context, fbUserSession, str15);
                        interfaceC17500kWA00 = C0G6.A00(new AiBotImmersivePreviewFetchService$loadAiBotsCoRanked$1(context, fbUserSession, aiBotImmersivePreviewFetchService, str15, str14, null, true, false, zA1I));
                        c22376Akc = new C22376Akc(btp, aiBotImmersiveRepository3, 12);
                        objCollect = interfaceC17500kWA00.collect(c22376Akc, this);
                        if (objCollect == c0ay) {
                        }
                    }
                    objA00 = C0Es.A00;
                    if (objA00 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay6 = C0AY.A02;
                int i38 = this.A00;
                if (i38 == 0) {
                    AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel5 = (AiBotImmersivePreviewTabViewModel) A00(objA07, this);
                    AiBotImmersiveRepository aiBotImmersiveRepository4 = aiBotImmersivePreviewTabViewModel5.A07;
                    Context contextA08 = AbstractC22353AkE.A08(aiBotImmersivePreviewTabViewModel5.A00);
                    FbUserSession fbUserSession2 = aiBotImmersivePreviewTabViewModel5.A02;
                    List listA0m = AbstractC12100Xa.A0m(aiBotImmersivePreviewTabViewModel5.A08);
                    this.A00 = 1;
                    if (!listA0m.isEmpty() && aiBotImmersiveRepository4.A05.A0B(contextA08, fbUserSession2, listA0m, this) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                }
                ((AiBotImmersivePreviewTabViewModel) this.A01).A08.clear();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27840D9e c27840D9e = (C27840D9e) A00(objA07, this);
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(c27840D9e.A03);
                String str16 = c27840D9e.A06;
                C24750yX.A0G(str16, 0);
                C81093pf.A00(c81093pfA0O).markerStart(283783986, true);
                C81093pf.A06(c81093pfA0O, "pending_update_single_bot_id", str16, 283783986);
                return C0Es.A00;
            case 34:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((C27840D9e) A00(objA07, this)).A06 = "";
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i39 = this.A00;
                i3 = 1;
                if (i39 != 0) {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                UgcInsightsBotFilterBottomSheetFragment ugcInsightsBotFilterBottomSheetFragment = (UgcInsightsBotFilterBottomSheetFragment) A00(objA07, this);
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                c0wf = ((C23108AxF) ugcInsightsBotFilterBottomSheetFragment.A04.getValue()).A09;
                interfaceC09350Kg2 = null;
                i4 = 2;
                b5g = ugcInsightsBotFilterBottomSheetFragment;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                int i40 = this.A00;
                i = 1;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 35;
                C29037Dlz c29037Dlz3222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz3222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i41 = this.A00;
                i3 = 1;
                if (i41 != 0) {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                UgcInsightsTimeFilterBottomSheetFragment ugcInsightsTimeFilterBottomSheetFragment = (UgcInsightsTimeFilterBottomSheetFragment) A00(objA07, this);
                C33331bj c33331bj3 = BaseMigBottomSheetDialogFragment.A00;
                c0wf = ((C23108AxF) ugcInsightsTimeFilterBottomSheetFragment.A04.getValue()).A08;
                interfaceC09350Kg2 = null;
                i4 = 3;
                b5g = ugcInsightsTimeFilterBottomSheetFragment;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i42 = this.A00;
                i = 1;
                if (i42 != 0) {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 37;
                C29037Dlz c29037Dlz32222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz32222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i43 = this.A00;
                i3 = 1;
                if (i43 != 0) {
                    if (i43 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B5V b5v = (B5V) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(b5v.A06).A0a;
                interfaceC09350Kg2 = null;
                i4 = 4;
                b5g = b5v;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                int i44 = this.A00;
                i3 = 1;
                if (i44 != 0) {
                    if (i44 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B5D b5d = (B5D) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(b5d.A04).A0b;
                interfaceC09350Kg2 = null;
                i4 = 5;
                b5g = b5d;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i45 = this.A00;
                i = 1;
                if (i45 != 0) {
                    if (i45 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 40;
                C29037Dlz c29037Dlz322222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz322222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i46 = this.A00;
                i3 = 1;
                if (i46 != 0) {
                    if (i46 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                C23356B5c c23356B5c = (C23356B5c) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(c23356B5c.A06).A0b;
                interfaceC09350Kg2 = null;
                i4 = 6;
                b5g = c23356B5c;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i47 = this.A00;
                i = 1;
                if (i47 != 0) {
                    if (i47 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 42;
                C29037Dlz c29037Dlz3222222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz3222222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                int i48 = this.A00;
                i3 = 1;
                if (i48 != 0) {
                    if (i48 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B5G b5g2 = (B5G) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(b5g2.A06).A0R;
                interfaceC09350Kg2 = null;
                i4 = 7;
                b5g = b5g2;
                c29037Dlz = new C22434AlY(b5g, interfaceC09350Kg2, i4);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i49 = this.A00;
                i = 1;
                if (i49 != 0) {
                    if (i49 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 44;
                C29037Dlz c29037Dlz32222222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz32222222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                B5U b5u = (B5U) A00(objA07, this);
                LithoView lithoView = b5u.A01;
                if (lithoView != null) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5u.A05);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5u.A03);
                    C28261DSh c28261DShA00 = C28261DSh.A00(b5u, 24);
                    C29683Dwc c29683DwcA01 = C29683Dwc.A01(b5u, 32);
                    C29683Dwc c29683DwcA012 = C29683Dwc.A01(b5u, 33);
                    C29Y c29y = C29X.A02;
                    C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, C29962E3d.A00(b5u, 14));
                    C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                    C24577Bi2 c24577Bi2 = new C24577Bi2();
                    c24577Bi2.A00 = fbUserSessionA0C;
                    c24577Bi2.A02 = migColorSchemeA0o;
                    c24577Bi2.A03 = c28261DShA00;
                    c24577Bi2.A04 = c29683DwcA01;
                    c24577Bi2.A05 = c29683DwcA012;
                    c24577Bi2.A01 = c29xA0Y;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24577Bi2);
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i50 = this.A00;
                i3 = 1;
                if (i50 != 0) {
                    if (i50 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B5U b5u2 = (B5U) A00(objA07, this);
                c0wf = AbstractC22353AkE.A0Z(b5u2.A06).A0b;
                c29037Dlz = new C29037Dlz(b5u2, null, 46);
                this.A00 = i3;
                objA00 = C0B1.A00(this, c29037Dlz, c0wf);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i51 = this.A00;
                i = 1;
                if (i51 != 0) {
                    if (i51 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                fragment = (Fragment) A00(objA07, this);
                state = Lifecycle.State.CREATED;
                interfaceC09350Kg = null;
                i2 = 47;
                C29037Dlz c29037Dlz322222222 = new C29037Dlz(fragment, interfaceC09350Kg, i2);
                this.A00 = i;
                objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c29037Dlz322222222, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i52 = this.A00;
                if (i52 != 0) {
                    if (i52 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA07);
                    return C0Es.A00;
                }
                B5U b5u3 = (B5U) A00(objA07, this);
                C0WC c0wc8 = AbstractC22353AkE.A0Z(b5u3.A06).A0Z;
                C22434AlY c22434AlY = new C22434AlY(b5u3, null, 8);
                this.A00 = 1;
                objA00 = C0B1.A00(this, c22434AlY, c0wc8);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }
}
