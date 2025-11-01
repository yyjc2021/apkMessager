package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37471HrM extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C42000JtW A02;
    public ImagineEditParams A03;
    public Function1 A04;
    public Function1 A05;
    public InterfaceC17500kW A06;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        boolean z;
        String str;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineEditParams imagineEditParams = this.A03;
        C42000JtW c42000JtW = this.A02;
        InterfaceC17500kW interfaceC17500kW = this.A06;
        Function1 function1 = this.A05;
        Function1 function12 = this.A04;
        C24750yX.A0H(application, 1, anonymousClass473);
        AbstractC22363AkO.A0u(3, imagineEditParams, c42000JtW, interfaceC17500kW, function1);
        C24750yX.A0G(function12, 7);
        C37454Hqy c37454Hqy = new C37454Hqy(application);
        c37454Hqy.A00 = anonymousClass473;
        c37454Hqy.A05 = imagineEditParams;
        c37454Hqy.A02 = c42000JtW;
        c37454Hqy.A0C = interfaceC17500kW;
        c37454Hqy.A0A = function1;
        c37454Hqy.A09 = function12;
        c37454Hqy.A07 = imagineEditParams.A05;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41770JnF(null, null, false, false, false, false, true, false));
        c37454Hqy.A0F = c0vwA10;
        c37454Hqy.A0I = c0vwA10;
        MediaEditParams mediaEditParams = imagineEditParams.A04;
        c37454Hqy.A06 = mediaEditParams;
        ImagineFeature imagineFeature = imagineEditParams.A02;
        ImagineFeature imagineFeature2 = ImagineFeature.A05;
        if (imagineFeature != imagineFeature2) {
            z = false;
        } else {
            if ((mediaEditParams != null ? mediaEditParams.A03 : null) != C0RG.A01) {
                z = true;
                if ((mediaEditParams != null ? mediaEditParams.A03 : null) == C0RG.A00) {
                }
            }
        }
        c37454Hqy.A0K = z;
        float fA00 = C37454Hqy.A00(c37454Hqy);
        AbstractC40109J0y abstractC40109J0y = C39506Iq9.A00;
        C0VW c0vwA102 = AbstractC22352AkD.A10(new C39513IqG(KM1.A00, abstractC40109J0y, null, null, null, null, fA00, false, false, true, true));
        c37454Hqy.A0E = c0vwA102;
        c37454Hqy.A0H = c0vwA102;
        if (z) {
            abstractC40109J0y = C39507IqA.A00;
        }
        C0VW c0vwA00 = AbstractC07270Ab.A00(abstractC40109J0y);
        c37454Hqy.A0D = c0vwA00;
        c37454Hqy.A0G = c0vwA00;
        c37454Hqy.A08 = C18N.A10();
        C41688Jlp c41688Jlp = new C41688Jlp(ViewModelKt.getViewModelScope(c37454Hqy));
        c37454Hqy.A04 = c41688Jlp;
        c37454Hqy.A0B = c41688Jlp.A03;
        c37454Hqy.A0N = true;
        ImagineEditRepository imagineEditRepository = new ImagineEditRepository(application, anonymousClass473, c42000JtW, imagineEditParams.A01, new ImagineNetworkService(application, anonymousClass473, imagineEditParams.A03, imagineEditParams.A0C, imagineEditParams.A0D), new MetaAIFeedbackNetworkService(application, anonymousClass473), C43743KkR.A00(c37454Hqy, 49), ViewModelKt.getViewModelScope(c37454Hqy), imagineEditParams.A0J, imagineEditParams.A0K);
        c37454Hqy.A03 = imagineEditRepository;
        c37454Hqy.A0J = C18O.A1W(imagineFeature, ImagineFeature.A06);
        MediaEditParams mediaEditParams2 = c37454Hqy.A06;
        if (mediaEditParams2 != null) {
            if (c37454Hqy.A01 == null) {
                c37454Hqy.A01 = AbstractC41937Js4.A02(C37454Hqy.A01(c37454Hqy), anonymousClass473, imagineEditParams);
            }
            if (imagineFeature == imagineFeature2) {
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43335Kdc(c37454Hqy, null, 2), ViewModelKt.getViewModelScope(c37454Hqy), 2);
            }
            List list = mediaEditParams2.A0C;
            if (list.isEmpty()) {
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C29026Dlo(application, c37454Hqy, mediaEditParams2.A07, null, 17), ViewModelKt.getViewModelScope(c37454Hqy), 2);
            } else if (!C37454Hqy.A07(c37454Hqy)) {
                int size = list.size();
                MediaEditParams mediaEditParams3 = c37454Hqy.A06;
                if (mediaEditParams3 == null || (str = mediaEditParams3.A08) == null) {
                    str = "";
                }
                if (size > 0) {
                    AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43318KdC(list, application, c37454Hqy, str, null, size, 0), ViewModelKt.getViewModelScope(c37454Hqy), 2);
                }
            }
        }
        C37454Hqy.A05(c37454Hqy, new C36627Hac(31, mediaEditParams2, c37454Hqy), imagineEditRepository.A0B);
        C37454Hqy.A05(c37454Hqy, C36628Had.A00(c37454Hqy, 32), imagineEditRepository.A09);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37454Hqy, null, 1), ViewModelKt.getViewModelScope(c37454Hqy), 3);
        C37454Hqy.A05(c37454Hqy, C36628Had.A00(c37454Hqy, 33), interfaceC17500kW);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37454Hqy;
    }
}
