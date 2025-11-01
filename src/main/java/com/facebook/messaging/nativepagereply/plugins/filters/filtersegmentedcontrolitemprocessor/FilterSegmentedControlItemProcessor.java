package com.facebook.messaging.nativepagereply.plugins.filters.filtersegmentedcontrolitemprocessor;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class FilterSegmentedControlItemProcessor {
    public final FbUserSession A00;
    public final Context A01;

    @NeverInline
    public FilterSegmentedControlItemProcessor(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A00 = fbUserSession;
    }
}
