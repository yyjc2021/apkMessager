package com.facebook.messaging.appwidget.quickwidgetsettings.metaaimessage;

import android.content.Intent;
import p000X.C39D;
import p000X.C45S;

/* loaded from: classes2.dex */
public final class MetaAiMessageTileService extends C45S {
    public final C39D A00 = C39D.TEXT;

    @Override // p000X.C45S
    public Intent A02() {
        Intent intent = new Intent();
        intent.putExtra("com_facebook_messaging_appwidget_meta_ai_extra", "text");
        return intent;
    }

    @Override // p000X.C45S
    public C39D A03() {
        return this.A00;
    }
}
