package com.facebook.messaging.threadview.message.detail.plugins.core.rowitemgrouping;

import com.facebook.messaging.model.messages.Message;
import p000X.C24750yX;
import p000X.C6CV;

/* loaded from: classes5.dex */
public abstract class DetailRowItemGrouping {
    public static final boolean A00(Message message, C6CV c6cv) {
        return message != null && c6cv != null && C24750yX.areEqual(c6cv.A00, message.A1f) && C24750yX.areEqual(c6cv.A01, message.A1q);
    }
}
