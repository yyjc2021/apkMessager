package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.ConcurrentSkipListMap;

/* renamed from: X.8m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184538m7 {
    public final ThreadKey A00;
    public final ConcurrentSkipListMap A01 = new ConcurrentSkipListMap();

    public C184538m7(ThreadKey threadKey) {
        this.A00 = threadKey;
    }

    public void A00(Message message, EnumC182358i5 enumC182358i5, long j) {
        Message message2;
        ConcurrentSkipListMap concurrentSkipListMap = this.A01;
        C184548m8 c184548m8 = (C184548m8) concurrentSkipListMap.get(enumC182358i5);
        if (c184548m8 == null || ((message2 = c184548m8.A01) != message && message2.A05 < message.A05)) {
            concurrentSkipListMap.put(enumC182358i5, new C184548m8(message, j));
        }
    }
}
