package p000X;

import android.view.View;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOW implements InterfaceC881948z {
    public final /* synthetic */ InboxTrayPogsGridBottomsheetFragment A00;
    public final /* synthetic */ InterfaceC881948z A01;

    public DOW(InboxTrayPogsGridBottomsheetFragment inboxTrayPogsGridBottomsheetFragment, InterfaceC881948z interfaceC881948z) {
        this.A01 = interfaceC881948z;
        this.A00 = inboxTrayPogsGridBottomsheetFragment;
    }

    @Override // p000X.InterfaceC881948z
    public void Bnl(C78453ki c78453ki) {
        C24750yX.A0G(c78453ki, 0);
        this.A01.Bnl(c78453ki);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public boolean Bnm(View view, C78453ki c78453ki, Function0 function0) {
        return this.A01.Bnm(view, c78453ki, new C29674DwT(this.A00, 49));
    }

    @Override // p000X.InterfaceC881948z
    public void C75(EnumC56827SXp enumC56827SXp, C78453ki c78453ki) {
        this.A01.C75(enumC56827SXp, c78453ki);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public void C76(C78453ki c78453ki) {
        this.A01.C76(c78453ki);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public boolean CEa(View view, C78063jw c78063jw, Function0 function0) {
        C24750yX.A0G(c78063jw, 0);
        return this.A01.CEa(view, c78063jw, new C22387Akn(this.A00, 0));
    }

    @Override // p000X.InterfaceC881948z
    public void CHp(C78483kl c78483kl) {
        C24750yX.A0G(c78483kl, 0);
        this.A01.CHp(c78483kl);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public void CWQ(EnumC56827SXp enumC56827SXp, C35801gd c35801gd) {
        this.A01.CWQ(enumC56827SXp, c35801gd);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public void CWR(C35801gd c35801gd) {
        this.A01.CWR(c35801gd);
        this.A00.A10();
    }

    @Override // p000X.InterfaceC881948z
    public boolean CWS() {
        boolean zCWS = this.A01.CWS();
        this.A00.A10();
        return zCWS;
    }

    @Override // p000X.InterfaceC881948z
    public void Cc7(C78073jx c78073jx) {
        this.A01.Cc7(c78073jx);
        this.A00.A10();
    }
}
