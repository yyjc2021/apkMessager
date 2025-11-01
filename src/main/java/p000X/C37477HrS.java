package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37477HrS extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public C41688Jlp A06;
    public ImagineCreateParams A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        ImagineCreateParams imagineCreateParams = this.A07;
        C41805Jnw c41805Jnw = this.A02;
        C41854JqZ c41854JqZ = this.A03;
        C42000JtW c42000JtW = this.A04;
        C41688Jlp c41688Jlp = this.A06;
        Function1 function1 = this.A0C;
        Function0 function0 = this.A08;
        Function1 function12 = this.A0A;
        Function1 function13 = this.A0B;
        Function1 function14 = this.A09;
        C18P.A1I(application, anonymousClass473);
        AbstractC22361AkM.A0y(3, imagineGenerationImageRepository, imagineCreateParams, c41805Jnw);
        C24750yX.A0G(c41854JqZ, 6);
        AbstractC22362AkN.A1U(c42000JtW, c41688Jlp, function1);
        AbstractC93764aE.A15(function0, function12, function13);
        C24750yX.A0G(function14, 13);
        C37457Hr2 c37457Hr2 = new C37457Hr2(application);
        c37457Hr2.A00 = application;
        c37457Hr2.A01 = anonymousClass473;
        c37457Hr2.A05 = imagineGenerationImageRepository;
        c37457Hr2.A07 = imagineCreateParams;
        c37457Hr2.A02 = c41805Jnw;
        c37457Hr2.A03 = c41854JqZ;
        c37457Hr2.A04 = c42000JtW;
        c37457Hr2.A06 = c41688Jlp;
        c37457Hr2.A0C = function1;
        c37457Hr2.A08 = function0;
        c37457Hr2.A0A = function12;
        c37457Hr2.A0B = function13;
        c37457Hr2.A09 = function14;
        c37457Hr2.A0D = new C2tq(null);
        C17700kr c17700kr = C17700kr.A00;
        int i = imagineCreateParams.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        boolean z = !C42031JuB.A07(anonymousClass473);
        ImagineFeature imagineFeature = imagineCreateParams.A05;
        ImagineFeature imagineFeature2 = ImagineFeature.A07;
        boolean zA1X = AbstractC93744aC.A1X(imagineFeature, imagineFeature2);
        PromptParams promptParams = imagineCreateParams.A09;
        C0VW c0vwA10 = AbstractC22352AkD.A10(new C40960JZp(imageAspectRatio, "", AbstractC41824JoH.A01(application, imagineCreateParams), c17700kr, i, z, zA1X, !(promptParams != null ? promptParams.A03 : false), promptParams != null ? promptParams.A02 : false, imagineFeature != imagineFeature2));
        c37457Hr2.A0E = c0vwA10;
        c37457Hr2.A0F = AbstractC22352AkD.A0z(c0vwA10);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37457Hr2, null, 6), ViewModelKt.getViewModelScope(c37457Hr2), 3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37457Hr2;
    }
}
