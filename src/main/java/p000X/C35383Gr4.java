package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.List;

/* renamed from: X.Gr4 */
/* loaded from: classes7.dex */
public final class C35383Gr4 implements HRI {
    public FbUserSession A00;
    public C3GT A01;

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
        User user = c30246EEu.A0C;
        if (user == null) {
            if (c30246EEu.A04 == null && c30246EEu.A02 == null && c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null && c30246EEu.A0B == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
                throw ECG.A0l();
            }
            return;
        }
        C34291di c34291di = this.A01.A00;
        if (c34291di.A06 == null || c34291di.getContext() == null) {
            return;
        }
        FbUserSession fbUserSession = c34291di.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C34221GDe c34221GDe = (C34221GDe) C1C7.A05(fbUserSession, 99744);
        String strA1H = ECF.A1H(user);
        if (c34221GDe.A05 != null || c34221GDe.A04 != null) {
            C34221GDe.A00(FOD.ENTER_THREAD, c34221GDe, strA1H);
        }
        Fh4 fh4 = c34291di.A06;
        if (fh4 != null) {
            fh4.A03.A00(user, c34291di.A09);
        }
    }

    @Override // p000X.HRI
    public void CSK(View view, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
        Context context;
        C24750yX.A0I(c30246EEu, view);
        User user = c30246EEu.A0C;
        if (user == null) {
            if (c30246EEu.A04 == null && c30246EEu.A02 == null && c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null && c30246EEu.A0B == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
                throw ECG.A0l();
            }
            return;
        }
        C34291di c34291di = this.A01.A00;
        if (c34291di.A06 == null || (context = c34291di.getContext()) == null) {
            return;
        }
        Fh4 fh4 = c34291di.A06;
        if (fh4 != null) {
            C0X0 parentFragmentManager = c34291di.getParentFragmentManager();
            FfE ffE = fh4.A03;
            if (ffE.A02 == null) {
                AbstractC272018e.A05(98600);
                ffE.A02 = C34244GEn.A00(context, parentFragmentManager, ffE.A03);
            }
        }
        Fh4 fh42 = c34291di.A06;
        if (fh42 != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c34291di.A0D);
            String str = c34291di.A09;
            FbUserSession fbUserSession = c34291di.A02;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            fh42.A00(view, fbUserSession, migColorSchemeA0o, user, str);
        }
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
