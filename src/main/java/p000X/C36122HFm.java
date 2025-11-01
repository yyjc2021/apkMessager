package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.Comparator;

/* renamed from: X.HFm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36122HFm implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        long jA00 = C2A7.A00((Message) obj);
        long jA002 = C2A7.A00((Message) obj2);
        if (jA00 > jA002) {
            return -1;
        }
        return jA00 < jA002 ? 1 : 0;
    }
}
