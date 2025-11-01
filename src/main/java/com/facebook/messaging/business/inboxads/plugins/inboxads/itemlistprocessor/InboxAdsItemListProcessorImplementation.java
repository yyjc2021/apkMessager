package com.facebook.messaging.business.inboxads.plugins.inboxads.itemlistprocessor;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import p000X.AnonymousClass290;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C478928x;
import p000X.C479028y;

/* loaded from: classes2.dex */
public final class InboxAdsItemListProcessorImplementation {
    public int A00;
    public InboxAdsItem A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public static final Predicate A09 = C478928x.A00;
    public static final Function A07 = C479028y.A00;
    public static final Predicate A08 = AnonymousClass290.A00;

    public InboxAdsItemListProcessorImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A06 = context;
        this.A02 = fbUserSession;
        this.A04 = C273318u.A00(67363);
        this.A03 = C273518x.A00(65892);
        this.A00 = Integer.MIN_VALUE;
        this.A05 = C273518x.A00(131252);
    }
}
