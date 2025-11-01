package p000X;

import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import java.util.AbstractCollection;

/* renamed from: X.Gkv */
/* loaded from: classes7.dex */
public final class C35121Gkv implements InterfaceC88664Bi {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MontageViewerFragment A01;

    public C35121Gkv(MontageViewerFragment montageViewerFragment, int i) {
        this.A01 = montageViewerFragment;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC88664Bi
    public void C4R() {
        C18960nH.A0E("MontageViewerFragment", "Failed to fetch PYMK suggestions for stories");
    }

    @Override // p000X.InterfaceC88664Bi
    public void CYD(C0MK c0mk) {
        if (((AbstractCollection) c0mk.first).isEmpty()) {
            return;
        }
        C18N.A14(this.A01.A1R).execute(new HAK(this));
    }

    @Override // p000X.InterfaceC88664Bi
    public /* synthetic */ void onSuccess() {
    }
}
