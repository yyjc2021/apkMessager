package p000X;

import android.app.Application;
import android.content.res.Resources;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37472HrN extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public J66 A01;
    public AnonymousClass473 A02;
    public C41805Jnw A03;
    public C41854JqZ A04;
    public C42000JtW A05;
    public ImagineCreateParams A06;
    public InterfaceC17500kW A07;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0070  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A02;
        ImagineCreateParams imagineCreateParams = this.A06;
        C41805Jnw c41805Jnw = this.A03;
        C42000JtW c42000JtW = this.A05;
        C41854JqZ c41854JqZ = this.A04;
        InterfaceC17500kW interfaceC17500kW = this.A07;
        J66 j66 = this.A01;
        C24750yX.A0H(application, 1, anonymousClass473);
        AbstractC22363AkO.A0u(3, imagineCreateParams, c41805Jnw, c42000JtW, c41854JqZ);
        C24750yX.A0G(interfaceC17500kW, 7);
        C37455Hqz c37455Hqz = new C37455Hqz(application);
        c37455Hqz.A01 = application;
        c37455Hqz.A03 = anonymousClass473;
        c37455Hqz.A0D = imagineCreateParams;
        c37455Hqz.A05 = c41805Jnw;
        c37455Hqz.A07 = c42000JtW;
        c37455Hqz.A06 = c41854JqZ;
        c37455Hqz.A0S = interfaceC17500kW;
        c37455Hqz.A02 = j66;
        String[] stringArray = application.getResources().getStringArray(R.array._name_removed__res_0x7f030031);
        C24750yX.A0C(stringArray);
        c37455Hqz.A0l = stringArray;
        c37455Hqz.A0J = C18N.A0t(application, 2132026528);
        int length = stringArray.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            AbstractC36441HSw.A0m(arrayListA0u, stringArray, i);
        }
        c37455Hqz.A0L = arrayListA0u;
        ImagineCreateParams imagineCreateParams2 = c37455Hqz.A0D;
        ImageAspectRatio imageAspectRatio = imagineCreateParams2.A04;
        if (imagineCreateParams2.A0X) {
            z = C42031JuB.A02(c37455Hqz.A03);
        }
        c37455Hqz.A0g = z;
        C24750yX.A0G(c37455Hqz.A03, 0);
        C1BN.A0A();
        c37455Hqz.A0i = C18N.A1X(C1CO.A08(), 36324217755030930L);
        C24750yX.A0G(c37455Hqz.A03, 0);
        C1BN.A0A();
        c37455Hqz.A0e = C18N.A1X(C1CO.A08(), 36324217755096467L);
        C24750yX.A0G(c37455Hqz.A03, 0);
        C1BN.A0A();
        c37455Hqz.A0f = C18N.A1X(C1CO.A08(), 36324217756079519L);
        c37455Hqz.A0F = c37455Hqz.A0D.A08;
        C24750yX.A0G(c37455Hqz.A03, 0);
        C1BN.A0A();
        c37455Hqz.A0d = C18N.A1X(C1CO.A08(), 36324217754768782L);
        ImagineCreateParams imagineCreateParams3 = c37455Hqz.A0D;
        boolean z4 = imagineCreateParams3.A0Y;
        c37455Hqz.A0h = z4;
        c37455Hqz.A00 = imagineCreateParams3.A00;
        C24750yX.A0G(c37455Hqz.A03, 0);
        ImagineCreateParams imagineCreateParams4 = c37455Hqz.A0D;
        ImagineFeature imagineFeature = imagineCreateParams4.A05;
        c37455Hqz.A0E = imagineFeature;
        ImagineNetworkService imagineNetworkService = new ImagineNetworkService(c37455Hqz.A01, c37455Hqz.A03, imagineCreateParams4.A06, imagineCreateParams4.A0L, imagineCreateParams4.A0M);
        c37455Hqz.A0G = imagineNetworkService;
        MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = new MetaAIFeedbackNetworkService(c37455Hqz.A01, c37455Hqz.A03);
        c37455Hqz.A0H = metaAIFeedbackNetworkService;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c37455Hqz);
        AnonymousClass473 anonymousClass4732 = c37455Hqz.A03;
        Application application2 = c37455Hqz.A01;
        C42000JtW c42000JtW2 = c37455Hqz.A07;
        ImagineCreateParams imagineCreateParams5 = c37455Hqz.A0D;
        boolean z5 = imagineCreateParams5.A0c;
        boolean z6 = imagineCreateParams5.A0d;
        PromptParams promptParams = imagineCreateParams5.A09;
        String str = promptParams != null ? promptParams.A01 : null;
        boolean z7 = imagineCreateParams5.A0W;
        boolean zA1W = C18O.A1W(imagineFeature, ImagineFeature.A07);
        MEmuClientInteractionParams mEmuClientInteractionParams = imagineCreateParams5.A03;
        EnumC40037IzD enumC40037IzD = mEmuClientInteractionParams != null ? mEmuClientInteractionParams.A01 : null;
        C24750yX.A0G(anonymousClass4732, 0);
        c37455Hqz.A08 = new ImagineGenerationImageRepository(application2, enumC40037IzD, anonymousClass4732, c42000JtW2, null, imageAspectRatio, imagineNetworkService, metaAIFeedbackNetworkService, str, viewModelScope, z5, z6, z, z4, zA1W, z7);
        c37455Hqz.A0I = new MetaAINuxRepository(c37455Hqz.A01, c37455Hqz.A03);
        C41688Jlp c41688Jlp = new C41688Jlp(ViewModelKt.getViewModelScope(c37455Hqz));
        c37455Hqz.A0A = c41688Jlp;
        c37455Hqz.A0R = c41688Jlp.A03;
        c37455Hqz.A09 = new JYL(c37455Hqz.A01, c37455Hqz.A07, imageAspectRatio, imagineNetworkService, ViewModelKt.getViewModelScope(c37455Hqz));
        c37455Hqz.A0X = AbstractC07270Ab.A00(null);
        PromptParams promptParams2 = c37455Hqz.A0D.A09;
        if (promptParams2 != null) {
            z2 = promptParams2.A04;
            z3 = promptParams2.A05;
        } else {
            z2 = true;
            z3 = true;
        }
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C41770JnF(null, null, false, false, false, false, z2, z3));
        c37455Hqz.A0W = c0vwA10;
        c37455Hqz.A0c = c0vwA10;
        c37455Hqz.A0N = new C06E();
        c37455Hqz.A0M = AnonymousClass016.A00(C0RG.A0C, C43743KkR.A00(c37455Hqz, 47));
        C39522IqP c39522IqP = C39522IqP.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(c39522IqP);
        c37455Hqz.A0V = c0vwA00;
        c37455Hqz.A0b = c0vwA00;
        C39511IqE c39511IqE = C39511IqE.A00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(c39511IqE);
        c37455Hqz.A0U = c0vwA002;
        c37455Hqz.A0a = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(C41725JmW.A00);
        c37455Hqz.A0T = c0vwA003;
        c37455Hqz.A0Z = c0vwA003;
        c37455Hqz.A0Y = AbstractC22352AkD.A10(false);
        c37455Hqz.A0j = true;
        c37455Hqz.A0K = "suggested";
        c37455Hqz.A04 = EnumC39781Iuo.A04;
        c37455Hqz.A0B = c39511IqE;
        c37455Hqz.A0C = c39522IqP;
        c37455Hqz.A0P = new C2tq(null);
        c37455Hqz.A0O = new C2tq(null);
        c37455Hqz.A0Q = new C2tq(null);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 42), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 43), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 44), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 45), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 46), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 47), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 48), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        AbstractC42681u7.A02(null, null, new C43334Kdb(c37455Hqz, null, 49), ViewModelKt.getViewModelScope(c37455Hqz), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37455Hqz;
    }
}
