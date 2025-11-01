package com.facebook.messaging.tray.plugins.loader.ainotes;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;

/* loaded from: classes2.dex */
public final class TrayAiNotesLoaderImpl {
    public ImmutableMap A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;

    @NeverInline
    public TrayAiNotesLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A04 = context;
        this.A02 = C27791Ba.A00(context, 83314);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68268);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        this.A00 = immutableMap;
    }
}
