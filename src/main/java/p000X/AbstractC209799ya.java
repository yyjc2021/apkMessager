package p000X;

import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9ya */
/* loaded from: classes5.dex */
public abstract class AbstractC209799ya {
    /* JADX WARN: Multi-variable type inference failed */
    public static final EphemeralMediaState A00(Message message) {
        EphemeralMediaData ephemeralMediaData;
        EphemeralMediaState ephemeralMediaState = EphemeralMediaState.UNKNOWN;
        ImmutableList immutableList = message.A10;
        return (immutableList == null || immutableList.isEmpty() || ((Attachment) immutableList.get(0)).A06 == null || (ephemeralMediaData = ((Attachment) immutableList.get(0)).A06) == null) ? ephemeralMediaState : ephemeralMediaData.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A01(Message message) {
        ImmutableList immutableList = message.A10;
        if (immutableList != null && !immutableList.isEmpty() && ((Attachment) immutableList.get(0)).A06 != null) {
            EphemeralMediaData ephemeralMediaData = ((Attachment) immutableList.get(0)).A06;
            if (ephemeralMediaData != null) {
                EphemeralMediaState ephemeralMediaState = ephemeralMediaData.A01;
                if (ephemeralMediaState != EphemeralMediaState.REPLAYED && ephemeralMediaState != EphemeralMediaState.EXPIRED && ephemeralMediaState != EphemeralMediaState.UNKNOWN) {
                    long j = ephemeralMediaData.A00;
                    if (j <= 0 || System.currentTimeMillis() - j <= 86400000) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
