package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.270 */
/* loaded from: classes2.dex */
public final class AnonymousClass270 implements InterfaceC89244Ed {
    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        HashMap map = new HashMap();
        if (!((Boolean) AbstractC272018e.A05(65749)).booleanValue()) {
            map.put(new SubscribeTopic(C0C5.A00(98), C0C1.A00(C0RG.A00)), C26O.A02);
        }
        String strA00 = C0C5.A00(62);
        int iA00 = C0C1.A00(C0RG.A00);
        SubscribeTopic subscribeTopic = new SubscribeTopic(strA00, iA00);
        C26O c26o = C26O.A02;
        map.put(subscribeTopic, c26o);
        map.put(new SubscribeTopic(C0C5.A00(72), iA00), c26o);
        map.put(new SubscribeTopic(C0C5.A00(63), iA00), c26o);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }
}
