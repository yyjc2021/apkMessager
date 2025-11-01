package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37476HrR extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41805Jnw A02;
    public C41854JqZ A03;
    public C42000JtW A04;
    public ImagineGenerationImageRepository A05;
    public ImagineCreateParams A06;
    public C40267J7i A07;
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
        ImagineCreateParams imagineCreateParams = this.A06;
        C41805Jnw c41805Jnw = this.A02;
        C41854JqZ c41854JqZ = this.A03;
        C42000JtW c42000JtW = this.A04;
        C40267J7i c40267J7i = this.A07;
        Function1 function1 = this.A09;
        Function1 function12 = this.A0B;
        Function1 function13 = this.A0A;
        Function1 function14 = this.A0C;
        Function0 function0 = this.A08;
        C18P.A1I(application, anonymousClass473);
        C24750yX.A0G(imagineGenerationImageRepository, 3);
        C24750yX.A0G(imagineCreateParams, 4);
        AbstractC93764aE.A14(c41805Jnw, c41854JqZ, c42000JtW);
        C24750yX.A0G(function1, 9);
        AbstractC93764aE.A15(function12, function13, function14);
        C24750yX.A0G(function0, 13);
        C37449Hqq c37449Hqq = new C37449Hqq(application);
        c37449Hqq.A00 = application;
        c37449Hqq.A01 = anonymousClass473;
        c37449Hqq.A05 = imagineGenerationImageRepository;
        c37449Hqq.A06 = imagineCreateParams;
        c37449Hqq.A02 = c41805Jnw;
        c37449Hqq.A03 = c41854JqZ;
        c37449Hqq.A04 = c42000JtW;
        c37449Hqq.A07 = c40267J7i;
        c37449Hqq.A09 = function1;
        c37449Hqq.A0B = function12;
        c37449Hqq.A0A = function13;
        c37449Hqq.A0C = function14;
        c37449Hqq.A08 = function0;
        c37449Hqq.A0D = new C2tq(null);
        KO0 ko0 = KO0.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        String strA01 = AbstractC41824JoH.A01(application, imagineCreateParams);
        PromptParams promptParams = imagineCreateParams.A09;
        boolean z = promptParams != null ? promptParams.A02 : false;
        AbstractC22357AkI.A1T(ko0, strA01, 3);
        JAG jag = new JAG();
        jag.A01 = ko0;
        jag.A00 = imageAspectRatio;
        jag.A02 = strA01;
        jag.A03 = z;
        C0VW c0vwA11 = AbstractC22355AkG.A11(jag);
        c37449Hqq.A0E = c0vwA11;
        c37449Hqq.A0F = AbstractC22352AkD.A0z(c0vwA11);
        C37449Hqq.A00(c37449Hqq);
        AbstractC42681u7.A02(null, null, new C43335Kdc(c37449Hqq, null, 3), ViewModelKt.getViewModelScope(c37449Hqq), 3);
        if (AbstractC41824JoH.A02(anonymousClass473, imagineCreateParams)) {
            AbstractC42681u7.A02(null, null, new C43335Kdc(c37449Hqq, null, 4), ViewModelKt.getViewModelScope(c37449Hqq), 3);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37449Hqq;
    }
}
