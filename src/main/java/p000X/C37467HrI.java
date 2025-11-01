package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37467HrI extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public AnonymousClass473 A01;
    public C41916Jrg A02;
    public ImagineMEmuParams A03;
    public boolean A04;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        C41916Jrg c41916Jrg = this.A02;
        boolean z = this.A04;
        ImagineMEmuParams imagineMEmuParams = this.A03;
        C18Q.A0W(application, anonymousClass473, c41916Jrg);
        C24750yX.A0G(imagineMEmuParams, 5);
        C39562Ir3 c39562Ir3 = new C39562Ir3(application);
        c39562Ir3.A01 = application;
        c39562Ir3.A03 = anonymousClass473;
        c39562Ir3.A04 = c41916Jrg;
        c39562Ir3.A0O = z;
        c39562Ir3.A0A = imagineMEmuParams;
        c39562Ir3.A0B = imagineMEmuParams.A08;
        c39562Ir3.A0C = imagineMEmuParams.A09;
        c39562Ir3.A0P = imagineMEmuParams.A0F;
        c39562Ir3.A0D = AnonymousClass016.A01(C43623KiT.A00);
        Context contextA08 = AbstractC22353AkE.A08(application);
        MEmuNetworkService mEmuNetworkService = new MEmuNetworkService();
        mEmuNetworkService.A00 = contextA08;
        mEmuNetworkService.A02 = anonymousClass473;
        mEmuNetworkService.A01 = AbstractC99564kv.A00(contextA08, anonymousClass473, C0RG.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39562Ir3.A07 = mEmuNetworkService;
        MEmuDataRepository mEmuDataRepository = new MEmuDataRepository();
        mEmuDataRepository.A00 = mEmuNetworkService;
        C17700kr c17700kr = C17700kr.A00;
        mEmuDataRepository.A02 = c17700kr;
        mEmuDataRepository.A01 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39562Ir3.A05 = mEmuDataRepository;
        c39562Ir3.A06 = new C41907JrW(null, null, null, null, 7);
        C0VW c0vwA10 = AbstractC22352AkD.A10(EnumC39835Ivg.A02);
        c39562Ir3.A0L = c0vwA10;
        c39562Ir3.A0N = AbstractC22352AkD.A0z(c0vwA10);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C41730Jmb.A00);
        c39562Ir3.A0K = c0vwA00;
        c39562Ir3.A0M = c0vwA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39562Ir3;
    }
}
