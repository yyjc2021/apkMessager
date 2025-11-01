package p000X;

import android.view.View;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.Gr6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35384Gr6 implements HRI {
    public final /* synthetic */ C34180GBd A00;

    public C35384Gr6(C34180GBd c34180GBd) {
        this.A00 = c34180GBd;
    }

    @Override // p000X.HRI
    public void Boo(InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2, int i3, boolean z) {
    }

    @Override // p000X.HRI
    public void Boq(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, int i, boolean z, boolean z2) {
    }

    @Override // p000X.HRI
    public void Bor(int i, int i2, String str, String str2, boolean z) {
    }

    @Override // p000X.HRI
    public void Bos(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, int i, int i2) {
    }

    @Override // p000X.HRI
    public void Bot() {
    }

    @Override // p000X.HRI
    public void C79(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
    }

    @Override // p000X.HRI
    public void C86() {
    }

    @Override // p000X.HRI
    public void CFE(FN5 fn5) {
    }

    @Override // p000X.HRI
    public void CSB(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, Integer num, Integer num2, String str) {
    }

    @Override // p000X.HRI
    public void CSJ(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, int i4, int i5) {
        C24750yX.A0G(c30246EEu, 0);
        C34180GBd c34180GBd = this.A00;
        User user = c30246EEu.A0C;
        if (user != null) {
            InterfaceC36293HMu interfaceC36293HMu = c34180GBd.A08;
            if (interfaceC36293HMu != null) {
                interfaceC36293HMu.C3m(user, "search");
                return;
            }
            return;
        }
        if (c30246EEu.A04 == null && c30246EEu.A02 == null && c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null && c30246EEu.A0B == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
            throw ECG.A0l();
        }
    }

    @Override // p000X.HRI
    public void CSK(View view, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
    }

    @Override // p000X.HRI
    public void CSb() {
    }

    @Override // p000X.HRI
    public void CXG(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, long j) {
    }

    @Override // p000X.HRI
    public void D3n(String str) {
    }

    @Override // p000X.HRI
    public void DAd() {
    }
}
