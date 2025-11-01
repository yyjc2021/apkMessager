package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes8.dex */
public final class JYD {
    public final C117335fO A05 = (C117335fO) AbstractC272018e.A05(114780);
    public final C273418w A03 = AbstractC165607oQ.A0K();
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A02 = ECF.A0X();
    public final EFZ A06 = (EFZ) AbstractC272018e.A05(132641);
    public final C34338GIu A04 = (C34338GIu) AbstractC272018e.A05(132649);
    public final C273418w A00 = C273518x.A00(67425);

    public final void A00(FbUserSession fbUserSession, InterfaceC44440Kwi interfaceC44440Kwi, MediaResource mediaResource) {
        C24750yX.A0G(fbUserSession, 0);
        ListenableFuture listenableFutureA00 = Kb3.A00(ECH.A0p(this.A02), mediaResource, this, 1);
        C24750yX.A0C(listenableFutureA00);
        C273418w.A0J(this.A03, KJX.A01(interfaceC44440Kwi, 7), listenableFutureA00);
    }

    public final void A01(FbUserSession fbUserSession, InterfaceC44441Kwj interfaceC44441Kwj, MediaResource mediaResource, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        A00(fbUserSession, new KCB(fbUserSession, interfaceC44441Kwj, this, mediaResource, z), mediaResource);
    }
}
