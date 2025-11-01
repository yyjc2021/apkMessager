package com.facebook.messaging.nativepagereply.plugins.biimthreadactionsystem.threadsubtitle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import p000X.C24750yX;
import p000X.C33901cz;

/* loaded from: classes5.dex */
public final class TasLabelSubtitleComponent {
    public final Context A00;
    public final FbUserSession A01;
    public final C33901cz A02;
    public final ThreadThemeInfo A03;

    public TasLabelSubtitleComponent(Context context, FbUserSession fbUserSession, C33901cz c33901cz) {
        C24750yX.A0G(c33901cz, 3);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = c33901cz;
        this.A03 = (ThreadThemeInfo) c33901cz.A02(null, ThreadThemeInfo.class);
    }
}
