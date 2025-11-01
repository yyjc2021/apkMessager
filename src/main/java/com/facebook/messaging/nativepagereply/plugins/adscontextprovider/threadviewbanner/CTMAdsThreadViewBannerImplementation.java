package com.facebook.messaging.nativepagereply.plugins.adscontextprovider.threadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.C202739jV;
import p000X.C272118f;
import p000X.C4GJ;
import p000X.CB1;
import p000X.InterfaceC165037nE;

/* loaded from: classes6.dex */
public final class CTMAdsThreadViewBannerImplementation {
    public boolean A00;
    public final Context A01;
    public final FbUserSession A02;
    public final CB1 A03;
    public final ThreadKey A04;
    public final InterfaceC165037nE A05;
    public final C202739jV A06;
    public final C4GJ A07;

    public CTMAdsThreadViewBannerImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        AbstractC22363AkO.A1U(context, threadKey, fbUserSession, interfaceC165037nE);
        this.A01 = context;
        this.A04 = threadKey;
        this.A02 = fbUserSession;
        this.A05 = interfaceC165037nE;
        C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
        this.A07 = c4gjA0l;
        this.A03 = new CB1(c4gjA0l);
        this.A06 = (C202739jV) C272118f.A01(68098);
    }
}
