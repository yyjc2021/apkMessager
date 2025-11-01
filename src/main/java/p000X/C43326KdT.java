package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43326KdT extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2516$t = 2;
    public int A00;
    public Object A01;
    public boolean A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43326KdT(J9O j9o, ImagineCanvasDataRepository imagineCanvasDataRepository, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.A02 = z;
        this.A04 = imagineCanvasDataRepository;
        this.A03 = j9o;
        this.A05 = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f2516$t) {
            case 0:
                boolean z = this.A02;
                ImagineCanvasDataRepository imagineCanvasDataRepository = (ImagineCanvasDataRepository) this.A04;
                return new C43326KdT((J9O) this.A01, imagineCanvasDataRepository, interfaceC09350Kg, (C4KY) this.A03, z, this.A05);
            case 1:
                boolean z2 = this.A02;
                C43326KdT c43326KdT = new C43326KdT((J9O) this.A03, (ImagineCanvasDataRepository) this.A04, interfaceC09350Kg, z2, this.A05);
                c43326KdT.A01 = obj;
                return c43326KdT;
            default:
                return new C43326KdT((C40218J5h) this.A04, interfaceC09350Kg, (Function1) this.A03, this.A05);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43326KdT) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object obj2;
        InterfaceC17500kW c43252Kbe;
        C43246KbY c43246KbY;
        Object objA00;
        Function1 function1;
        boolean zA1U;
        Object c43252Kbe2 = obj;
        switch (this.f2516$t) {
            case 0:
                obj2 = C0AY.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        C0AX.A01(c43252Kbe2);
                    }
                    C0AX.A01(c43252Kbe2);
                    return C0Es.A00;
                }
                C0AX.A01(c43252Kbe2);
                boolean z = this.A02;
                ImagineCanvasDataRepository imagineCanvasDataRepository = (ImagineCanvasDataRepository) this.A04;
                ImagineCanvasNetworkService imagineCanvasNetworkService = imagineCanvasDataRepository.A03;
                J9O j9o = (J9O) this.A01;
                if (!z) {
                    String str = j9o.A01;
                    boolean z2 = imagineCanvasDataRepository.A09;
                    ImageAspectRatio imageAspectRatio = imagineCanvasDataRepository.A02;
                    String strA0e = C18O.A0e();
                    boolean z3 = this.A05;
                    C24750yX.A0G(str, 0);
                    String str2 = (imagineCanvasNetworkService.A07 ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02).value;
                    EZI eziA00 = AbstractC42037JuK.A00(imageAspectRatio, str);
                    eziA00.A0A("intent", str2);
                    eziA00.A09("num_images", 4);
                    if (!z2) {
                        eziA00.A0B("blocked_intents", C24750yX.A07(EnumC40013Iyc.A04.value));
                    }
                    if (z3) {
                        eziA00.A0A("intent", "PROMPT_TO_ANIMATE");
                    }
                    C42452K8c c42452K8cA00 = AbstractC40504JGx.A00();
                    GraphQlQueryParamSet graphQlQueryParamSet = c42452K8cA00.A01;
                    graphQlQueryParamSet.A01(eziA00, "params");
                    C58472je c58472jeA0L = AbstractC36440HSv.A0L(imagineCanvasNetworkService);
                    c58472jeA0L.A0A("surface", "CANVAS");
                    graphQlQueryParamSet.A01(c58472jeA0L, "entrypoint_params");
                    graphQlQueryParamSet.A06("surface", TIM.A01(imagineCanvasNetworkService.A03));
                    graphQlQueryParamSet.A06("surface_string_override", imagineCanvasNetworkService.A05);
                    graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0e);
                    C99824lL c99824lLA00 = C42452K8c.A00(c42452K8cA00);
                    c99824lLA00.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
                    c43252Kbe = new C43252Kbe(imageAspectRatio, str, strA0e, AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00(str), c99824lLA00), 0);
                    c43246KbY = new C43246KbY(this.A03, 2);
                    this.A00 = 2;
                    if (c43252Kbe.collect(new HT9(c43246KbY, 22), this) != obj2) {
                        return obj2;
                    }
                    objA00 = C0Es.A00;
                    if (objA00 == obj2) {
                        return obj2;
                    }
                    return C0Es.A00;
                }
                String str3 = j9o.A01;
                boolean z4 = imagineCanvasDataRepository.A09;
                ImageAspectRatio imageAspectRatio2 = imagineCanvasDataRepository.A02;
                String strA0e2 = C18O.A0e();
                this.A00 = 1;
                String str4 = (imagineCanvasNetworkService.A07 ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02).value;
                EZI eziA002 = AbstractC42037JuK.A00(imageAspectRatio2, str3);
                eziA002.A0A("intent", str4);
                eziA002.A09("num_images", AbstractC22352AkD.A0k(4));
                if (!z4) {
                    eziA002.A0B("blocked_intents", C24750yX.A07(EnumC40013Iyc.A04.value));
                }
                C42453K8d c42453K8dA00 = AbstractC40505JGy.A00();
                GraphQlQueryParamSet graphQlQueryParamSet2 = c42453K8dA00.A01;
                graphQlQueryParamSet2.A01(eziA002, "params");
                graphQlQueryParamSet2.A06("surface", TIM.A01(imagineCanvasNetworkService.A03));
                graphQlQueryParamSet2.A06("surface_string_override", imagineCanvasNetworkService.A05);
                graphQlQueryParamSet2.A06("gen_ai_prompt_submission_event_id", strA0e2);
                C99824lL c99824lLA002 = C42453K8d.A00(c42453K8dA00);
                c99824lLA002.setNetworkTimeoutSeconds(imagineCanvasNetworkService.A00);
                c43252Kbe2 = new C43252Kbe(imageAspectRatio2, str3, strA0e2, AbstractC41827JoK.A02(imagineCanvasNetworkService.A04.A00(str3), c99824lLA002), 2);
                c43252Kbe = (InterfaceC17500kW) c43252Kbe2;
                c43246KbY = new C43246KbY(this.A03, 2);
                this.A00 = 2;
                if (c43252Kbe.collect(new HT9(c43246KbY, 22), this) != obj2) {
                }
            case 1:
                obj2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(c43252Kbe2);
                    return C0Es.A00;
                }
                C0AX.A01(c43252Kbe2);
                C43326KdT c43326KdT = new C43326KdT((J9O) this.A03, (ImagineCanvasDataRepository) this.A04, null, (C4KY) this.A01, this.A02, this.A05);
                this.A00 = 1;
                objA00 = AbstractC42831uN.A00(this, c43326KdT);
                if (objA00 == obj2) {
                }
                return C0Es.A00;
            default:
                C0AY c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(c43252Kbe2);
                    C40218J5h c40218J5h = (C40218J5h) this.A04;
                    MetaAINuxRepository metaAINuxRepository = c40218J5h.A02;
                    EnumC39908Iwr enumC39908Iwr = c40218J5h.A03;
                    this.A00 = 1;
                    c43252Kbe2 = metaAINuxRepository.A03(enumC39908Iwr, this);
                    if (c43252Kbe2 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i3 != 1) {
                        zA1U = this.A02;
                        function1 = (Function1) this.A01;
                        C0AX.A01(c43252Kbe2);
                        AbstractC165617oR.A1Z(function1, !zA1U);
                        return C0Es.A00;
                    }
                    C0AX.A01(c43252Kbe2);
                }
                boolean z5 = this.A05;
                C40218J5h c40218J5h2 = (C40218J5h) this.A04;
                function1 = (Function1) this.A03;
                zA1U = AnonymousClass001.A1U(c43252Kbe2);
                if (!zA1U && !z5) {
                    MetaAINuxRepository metaAINuxRepository2 = c40218J5h2.A02;
                    EnumC39908Iwr enumC39908Iwr2 = c40218J5h2.A03;
                    this.A01 = function1;
                    this.A02 = zA1U;
                    this.A00 = 2;
                    if (MetaAINuxRepository.A01(metaAINuxRepository2, enumC39908Iwr2, this) == c0ay) {
                        return c0ay;
                    }
                    zA1U = false;
                }
                AbstractC165617oR.A1Z(function1, !zA1U);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43326KdT(C40218J5h c40218J5h, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, boolean z) {
        super(2, interfaceC09350Kg);
        this.A04 = c40218J5h;
        this.A05 = z;
        this.A03 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43326KdT(J9O j9o, ImagineCanvasDataRepository imagineCanvasDataRepository, InterfaceC09350Kg interfaceC09350Kg, C4KY c4ky, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.A02 = z;
        this.A04 = imagineCanvasDataRepository;
        this.A01 = j9o;
        this.A05 = z2;
        this.A03 = c4ky;
    }
}
