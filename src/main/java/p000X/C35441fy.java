package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentCreate;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentPause;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentResume;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentStop;

/* renamed from: X.1fy */
/* loaded from: classes2.dex */
public final class C35441fy extends AbstractC90684La {
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A01, C35451fz.A00);
    public String A00 = "";

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Boc(Bundle bundle, Fragment fragment) {
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A01.getValue();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        interfaceC875945w.Cjl(new FragmentCreate(AbstractC10760Rg.A0Z(str, "/fragment/create"), "_end"));
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void BrU(Bundle bundle) {
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A01.getValue();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        interfaceC875945w.Cjl(new FragmentCreate(AbstractC10760Rg.A0Z(str, "/fragment/create"), "_start"));
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CJL(Fragment fragment) {
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A01.getValue();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        interfaceC875945w.Cjl(new FragmentPause(AbstractC10760Rg.A0Z(str, "/fragment/pause")));
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A01.getValue();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        interfaceC875945w.Cjl(new FragmentResume(AbstractC10760Rg.A0Z(str, "/fragment/resume"), "_end"));
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        InterfaceC875945w interfaceC875945w = (InterfaceC875945w) this.A01.getValue();
        String str = this.A00;
        C24750yX.A0G(str, 1);
        interfaceC875945w.Cjl(new FragmentStop(AbstractC10760Rg.A0Z(str, "/fragment/pause")));
    }
}
