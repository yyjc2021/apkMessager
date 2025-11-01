package com.facebook.messaging.composer.avatar.plugins.stickersuggestions.composerlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class StickerSuggestionsComposerLifecycleImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final EBB A04;

    public StickerSuggestionsComposerLifecycleImplementation(Context context, FbUserSession fbUserSession, EBB ebb) {
        C24750yX.A0G(ebb, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A04 = ebb;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = C273318u.A00(67870);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66725);
    }
}
