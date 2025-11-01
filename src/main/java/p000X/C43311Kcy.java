package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.view.View;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.aistudio.immersivethread.prefetch.ImmersiveMediaPrefetcher;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.ImagineEditCanvasNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.mfa.blokswebview.impl.BloksWebViewMfaController;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kcy */
/* loaded from: classes8.dex */
public final class C43311Kcy extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2502$t;
    public int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43311Kcy(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2502$t = i;
        this.A01 = obj;
        this.A02 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f2502$t;
        Object obj2 = this.A01;
        String str = this.A02;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            default:
                i = 15;
                break;
        }
        return new C43311Kcy(obj2, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43311Kcy) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:318:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0364 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        ImmersiveMediaPrefetcher immersiveMediaPrefetcher;
        Context contextA0B;
        String str;
        EnumC39746IuF enumC39746IuF;
        Object objA02;
        int i;
        AbstractC75223cg abstractC75223cg;
        Object obj2;
        String str2;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        Object value;
        ImagineVideoViewModel imagineVideoViewModel;
        C40932JYm c40932JYm;
        EnumC39807IvE enumC39807IvE;
        Context context;
        int i3;
        Object value2;
        HT5 ht5;
        Object objA05 = obj;
        switch (this.f2502$t) {
            case 0:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 == 1) {
                        C0AX.A01(objA05);
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                C41897JrI c41897JrI = (C41897JrI) this.A01;
                C41897JrI.A00(c41897JrI).setDataSource(this.A02);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg2 = AbstractC42631u1.A00;
                C43334Kdb c43334Kdb = new C43334Kdb(c41897JrI, null, 15);
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, abstractC75223cg2, c43334Kdb) == c0ay) {
                    return c0ay;
                }
                immersiveMediaPrefetcher = ImmersiveMediaPrefetcher.A00;
                contextA0B = ((C41897JrI) this.A01).A00;
                str = this.A02;
                this.A00 = 2;
                enumC39746IuF = EnumC39746IuF.A02;
                objA02 = ImmersiveMediaPrefetcher.A02(contextA0B, enumC39746IuF, immersiveMediaPrefetcher, str, this);
                if (objA02 != c0ay) {
                    objA02 = C0Es.A00;
                }
                if (objA02 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 == 1) {
                        C0AX.A01(objA05);
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A01;
                MediaPlayer mediaPlayerA0V = AbstractC36437HSs.A0V(immersiveVideoPlayerView);
                String str3 = this.A02;
                mediaPlayerA0V.setDataSource(str3);
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str3, AnonymousClass001.A0w());
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg3 = AbstractC42631u1.A00;
                C36497HVq c36497HVq = new C36497HVq(mediaMetadataRetriever, immersiveVideoPlayerView, (InterfaceC09350Kg) null, 36);
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, abstractC75223cg3, c36497HVq) == c0ay) {
                    return c0ay;
                }
                immersiveMediaPrefetcher = ImmersiveMediaPrefetcher.A00;
                contextA0B = AbstractC93734aB.A0B((View) this.A01);
                str = this.A02;
                this.A00 = 2;
                enumC39746IuF = EnumC39746IuF.A03;
                objA02 = ImmersiveMediaPrefetcher.A02(contextA0B, enumC39746IuF, immersiveMediaPrefetcher, str, this);
                if (objA02 != c0ay) {
                }
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A01;
                long j = C23154Ay6.A0k;
                InterfaceC12030Wt interfaceC12030Wt = c23154Ay6.A0T;
                String str4 = this.A02;
                C24750yX.A0G(str4, 1);
                KLP klp = new KLP();
                klp.A00 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = 1;
                objA02 = interfaceC12030Wt.emit(klp, this);
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                CanvasIcebreakersViewModel canvasIcebreakersViewModel = (CanvasIcebreakersViewModel) this.A01;
                CanvasIcebreakersViewModel.A02(canvasIcebreakersViewModel, canvasIcebreakersViewModel.A04, this.A02);
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                i = 2;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(objA05);
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, 50L) == c0ay) {
                    return c0ay;
                }
                AbstractC63382tr abstractC63382tr3 = AbstractC42501to.A00;
                abstractC75223cg = AbstractC42631u1.A00;
                obj2 = this.A01;
                str2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 3;
                C43311Kcy c43311Kcy = new C43311Kcy(obj2, str2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA02 = AbstractC42681u7.A00(this, abstractC75223cg, c43311Kcy);
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                InspirationViewModel inspirationViewModel = (InspirationViewModel) this.A01;
                InspirationViewModel.A02(inspirationViewModel, inspirationViewModel.A05, this.A02, false);
                C0WC c0wc = inspirationViewModel.A0C;
                do {
                    value = c0wc.getValue();
                } while (!C41759Jn4.A01((C41759Jn4) value, value, c0wc, false));
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                i = 2;
                if (i8 != 0) {
                    if (i8 == 1) {
                        C0AX.A01(objA05);
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, 50L) == c0ay) {
                    return c0ay;
                }
                AbstractC63382tr abstractC63382tr4 = AbstractC42501to.A00;
                abstractC75223cg = AbstractC42631u1.A00;
                obj2 = this.A01;
                str2 = this.A02;
                interfaceC09350Kg = null;
                i2 = 5;
                C43311Kcy c43311Kcy2 = new C43311Kcy(obj2, str2, interfaceC09350Kg, i2);
                this.A00 = i;
                objA02 = AbstractC42681u7.A00(this, abstractC75223cg, c43311Kcy2);
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) ((C39626IsG) this.A01).A02.getValue();
                String str5 = this.A02;
                C24750yX.A0G(str5, 0);
                canvasCreationViewModel.A06 = EnumC39783Iuq.A02;
                CanvasCreationViewModel.A03(canvasCreationViewModel, str5);
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                C37453Hqx c37453HqxA0p = AbstractC36438HSt.A0p(this.A01);
                String str6 = this.A02;
                C24750yX.A0G(str6, 0);
                C37453Hqx.A05(c37453HqxA0p, str6);
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                C37453Hqx c37453Hqx = (C37453Hqx) this.A01;
                ImagineEditCanvasRepository imagineEditCanvasRepository = c37453Hqx.A03;
                String str7 = this.A02;
                imagineEditCanvasRepository.A08(C42852KNx.A00, str7);
                ImagineEditCanvasNetworkService imagineEditCanvasNetworkService = imagineEditCanvasRepository.A03;
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "IMAGE_MODIFY", "surface");
                try {
                    Object objA0n = AbstractC93754aD.A0n(C41047JbI.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.imagine.graphql.model.GenAIImagineRestyleSectionsQuery.BuilderForParams");
                    K83 k83 = (K83) objA0n;
                    GraphQlQueryParamSet.A00(c06tA0Q, k83.A01, "params");
                    InterfaceC89604Fx interfaceC89604FxACR = k83.ACR();
                    C4JT c4jt = imagineEditCanvasNetworkService.A02;
                    C24750yX.A0F(interfaceC89604FxACR);
                    C0G7 c0g7A02 = AbstractC41827JoK.A02(c4jt, interfaceC89604FxACR);
                    C43259Kbo c43259Kbo = new C43259Kbo(c37453Hqx, str7, 2);
                    this.A00 = 1;
                    objA02 = c0g7A02.collect(new C43261Kbq(c43259Kbo, 0), this);
                    if (objA02 != c0ay) {
                    }
                    if (objA02 == c0ay) {
                    }
                    return C0Es.A00;
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
            case 10:
                C0AY c0ay2 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objA05);
                    ImagineVideoRepository imagineVideoRepository = ((ImagineVideoViewModel) this.A01).A0E;
                    String str8 = this.A02;
                    if (str8 != null) {
                        this.A00 = 1;
                        objA05 = imagineVideoRepository.A05(str8, this, false);
                        if (objA05 == c0ay2) {
                            return c0ay2;
                        }
                    }
                    return C0Es.A00;
                }
                if (i10 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                if (AnonymousClass001.A1U(objA05)) {
                    imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                    c40932JYm = imagineVideoViewModel.A0H;
                    enumC39807IvE = EnumC39807IvE.A05;
                    context = c40932JYm.A00;
                    i3 = 2132026558;
                    imagineVideoViewModel.A0K(new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(i3), null, null, c40932JYm.A01, null));
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay3 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA05);
                    ImagineVideoRepository imagineVideoRepository2 = ((ImagineVideoViewModel) this.A01).A0E;
                    String str9 = this.A02;
                    if (str9 != null) {
                        this.A00 = 1;
                        objA05 = imagineVideoRepository2.A05(str9, this, true);
                        if (objA05 == c0ay3) {
                            return c0ay3;
                        }
                    }
                    return C0Es.A00;
                }
                if (i11 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                if (AnonymousClass001.A1U(objA05)) {
                    imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                    c40932JYm = imagineVideoViewModel.A0H;
                    enumC39807IvE = EnumC39807IvE.A05;
                    context = c40932JYm.A00;
                    i3 = 2132026562;
                    imagineVideoViewModel.A0K(new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(i3), null, null, c40932JYm.A01, null));
                }
                return C0Es.A00;
            case 12:
                C0AY c0ay4 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(objA05);
                    TaskViewModel taskViewModel = (TaskViewModel) this.A01;
                    C0WC c0wc2 = taskViewModel.A06;
                    do {
                    } while (!c0wc2.AH4(c0wc2.getValue(), HT5.A01(null, null, null, C39684ItC.A00, null, AbstractC36436HSr.A0l(c0wc2), null, null, 447)));
                    TaskRepository taskRepository = taskViewModel.A03;
                    String str10 = this.A02;
                    boolean zA0D = taskViewModel.A0D();
                    this.A00 = 1;
                    objA05 = taskRepository.A07(str10, this, zA0D);
                    if (objA05 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                C40945JZa c40945JZa = (C40945JZa) objA05;
                TaskViewModel taskViewModel2 = (TaskViewModel) this.A01;
                if (c40945JZa != null) {
                    C0WC c0wc3 = taskViewModel2.A06;
                    do {
                        value2 = c0wc3.getValue();
                        HT5 ht52 = (HT5) c0wc3.getValue();
                        C39683ItB c39683ItB = C39683ItB.A00;
                        String str11 = c40945JZa.A04;
                        C39680It8 c39680It8 = new C39680It8();
                        c39680It8.A00 = str11;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        J1H j1h = ht52.A05;
                        J1E j1e = ht52.A02;
                        Integer num = ht52.A07;
                        Integer num2 = ht52.A06;
                        C41972Jsm c41972Jsm = ht52.A00;
                        boolean z = ht52.A08;
                        C24750yX.A0G(c41972Jsm, 7);
                        ht5 = new HT5();
                        ht5.A05 = j1h;
                        ht5.A02 = j1e;
                        ht5.A01 = c40945JZa;
                        ht5.A07 = num;
                        ht5.A06 = num2;
                        ht5.A03 = c39680It8;
                        ht5.A04 = c39683ItB;
                        ht5.A00 = c41972Jsm;
                        ht5.A08 = z;
                    } while (!AbstractC36436HSr.A1Z(value2, ht5, c0wc3));
                } else {
                    C0WC c0wc4 = taskViewModel2.A05;
                    do {
                    } while (!C41972Jsm.A01(C0RG.A0j, c0wc4.getValue(), C43716Kjy.A00, C43717Kjz.A00, c0wc4));
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                BloksWebViewMfaController bloksWebViewMfaController = (BloksWebViewMfaController) this.A01;
                String str12 = this.A02;
                this.A00 = 1;
                objA02 = BloksWebViewMfaController.A00(bloksWebViewMfaController, str12, this);
                if (objA02 == c0ay) {
                }
                return C0Es.A00;
            default:
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                JBC jbc = (JBC) this.A01;
                String str13 = this.A02;
                this.A00 = 1;
                jbc.A09(str13);
                return C0Es.A00;
        }
    }
}
