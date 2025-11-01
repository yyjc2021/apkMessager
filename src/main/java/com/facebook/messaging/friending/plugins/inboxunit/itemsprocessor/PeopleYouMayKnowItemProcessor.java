package com.facebook.messaging.friending.plugins.inboxunit.itemsprocessor;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass294;
import p000X.AnonymousClass295;
import p000X.C17980lP;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37601jo;
import p000X.C477828k;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class PeopleYouMayKnowItemProcessor {
    public final FbUserSession A00;
    public final InterfaceC17960lN A01;
    public final C273418w A02;
    public final C477828k A03;
    public final Function1 A04;
    public final Function1 A05;
    public final C273418w A06;

    public PeopleYouMayKnowItemProcessor(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(67363);
        this.A06 = C273518x.A00(66943);
        this.A03 = (C477828k) C1C7.A01(null, null, fbUserSession, 82499);
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A01 = c17980lP;
        this.A05 = AnonymousClass294.A00;
        this.A04 = AnonymousClass295.A00;
    }

    @NeverInline
    public static final C37601jo A00(PeopleYouMayKnowItemProcessor peopleYouMayKnowItemProcessor) {
        return (C37601jo) peopleYouMayKnowItemProcessor.A06.A00.get();
    }
}
