package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;

/* loaded from: classes10.dex */
public abstract class P4h extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "DependencyLinkingFragment";
    public PeF A00 = PeF.A03;
    public InterfaceC55939Rsq A01;
    public IdCaptureLogger A02;
    public DefaultIdCaptureUi A03;
    public boolean A04;
    public boolean A05;
    public Bundle A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof InterfaceC56172RxC) {
            IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) ((InterfaceC56172RxC) context);
            idCaptureBaseActivity.A2e();
            this.A03 = idCaptureBaseActivity.A08;
            this.A02 = idCaptureBaseActivity.A2f();
            this.A01 = idCaptureBaseActivity.A02;
            this.A06 = idCaptureBaseActivity.A2e().A03;
            PeF peFA00 = idCaptureBaseActivity.A2e().A00();
            C24750yX.A0C(peFA00);
            this.A00 = peFA00;
            this.A05 = idCaptureBaseActivity.A2e().A0M;
            this.A04 = idCaptureBaseActivity.A2e().A0P;
            C24750yX.A0C(idCaptureBaseActivity.A2e().A03());
        }
    }
}
