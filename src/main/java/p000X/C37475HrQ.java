package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrQ */
/* loaded from: classes8.dex */
public final class C37475HrQ extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public JT5 A02;
    public C42000JtW A03;
    public ImagineEditRepository A04;
    public ImagineEditParams A05;
    public C41689Jlq A06;
    public Function0 A07;
    public Function1 A08;
    public Function2 A09;
    public InterfaceC17500kW A0A;

    /* JADX WARN: Removed duplicated region for block: B:103:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0155  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        String str;
        Object value;
        C41784JnU c41784JnU;
        float f;
        Integer num;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineEditRepository imagineEditRepository = this.A04;
        ImagineEditParams imagineEditParams = this.A05;
        JT5 jt5 = this.A02;
        C42000JtW c42000JtW = this.A03;
        C41689Jlq c41689Jlq = this.A06;
        InterfaceC17500kW interfaceC17500kW = this.A0A;
        Function1 function1 = this.A08;
        Function0 function0 = this.A07;
        Function2 function2 = this.A09;
        C24750yX.A0H(application, 1, anonymousClass473);
        AbstractC22363AkO.A0u(3, imagineEditRepository, imagineEditParams, jt5, c42000JtW);
        AbstractC22362AkN.A1U(c41689Jlq, interfaceC17500kW, function1);
        AbstractC165617oR.A1V(function0, 10, function2);
        C37451Hqs c37451Hqs = new C37451Hqs(application);
        c37451Hqs.A00 = application;
        c37451Hqs.A01 = anonymousClass473;
        c37451Hqs.A04 = imagineEditRepository;
        c37451Hqs.A05 = imagineEditParams;
        c37451Hqs.A02 = jt5;
        c37451Hqs.A03 = c42000JtW;
        c37451Hqs.A06 = c41689Jlq;
        c37451Hqs.A0B = interfaceC17500kW;
        c37451Hqs.A09 = function1;
        c37451Hqs.A08 = function0;
        c37451Hqs.A0A = function2;
        boolean z = imagineEditParams.A0E;
        ImagineFeature imagineFeature = imagineEditParams.A02;
        ImagineFeature imagineFeature2 = ImagineFeature.A05;
        boolean zA1W = C18O.A1W(imagineFeature, imagineFeature2);
        boolean z2 = imagineEditParams.A0G;
        ImageAspectRatio imageAspectRatio = imagineEditParams.A01;
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324217754834319L);
        String strA0t = C18N.A0t(application, 2132026485);
        KM1 km1 = KM1.A00;
        boolean zA1Y = AbstractC22357AkI.A1Y(km1);
        C41784JnU c41784JnU2 = new C41784JnU();
        c41784JnU2.A04 = null;
        c41784JnU2.A01 = km1;
        c41784JnU2.A05 = null;
        c41784JnU2.A08 = null;
        c41784JnU2.A00 = 1.0f;
        c41784JnU2.A0I = zA1Y;
        c41784JnU2.A0G = zA1Y;
        c41784JnU2.A09 = true;
        c41784JnU2.A0J = true;
        c41784JnU2.A06 = strA0t;
        c41784JnU2.A02 = null;
        c41784JnU2.A0B = z;
        c41784JnU2.A0H = true;
        c41784JnU2.A0D = zA1W;
        c41784JnU2.A0E = z2;
        c41784JnU2.A03 = imageAspectRatio;
        c41784JnU2.A0A = zA1X;
        c41784JnU2.A0K = true;
        c41784JnU2.A0C = true;
        c41784JnU2.A0F = true;
        c41784JnU2.A07 = null;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c41784JnU2);
        c37451Hqs.A0C = c0vwA11;
        c37451Hqs.A0D = AbstractC22352AkD.A0z(c0vwA11);
        c37451Hqs.A07 = C18N.A10();
        MediaEditParams mediaEditParams = imagineEditParams.A04;
        JT5 jt52 = c37451Hqs.A02;
        JT5.A00(jt52, "edit_modal_impression");
        if (TIM.A00(jt52.A02.A03) == EnumC56836SXz.A0y) {
            JT5.A00(jt52, "unknown_imagine_source");
        }
        if (mediaEditParams == null) {
            C0WC c0wc = c37451Hqs.A0C;
            do {
                value = c0wc.getValue();
                c41784JnU = (C41784JnU) value;
                ImagineEditParams imagineEditParams2 = c37451Hqs.A05;
                MediaEditParams mediaEditParams2 = imagineEditParams2.A04;
                if (mediaEditParams2 == null || (num = mediaEditParams2.A05) == null) {
                    f = imagineEditParams2.A01.value;
                } else {
                    float fIntValue = num.intValue();
                    Integer num2 = mediaEditParams2.A04;
                    if (num2 != null) {
                        float fIntValue2 = num2.intValue();
                        if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                            f = fIntValue / fIntValue2;
                        }
                    }
                }
            } while (!c0wc.AH4(value, C41784JnU.A01(null, null, c41784JnU, null, null, null, null, f, 2097135, zA1Y, zA1Y, zA1Y, zA1Y, zA1Y, zA1Y)));
        } else {
            ImagineEditRepository imagineEditRepository2 = c37451Hqs.A04;
            if (((C41740Jml) imagineEditRepository2.A0B.getValue()).A01.isEmpty()) {
                String str2 = mediaEditParams.A07;
                String str3 = mediaEditParams.A06;
                String str4 = mediaEditParams.A08;
                if (str4 == null) {
                    str4 = "";
                }
                EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
                ImagineEditParams imagineEditParams3 = c37451Hqs.A05;
                MediaEditParams mediaEditParams3 = imagineEditParams3.A04;
                if (mediaEditParams3 != null) {
                    Integer num3 = mediaEditParams3.A05;
                    Integer num4 = mediaEditParams3.A04;
                    C03R c03rA17 = (num3 == null || num4 == null) ? imagineEditParams3.A01 == ImageAspectRatio.A03 ? ImagineNetworkService.A0B : ImagineNetworkService.A0A : C18N.A17(num3, num4);
                    imagineEditRepository2.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX, EnumC40013Iyc.A02, null, null, null, null, str2, str3, str4, null, null, null, null, null, null, null, null, mediaEditParams.A09, AnonymousClass001.A0t(), c03rA17, zA1Y, zA1Y), null, null, zA1Y, zA1Y), null);
                }
            }
            if (imagineFeature == imagineFeature2) {
                C43335Kdc.A03(c37451Hqs, AbstractC42501to.A00, ViewModelKt.getViewModelScope(c37451Hqs), 20);
            }
            List list = mediaEditParams.A0C;
            if (list.isEmpty()) {
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C29026Dlo(application, c37451Hqs, mediaEditParams.A07, null, 18), ViewModelKt.getViewModelScope(c37451Hqs), 2);
            } else if (!C37451Hqs.A00(c37451Hqs)) {
                int size = list.size();
                MediaEditParams mediaEditParams4 = c37451Hqs.A05.A04;
                if (mediaEditParams4 == null || (str = mediaEditParams4.A08) == null) {
                    str = "";
                }
                if (size > 0) {
                    AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43318KdC(list, application, c37451Hqs, str, null, size, 1), ViewModelKt.getViewModelScope(c37451Hqs), 2);
                }
            }
        }
        AbstractC42681u7.A02(null, null, new C43336Kdd(new C36627Hac(35, mediaEditParams, c37451Hqs), c37451Hqs, imagineEditRepository.A0B, (InterfaceC09350Kg) null, 19), ViewModelKt.getViewModelScope(c37451Hqs), 3);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37451Hqs, null, 19), ViewModelKt.getViewModelScope(c37451Hqs), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37451Hqs;
    }
}
