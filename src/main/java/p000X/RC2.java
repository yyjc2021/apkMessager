package p000X;

import com.facebook.auth.viewercontext.ViewerContext;

/* loaded from: classes10.dex */
public final class RC2 implements InterfaceC55736Rnb {
    public final /* synthetic */ ViewerContext A00;
    public final /* synthetic */ MWD A01;

    public RC2(ViewerContext viewerContext, MWD mwd) {
        this.A01 = mwd;
        this.A00 = viewerContext;
    }

    @Override // p000X.InterfaceC55736Rnb
    public String AWw() {
        return this.A00.mAuthToken;
    }
}
