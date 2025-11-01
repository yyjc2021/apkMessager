package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attribution.InlineReplyFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class FDP extends C9Ue {
    public final /* synthetic */ InlineReplyFragment A00;

    public FDP(InlineReplyFragment inlineReplyFragment) {
        this.A00 = inlineReplyFragment;
    }

    @Override // p000X.C9Ue
    public void A00() {
        this.A00.A10();
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        ListenableFuture listenableFutureA01;
        InlineReplyFragment inlineReplyFragment = this.A00;
        Intent intent = inlineReplyFragment.A00;
        if (intent == null || !intent.getBooleanExtra("IS_URI_COPIED", false)) {
            C32994Fgt c32994Fgt = inlineReplyFragment.A08;
            if (c32994Fgt == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession = inlineReplyFragment.A01;
            C24750yX.A0F(fbUserSession);
            MediaResource mediaResource = inlineReplyFragment.A09;
            if (mediaResource == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            listenableFutureA01 = c32994Fgt.A01(fbUserSession, null, AbstractC93734aB.A0y(mediaResource));
        } else {
            MediaResource mediaResource2 = inlineReplyFragment.A09;
            if (mediaResource2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) mediaResource2);
            C24750yX.A0K(immutableListM411of, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.ui.media.attachments.model.MediaResource>");
            listenableFutureA01 = C1E6.A09(immutableListM411of);
            C24750yX.A0F(listenableFutureA01);
        }
        C1E6.A0E(EDM.A00(inlineReplyFragment, 11), listenableFutureA01, inlineReplyFragment.A0B);
    }
}
