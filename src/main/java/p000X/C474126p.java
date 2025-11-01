package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.26p */
/* loaded from: classes2.dex */
public final class C474126p implements InterfaceC89244Ed {
    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        HashMap map = new HashMap();
        map.put(new SubscribeTopic("/pp", 0), C26O.A02);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }
}
