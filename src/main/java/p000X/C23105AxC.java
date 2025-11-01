package p000X;

import android.app.Application;
import android.net.ConnectivityManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.proxygen.LigerSamplePolicy;
import redex.C$StoreFenceHelper;

/* renamed from: X.AxC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C23105AxC extends AndroidViewModel {
    public C34415GQg A00;
    public Boolean A01;
    public boolean A02;
    public final LiveData A03;
    public final LiveData A04;
    public final LiveData A05;
    public final LiveData A06;
    public final LiveData A07;
    public final AbstractC26202CYj A08;
    public final EAN A09;
    public final Integer A0A;
    public final InterfaceC12030Wt A0B;
    public final C28564Dcs A0C;
    public final J77 A0D;
    public final InterfaceC30141EAb A0E;
    public final InterfaceC17500kW A0F;
    public final InterfaceC17500kW A0G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23105AxC(Application application, AbstractC26202CYj abstractC26202CYj, InterfaceC30141EAb interfaceC30141EAb, EAN ean) {
        super(application);
        AbstractC22363AkO.A1U(application, abstractC26202CYj, ean, interfaceC30141EAb);
        this.A08 = abstractC26202CYj;
        this.A09 = ean;
        this.A0E = interfaceC30141EAb;
        this.A00 = C34415GQg.A01("InstallViewModel");
        Application application2 = this.application;
        C24750yX.A0K(application2, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        C28564Dcs c28564Dcs = new C28564Dcs(application2, abstractC26202CYj, interfaceC30141EAb, ean);
        C33841cs c33841cs = this.impl;
        if (c33841cs != null) {
            c33841cs.A01(c28564Dcs);
        }
        this.A0C = c28564Dcs;
        J77 j77 = new J77();
        Object systemService = application.getSystemService((Class<Object>) ConnectivityManager.class);
        C24750yX.A0K(systemService, C18M.A00(513));
        j77.A00 = (ConnectivityManager) systemService;
        C0G7 c0g7A00 = C0G6.A00(new C22416AlG(j77, null, 0));
        j77.A01 = c0g7A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = j77;
        C0AR c0ar = C0AR.A00;
        this.A04 = FlowLiveDataConversions.asLiveData(c0g7A00, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        this.A0A = c28564Dcs.A02;
        InterfaceC17500kW interfaceC17500kW = c28564Dcs.A03;
        this.A07 = FlowLiveDataConversions.asLiveData(C22440Alf.A00(this, interfaceC17500kW, 37), c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        this.A06 = FlowLiveDataConversions.asLiveData(interfaceC17500kW, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        InterfaceC17500kW interfaceC17500kWA01 = AbstractC07440Ax.A01(new C18B(new C29057DmO((InterfaceC09350Kg) null, this, 14), C22372AkY.A08(c0g7A00, interfaceC17500kW, 29)));
        this.A0G = interfaceC17500kWA01;
        this.A05 = FlowLiveDataConversions.asLiveData(interfaceC17500kWA01, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A0C, 10, 10);
        this.A0B = c07370AoA00;
        InterfaceC17500kW interfaceC17500kWA012 = AbstractC07440Ax.A01(c07370AoA00);
        this.A0F = interfaceC17500kWA012;
        this.A03 = FlowLiveDataConversions.asLiveData(interfaceC17500kWA012, c0ar, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    public static void A00(Throwable th, C0K4 c0k4) {
        ((C23105AxC) c0k4.getValue()).A09.softReport("OxygenInstallSDK_UnexpectedException", th);
    }

    public final void A01(QR8 qr8) {
        C22556Anb.A00(qr8, this, ViewModelKt.getViewModelScope(this), 49);
    }

    public final void A02(boolean z) {
        InterfaceC30055E6s interfaceC30055E6s;
        Object value = this.A07.getValue();
        if (!(value instanceof EC4) || (interfaceC30055E6s = (EC4) value) == null) {
            return;
        }
        this.A01 = Boolean.valueOf(z);
        C34415GQg c34415GQg = this.A00;
        CVB cvb = ((DU2) interfaceC30055E6s).A00.A04;
        cvb.A04.A01(new RunnableC28834DhX(c34415GQg, cvb, z));
    }
}
