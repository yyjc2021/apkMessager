package p000X;

import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.Ay0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23148Ay0 extends ViewModel {
    public static final List A0C = AbstractC16250gj.A1H(EnumC25962CLi.A03, EnumC25962CLi.A04, EnumC25962CLi.A02);
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C4KS A04;
    public InterfaceC88664Bi A05;
    public C21D A06;
    public InterfaceC17500kW A07;
    public C0WC A08;
    public C0WF A09;
    public C0WF A0A;
    public C0WF A0B;

    public static final boolean A00(C23148Ay0 c23148Ay0) {
        if (!C273418w.A0B(((C27754D2p) C273418w.A0D(c23148Ay0.A03)).A00).Ac7(C27754D2p.A01, false)) {
            return false;
        }
        C0WC c0wc = c23148Ay0.A08;
        while (!c0wc.AH4(c0wc.getValue(), new BTN(C18N.A0c(), false))) {
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.A06.A09(this.A04);
    }
}
