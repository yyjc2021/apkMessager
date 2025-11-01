package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;

/* renamed from: X.KDf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42585KDf implements HNQ {
    public final /* synthetic */ C40995JaQ A00;

    public C42585KDf(C40995JaQ c40995JaQ) {
        this.A00 = c40995JaQ;
    }

    @Override // p000X.HNQ
    public final void CFD(Message message) {
        C40995JaQ c40995JaQ = this.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListA00 = C40995JaQ.A00(c40995JaQ);
        int size = immutableListA00.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) immutableListA00.get(i);
            Message messageAzZ = mediaMessageItem.AzZ();
            if (messageAzZ != null) {
                if (!C24750yX.areEqual(messageAzZ.A1f, message.A1f)) {
                    builder.add((Object) mediaMessageItem);
                } else if (c40995JaQ.A03.A0I() == i) {
                    z = true;
                    if (c40995JaQ.A0A != null) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        C273418w.A07(c40995JaQ.A06).A06(new KWW(c40995JaQ, C1C4.A01(builder), z));
    }
}
