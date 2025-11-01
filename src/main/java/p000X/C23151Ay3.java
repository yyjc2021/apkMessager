package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import java.util.List;
import java.util.Set;

/* renamed from: X.Ay3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23151Ay3 extends ViewModel {
    public static final BVD A08 = new BVD(CJN.A03, "", 0, false, true, false);
    public int A00;
    public ThirdPartyAppsSettingsRepository A01;
    public Integer A02;
    public C0WC A03;
    public C0WC A04;
    public C0WF A05;
    public C0WF A06;
    public boolean A07;

    public static final void A00(C23151Ay3 c23151Ay3) {
        AbstractC42681u7.A02(null, null, new C22938AuA(c23151Ay3, null, 42), ViewModelKt.getViewModelScope(c23151Ay3), 3);
    }

    public static final void A01(C23151Ay3 c23151Ay3, boolean z) {
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        Set set;
        if (!z || (set = (thirdPartyAppsSettingsRepository = c23151Ay3.A01).A0B) == null) {
            c23151Ay3.A04.DG3(new BVA(AbstractC165607oQ.A1B(), C17700kr.A00, true, z));
            C29054DmG.A04(c23151Ay3, null, ViewModelKt.getViewModelScope(c23151Ay3), 20);
        } else {
            c23151Ay3.A04.DG3(new BVA(AbstractC12100Xa.A0x(C07260Aa.A03(set)), (List) thirdPartyAppsSettingsRepository.A0E.getValue(), false, z));
        }
    }
}
