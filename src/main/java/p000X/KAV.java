package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;

/* loaded from: classes8.dex */
public final class KAV implements InterfaceC44611KzV {
    public Context A00;
    public Fragment A01;
    public FbUserSession A02;
    public C0M4 A03;
    public InterfaceC44599KzJ A04;
    public volatile InterfaceC44211Kst A05;

    @Override // p000X.InterfaceC44611KzV
    public AbstractC37739Hvr AJV(String str, String str2) {
        return AbstractC22355AkG.A0H(467).A0a(AKz(), this.A02, ((UserKey) ECF.A1B()).f3830id, str, str2);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44263Ktk AKs() {
        return (InterfaceC44263Ktk) C1C7.A04(this.A02, 82900);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44515Kxx AKt() {
        return (InterfaceC44515Kxx) C1C7.A04(this.A02, 100927);
    }

    @Override // p000X.InterfaceC44611KzV
    public C119495kE AKu() {
        return ((C35180Glu) this.A03.get()).ALp();
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32131EzV AKv(String str) {
        return ((C32979Fga) C1C7.A04(this.A02, 100931)).A00(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32132EzW AKw(String str) {
        return ((C32979Fga) C1C7.A04(this.A02, 100931)).A01(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC40987JaH AKy() {
        return (AbstractC40987JaH) C272118f.A01(132864);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44211Kst AKz() {
        if (this.A05 == null) {
            this.A05 = new C42333K3m((InterfaceC44211Kst) AbstractC36440HSv.A0e(), new C42334K3n(this.A02));
        }
        return this.A05;
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44433Kwb ALF() {
        return (C34966GiJ) C1C7.A04(this.A02, 100962);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44516Kxy ALP() {
        return (InterfaceC44516Kxy) C1C7.A04(this.A02, 100922);
    }

    @Override // p000X.InterfaceC44611KzV
    public JB2 ALf() {
        return AbstractC36435HSq.A0s(468).A0b(this.A01, this.A02, this.A04);
    }
}
