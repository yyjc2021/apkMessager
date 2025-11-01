package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37474HrP extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41789Jna A02;
    public ImagineCanvasParams A03;
    public C41689Jlq A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public Function2 A09;
    public InterfaceC17500kW A0A;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) throws Exception {
        String string;
        Object value;
        C40963JZs c40963JZs;
        CharSequence charSequence;
        boolean z;
        String str;
        ImagineCanvasDataRepository imagineCanvasDataRepository;
        JT6 jt6;
        InterfaceC44180KsO interfaceC44180KsO;
        JZ2 jz2;
        int i;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineCanvasParams imagineCanvasParams = this.A03;
        C41789Jna c41789Jna = this.A02;
        InterfaceC17500kW interfaceC17500kW = this.A0A;
        Function1 function1 = this.A08;
        Function2 function2 = this.A09;
        C41689Jlq c41689Jlq = this.A04;
        Function0 function0 = this.A06;
        Function1 function12 = this.A07;
        Function0 function02 = this.A05;
        C24750yX.A0H(application, 1, anonymousClass473);
        AbstractC22363AkO.A0u(3, imagineCanvasParams, interfaceC17500kW, c41789Jna, function1);
        AbstractC22362AkN.A1U(function2, c41689Jlq, function0);
        C24750yX.A0G(function12, 10);
        C24750yX.A0G(function02, 11);
        CanvasCreationViewModel canvasCreationViewModel = new CanvasCreationViewModel(application);
        canvasCreationViewModel.A00 = application;
        canvasCreationViewModel.A01 = anonymousClass473;
        canvasCreationViewModel.A05 = imagineCanvasParams;
        canvasCreationViewModel.A02 = c41789Jna;
        canvasCreationViewModel.A0D = function1;
        canvasCreationViewModel.A0E = function2;
        canvasCreationViewModel.A07 = c41689Jlq;
        canvasCreationViewModel.A0B = function0;
        canvasCreationViewModel.A0C = function12;
        canvasCreationViewModel.A0A = function02;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(canvasCreationViewModel);
        ImageAspectRatio imageAspectRatio = imagineCanvasParams.A01;
        ImagineCanvasNetworkService imagineCanvasNetworkService = new ImagineCanvasNetworkService(application, anonymousClass473, imagineCanvasParams.A02, imagineCanvasParams.A0D, imagineCanvasParams.A0E, imagineCanvasParams.A0I);
        ArrayList arrayList = null;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(application, anonymousClass473);
        String str2 = imagineCanvasParams.A0C;
        List<ImagineCanvasImage> list = imagineCanvasParams.A0G;
        if (list != null) {
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            for (ImagineCanvasImage imagineCanvasImage : list) {
                C24750yX.A0G(imagineCanvasImage, 0);
                String str3 = imagineCanvasImage.A04;
                String str4 = imagineCanvasImage.A06;
                arrayListA1S.add(new C40966JZv(null, imagineCanvasImage.A02, imagineCanvasImage.A03, str3, str4, "", imagineCanvasImage.A0B, imagineCanvasImage.A0A, imagineCanvasImage.A09, imagineCanvasImage.A08, str4, null, null, C18O.A0y(Integer.valueOf(imagineCanvasImage.A01), imagineCanvasImage.A00), true));
            }
            arrayList = arrayListA1S;
        }
        canvasCreationViewModel.A04 = new ImagineCanvasDataRepository(anonymousClass473, imageAspectRatio, imagineCanvasNetworkService, canvasCreationViewModel.A05.A03, metaAIFeedbackNetworkService, str2, arrayList, viewModelScope);
        ImagineCanvasParams imagineCanvasParams2 = canvasCreationViewModel.A05;
        String str5 = imagineCanvasParams2.A0C;
        if (str5 == null) {
            str5 = "";
        }
        ImageAspectRatio imageAspectRatio2 = imagineCanvasParams2.A01;
        Application application2 = canvasCreationViewModel.A00;
        Integer num = imagineCanvasParams2.A05;
        if (num == null) {
            string = null;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                i = 2132026469;
            } else if (iIntValue == 2) {
                i = 2132026492;
            } else if (iIntValue != 1) {
                if (iIntValue == 3) {
                    i = 2132026486;
                }
                string = null;
            } else {
                i = 2132026480;
            }
            string = application2.getString(i);
        }
        Application application3 = canvasCreationViewModel.A00;
        String strA0t = canvasCreationViewModel.A05.A0B;
        if (strA0t == null) {
            strA0t = C18N.A0t(application3, 2132026517);
        }
        C17700kr c17700kr = C17700kr.A00;
        C24750yX.A0G(c17700kr, 6);
        C24750yX.A0G(strA0t, 11);
        C40963JZs c40963JZs2 = new C40963JZs();
        c40963JZs2.A03 = str5;
        c40963JZs2.A09 = false;
        c40963JZs2.A0A = false;
        c40963JZs2.A00 = null;
        c40963JZs2.A01 = null;
        c40963JZs2.A06 = c17700kr;
        c40963JZs2.A02 = imageAspectRatio2;
        c40963JZs2.A04 = string;
        c40963JZs2.A07 = false;
        c40963JZs2.A0B = false;
        c40963JZs2.A05 = strA0t;
        c40963JZs2.A08 = true;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c40963JZs2);
        canvasCreationViewModel.A0J = c0vwA11;
        canvasCreationViewModel.A0L = AbstractC22352AkD.A0z(c0vwA11);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C39474Ipd.A00);
        canvasCreationViewModel.A0I = c0vwA00;
        canvasCreationViewModel.A0K = AbstractC22352AkD.A0z(c0vwA00);
        canvasCreationViewModel.A0H = new C2tq(null);
        canvasCreationViewModel.A0G = new C2tq(null);
        canvasCreationViewModel.A08 = AnonymousClass001.A0t();
        C59921Tzu c59921Tzu = C59921Tzu.A03;
        C24750yX.A0K(c59921Tzu, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
        canvasCreationViewModel.A0F = c59921Tzu;
        C42031JuB c42031JuB = C42031JuB.A00;
        canvasCreationViewModel.A0O = C42031JuB.A02(canvasCreationViewModel.A01);
        EnumC39783Iuq enumC39783Iuq = canvasCreationViewModel.A05.A03;
        if (enumC39783Iuq == null) {
            enumC39783Iuq = EnumC39783Iuq.A04;
        }
        canvasCreationViewModel.A06 = enumC39783Iuq;
        String[] stringArray = canvasCreationViewModel.A00.getResources().getStringArray(R.array._name_removed__res_0x7f030032);
        C24750yX.A0C(stringArray);
        canvasCreationViewModel.A0P = stringArray;
        int length = stringArray.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i2 = 0; i2 < length; i2++) {
            AbstractC36441HSw.A0m(arrayListA0u, stringArray, i2);
        }
        canvasCreationViewModel.A09 = arrayListA0u;
        canvasCreationViewModel.A0N = c42031JuB.A08(canvasCreationViewModel.A01);
        C24750yX.A0G(canvasCreationViewModel.A01, 0);
        C1BN.A0A();
        canvasCreationViewModel.A0M = C18N.A1X(C1CO.A08(), 36324217755817372L);
        C24750yX.A0G(canvasCreationViewModel.A01, 0);
        C24750yX.A0G(canvasCreationViewModel.A01, 0);
        AbstractC42681u7.A02(null, null, new C43334Kdb(canvasCreationViewModel, null, 24), ViewModelKt.getViewModelScope(canvasCreationViewModel), 3);
        AbstractC42681u7.A02(null, null, new C43331KdY(canvasCreationViewModel, interfaceC17500kW, null, 0), ViewModelKt.getViewModelScope(canvasCreationViewModel), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(canvasCreationViewModel, null, 25), ViewModelKt.getViewModelScope(canvasCreationViewModel), 3);
        if (canvasCreationViewModel.A0O) {
            AbstractC42681u7.A02(null, null, new C43331KdY(canvasCreationViewModel, null, 1), ViewModelKt.getViewModelScope(canvasCreationViewModel), 3);
        }
        ImagineCanvasParams imagineCanvasParams3 = canvasCreationViewModel.A05;
        if (!imagineCanvasParams3.A0R || (interfaceC44180KsO = (jt6 = (imagineCanvasDataRepository = canvasCreationViewModel.A04).A01).A01) == null || !(interfaceC44180KsO instanceof C42846KNr) || (jz2 = jt6.A00) == null) {
            String str6 = imagineCanvasParams3.A0C;
            if (str6 == null || str6.length() == 0) {
                C0WC c0wc = canvasCreationViewModel.A0J;
                do {
                    value = c0wc.getValue();
                    c40963JZs = (C40963JZs) value;
                    charSequence = c40963JZs.A03;
                    z = c40963JZs.A09;
                } while (!c0wc.AH4(value, C40963JZs.A00(c40963JZs.A00, c40963JZs.A01, c40963JZs.A02, charSequence, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, z, true, c40963JZs.A07, true, true)));
            } else if (imagineCanvasParams3.A0G != null) {
                CanvasCreationViewModel.A02(canvasCreationViewModel, str6);
            } else if (imagineCanvasParams3.A06 != C0RG.A00 || (str = imagineCanvasParams3.A09) == null) {
                CanvasCreationViewModel.A03(canvasCreationViewModel, str6);
            } else {
                String strA0r = AbstractC93744aC.A0r(str6);
                if (((C40963JZs) canvasCreationViewModel.A0L.getValue()).A06.isEmpty()) {
                    CanvasCreationViewModel.A02(canvasCreationViewModel, strA0r);
                }
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43322KdP(canvasCreationViewModel, ((C40963JZs) canvasCreationViewModel.A0J.getValue()).A00, str, str6, strA0r, (InterfaceC09350Kg) null, 1), ViewModelKt.getViewModelScope(canvasCreationViewModel), 2);
            }
        } else {
            imagineCanvasDataRepository.A00 = jt6.A02;
            while (!AbstractC22355AkG.A1a(jz2, imagineCanvasDataRepository.A06)) {
            }
            while (!AbstractC22355AkG.A1a(interfaceC44180KsO, imagineCanvasDataRepository.A05)) {
            }
            jt6.A00 = null;
            jt6.A01 = null;
            jt6.A03 = null;
            jt6.A02 = EnumC39783Iuq.A04;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return canvasCreationViewModel;
    }
}
