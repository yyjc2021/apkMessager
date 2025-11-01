package p000X;

import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;

/* loaded from: classes6.dex */
public final class DOA implements InterfaceC44555Kyb {
    public final /* synthetic */ MediaViewFragment A00;

    public DOA(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    @Override // p000X.InterfaceC44555Kyb
    public void BQC() {
        C2IO.A01(new RunnableC28605Ddg(this.A00));
    }

    @Override // p000X.InterfaceC44555Kyb
    public void BoM() {
        MediaViewFragment.A0O(this.A00, "Add to story");
    }

    @Override // p000X.InterfaceC44555Kyb
    public void CP0() {
        MediaViewFragment.A0O(this.A00, "Remix");
    }

    @Override // p000X.InterfaceC44555Kyb
    public void CaM() {
        MediaViewFragment.A0K(this.A00, 0);
    }
}
