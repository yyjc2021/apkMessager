package com.facebook.messaging.tray.plugins.loader.noteprompts;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class TrayNotePromptsLoaderImpl {
    public ImmutableList A00;
    public final Context A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;

    @NeverInline
    public TrayNotePromptsLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A04 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 83312);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68268);
        this.A00 = C18N.A0c();
    }
}
