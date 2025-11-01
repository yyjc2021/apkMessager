package com.facebook.presence.note.plugins.thread.threadsubtitledata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.C180548eO;
import p000X.C18O;
import p000X.C22689App;
import p000X.DUJ;
import p000X.HOJ;

/* loaded from: classes5.dex */
public final class NotesThreadSubtitleData {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C180548eO A03;
    public final HOJ A04;
    public final AtomicBoolean A05;

    public NotesThreadSubtitleData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18O.A1M(context, 1, c180548eO);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = c180548eO;
        this.A05 = new AtomicBoolean();
        this.A04 = new DUJ(this, 1);
    }

    public static final void A00(NotesThreadSubtitleData notesThreadSubtitleData) {
        AbstractC42681u7.A02(null, new C0209xcb2a6da6(CoroutineExceptionHandler.Key, notesThreadSubtitleData), new C22689App(notesThreadSubtitleData, null, 14), AbstractC93754aD.A10(), 2);
    }
}
