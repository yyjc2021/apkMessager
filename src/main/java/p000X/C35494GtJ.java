package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.sharing.broadcastflow.intent.model.LinkShareIntentModel;
import com.facebook.share.protocol.LinksPreviewParams;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.GtJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35494GtJ implements HPS, CallerContextable {
    public static final String __redex_internal_original_name = "LinkPreviewLoader";
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    @Override // p000X.HPS
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C34320GIa Bdp(LinkShareIntentModel linkShareIntentModel) throws IOException {
        C24750yX.A0G(linkShareIntentModel, 0);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        String str = linkShareIntentModel.A04;
        C18N.A0G().putParcelable("linksPreviewParams", new LinksPreviewParams(builderA0x, str));
        SettableFuture settableFutureA0f = C18N.A0f();
        G15 g15 = (G15) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        C29975E3q c29975E3q = new C29975E3q(settableFutureA0f, 29);
        C24750yX.A0G(str, 1);
        C52C c52c = C52B.A06;
        new C52B(g15.A00, new C34690Gdi(g15, c29975E3q), (FBCask) C272118f.A01(131131), (C1HD) AbstractC272018e.A05(131135), fbUserSession).A01(g15.A01, str, ECG.A00(), true);
        try {
            C34320GIa c34320GIa = (C34320GIa) settableFutureA0f.get();
            return c34320GIa == null ? new C34320GIa(C0RG.A00, null) : c34320GIa;
        } catch (InterruptedException | ExecutionException e) {
            return new C34320GIa(C0RG.A00, e);
        }
    }

    @Override // p000X.HPS
    public Class BH7() {
        return LinkShareIntentModel.class;
    }
}
