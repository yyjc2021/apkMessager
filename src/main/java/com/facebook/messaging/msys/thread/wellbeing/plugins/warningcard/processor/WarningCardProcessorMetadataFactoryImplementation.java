package com.facebook.messaging.msys.thread.wellbeing.plugins.warningcard.processor;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC272018e;
import p000X.C24750yX;
import p000X.C61M;

/* loaded from: classes4.dex */
public final class WarningCardProcessorMetadataFactoryImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C61M A03;

    public WarningCardProcessorMetadataFactoryImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = (C61M) AbstractC272018e.A05(83295);
    }
}
