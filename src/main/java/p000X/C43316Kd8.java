package p000X;

import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.FeedbackRepository;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kd8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43316Kd8 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2507$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43316Kd8(Object obj, Object obj2, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2507$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        String str;
        String str2;
        String str3;
        int i;
        int i2 = this.f2507$t;
        Object obj3 = this.A02;
        switch (i2) {
            case 0:
                obj2 = this.A01;
                str = this.A05;
                str2 = this.A04;
                str3 = this.A03;
                i = 0;
                break;
            case 1:
                str3 = this.A03;
                str2 = this.A04;
                str = this.A05;
                obj2 = this.A01;
                i = 1;
                break;
            default:
                str3 = this.A03;
                str2 = this.A04;
                obj2 = this.A01;
                str = this.A05;
                i = 2;
                break;
        }
        return new C43316Kd8(obj3, obj2, str, str2, str3, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43316Kd8) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object value;
        C17700kr c17700kr;
        ArrayList arrayListA0u;
        C0AY c0ay;
        Object objA00;
        Object objA03 = obj;
        switch (this.f2507$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        C0AX.A01(objA03);
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) this.A02;
                MagicModGenerateImageService magicModGenerateImageService = (MagicModGenerateImageService) C273418w.A0D(magicModBackdropFragmentViewModel.A06);
                FbUserSession fbUserSession = magicModBackdropFragmentViewModel.A01;
                String str = this.A05;
                String str2 = this.A04;
                String str3 = this.A03;
                AbstractC22360AkL.A0x(1, 2, str, str2, str3);
                Integer num = C0RG.A01;
                this.A00 = 1;
                if (C29007Dkx.A03(24, this)) {
                    throw AnonymousClass001.A0R("i4");
                }
                C29007Dkx c29007Dkx = new C29007Dkx(magicModGenerateImageService, this, 24);
                objA03 = c29007Dkx.A03;
                int i2 = c29007Dkx.A00;
                if (i2 == 0) {
                    C0AX.A01(objA03);
                    MagicModGenerateImageService.A02(magicModGenerateImageService, num);
                    c29007Dkx.A01 = magicModGenerateImageService;
                    c29007Dkx.A02 = fbUserSession;
                    c29007Dkx.A00 = 2;
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(128);
                    c58472jeA0H.A0A("src_opaque_token_handle", str2);
                    objA03 = MagicModGenerateImageService.A00(fbUserSession, AbstractC41097Jc6.A00(c58472jeA0H, num, "mask_opaque_token_handle", str3, str), magicModGenerateImageService, str, c29007Dkx);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i2 != 1 && i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    magicModGenerateImageService = (MagicModGenerateImageService) c29007Dkx.A01;
                    C0AX.A01(objA03);
                }
                MagicModGenerateImageService.A03(magicModGenerateImageService, objA03 instanceof C23966BVf);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C22380Akg c22380Akg = new C22380Akg(objA03, this.A02, (InterfaceC09350Kg) null, 10);
                this.A00 = 2;
                objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA03);
                    Application application = ((C37455Hqz) this.A02).A01;
                    String str4 = this.A03;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    objA03 = AbstractC41987JtI.A03(application, str4, this, jA08);
                    if (objA03 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        C0AX.A01(objA03);
                        C37455Hqz c37455Hqz = (C37455Hqz) this.A02;
                        if (objA03 != null) {
                            C41805Jnw.A01(c37455Hqz.A05, "image_upload_failed");
                        } else {
                            C41805Jnw.A01(c37455Hqz.A05, "image_upload_success");
                            String str5 = this.A04;
                            String str6 = this.A05;
                            Object obj2 = this.A01;
                            C37455Hqz.A01(c37455Hqz);
                            ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
                            int i4 = c37455Hqz.A00;
                            C18O.A1N(str5, 1, obj2);
                            C0WC c0wc = imagineGenerationImageRepository.A0A;
                            do {
                                value = c0wc.getValue();
                                c17700kr = C17700kr.A00;
                                arrayListA0u = AnonymousClass001.A0u(i4);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    arrayListA0u.add(new C41754Jmz(null, null, C0RG.A00, str5));
                                }
                            } while (!c0wc.AH4(value, new JZE(str5, AbstractC12100Xa.A0e(arrayListA0u, c17700kr), i4, false)));
                            ImagineNetworkService imagineNetworkService = imagineGenerationImageRepository.A08;
                            ImageAspectRatio imageAspectRatio = imagineGenerationImageRepository.A07;
                            String strA0i = C18P.A0i();
                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, objA03, "image_handle");
                            C06T.A00(c06tA0Q, Integer.valueOf(i4), "num_images");
                            C06T.A00(c06tA0Q, AbstractC42037JuK.A09(imageAspectRatio), "orientation");
                            C06T.A00(c06tA0Q, str5, "prompt");
                            C06T.A00(c06tA0Q, str6, "prompt_id");
                            C06T.A00(c06tA0Q, obj2.toString(), "intent");
                            C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                            String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, imagineNetworkService);
                            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, TIM.A01(imagineNetworkService.A03), strA0p);
                            C06T.A00(c06tA0Q2, imagineNetworkService.A05, "surface_string_override");
                            C42451K8b c42451K8bA00 = AbstractC40503JGw.A00();
                            GraphQlQueryParamSet graphQlQueryParamSet = c42451K8bA00.A01;
                            C58472je c58472je = graphQlQueryParamSet.A00;
                            AbstractC22354AkF.A1B(c06tA0Q, c58472je, "params");
                            AbstractC22354AkF.A1B(c06tA0Q2, c58472je, strA0p);
                            graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                            graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0i);
                            C99824lL c99824lLA00 = C42451K8b.A00(c42451K8bA00);
                            c99824lLA00.setNetworkTimeoutSeconds(imagineNetworkService.A00);
                            c37455Hqz.A0O = C0B1.A03(imagineGenerationImageRepository.A09, AbstractC22355AkG.A0c(new C43325KdS(imagineGenerationImageRepository, str5, null, i4), new C43252Kbe(imageAspectRatio, str5, strA0i, AbstractC41827JoK.A02(imagineNetworkService.A04.A00, c99824lLA00), 3)));
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA03);
                }
                Bitmap bitmap = (Bitmap) objA03;
                if (bitmap != null) {
                    ImagineGenerationImageRepository imagineGenerationImageRepository2 = ((C37455Hqz) this.A02).A08;
                    this.A00 = 2;
                    objA03 = imagineGenerationImageRepository2.A08.A05(bitmap, this);
                    if (objA03 == c0ay2) {
                        return c0ay2;
                    }
                    C37455Hqz c37455Hqz2 = (C37455Hqz) this.A02;
                    if (objA03 != null) {
                    }
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA03);
                    return C0Es.A00;
                }
                C0AX.A01(objA03);
                C37463HrA c37463HrA = (C37463HrA) this.A02;
                FeedbackRepository feedbackRepository = c37463HrA.A02;
                String str7 = this.A03;
                String str8 = this.A04;
                String strA00 = AbstractC41145Jcu.A00((EnumC39840Ivl) this.A01);
                String strA01 = AbstractC41145Jcu.A01(c37463HrA.A03);
                String str9 = this.A05;
                this.A00 = 1;
                objA00 = feedbackRepository.A00(str7, str8, strA00, strA01, str9, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }
}
