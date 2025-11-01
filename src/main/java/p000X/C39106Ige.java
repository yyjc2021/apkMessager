package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayError;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayStarted;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ige, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39106Ige extends AH3 {
    public final /* synthetic */ C37312HnF A00;

    public C39106Ige(C37312HnF c37312HnF) {
        this.A00 = c37312HnF;
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void C3E(FbUserSession fbUserSession, C6IJ c6ij) {
        C24750yX.A0G(c6ij, 1);
        InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
        String str = this.A00.A0C;
        String string = c6ij.A00.toString();
        String str2 = c6ij.A03;
        C24750yX.A0G(string, 3);
        OnMediaViewerPlayError onMediaViewerPlayError = new OnMediaViewerPlayError("play_error");
        onMediaViewerPlayError.A00 = str;
        onMediaViewerPlayError.A03 = "groot";
        onMediaViewerPlayError.A01 = string;
        onMediaViewerPlayError.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945wA00.Cjl(onMediaViewerPlayError);
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void CKH(long j) {
        InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
        String str = this.A00.A0C;
        OnMediaViewerPlayStarted onMediaViewerPlayStarted = new OnMediaViewerPlayStarted("play_started");
        onMediaViewerPlayStarted.A00 = str;
        onMediaViewerPlayStarted.A01 = "groot";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC875945wA00.Cjl(onMediaViewerPlayStarted);
    }

    @Override // p000X.AH3, p000X.InterfaceC22232AiA
    public void CdJ() {
        C37312HnF c37312HnF = this.A00;
        c37312HnF.A0F = true;
        C37312HnF.A01(c37312HnF);
    }
}
