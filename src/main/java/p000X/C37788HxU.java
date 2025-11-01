package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import java.util.List;

/* renamed from: X.HxU */
/* loaded from: classes8.dex */
public final class C37788HxU extends C62082rd implements InterfaceC44639Kzy {
    public static final String __redex_internal_original_name = "CanvasBaseMomentsCardFragment";
    public C41976Jt4 A00;
    public LithoView A01;
    public MontageFriendsTabMomentsBackgroundCoordinator A02;
    public final C273418w A03 = C273518x.A00(66011);
    public final C0K4 A04 = C29674DwT.A00(C0RG.A0C, this, 12);

    public C37788HxU() {
        C273318u.A02(this, 66205);
    }

    public final void A1X() {
        MontageFriendsTabMomentsBackgroundCoordinator montageFriendsTabMomentsBackgroundCoordinator = this.A02;
        if (montageFriendsTabMomentsBackgroundCoordinator == null) {
            C24750yX.A0O("montageFriendsTabMomentsBackgroundCoordinator");
            throw C0RU.createAndThrow();
        }
        List list = montageFriendsTabMomentsBackgroundCoordinator.A03;
        if (list != null) {
            list.get(montageFriendsTabMomentsBackgroundCoordinator.A00);
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public EnumC131566Hd Adw() {
        return EnumC131566Hd.A03;
    }

    @Override // p000X.InterfaceC44639Kzy
    public C6HZ Adx() {
        return C6HZ.A03;
    }

    @Override // p000X.InterfaceC44639Kzy
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44639Kzy
    public void BtO() {
        C41976Jt4 c41976Jt4 = this.A00;
        if (c41976Jt4 != null) {
            C42349K4c c42349K4c = c41976Jt4.A00;
            CallerContext callerContext = C42349K4c.A1j;
            InterfaceC44639Kzy interfaceC44639KzyA03 = c42349K4c.A1G.A03();
            ((MontageFriendsTabMomentsBackgroundCoordinator) c42349K4c.A0c.get()).A00 = 0;
            if (interfaceC44639KzyA03 instanceof C37788HxU) {
                ((C37788HxU) interfaceC44639KzyA03).A1X();
            }
            c42349K4c.A1L.D9g();
            c42349K4c.A11.A0h();
        }
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bwv(EnumC39741IuA enumC39741IuA) {
    }

    @Override // p000X.InterfaceC44639Kzy
    public void Bww(boolean z) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-822343533);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A02 = (MontageFriendsTabMomentsBackgroundCoordinator) AbstractC29061Hl.A06((AnonymousClass473) this.A04.getValue(), 114796);
        this.A01 = ECH.A0E(this);
        A1X();
        LithoView lithoView = this.A01;
        C0DX.A08(43310107, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(965258975);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(437842984, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            K0K.A00(lithoView, this, 6);
        }
    }
}
