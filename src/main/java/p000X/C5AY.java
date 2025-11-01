package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.5AY */
/* loaded from: classes4.dex */
public final class C5AY implements InterfaceC163557ke {
    public int A00;
    public ThreadKey A01;
    public InterfaceC30150EAk A02;
    public MigColorScheme A03;
    public List A04;
    public boolean A05;

    private final List A00() {
        List<SharedAlbumViewState> list = this.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (SharedAlbumViewState sharedAlbumViewState : list) {
            long j = sharedAlbumViewState.A02;
            arrayListA1R.add(new C27608CyV(this, sharedAlbumViewState.A05, AbstractC12100Xa.A0p(sharedAlbumViewState.A06, 2), sharedAlbumViewState.A00, j, sharedAlbumViewState.A01, sharedAlbumViewState.A03));
        }
        return arrayListA1R;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C5AY)) {
            return false;
        }
        C5AY c5ay = (C5AY) interfaceC163557ke;
        return C24750yX.areEqual(c5ay.A03, this.A03) && C24750yX.areEqual(c5ay.A02, this.A02) && C24750yX.areEqual(c5ay.A00(), A00()) && c5ay.A05 == this.A05;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return -1269192135L;
    }
}
