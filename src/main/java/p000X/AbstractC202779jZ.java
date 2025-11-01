package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202779jZ {
    public static final ImmutableList A00(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) c4ggA0e.next();
            Message messageAzZ = mediaMessageItem.AzZ();
            if (messageAzZ == null || messageAzZ.A0A == null || C2A7.A0E(messageAzZ)) {
                builder.add((Object) mediaMessageItem);
            }
        }
        return C1C4.A01(builder);
    }
}
