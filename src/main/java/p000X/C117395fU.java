package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.5fU */
/* loaded from: classes4.dex */
public final class C117395fU implements CallerContextable {
    public static final String __redex_internal_original_name = "RegularAttachmentUploadHandler";
    public final C49Y A00;
    public final C273418w A02;
    public final C273418w A03;
    public final C104134tx A04;
    public final C117295fK A05;
    public final C117275fI A06;
    public final Context A08;
    public final C77713jH A09;
    public final C273418w A01 = C273318u.A00(65947);
    public final C117365fR A07 = (C117365fR) C272118f.A01(49526);

    public C117395fU() {
        Context contextA0D = C18N.A0D();
        this.A08 = contextA0D;
        this.A00 = (C49Y) AbstractC93734aB.A12(contextA0D);
        this.A05 = (C117295fK) C272118f.A01(132639);
        this.A03 = C273518x.A00(16398);
        this.A02 = C273518x.A00(16433);
        this.A04 = (C104134tx) C272118f.A01(49410);
        this.A06 = (C117275fI) AbstractC272018e.A05(132648);
        this.A09 = (C77713jH) C272118f.A01(32774);
    }

    public final SettableFuture A00(FbUserSession fbUserSession, H9G h9g, MediaResource mediaResource) {
        if (!C7XD.A01.contains(mediaResource.A0R)) {
            throw AbstractC93744aC.A0V();
        }
        long jA00 = AbstractC09130Jc.A00();
        SettableFuture settableFutureA0f = C18N.A0f();
        C117275fI c117275fI = this.A06;
        Integer num = C0RG.A00;
        c117275fI.A07(fbUserSession, mediaResource, C7VY.A00(null, settableFutureA0f, num, num));
        this.A05.A0B(mediaResource, jA00);
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0F(listenableFuture);
        C2AC c2acA00 = C2AA.A00(new AOE(1, fbUserSession, c117275fI, mediaResource), listenableFuture, C18N.A14(c117275fI.A04));
        C35933H7x c35933H7x = new C35933H7x(0, jA00, fbUserSession, h9g, this, mediaResource);
        C0M4 c0m4 = this.A03.A00;
        C2AC c2acA002 = C2AA.A00(c35933H7x, c2acA00, (Executor) c0m4.get());
        C24750yX.A0F(c2acA002);
        C1E6.A0E(new H8S(1, fbUserSession, mediaResource, settableFutureA0f, h9g, this), c2acA002, (Executor) c0m4.get());
        return settableFutureA0f;
    }
}
