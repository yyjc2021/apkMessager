package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.InspirationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37470HrL extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41789Jna A02;
    public ImagineCanvasParams A03;
    public C42884KPg A04;
    public Function1 A05;
    public Function2 A06;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0114  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) throws Exception {
        boolean z;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        C41789Jna c41789Jna = this.A02;
        C42884KPg c42884KPg = this.A04;
        Function2 function2 = this.A06;
        Function1 function1 = this.A05;
        C18P.A1I(application, anonymousClass473);
        AbstractC22361AkM.A0y(3, imagineCanvasParams, c42884KPg, c41789Jna);
        C18O.A1P(function2, 6, function1);
        InspirationViewModel inspirationViewModel = new InspirationViewModel(application);
        inspirationViewModel.A01 = application;
        inspirationViewModel.A04 = imagineCanvasParams;
        inspirationViewModel.A06 = c42884KPg;
        inspirationViewModel.A02 = c41789Jna;
        inspirationViewModel.A09 = function2;
        inspirationViewModel.A08 = function1;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(inspirationViewModel);
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, anonymousClass473, imagineCanvasParams.A02, imagineCanvasParams.A0D, imagineCanvasParams.A0E, imagineCanvasParams.A0I);
        ImageAspectRatio imageAspectRatio = ImageAspectRatio.A03;
        EnumC39783Iuq enumC39783Iuq = EnumC39783Iuq.A04;
        inspirationViewModel.A03 = new ImagineCanvasDataRepository(anonymousClass473, imageAspectRatio, imagineCanvasNetworkService, enumC39783Iuq, null, null, null, viewModelScope);
        C39481Ipk c39481Ipk = C39481Ipk.A00;
        String strA0t = inspirationViewModel.A04.A0B;
        if (strA0t == null) {
            strA0t = C18N.A0t(application, 2132026517);
        }
        C42031JuB c42031JuB = C42031JuB.A00;
        C18O.A1M(c39481Ipk, 2, strA0t);
        C41759Jn4 c41759Jn4 = new C41759Jn4();
        c41759Jn4.A04 = false;
        c41759Jn4.A00 = c39481Ipk;
        c41759Jn4.A02 = false;
        c41759Jn4.A01 = strA0t;
        c41759Jn4.A03 = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c41759Jn4);
        inspirationViewModel.A0C = c0vwA11;
        inspirationViewModel.A0E = AbstractC22352AkD.A0z(c0vwA11);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C39485Ipo.A00);
        inspirationViewModel.A0B = c0vwA00;
        inspirationViewModel.A0D = AbstractC22352AkD.A0z(c0vwA00);
        inspirationViewModel.A0J = C42031JuB.A02(anonymousClass473);
        inspirationViewModel.A05 = enumC39783Iuq;
        AbstractC165637oT.A12(FbInjector.A00());
        inspirationViewModel.A0F = C18N.A1X(C1CO.A08(), 36324217755882909L);
        AbstractC93764aE.A0h();
        inspirationViewModel.A00 = C18N.A08(C1CO.A08(), 36605692732645096L);
        AbstractC93764aE.A0h();
        inspirationViewModel.A0H = C18N.A1X(C1CO.A08(), 36324217756145056L);
        String[] stringArray = application.getResources().getStringArray(R.array._name_removed__res_0x7f030032);
        C24750yX.A0C(stringArray);
        inspirationViewModel.A0M = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            AbstractC36441HSw.A0m(arrayListA0u, stringArray, i);
        }
        inspirationViewModel.A07 = arrayListA0u;
        if (inspirationViewModel.A04.A0N) {
            C1BN.A0A();
            z = C18N.A1X(C1CO.A08(), 36324217756472741L);
        }
        inspirationViewModel.A0L = z;
        boolean zA08 = c42031JuB.A08(anonymousClass473);
        inspirationViewModel.A0I = zA08;
        if (z || zA08) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36324217756276130L)) {
                z2 = true;
            }
        }
        inspirationViewModel.A0G = z2;
        C1BN.A0A();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36324217756538278L);
        if (!z2) {
            zA1X = true;
        }
        inspirationViewModel.A0K = zA1X;
        C42451tj c42451tj = new C42451tj(null);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        inspirationViewModel.A0A = AbstractC42831uN.A02(c42451tj.plus(AbstractC42631u1.A00));
        AbstractC42681u7.A02(null, null, new C43334Kdb(inspirationViewModel, null, 27), ViewModelKt.getViewModelScope(inspirationViewModel), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(inspirationViewModel, null, 28), ViewModelKt.getViewModelScope(inspirationViewModel), 3);
        if (inspirationViewModel.A0J) {
            AbstractC42681u7.A02(null, null, new C43331KdY(inspirationViewModel, null, 6), ViewModelKt.getViewModelScope(inspirationViewModel), 3);
        }
        inspirationViewModel.A03.A06(InspirationViewModel.A00(inspirationViewModel));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return inspirationViewModel;
    }
}
