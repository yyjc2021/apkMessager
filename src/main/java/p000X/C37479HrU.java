package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37479HrU extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public C41688Jlp A06;
    public ImagineCreateParams A07;
    public MetaAINuxRepository A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        MetaAINuxRepository metaAINuxRepository = this.A08;
        ImagineCreateParams imagineCreateParams = this.A07;
        C41805Jnw c41805Jnw = this.A02;
        C41854JqZ c41854JqZ = this.A03;
        C42000JtW c42000JtW = this.A04;
        C41688Jlp c41688Jlp = this.A06;
        Function1 function1 = this.A0G;
        Function0 function0 = this.A0A;
        Function1 function12 = this.A0C;
        Function1 function13 = this.A0D;
        Function1 function14 = this.A0B;
        Function1 function15 = this.A0F;
        Function1 function16 = this.A0E;
        Function0 function02 = this.A09;
        C18P.A1I(application, anonymousClass473);
        AbstractC22363AkO.A0u(3, imagineGenerationImageRepository, metaAINuxRepository, imagineCreateParams, c41805Jnw);
        C24750yX.A0G(c41854JqZ, 7);
        AbstractC165637oT.A1O(c42000JtW, c41688Jlp);
        AbstractC93764aE.A15(function1, function0, function12);
        AbstractC22360AkL.A1R(function13, function14);
        AbstractC93764aE.A0l(15, function15, function16, function02);
        C37447Hqo c37447Hqo = new C37447Hqo(application);
        c37447Hqo.A00 = application;
        c37447Hqo.A01 = anonymousClass473;
        c37447Hqo.A05 = imagineGenerationImageRepository;
        c37447Hqo.A09 = metaAINuxRepository;
        c37447Hqo.A07 = imagineCreateParams;
        c37447Hqo.A02 = c41805Jnw;
        c37447Hqo.A03 = c41854JqZ;
        c37447Hqo.A04 = c42000JtW;
        c37447Hqo.A06 = c41688Jlp;
        c37447Hqo.A0H = function1;
        c37447Hqo.A0B = function0;
        c37447Hqo.A0D = function12;
        c37447Hqo.A0E = function13;
        c37447Hqo.A0C = function14;
        c37447Hqo.A0G = function15;
        c37447Hqo.A0F = function16;
        c37447Hqo.A0A = function02;
        c37447Hqo.A0I = new C2tq(null);
        C17700kr c17700kr = C17700kr.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        String strA01 = AbstractC41824JoH.A01(application, imagineCreateParams);
        PromptParams promptParams = imagineCreateParams.A09;
        boolean z = promptParams != null ? promptParams.A02 : false;
        boolean z2 = !MetaAINuxRepository.A00(metaAINuxRepository).getBoolean("topical_results_long_press_tooltip", false);
        C18O.A1N(c17700kr, 3, strA01);
        C40337JAg c40337JAg = new C40337JAg();
        c40337JAg.A03 = "";
        c40337JAg.A02 = "";
        c40337JAg.A04 = c17700kr;
        c40337JAg.A00 = imageAspectRatio;
        c40337JAg.A01 = strA01;
        c40337JAg.A05 = z;
        c40337JAg.A06 = z2;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c40337JAg);
        c37447Hqo.A0J = c0vwA11;
        c37447Hqo.A0K = AbstractC22352AkD.A0z(c0vwA11);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37447Hqo, null, 7), ViewModelKt.getViewModelScope(c37447Hqo), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37447Hqo;
    }
}
