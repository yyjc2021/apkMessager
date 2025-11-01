package com.facebook.messaging.presence.plugins.typingindicator.messagerowfootersupplier;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC93734aB;
import p000X.C181248fy;
import p000X.C181298g4;
import p000X.C181358gA;
import p000X.C181708gt;
import p000X.C18P;
import p000X.C273418w;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class TypingIndicatorRowSupplier {
    public FbUserSession A00;
    public C273418w A01;
    public C181248fy A02;
    public C181298g4 A03;

    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00() {
        boolean z;
        Message message = this.A03.A01;
        if (message != null) {
            C181358gA c181358gA = (C181358gA) C273418w.A0D(this.A01);
            C181248fy c181248fy = this.A02;
            z = c181358gA.A02(message, c181248fy.A0B, c181248fy.A03.A0i.A1L());
        }
        C181248fy c181248fy2 = this.A02;
        List list = c181248fy2.A0B;
        ImmutableList immutableList = c181248fy2.A08;
        C18P.A1I(list, immutableList);
        C181708gt c181708gt = new C181708gt();
        c181708gt.A02 = list;
        c181708gt.A01 = immutableList;
        c181708gt.A00 = message;
        c181708gt.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC93734aB.A0y(c181708gt);
    }
}
