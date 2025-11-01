package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IsZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39645IsZ extends AbstractC39424Ioo {
    public static final String __redex_internal_original_name = "InspirationLauncherFragment";
    public C071509p A00;
    public InterfaceC44183KsR A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public Function1 A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;

    public C39645IsZ() {
        C43747KkV c43747KkV = new C43747KkV(this, 49);
        Integer num = C0RG.A0C;
        this.A08 = AnonymousClass016.A00(num, C43750KkY.A00(c43747KkV, 0));
        this.A07 = AnonymousClass016.A00(num, C43750KkY.A00(new C43747KkV(this, 48), 1));
        this.A06 = AnonymousClass016.A00(num, C43750KkY.A00(C43577Khi.A00, 2));
        this.A05 = C43892Kn2.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[PHI: r0
      0x0011: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v16 java.lang.String) binds: [B:3:0x000a, B:5:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C39645IsZ c39645IsZ, ImagineVideoResponse.Success success, Integer num, Integer num2, Function1 function1) {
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
        if (AbstractC36435HSq.A19(c39645IsZ.A08).A00 == EnumC77263iL.A01) {
            function1.invoke(c40966JZv);
        } else {
            c39645IsZ.A0K(new C25875CHv(new C42816KMn(C24750yX.A07(AbstractC41136Jcl.A01(c40966JZv, true)), TSj.A03(C05A.A0E()))));
        }
    }

    public final void A0J(EnumC39783Iuq enumC39783Iuq, InterfaceC44492KxZ interfaceC44492KxZ, String str, String str2, boolean z) {
        ImagineCanvasParams imagineCanvasParams;
        C24750yX.A0G(enumC39783Iuq, 1);
        ImagineCanvasParams imagineCanvasParamsA19 = AbstractC36435HSq.A19(this.A08);
        if (str2 != null) {
            Integer num = C0RG.A00;
            ImagineSource imagineSource = imagineCanvasParamsA19.A02;
            String str3 = imagineCanvasParamsA19.A0D;
            String str4 = imagineCanvasParamsA19.A08;
            String str5 = imagineCanvasParamsA19.A0E;
            String str6 = imagineCanvasParamsA19.A07;
            EnumC77263iL enumC77263iL = imagineCanvasParamsA19.A00;
            MetaAILoggingParams metaAILoggingParams = imagineCanvasParamsA19.A04;
            boolean z2 = imagineCanvasParamsA19.A0L;
            boolean z3 = imagineCanvasParamsA19.A0K;
            String str7 = imagineCanvasParamsA19.A0F;
            boolean z4 = imagineCanvasParamsA19.A0P;
            List list = imagineCanvasParamsA19.A0G;
            boolean z5 = imagineCanvasParamsA19.A0J;
            ImageAspectRatio imageAspectRatio = imagineCanvasParamsA19.A01;
            Integer num2 = imagineCanvasParamsA19.A05;
            boolean z6 = imagineCanvasParamsA19.A0Q;
            boolean z7 = imagineCanvasParamsA19.A0R;
            boolean z8 = imagineCanvasParamsA19.A0H;
            boolean z9 = imagineCanvasParamsA19.A0M;
            boolean z10 = imagineCanvasParamsA19.A0N;
            boolean z11 = imagineCanvasParamsA19.A0I;
            imagineCanvasParams = new ImagineCanvasParams(enumC77263iL, imageAspectRatio, imagineSource, enumC39783Iuq, metaAILoggingParams, num, num2, str3, str4, str5, str6, str7, str, str2, imagineCanvasParamsA19.A0A, imagineCanvasParamsA19.A0B, list, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, imagineCanvasParamsA19.A0O, imagineCanvasParamsA19.A0S, imagineCanvasParamsA19.A0T);
        } else {
            ImagineSource imagineSource2 = imagineCanvasParamsA19.A02;
            String str8 = imagineCanvasParamsA19.A0D;
            String str9 = imagineCanvasParamsA19.A08;
            String str10 = imagineCanvasParamsA19.A0E;
            String str11 = imagineCanvasParamsA19.A07;
            EnumC77263iL enumC77263iL2 = imagineCanvasParamsA19.A00;
            MetaAILoggingParams metaAILoggingParams2 = imagineCanvasParamsA19.A04;
            boolean z12 = imagineCanvasParamsA19.A0L;
            boolean z13 = imagineCanvasParamsA19.A0K;
            String str12 = imagineCanvasParamsA19.A0F;
            boolean z14 = imagineCanvasParamsA19.A0P;
            List list2 = imagineCanvasParamsA19.A0G;
            boolean z15 = imagineCanvasParamsA19.A0J;
            Integer num3 = imagineCanvasParamsA19.A06;
            String str13 = imagineCanvasParamsA19.A09;
            ImageAspectRatio imageAspectRatio2 = imagineCanvasParamsA19.A01;
            Integer num4 = imagineCanvasParamsA19.A05;
            boolean z16 = imagineCanvasParamsA19.A0Q;
            boolean z17 = imagineCanvasParamsA19.A0R;
            boolean z18 = imagineCanvasParamsA19.A0M;
            boolean z19 = imagineCanvasParamsA19.A0N;
            boolean z20 = imagineCanvasParamsA19.A0I;
            imagineCanvasParams = new ImagineCanvasParams(enumC77263iL2, imageAspectRatio2, imagineSource2, enumC39783Iuq, metaAILoggingParams2, num3, num4, str8, str9, str10, str11, str12, str, str13, imagineCanvasParamsA19.A0A, imagineCanvasParamsA19.A0B, list2, z12, z13, z14, z15, z16, z17, z, z18, z19, z20, imagineCanvasParamsA19.A0O, imagineCanvasParamsA19.A0S, imagineCanvasParamsA19.A0T);
        }
        InterfaceC44183KsR interfaceC44183KsR = this.A01;
        if (interfaceC44183KsR != null) {
            Context contextRequireContext = requireContext();
            KO1 ko1 = (KO1) interfaceC44183KsR;
            if (!imagineCanvasParams.A0P) {
                AbstractC42014Jtp.A02(contextRequireContext, ko1.A00, imagineCanvasParams, ko1, interfaceC44492KxZ, C43887Kmx.A00);
                return;
            }
        }
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A03(imagineCanvasParams, C36646Hav.A00(this, imagineCanvasParams, 45));
        }
    }

    public final void A0K(JV2 jv2) {
        Function1 function1 = this.A04;
        if (function1 == null) {
            C24750yX.A0O("onResult");
            throw C0RU.createAndThrow();
        }
        function1.invoke(jv2);
        A0H(null);
    }

    public final void A0L(String str, Function1 function1) {
        C24750yX.A0G(function1, 1);
        EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, null, C0RG.A0j, null, null, str, null, null, null, null, C17700kr.A00);
        C0K4 c0k4 = this.A08;
        ImagineSource imagineSource = AbstractC36435HSq.A19(c0k4).A02;
        String str2 = AbstractC36435HSq.A19(c0k4).A0E;
        EnumC77263iL enumC77263iL = AbstractC36435HSq.A19(c0k4).A00;
        String str3 = AbstractC36435HSq.A19(c0k4).A0F;
        boolean z = AbstractC36435HSq.A19(c0k4).A0J;
        boolean z2 = AbstractC36435HSq.A19(c0k4).A0R;
        boolean z3 = AbstractC36435HSq.A19(c0k4).A0Q;
        boolean z4 = AbstractC36435HSq.A19(c0k4).A0O;
        String strA0e = C18O.A0e();
        ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(enumC77263iL, EnumC39955Ixc.A02, editCanvasMediaParams, imagineSource, new MetaAILoggingParams(EnumC40066Izg.MISC, enumC77263iL, strA0e, str2, null, null, null, null, null, null, null), null, strA0e, str2, null, str3, null, null, z3, z2, false, z, false, true, false, z4);
        InterfaceC44183KsR interfaceC44183KsR = this.A01;
        if (interfaceC44183KsR != null) {
            KO1 ko1 = (KO1) interfaceC44183KsR;
            AbstractC42014Jtp.A01(requireContext(), null, null, ko1.A00, imagineEditCanvasParams, ko1, new KOO(this, function1, 6), C43886Kmw.A00);
        }
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-605297653);
        super.onCreate(bundle);
        this.A00 = C18O.A0M().A08(new C42282K1n(this, 3), this, new C069708t());
        C0DX.A08(-1644356920, iA02);
    }

    @Override // p000X.AbstractC39424Ioo, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        KKK kkkA0D = A0D();
        if (kkkA0D != null) {
            kkkA0D.A7y((C42884KPg) this.A06.getValue());
        }
        ((C41789Jna) this.A07.getValue()).A02();
        AbstractC36439HSu.A16(null, AbstractC22360AkL.A0H(this), C39625IsF.class);
    }
}
