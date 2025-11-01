package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasIcebreakersViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37469HrK extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41789Jna A02;
    public ImagineCanvasParams A03;
    public Function1 A04;
    public Function2 A05;

    /* JADX WARN: Removed duplicated region for block: B:12:0x00fb  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) throws Exception {
        boolean z;
        String str;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        C41789Jna c41789Jna = this.A02;
        Function2 function2 = this.A05;
        Function1 function1 = this.A04;
        C24750yX.A0H(application, 1, anonymousClass473);
        C24750yX.A0G(imagineCanvasParams, 3);
        C24750yX.A0G(c41789Jna, 4);
        AbstractC93754aD.A1M(function2, function1);
        CanvasIcebreakersViewModel canvasIcebreakersViewModel = new CanvasIcebreakersViewModel(application);
        canvasIcebreakersViewModel.A00 = application;
        canvasIcebreakersViewModel.A03 = imagineCanvasParams;
        canvasIcebreakersViewModel.A01 = c41789Jna;
        canvasIcebreakersViewModel.A07 = function2;
        canvasIcebreakersViewModel.A06 = function1;
        canvasIcebreakersViewModel.A08 = new C2tq(null);
        C42031JuB c42031JuB = C42031JuB.A00;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(canvasIcebreakersViewModel);
        ImageAspectRatio imageAspectRatio = imagineCanvasParams.A01;
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, anonymousClass473, imagineCanvasParams.A02, imagineCanvasParams.A0D, imagineCanvasParams.A0E, imagineCanvasParams.A0I);
        EnumC39783Iuq enumC39783Iuq = EnumC39783Iuq.A04;
        canvasIcebreakersViewModel.A02 = new ImagineCanvasDataRepository(anonymousClass473, imageAspectRatio, imagineCanvasNetworkService, enumC39783Iuq, null, null, null, viewModelScope);
        C42849KNu c42849KNu = C42849KNu.A00;
        String strA0t = canvasIcebreakersViewModel.A03.A0B;
        if (strA0t == null) {
            strA0t = C18N.A0t(application, 2132026517);
        }
        C24750yX.A0G(c42849KNu, 1);
        C24750yX.A0G(strA0t, 3);
        JAS jas = new JAS();
        jas.A01 = c42849KNu;
        jas.A00 = imageAspectRatio;
        jas.A02 = strA0t;
        jas.A03 = true;
        jas.A04 = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(jas);
        canvasIcebreakersViewModel.A0A = c0vwA11;
        canvasIcebreakersViewModel.A0C = AbstractC22352AkD.A0z(c0vwA11);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C39471Ipa.A00);
        canvasIcebreakersViewModel.A09 = c0vwA00;
        canvasIcebreakersViewModel.A0B = AbstractC22352AkD.A0z(c0vwA00);
        canvasIcebreakersViewModel.A0G = C42031JuB.A02(anonymousClass473);
        canvasIcebreakersViewModel.A04 = enumC39783Iuq;
        C1BN.A0A();
        canvasIcebreakersViewModel.A0D = C18N.A1X(C1CO.A08(), 36324217756669351L);
        String[] stringArray = application.getResources().getStringArray(R.array._name_removed__res_0x7f030032);
        C24750yX.A0C(stringArray);
        canvasIcebreakersViewModel.A0K = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            AbstractC36441HSw.A0m(arrayListA0u, stringArray, i);
        }
        canvasIcebreakersViewModel.A05 = arrayListA0u;
        if (canvasIcebreakersViewModel.A03.A0N) {
            C1BN.A0A();
            z = C18N.A1X(C1CO.A08(), 36324217756472741L);
        }
        canvasIcebreakersViewModel.A0I = z;
        boolean zA08 = c42031JuB.A08(anonymousClass473);
        canvasIcebreakersViewModel.A0F = zA08;
        if (z || zA08) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36324217756276130L)) {
                z2 = true;
            }
        }
        canvasIcebreakersViewModel.A0E = z2;
        C1BN.A0A();
        canvasIcebreakersViewModel.A0H = z2 ? C18N.A1X(C1CO.A08(), 36324217756538278L) : true;
        ImagineCanvasParams imagineCanvasParams2 = canvasIcebreakersViewModel.A03;
        canvasIcebreakersViewModel.A0J = imagineCanvasParams2.A0S;
        ImagineCanvasDataRepository imagineCanvasDataRepository = canvasIcebreakersViewModel.A02;
        JT6 jt6 = imagineCanvasDataRepository.A01;
        InterfaceC44180KsO interfaceC44180KsO = jt6.A01;
        if (interfaceC44180KsO == null || !(interfaceC44180KsO instanceof C42846KNr) || jt6.A00 == null || !imagineCanvasParams2.A0R || (str = jt6.A03) == null) {
            AbstractC42681u7.A02(null, null, new C43334Kdb(canvasIcebreakersViewModel, null, 26), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel), 3);
            if (canvasIcebreakersViewModel.A0G) {
                AbstractC42681u7.A02(null, null, new C43331KdY(canvasIcebreakersViewModel, null, 4), ViewModelKt.getViewModelScope(canvasIcebreakersViewModel), 3);
            }
            CanvasIcebreakersViewModel.A01(canvasIcebreakersViewModel);
        } else {
            CanvasIcebreakersViewModel.A02(canvasIcebreakersViewModel, imagineCanvasDataRepository.A00, str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return canvasIcebreakersViewModel;
    }
}
