package p000X;

import android.content.Context;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdb */
/* loaded from: classes8.dex */
public final class C43334Kdb extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2524$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43334Kdb(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2524$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C43334Kdb c43334Kdb) {
        C0AX.A01(obj);
        return c43334Kdb.A01;
    }

    public static Object A01(Object obj, C43334Kdb c43334Kdb, InterfaceC17500kW interfaceC17500kW, int i) {
        HT9 ht9 = new HT9(obj, i);
        c43334Kdb.A00 = 1;
        return interfaceC17500kW.collect(ht9, c43334Kdb);
    }

    public static Object A02(Object obj, C43334Kdb c43334Kdb, InterfaceC12090Wz interfaceC12090Wz, int i) {
        HT9 ht9 = new HT9(obj, i);
        c43334Kdb.A00 = 1;
        return interfaceC12090Wz.collect(ht9, c43334Kdb);
    }

    public static void A03(Object obj, InterfaceC09530Lf interfaceC09530Lf, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, interfaceC09530Lf, new C43334Kdb(obj, null, i), c4d0, 2);
    }

    public static void A04(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C43334Kdb(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C43334Kdb(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f2524$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43334Kdb) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:697:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0541 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        Object objA01;
        Context context;
        int i;
        EnumC39955Ixc enumC39955Ixc;
        C42023Ju0 c42023Ju0A01;
        Object objDEi = obj;
        switch (this.f2524$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C39649Isd c39649Isd = (C39649Isd) A00(objDEi, this);
                    if (A02(c39649Isd, this, ((C37460Hr5) c39649Isd.A01.getValue()).A09, 9) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 1:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(objDEi, this);
                Lifecycle lifecycleA0R = AbstractC36436HSr.A0R(fragment);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C43334Kdb c43334Kdb = new C43334Kdb(fragment, null, 0);
                this.A00 = 1;
                objA01 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state, c43334Kdb, this);
                if (objA01 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C39649Isd c39649Isd2 = (C39649Isd) A00(objDEi, this);
                objA01 = A01(c39649Isd2, this, ((C37460Hr5) c39649Isd2.A01.getValue()).A05, 10);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(objDEi, this);
                Lifecycle lifecycleA0R2 = AbstractC36436HSr.A0R(fragment2);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C43334Kdb c43334Kdb2 = new C43334Kdb(fragment2, null, 2);
                this.A00 = 1;
                objA01 = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R2, state2, c43334Kdb2, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C37460Hr5 c37460Hr5 = (C37460Hr5) A00(objDEi, this);
                C40138J2c c40138J2c = c37460Hr5.A03;
                C40347JAq c40347JAq = c37460Hr5.A02;
                C24750yX.A0G(c40347JAq, 0);
                C40201J4p c40201J4p = c40138J2c.A00;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, "messages", "param");
                C06T.A00(c06tA0Q, c40347JAq.A05, "thread_id");
                C06T.A00(c06tA0Q, c40347JAq.A08 ? "GROUP" : "ONE_TO_ONE", "thread_type");
                C06T c06tA02 = anonymousClass067.A02();
                c06tA02.A0I(c06tA0Q, "messenger_thread");
                if (c40347JAq.A00.intValue() != 0) {
                    throw C18N.A16();
                }
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, "MESSENGER", "surface_type");
                C06T.A00(c06tA0Q2, c40347JAq.A04, "task_name");
                c06tA0Q2.A0I(c06tA02, "task_context");
                try {
                    Object objA0n = AbstractC93754aD.A0n(C41022Jat.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.aimedia.graphql.model.AiMediaRegenerateMutation.BuilderForParams");
                    K8Q k8q = (K8Q) objA0n;
                    GraphQlQueryParamSet.A00(c06tA0Q2, k8q.A01, "params");
                    C99824lL c99824lLA00 = K8Q.A00(k8q);
                    C4JT c4jt = c40201J4p.A01;
                    C24750yX.A0F(c99824lLA00);
                    C22479AmJ c22479AmJ = new C22479AmJ(AbstractC41827JoK.A02(c4jt, c99824lLA00), 29);
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    InterfaceC17500kW interfaceC17500kWA01 = C0B4.A01(C8RU.A01, c22479AmJ);
                    HT9 ht9 = new HT9(c37460Hr5, 11);
                    this.A00 = 1;
                    objA01 = interfaceC17500kWA01.collect(new C43258Kbm(c40138J2c, ht9, 2), this);
                    if (objA01 != c0ay) {
                        objA01 = C0Es.A00;
                    }
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
            case 5:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt = ((C37460Hr5) A00(objDEi, this)).A06;
                EnumC39727Itw enumC39727Itw = EnumC39727Itw.A02;
                this.A00 = 1;
                objA01 = interfaceC12030Wt.emit(enumC39727Itw, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C40217J5g c40217J5g = (C40217J5g) A00(objDEi, this);
                C42021Jtx c42021Jtx = c40217J5g.A00;
                EnumC39808IvF enumC39808IvF = c40217J5g.A01;
                EnumC39809IvG enumC39809IvG = c40217J5g.A02;
                String str = c40217J5g.A03;
                this.A00 = 1;
                objA01 = C42021Jtx.A00(c42021Jtx, enumC39808IvF, enumC39809IvG, null, str, this, 0, false, true);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay3 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C37448Hqp c37448Hqp = (C37448Hqp) A00(objDEi, this);
                    if (A02(c37448Hqp, this, c37448Hqp.A01.A04, 15) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 8:
                C0AY c0ay4 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C37448Hqp c37448Hqp2 = (C37448Hqp) A00(objDEi, this);
                    if (A02(c37448Hqp2, this, c37448Hqp2.A05, 16) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 9:
                C0AY c0ay5 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C37445Hqm c37445Hqm = (C37445Hqm) A00(objDEi, this);
                    if (A02(c37445Hqm, this, c37445Hqm.A01.A04, 17) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 10:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C37445Hqm c37445Hqm2 = (C37445Hqm) A00(objDEi, this);
                C42021Jtx c42021Jtx2 = c37445Hqm2.A01;
                AiStudioHomeParams aiStudioHomeParams = c37445Hqm2.A02;
                EnumC39808IvF enumC39808IvF2 = aiStudioHomeParams.A04;
                EnumC39809IvG enumC39809IvG2 = aiStudioHomeParams.A05;
                Integer numA0k = AbstractC22352AkD.A0k(10);
                String str2 = aiStudioHomeParams.A06;
                this.A00 = 1;
                objA01 = C42021Jtx.A00(c42021Jtx2, enumC39808IvF2, enumC39809IvG2, numA0k, str2, this, 0, false, false);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C37461Hr6 c37461Hr6 = (C37461Hr6) A00(objDEi, this);
                objA01 = A01(c37461Hr6, this, C0Qt.A00(AbstractC07440Ax.A01(new C36447HTf(c37461Hr6.A04, 1)), 300L), 18);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C37461Hr6 c37461Hr62 = (C37461Hr6) A00(objDEi, this);
                C0B1.A03(ViewModelKt.getViewModelScope(c37461Hr62), C0BB.A01(new C43339Kdg(c37461Hr62, null), c37461Hr62.A01.A07, new C43248Kba(c37461Hr62, c37461Hr62.A00.A04, 0)));
                return C0Es.A00;
            case 13:
                C0AY c0ay6 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C37461Hr6 c37461Hr63 = (C37461Hr6) A00(objDEi, this);
                    if (A02(c37461Hr63, this, c37461Hr63.A04, 20) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 14:
                if (this.A00 == 0) {
                    return Boolean.valueOf(((File) A00(objDEi, this)).createNewFile());
                }
                throw AnonymousClass001.A0N();
            case 15:
            case 16:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C41897JrI.A02((C41897JrI) A00(objDEi, this), C43557KhO.A00);
                return C0Es.A00;
            case 17:
                C0AY c0ay7 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C23154Ay6 c23154Ay6 = (C23154Ay6) A00(objDEi, this);
                    long j = C23154Ay6.A0k;
                    MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23154Ay6.A04;
                    if (metaAiRsysSdkRealTimeSession != null) {
                        this.A00 = 1;
                        if (metaAiRsysSdkRealTimeSession.A00(null, this) == c0ay7) {
                            return c0ay7;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                C23154Ay6 c23154Ay62 = (C23154Ay6) this.A01;
                long j2 = C23154Ay6.A0k;
                c23154Ay62.A04 = null;
                c23154Ay62.A0Q = null;
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C23154Ay6 c23154Ay63 = (C23154Ay6) A00(objDEi, this);
                long j3 = C23154Ay6.A0k;
                InterfaceC12030Wt interfaceC12030Wt2 = c23154Ay63.A0T;
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 1);
                KLQ klq = new KLQ();
                klq.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = 1;
                objA01 = interfaceC12030Wt2.emit(klq, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 19:
                C0AY c0ay8 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C23154Ay6 c23154Ay64 = (C23154Ay6) A00(objDEi, this);
                    long j4 = C23154Ay6.A0k;
                    InterfaceC880948m interfaceC880948m = c23154Ay64.A0Q;
                    if (interfaceC880948m != null) {
                        this.A00 = 1;
                        if (interfaceC880948m.Bcs(this) == c0ay8) {
                            return c0ay8;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                return true;
            case 20:
                C0AY c0ay9 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C41889JrA c41889JrA = (C41889JrA) A00(objDEi, this);
                    C41889JrA c41889JrA2 = C41889JrA.A0C;
                    InterfaceC44391Kvu interfaceC44391Kvu = c41889JrA.A03;
                    if (interfaceC44391Kvu == null) {
                        C24750yX.A0O("screenshot");
                        throw C0RU.createAndThrow();
                    }
                    Window window = c41889JrA.A00;
                    if (window == null) {
                        C24750yX.A0O("window");
                        throw C0RU.createAndThrow();
                    }
                    this.A00 = 1;
                    objDEi = interfaceC44391Kvu.DEi(window, this);
                    if (objDEi == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                C41889JrA c41889JrA3 = (C41889JrA) this.A01;
                C41889JrA c41889JrA4 = C41889JrA.A0C;
                if (objDEi != null) {
                    C4D0 c4d0 = c41889JrA3.A05;
                    if (c4d0 == null) {
                        C24750yX.A0O("workerCoroutineScope");
                        throw C0RU.createAndThrow();
                    }
                    C36497HVq.A00(objDEi, c41889JrA3, c4d0, 43);
                }
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((C40918JXv) A00(objDEi, this)).A01();
                return C0Es.A00;
            case 22:
                C0AY c0ay10 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(objDEi);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 20L) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i19 != 1) {
                        C0AX.A01(objDEi);
                        ((KPF) this.A01).pause();
                        return C0Es.A00;
                    }
                    C0AX.A01(objDEi);
                }
                ((KPF) this.A01).ChI();
                this.A00 = 2;
                if (AbstractC43451vZ.A01(this, 20L) == c0ay10) {
                    return c0ay10;
                }
                ((KPF) this.A01).pause();
                return C0Es.A00;
            case 23:
                C0AY c0ay11 = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0 && i20 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objDEi);
                do {
                    KPF kpf = (KPF) this.A01;
                    C54037Qmk c54037Qmk = kpf.A00;
                    if (c54037Qmk != null) {
                        kpf.A01.invoke(new Long(c54037Qmk.A0D[c54037Qmk.A00 % 2].A08.A0E()));
                    }
                    this.A00 = 1;
                } while (AbstractC43451vZ.A01(this, 60L) != c0ay11);
                return c0ay11;
            case 24:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) A00(objDEi, this);
                this.A00 = 1;
                objA01 = CanvasCreationViewModel.A00(canvasCreationViewModel, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                CanvasCreationViewModel canvasCreationViewModel2 = (CanvasCreationViewModel) A00(objDEi, this);
                this.A00 = 1;
                objA01 = CanvasCreationViewModel.A01(canvasCreationViewModel2, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 26:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) A00(objDEi, this);
                this.A00 = 1;
                objA01 = CanvasIcebreakersViewModel.A00(canvasIcebreakersViewModel, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                InspirationViewModel inspirationViewModel = (InspirationViewModel) A00(objDEi, this);
                this.A00 = 1;
                objA01 = InspirationViewModel.A01(inspirationViewModel, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                InspirationViewModel inspirationViewModel2 = (InspirationViewModel) A00(objDEi, this);
                objA01 = A01(inspirationViewModel2, this, inspirationViewModel2.A06.A01, 28);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 29:
                C0AY c0ay12 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C39626IsG c39626IsG = (C39626IsG) A00(objDEi, this);
                    C0WF c0wf = ((CanvasCreationViewModel) c39626IsG.A02.getValue()).A0L;
                    C43246KbY c43246KbY = new C43246KbY(c39626IsG, 5);
                    this.A00 = 1;
                    if (c0wf.collect(c43246KbY, this) == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 30:
                C0AY c0ay13 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C39626IsG c39626IsG2 = (C39626IsG) A00(objDEi, this);
                    C0WF c0wf2 = ((CanvasCreationViewModel) c39626IsG2.A02.getValue()).A0K;
                    C43246KbY c43246KbY2 = new C43246KbY(c39626IsG2, 6);
                    this.A00 = 1;
                    if (c0wf2.collect(c43246KbY2, this) == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 31:
                C0AY c0ay14 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    C39624IsE c39624IsE = (C39624IsE) A00(objDEi, this);
                    if (A02(c39624IsE, this, ((CanvasIcebreakersViewModel) c39624IsE.A01.getValue()).A0B, 30) == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 32:
                c0ay = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C39570IrK c39570IrK = (C39570IrK) A00(objDEi, this);
                objA01 = A01(c39570IrK, this, c39570IrK.A06.A03, 31);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C39644IsY c39644IsY = (C39644IsY) A00(objDEi, this);
                objA01 = A01(c39644IsY, this, c39644IsY.A04.A03, 32);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay15 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C39625IsF c39625IsF = (C39625IsF) A00(objDEi, this);
                    if (A02(c39625IsF, this, ((InspirationViewModel) c39625IsF.A01.getValue()).A0D, 33) == c0ay15) {
                        return c0ay15;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay16 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    C39656Isk c39656Isk = (C39656Isk) A00(objDEi, this);
                    C37455Hqz c37455Hqz = c39656Isk.A0A;
                    if (c37455Hqz != null) {
                        C0WF c0wf3 = c37455Hqz.A0b;
                        C43246KbY c43246KbY3 = new C43246KbY(c39656Isk, 7);
                        this.A00 = 1;
                        if (c0wf3.collect(c43246KbY3, this) == c0ay16) {
                            return c0ay16;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i32 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objDEi);
                throw AbstractC22352AkD.A0t();
            case 36:
                C0AY c0ay17 = C0AY.A02;
                int i33 = this.A00;
                if (i33 == 0) {
                    C39656Isk c39656Isk2 = (C39656Isk) A00(objDEi, this);
                    C37455Hqz c37455Hqz2 = c39656Isk2.A0A;
                    if (c37455Hqz2 != null) {
                        C0WF c0wf4 = c37455Hqz2.A0a;
                        C43246KbY c43246KbY4 = new C43246KbY(c39656Isk2, 8);
                        this.A00 = 1;
                        if (c0wf4.collect(c43246KbY4, this) == c0ay17) {
                            return c0ay17;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i33 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objDEi);
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay18 = C0AY.A02;
                int i34 = this.A00;
                if (i34 == 0) {
                    C39656Isk c39656Isk3 = (C39656Isk) A00(objDEi, this);
                    C37455Hqz c37455Hqz3 = c39656Isk3.A0A;
                    if (c37455Hqz3 != null) {
                        C0WF c0wf5 = c37455Hqz3.A0Z;
                        C43246KbY c43246KbY5 = new C43246KbY(c39656Isk3, 9);
                        this.A00 = 1;
                        if (c0wf5.collect(c43246KbY5, this) == c0ay18) {
                            return c0ay18;
                        }
                    }
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                if (i34 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objDEi);
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C39656Isk c39656Isk4 = (C39656Isk) A00(objDEi, this);
                C37455Hqz c37455Hqz4 = c39656Isk4.A0A;
                if (c37455Hqz4 != null) {
                    InterfaceC17500kW interfaceC17500kW = c37455Hqz4.A0R;
                    C43246KbY c43246KbY6 = new C43246KbY(c39656Isk4, 10);
                    this.A00 = 1;
                    objA01 = interfaceC17500kW.collect(c43246KbY6, this);
                    if (objA01 == c0ay) {
                    }
                    return C0Es.A00;
                }
                AbstractC22352AkD.A14();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C39656Isk c39656Isk5 = (C39656Isk) A00(objDEi, this);
                C37454Hqy c37454Hqy = c39656Isk5.A0B;
                if (c37454Hqy == null) {
                    C24750yX.A0O("editViewModel");
                    throw C0RU.createAndThrow();
                }
                InterfaceC17500kW interfaceC17500kW2 = c37454Hqy.A0B;
                C43246KbY c43246KbY7 = new C43246KbY(c39656Isk5, 11);
                this.A00 = 1;
                objA01 = interfaceC17500kW2.collect(c43246KbY7, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C39656Isk c39656Isk6 = (C39656Isk) A00(objDEi, this);
                if (c39656Isk6.A0Q) {
                    enumC39955Ixc = c39656Isk6.A02;
                    c42023Ju0A01 = AbstractC41150Jcz.A01(enumC39955Ixc, "", false);
                } else {
                    ImagineCreateParams imagineCreateParams = c39656Isk6.A0C;
                    EnumC39908Iwr enumC39908Iwr = imagineCreateParams.A0B;
                    if (enumC39908Iwr != null) {
                        int iOrdinal = enumC39908Iwr.ordinal();
                        if (iOrdinal != 4) {
                            if (iOrdinal != 5) {
                                context = ((AbstractC41978Jt9) c39656Isk6).A00;
                                i = 2132026511;
                            } else {
                                context = ((AbstractC41978Jt9) c39656Isk6).A00;
                                i = 2132026519;
                            }
                        }
                        context = ((AbstractC41978Jt9) c39656Isk6).A00;
                        i = 2132026527;
                    } else {
                        int iOrdinal2 = imagineCreateParams.A05.ordinal();
                        if (iOrdinal2 != 4) {
                            if (iOrdinal2 != 3) {
                            }
                        }
                        context = ((AbstractC41978Jt9) c39656Isk6).A00;
                        i = 2132026527;
                    }
                    String strA0v = AbstractC22353AkE.A0v(context, i);
                    enumC39955Ixc = c39656Isk6.A02;
                    c42023Ju0A01 = AbstractC41150Jcz.A01(enumC39955Ixc, strA0v, true);
                }
                c39656Isk6.A0C(c42023Ju0A01);
                C41854JqZ.A00(c39656Isk6.A07, "nux_screen_visible");
                AbstractC41978Jt9.A06(null, c39656Isk6, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39656Isk6).A00, null, enumC39955Ixc, C43750KkY.A00(c39656Isk6, 13), false), "MetaAINuxScreen", C43991Kom.A01(c39656Isk6, 47));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay19 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    C0AX.A01(objDEi);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) == c0ay19) {
                        return c0ay19;
                    }
                } else {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                C41688Jlp c41688Jlp = (C41688Jlp) this.A01;
                LinkedList linkedList = c41688Jlp.A01;
                if (!linkedList.isEmpty()) {
                    linkedList.remove();
                    if (linkedList.isEmpty()) {
                        c41688Jlp.A04.DG3(null);
                    }
                }
                C41741Jmm c41741Jmm = (C41741Jmm) linkedList.peek();
                if (c41741Jmm != null) {
                    C41688Jlp.A00(c41741Jmm, c41688Jlp);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay20 = C0AY.A02;
                int i38 = this.A00;
                if (i38 == 0) {
                    C37455Hqz c37455Hqz5 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz5, this, c37455Hqz5.A0a, 35) == c0ay20) {
                        return c0ay20;
                    }
                } else {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay21 = C0AY.A02;
                int i39 = this.A00;
                if (i39 == 0) {
                    C37455Hqz c37455Hqz6 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz6, this, c37455Hqz6.A0b, 36) == c0ay21) {
                        return c0ay21;
                    }
                } else {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 44:
                c0ay = C0AY.A02;
                int i40 = this.A00;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C37455Hqz c37455Hqz7 = (C37455Hqz) A00(objDEi, this);
                C0WC c0wc = c37455Hqz7.A0X;
                C24750yX.A0G(c0wc, 0);
                C07400Ar c07400Ar = new C07400Ar(new C29047Dm9((InterfaceC09350Kg) null, c0wc, 100L));
                C43331KdY c43331KdY = new C43331KdY(c37455Hqz7, null, 26);
                this.A00 = 1;
                objA01 = C0B1.A00(this, c43331KdY, c07400Ar);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 45:
                C0AY c0ay22 = C0AY.A02;
                int i41 = this.A00;
                if (i41 == 0) {
                    C37455Hqz c37455Hqz8 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz8, this, c37455Hqz8.A08.A0E, 37) == c0ay22) {
                        return c0ay22;
                    }
                } else {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 46:
                C0AY c0ay23 = C0AY.A02;
                int i42 = this.A00;
                if (i42 == 0) {
                    C37455Hqz c37455Hqz9 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz9, this, c37455Hqz9.A08.A0D, 38) == c0ay23) {
                        return c0ay23;
                    }
                } else {
                    if (i42 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 47:
                C0AY c0ay24 = C0AY.A02;
                int i43 = this.A00;
                if (i43 == 0) {
                    C37455Hqz c37455Hqz10 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz10, this, c37455Hqz10.A08.A0F, 39) == c0ay24) {
                        return c0ay24;
                    }
                } else {
                    if (i43 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay25 = C0AY.A02;
                int i44 = this.A00;
                if (i44 == 0) {
                    C37455Hqz c37455Hqz11 = (C37455Hqz) A00(objDEi, this);
                    if (A02(c37455Hqz11, this, c37455Hqz11.A09.A04, 40) == c0ay25) {
                        return c0ay25;
                    }
                } else {
                    if (i44 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                }
                throw AbstractC22352AkD.A0t();
            case 49:
                c0ay = C0AY.A02;
                int i45 = this.A00;
                if (i45 != 0) {
                    if (i45 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objDEi);
                    return C0Es.A00;
                }
                C37455Hqz c37455Hqz12 = (C37455Hqz) A00(objDEi, this);
                objA01 = A01(c37455Hqz12, this, c37455Hqz12.A0S, 41);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
        }
    }
}
