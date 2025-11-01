package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.6eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC138656eV {
    public static final void A00(EnumC105054wK enumC105054wK, ImmutableList immutableList, Set set) {
        C197949Vq c197949Vq;
        if (set.isEmpty()) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C208919wN c208919wN = (C208919wN) c4ggA0e.next();
            Message message = c208919wN.A00;
            C24750yX.A0K(message, "null cannot be cast to non-null type com.facebook.messaging.model.messages.Message");
            if (set.contains(message.A1q) && (c197949Vq = c208919wN.A01) != null) {
                c197949Vq.A0U(enumC105054wK);
            }
        }
    }
}
