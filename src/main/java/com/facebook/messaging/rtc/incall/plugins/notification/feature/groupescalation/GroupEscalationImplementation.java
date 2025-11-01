package com.facebook.messaging.rtc.incall.plugins.notification.feature.groupescalation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C1920493h;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class GroupEscalationImplementation extends AbstractC199529br {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C1920493h A04;

    public GroupEscalationImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66083);
        this.A04 = new C1920493h(this, 4);
    }
}
