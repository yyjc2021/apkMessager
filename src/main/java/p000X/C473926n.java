package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.26n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C473926n implements InterfaceC89244Ed {
    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(new SubscribeTopic("/get_media_resp", 0), C26O.A02);
        return builder.build();
    }
}
