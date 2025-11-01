package p000X;

import androidx.lifecycle.Lifecycle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.8iY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8iY {
    public Lifecycle A00;
    public final C0M4 A01;
    public final C2BU A02;
    public final C182568iX A03;
    public final ThreadKey A04;

    public /* synthetic */ C8iY(Lifecycle lifecycle, C0M4 c0m4, C182568iX c182568iX, ThreadKey threadKey, int i) {
        C2BU c2bu = (C2BU) C272118f.A01(67386);
        lifecycle = (i & 128) != 0 ? C2BG.A00 : lifecycle;
        C24750yX.A0G(c182568iX, 1);
        C24750yX.A0G(c0m4, 2);
        C24750yX.A0G(c2bu, 3);
        C24750yX.A0G(lifecycle, 8);
        this.A03 = c182568iX;
        this.A01 = c0m4;
        this.A02 = c2bu;
        this.A04 = threadKey;
        this.A00 = lifecycle;
    }

    public static final C4E6 A00(C8iY c8iY) {
        C182578iZ c182578iZ = new C182578iZ(c8iY.A00, c8iY.A04);
        InterfaceC76673fl interfaceC76673fl = c8iY.A03.A00.A00.A00;
        C273418w c273418wA03 = C273318u.A03(interfaceC76673fl, 66827);
        C5Rw c5Rw = (C5Rw) AbstractC272018e.A09(interfaceC76673fl, 99300);
        ThreadKey threadKey = c182578iZ.A01;
        Lifecycle lifecycle = c182578iZ.A00;
        C4E6 c4e6A03 = C4E6.A03(C5Rw.A01(lifecycle, CallerContext.A0B("OpFetchThreadSummary"), c5Rw, threadKey, false, false).A00());
        C24750yX.A0C(c4e6A03);
        ListenableFuture listenableFutureA00 = C2AA.A00(new C187888sk(new C186668qQ(12, c273418wA03, c182578iZ), 0), c4e6A03, C26G.A01);
        if (!C24750yX.areEqual(lifecycle, C2BG.A00)) {
            listenableFutureA00 = AbstractC33076FjY.A00(lifecycle, listenableFutureA00);
        }
        C4E6 c4e6A032 = C4E6.A03(AbstractC48372Be.A00(c8iY.A01, listenableFutureA00, "OpFetchThreadUsers failed", "OpFetchThreadUsers failed", new C50876OgD(c8iY.A02, 1)));
        C24750yX.A0C(c4e6A032);
        return c4e6A032;
    }

    public final void A01(InterfaceC21949Ad8 interfaceC21949Ad8) {
        C1E6.A0E(new AnonymousClass949(interfaceC21949Ad8, this, 3), A00(this), C26G.A01);
    }
}
