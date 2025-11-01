package com.facebook.messaging.typingindicator.plugins.metadataloader.inbox;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4MC;
import p000X.C77573iz;
import p000X.InterfaceC89254Ef;

/* loaded from: classes3.dex */
public final class TypingIndicatorMetadataLoader {
    public ListenableFuture A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC89254Ef A05;
    public final AtomicBoolean A06;
    public final Context A07;

    public TypingIndicatorMetadataLoader(Context context, FbUserSession fbUserSession, InterfaceC89254Ef interfaceC89254Ef) {
        C24750yX.A0G(interfaceC89254Ef, 1);
        C24750yX.A0G(context, 3);
        this.A05 = interfaceC89254Ef;
        this.A01 = fbUserSession;
        this.A07 = context;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 69090);
        this.A03 = C273518x.A00(67028);
        this.A02 = C273318u.A01(context, 67032);
        this.A06 = new AtomicBoolean(false);
    }

    @NeverInline
    public static final void A00(TypingIndicatorMetadataLoader typingIndicatorMetadataLoader) {
        if (typingIndicatorMetadataLoader.A06.get()) {
            ((C77573iz) typingIndicatorMetadataLoader.A04.A00.get()).A02 = new C4MC(typingIndicatorMetadataLoader, 6);
        }
    }
}
