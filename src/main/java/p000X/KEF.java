package p000X;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes8.dex */
public final class KEF implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f2404$t;
    public final Object A00;

    public KEF(Object obj, int i) {
        this.f2404$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36401HRb
    public void CcD() {
        switch (this.f2404$t) {
            case 0:
                ((C41681s6) this.A00).A0E(ISO.class, "InboxAdsHeaderComponent", 1252938159).A00(new C4b5());
                return;
            case 1:
                C38822Iac c38822Iac = (C38822Iac) this.A00;
                InterfaceC875145m interfaceC875145m = c38822Iac.A02;
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    ((JVK) C273418w.A0D(c38822Iac.A05)).A00(AbstractC40415JDk.A00(c38822Iac.A04 ? C0RG.A01 : C0RG.A0C));
                    InterfaceC875145m interfaceC875145m2 = c38822Iac.A02;
                    if (interfaceC875145m2 != null) {
                        interfaceC875145m2.Coh("save_photos_and_videos_fragment_content_tag");
                        return;
                    }
                }
                C24750yX.A0O("contentViewManager");
                throw C0RU.createAndThrow();
            case 2:
                ((G5I) this.A00).A05.A00.A0W();
                return;
            default:
                C09Z c09z = (C09Z) this.A00;
                FragmentActivity activity = c09z.getActivity();
                C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                if (activity == null || activity.isFinishing() || activity.isDestroyed() || parentFragmentManager.A0B) {
                    return;
                }
                c09z.A0z();
                return;
        }
    }
}
