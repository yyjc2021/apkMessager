package com.facebook.messaging.aibot.quickpromotion;

import android.net.Uri;
import p000X.C24750yX;
import p000X.C2ON;

/* loaded from: classes2.dex */
public final class AiBotQPIntentHandler {
    public static final C2ON A00(Uri uri) {
        String queryParameter = uri.getQueryParameter("from_notification");
        String queryParameter2 = uri.getQueryParameter("entry_point");
        return queryParameter != null ? C2ON.A0l : C24750yX.areEqual(queryParameter2, "retention_qp") ? C2ON.A0p : C24750yX.areEqual(queryParameter2, "bloks_immersive_thread_first") ? C2ON.A0H : C2ON.A0n;
    }
}
