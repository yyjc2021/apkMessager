package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.xapp.messaging.aibot.digest.event.LaunchDigestSettingsEvent;
import java.util.List;

/* renamed from: X.DZy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28413DZy implements InterfaceC30531Og {
    public InterfaceC90084Ig A00;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        AbstractC11930Wj abstractC11930Wj;
        C0X0 c0x0;
        List listA11;
        Fragment fragment;
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.aibot.digest.event.LaunchDigestSettingsEvent")) {
            throw C18P.A0c(str);
        }
        LaunchDigestSettingsEvent launchDigestSettingsEvent = (LaunchDigestSettingsEvent) interfaceC872644c;
        C24750yX.A0G(launchDigestSettingsEvent, 0);
        C0X0 c0x0BjJ = this.A00.BjJ();
        if (c0x0BjJ == null || (abstractC11930Wj = c0x0BjJ.A05) == null || (c0x0 = abstractC11930Wj.A03) == null || (listA11 = AbstractC22353AkE.A11(c0x0)) == null || (fragment = (Fragment) AbstractC12100Xa.A0V(listA11)) == null) {
            return;
        }
        C112925Rc c112925Rc = new C112925Rc(fragment);
        long jA0x = launchDigestSettingsEvent.A00.A0x();
        if (c112925Rc.Baj()) {
            C25718C6p c25718C6p = new C25718C6p();
            AbstractC22362AkN.A19(c25718C6p, "thread_id", Long.valueOf(jA0x));
            c112925Rc.DA6(c25718C6p, C0RG.A0u, C25718C6p.__redex_internal_original_name);
        }
    }
}
