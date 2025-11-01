package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37480HrV extends ViewModelProvider.AndroidViewModelFactory {
    public final /* synthetic */ Application A00;
    public final /* synthetic */ C39632IsM A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37480HrV(Application application, C39632IsM c39632IsM) {
        super(application);
        this.A00 = application;
        this.A01 = c39632IsM;
        C24750yX.A0F(application);
    }

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        C39632IsM c39632IsM = this.A01;
        if (((ImagineVideoParams) JHB.A00(c39632IsM).A02.getValue()).A02 instanceof ImagineVideoParams.StartingAsset.UserImage) {
            if (cls.isAssignableFrom(C39572IrM.class)) {
                Application application = this.A00;
                C24750yX.A0F(application);
                ImagineVideoParams imagineVideoParams = (ImagineVideoParams) JHB.A00(c39632IsM).A02.getValue();
                AnonymousClass473 anonymousClass473A0r = AbstractC36437HSs.A0r(c39632IsM);
                Function1 function1 = JHB.A00(c39632IsM).A00;
                C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c39632IsM, 43);
                C43357Ke5 c43357Ke5 = new C43357Ke5(c39632IsM, 0);
                C41786JnX c41786JnXA03 = AbstractC41937Js4.A03(anonymousClass473A0r);
                AbstractC22363AkO.A1U(application, imagineVideoParams, anonymousClass473A0r, function1);
                C24750yX.A0G(c41786JnXA03, 7);
                C39572IrM c39572IrM = new C39572IrM(application, anonymousClass473A0r, c41786JnXA03, imagineVideoParams, function1, c43345KdpA1L, c43357Ke5);
                c39572IrM.A00 = application;
                c39572IrM.A04 = imagineVideoParams;
                c39572IrM.A02 = anonymousClass473A0r;
                c39572IrM.A07 = function1;
                c39572IrM.A06 = c43345KdpA1L;
                c39572IrM.A08 = c43357Ke5;
                c39572IrM.A03 = c41786JnXA03;
                c39572IrM.A05 = new C40932JYm(application, imagineVideoParams.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39572IrM;
            }
        } else if (cls.isAssignableFrom(ImagineVideoViewModel.class)) {
            Application application2 = this.A00;
            C24750yX.A0F(application2);
            ImagineVideoParams imagineVideoParams2 = (ImagineVideoParams) JHB.A00(c39632IsM).A02.getValue();
            AnonymousClass473 anonymousClass473A0r2 = AbstractC36437HSs.A0r(c39632IsM);
            return new ImagineVideoViewModel(application2, anonymousClass473A0r2, AbstractC41937Js4.A03(anonymousClass473A0r2), imagineVideoParams2, JHB.A00(c39632IsM).A00, AbstractC36435HSq.A1L(c39632IsM, 44), new C43357Ke5(c39632IsM, 1));
        }
        throw AnonymousClass002.A05(cls, AbstractC22351AkC.A00(45), AnonymousClass001.A0k());
    }
}
