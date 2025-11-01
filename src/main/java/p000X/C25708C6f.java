package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.DefaultPresenceManager;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* renamed from: X.C6f, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25708C6f extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4ActiveStatusSettingsFragment";
    public FbUserSession A00;
    public final C273418w A07 = C273318u.A00(82097);
    public final C273418w A06 = C273518x.A00(83206);
    public final C273418w A04 = C273318u.A00(82417);
    public final C273418w A05 = C273518x.A00(65608);
    public final C273418w A03 = C273318u.A02(this, 98341);
    public final C273418w A08 = C273518x.A00(82418);
    public List A01 = C17700kr.A00;
    public final View.OnClickListener A02 = DFH.A01(this, 66);
    public final UBW A09 = DRS.A00(this, 137);
    public final AbstractC882749i A0B = new C30228EDz(this, 4);
    public final C4GU A0A = new DUF(this, 2);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1I() {
        super.A1I();
        ((C48Q) C273418w.A0D(this.A03)).DCN(C18N.A0g());
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C0M4 c0m4 = this.A05.A00;
        ((C46M) c0m4.get()).A7L(this.A0B);
        ((C31951Xi) C273418w.A0D(this.A06)).A04(this.A0A);
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C46M) c0m4.get());
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        this.A01 = AbstractC12100Xa.A0m(DefaultPresenceManager.A08(defaultPresenceManager, true));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 416075378);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-2033819015, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(120585197);
        super.onDestroy();
        ((C46M) C273418w.A0D(this.A05)).CpP(this.A0B);
        ((C31951Xi) C273418w.A0D(this.A06)).A05(this.A0A);
        C0DX.A08(-693131722, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(145447518);
        super.onStop();
        ((C48Q) C273418w.A0D(this.A03)).AEA();
        C0DX.A08(715513712, iA02);
    }
}
