package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GI8 {
    public final InterfaceC17960lN A00;
    public final InterfaceC12750aj A01;

    public GI8() {
        EGU eguA00 = EGU.A00(this, 6);
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        this.A01 = eguA00;
        this.A00 = interfaceC17960lNA09;
    }

    public static void A00(MessagesCollection messagesCollection, StringBuilder sb) {
        ImmutableList immutableList = messagesCollection.A01;
        if (immutableList.isEmpty()) {
            sb.append("    none\n");
            return;
        }
        int i = 0;
        while (i < immutableList.size()) {
            Object obj = immutableList.get(i);
            sb.append("   ");
            sb.append(obj);
            sb.append("\n");
            i++;
            if (i >= 8) {
                return;
            }
        }
    }
}
