package com.facebook.messaging.threadlist.unread.data.plugins.dataloader;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C69623Gq;
import p000X.InterfaceC89254Ef;

/* loaded from: classes2.dex */
public final class RichContextMetadataLoader {
    public final C273418w A00;
    public final InterfaceC89254Ef A01;
    public final C69623Gq A02;
    public final FbUserSession A03;

    @NeverInline
    public RichContextMetadataLoader(FbUserSession fbUserSession, InterfaceC89254Ef interfaceC89254Ef) {
        C24750yX.A0G(interfaceC89254Ef, 1);
        this.A01 = interfaceC89254Ef;
        this.A03 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68239);
        this.A02 = new C69623Gq(this);
    }
}
