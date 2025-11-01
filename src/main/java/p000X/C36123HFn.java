package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.Comparator;

/* renamed from: X.HFn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36123HFn implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Message message = (Message) obj;
        Message message2 = (Message) obj2;
        C24750yX.A0I(message, message2);
        return (int) (message2.A05 - message.A05);
    }
}
