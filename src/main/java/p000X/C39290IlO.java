package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayError;
import com.facebook.messaging.analytics.ttrc.surface.mediaviewer.event.OnMediaViewerPlayStarted;
import redex.C$StoreFenceHelper;

/* renamed from: X.IlO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39290IlO extends AbstractC131886Ir {
    public final /* synthetic */ C39100IgX A00;
    public final /* synthetic */ String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39290IlO(C39100IgX c39100IgX, String str) {
        super(false);
        this.A01 = str;
        this.A00 = c39100IgX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        String str;
        InterfaceC875945w interfaceC875945w;
        OnMediaViewerPlayStarted onMediaViewerPlayStarted;
        C6IN c6in = (C6IN) interfaceC21871Abq;
        C24750yX.A0G(c6in, 0);
        C6IX c6ix = c6in.A01;
        if (c6ix == null || (str = c6in.A02) == null) {
            return;
        }
        String str2 = this.A01;
        if (str.equals(str2)) {
            int iOrdinal = c6ix.ordinal();
            if (iOrdinal != 4) {
                if (iOrdinal == 10) {
                    InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                    OnMediaViewerPlayError onMediaViewerPlayError = new OnMediaViewerPlayError("play_error");
                    onMediaViewerPlayError.A00 = str2;
                    onMediaViewerPlayError.A03 = "rvp";
                    onMediaViewerPlayError.A01 = "";
                    onMediaViewerPlayError.A02 = "";
                    onMediaViewerPlayStarted = onMediaViewerPlayError;
                    interfaceC875945w = interfaceC875945wA00;
                }
                C39100IgX c39100IgX = this.A00;
                CallerContext callerContext = C39100IgX.A0G;
                c39100IgX.A09.A03(c39100IgX.A01, c6ix, str.hashCode(), false);
            }
            InterfaceC875945w interfaceC875945wA002 = C1ON.A00();
            OnMediaViewerPlayStarted onMediaViewerPlayStarted2 = new OnMediaViewerPlayStarted("play_started");
            onMediaViewerPlayStarted2.A00 = str2;
            onMediaViewerPlayStarted2.A01 = "rvp";
            onMediaViewerPlayStarted = onMediaViewerPlayStarted2;
            interfaceC875945w = interfaceC875945wA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onMediaViewerPlayStarted);
            C39100IgX c39100IgX2 = this.A00;
            CallerContext callerContext2 = C39100IgX.A0G;
            c39100IgX2.A09.A03(c39100IgX2.A01, c6ix, str.hashCode(), false);
        }
    }
}
