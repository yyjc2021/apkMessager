package p000X;

import android.os.Bundle;
import android.view.View;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Isa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39646Isa extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "CanvasIcebreakersLauncherFragment";
    public C071509p A00;
    public InterfaceC44183KsR A01;
    public Function0 A02;
    public Function0 A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;

    public C39646Isa() {
        C43749KkX c43749KkX = new C43749KkX(this, 45);
        Integer num = C0RG.A0C;
        this.A09 = C43749KkX.A00(num, c43749KkX, 46);
        this.A08 = C43749KkX.A00(num, new C43749KkX(this, 44), 47);
        this.A07 = C43749KkX.A00(num, C43575Khg.A00, 48);
        this.A06 = C43891Kn1.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[PHI: r0
      0x0011: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v16 java.lang.String) binds: [B:3:0x000a, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C39646Isa c39646Isa, ImagineVideoResponse.Success success, Integer num, Integer num2, Function1 function1) {
        String str;
        ImagineVideoGeneration imagineVideoGeneration = success.A00;
        String str2 = imagineVideoGeneration.A05;
        String str3 = imagineVideoGeneration.A06;
        if (str3 == null) {
            str3 = imagineVideoGeneration.A04;
            str = str3 != null ? str3 : "";
        }
        String str4 = imagineVideoGeneration.A08;
        EnumC39826IvX enumC39826IvX = EnumC39826IvX.A07;
        EnumC40013Iyc enumC40013Iyc = EnumC40013Iyc.A02;
        C03R c03rA0y = C18O.A0y(Integer.valueOf(num != null ? num.intValue() : -1), num2 != null ? num2.intValue() : -1);
        String str5 = imagineVideoGeneration.A04;
        if (str5 == null) {
            str5 = "";
        }
        C40966JZv c40966JZv = new C40966JZv(null, enumC39826IvX, enumC40013Iyc, str2, str, str4, null, null, null, null, str5, null, null, c03rA0y, false);
        if (AbstractC36435HSq.A19(c39646Isa.A09).A00 == EnumC77263iL.A01) {
            function1.invoke(c40966JZv);
        } else {
            c39646Isa.A0K(new C25875CHv(new C42816KMn(C24750yX.A07(AbstractC41136Jcl.A01(c40966JZv, true)), TSj.A03(C05A.A0E()))));
        }
    }

    @Override // p000X.AbstractC39424Ioo
    public void A0H(Function0 function0) {
        if (isAdded()) {
            super.A0H(C43751KkZ.A00(function0, this, 33));
        }
    }

    public final void A0J(EnumC39783Iuq enumC39783Iuq, InterfaceC44492KxZ interfaceC44492KxZ, String str, String str2) {
        ImagineCanvasParams imagineCanvasParams;
        C24750yX.A0G(enumC39783Iuq, 1);
        ImagineCanvasParams imagineCanvasParamsA19 = AbstractC36435HSq.A19(this.A09);
        if (str2 != null) {
            Integer num = C0RG.A00;
            ImagineSource imagineSource = imagineCanvasParamsA19.A02;
            String str3 = imagineCanvasParamsA19.A0D;
            String str4 = imagineCanvasParamsA19.A08;
            String str5 = imagineCanvasParamsA19.A0E;
            String str6 = imagineCanvasParamsA19.A07;
            EnumC77263iL enumC77263iL = imagineCanvasParamsA19.A00;
            MetaAILoggingParams metaAILoggingParams = imagineCanvasParamsA19.A04;
            boolean z = imagineCanvasParamsA19.A0L;
            boolean z2 = imagineCanvasParamsA19.A0K;
            String str7 = imagineCanvasParamsA19.A0F;
            List list = imagineCanvasParamsA19.A0G;
            boolean z3 = imagineCanvasParamsA19.A0J;
            ImageAspectRatio imageAspectRatio = imagineCanvasParamsA19.A01;
            Integer num2 = imagineCanvasParamsA19.A05;
            boolean z4 = imagineCanvasParamsA19.A0Q;
            boolean z5 = imagineCanvasParamsA19.A0R;
            boolean z6 = imagineCanvasParamsA19.A0H;
            boolean z7 = imagineCanvasParamsA19.A0M;
            boolean z8 = imagineCanvasParamsA19.A0N;
            boolean z9 = imagineCanvasParamsA19.A0I;
            imagineCanvasParams = new ImagineCanvasParams(enumC77263iL, imageAspectRatio, imagineSource, enumC39783Iuq, metaAILoggingParams, num, num2, str3, str4, str5, str6, str7, str, str2, imagineCanvasParamsA19.A0A, imagineCanvasParamsA19.A0B, list, z, z2, false, z3, z4, z5, z6, z7, z8, z9, imagineCanvasParamsA19.A0O, imagineCanvasParamsA19.A0S, imagineCanvasParamsA19.A0T);
        } else {
            ImagineSource imagineSource2 = imagineCanvasParamsA19.A02;
            String str8 = imagineCanvasParamsA19.A0D;
            String str9 = imagineCanvasParamsA19.A08;
            String str10 = imagineCanvasParamsA19.A0E;
            String str11 = imagineCanvasParamsA19.A07;
            EnumC77263iL enumC77263iL2 = imagineCanvasParamsA19.A00;
            MetaAILoggingParams metaAILoggingParams2 = imagineCanvasParamsA19.A04;
            boolean z10 = imagineCanvasParamsA19.A0L;
            boolean z11 = imagineCanvasParamsA19.A0K;
            String str12 = imagineCanvasParamsA19.A0F;
            List list2 = imagineCanvasParamsA19.A0G;
            boolean z12 = imagineCanvasParamsA19.A0J;
            Integer num3 = imagineCanvasParamsA19.A06;
            String str13 = imagineCanvasParamsA19.A09;
            ImageAspectRatio imageAspectRatio2 = imagineCanvasParamsA19.A01;
            Integer num4 = imagineCanvasParamsA19.A05;
            boolean z13 = imagineCanvasParamsA19.A0Q;
            boolean z14 = imagineCanvasParamsA19.A0R;
            boolean z15 = imagineCanvasParamsA19.A0H;
            boolean z16 = imagineCanvasParamsA19.A0M;
            boolean z17 = imagineCanvasParamsA19.A0N;
            boolean z18 = imagineCanvasParamsA19.A0I;
            imagineCanvasParams = new ImagineCanvasParams(enumC77263iL2, imageAspectRatio2, imagineSource2, enumC39783Iuq, metaAILoggingParams2, num3, num4, str8, str9, str10, str11, str12, str, str13, imagineCanvasParamsA19.A0A, imagineCanvasParamsA19.A0B, list2, z10, z11, false, z12, z13, z14, z15, z16, z17, z18, imagineCanvasParamsA19.A0O, imagineCanvasParamsA19.A0S, imagineCanvasParamsA19.A0T);
        }
        InterfaceC44183KsR interfaceC44183KsR = this.A01;
        if (interfaceC44183KsR != null) {
            KO1 ko1 = (KO1) interfaceC44183KsR;
            AbstractC42014Jtp.A02(requireContext(), ko1.A00, imagineCanvasParams, ko1, interfaceC44492KxZ, C43887Kmx.A00);
        } else {
            KKK kkkA0D = A0D();
            if (kkkA0D != null) {
                kkkA0D.A03(imagineCanvasParams, C36646Hav.A00(this, imagineCanvasParams, 44));
            }
        }
    }

    public final void A0K(JV2 jv2) {
        Function1 function1 = this.A05;
        if (function1 == null) {
            C24750yX.A0O("onResult");
            throw C0RU.createAndThrow();
        }
        function1.invoke(jv2);
        if (AbstractC36435HSq.A19(this.A09).A0O) {
            A09();
        }
        A0H(null);
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(619680921);
        super.onCreate(bundle);
        this.A00 = C18O.A0M().A08(new C42282K1n(this, 2), this, new C069708t());
        C0DX.A08(1396698945, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A7y((C42884KPg) this.A07.getValue());
        }
        ((C41789Jna) this.A08.getValue()).A02();
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39624IsE.class);
    }
}
