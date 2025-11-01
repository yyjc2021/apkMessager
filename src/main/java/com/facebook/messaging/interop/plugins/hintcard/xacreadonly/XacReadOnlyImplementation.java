package com.facebook.messaging.interop.plugins.hintcard.xacreadonly;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C18P;
import p000X.C21742AZd;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class XacReadOnlyImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public XacReadOnlyImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(68748);
        this.A03 = AnonymousClass016.A01(new C21742AZd(this, 30));
        this.A04 = AnonymousClass016.A01(new C21742AZd(this, 31));
    }
}
