package p000X;

import android.media.MediaExtractor;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBC implements InterfaceC55877RrW {
    @Override // p000X.InterfaceC55877RrW
    public boolean ADj() {
        return false;
    }

    @Override // p000X.InterfaceC55877RrW
    public boolean ADl() {
        return true;
    }

    @Override // p000X.InterfaceC55877RrW
    public InterfaceC56002Ru5 AJ6() {
        MediaExtractor mediaExtractor = new MediaExtractor();
        RBE rbe = new RBE();
        rbe.A00 = mediaExtractor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbe;
    }
}
