package p000X;

import androidx.appcompat.widget.SearchView;

/* renamed from: X.Gny, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35239Gny implements InterfaceC44448Kwq {
    public final /* synthetic */ EVq A00;

    public C35239Gny(EVq eVq) {
        this.A00 = eVq;
    }

    @Override // p000X.InterfaceC44448Kwq
    public void AFt() {
        EVq.A0A(this.A00);
    }

    @Override // p000X.InterfaceC44448Kwq
    public boolean Bb3() {
        SearchView searchView = this.A00.A03;
        return searchView != null && searchView.getVisibility() == 0;
    }
}
