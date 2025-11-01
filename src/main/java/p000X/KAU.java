package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes8.dex */
public final class KAU implements InterfaceC44611KzV {
    public Context A00;
    public Fragment A01;
    public FbUserSession A02;
    public InterfaceC44599KzJ A03;
    public volatile InterfaceC44211Kst A04;

    @Override // p000X.InterfaceC44611KzV
    public AbstractC37739Hvr AJV(String str, String str2) {
        HTL htlA0H = AbstractC22355AkG.A0H(467);
        FbUserSession fbUserSession = this.A02;
        return htlA0H.A0a(AKz(), fbUserSession, ((FbUserSessionImpl) fbUserSession).A02, str, str2);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44263Ktk AKs() {
        return (InterfaceC44263Ktk) C1C7.A04(this.A02, 82896);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44515Kxx AKt() {
        return (InterfaceC44515Kxx) C1C7.A04(this.A02, 82897);
    }

    @Override // p000X.InterfaceC44611KzV
    public C119495kE AKu() {
        return ((C119475kC) C1C7.A04(this.A02, 82895)).ALp();
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32131EzV AKv(String str) {
        return ((C1737589k) C1C7.A04(this.A02, 82898)).A00(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32132EzW AKw(String str) {
        return ((C1737589k) C1C7.A04(this.A02, 82898)).A01(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC40987JaH AKy() {
        return (AbstractC40987JaH) C272118f.A01(132864);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44211Kst AKz() {
        if (this.A04 == null) {
            this.A04 = new C42333K3m((InterfaceC44211Kst) AbstractC36440HSv.A0e(), new C42334K3n(this.A02));
        }
        return this.A04;
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44433Kwb ALF() {
        return (C34966GiJ) C1C7.A04(this.A02, 100962);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44516Kxy ALP() {
        return (InterfaceC44516Kxy) C1C7.A04(this.A02, 82899);
    }

    @Override // p000X.InterfaceC44611KzV
    public JB2 ALf() {
        return AbstractC36435HSq.A0s(468).A0b(this.A01, this.A02, this.A03);
    }
}
