package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.26h */
/* loaded from: classes2.dex */
public final class C473426h implements InterfaceC89244Ed {
    public static final HashSet A00 = new HashSet(Arrays.asList("/br_sr", "/rs_req"));
    public static final HashSet A01 = new HashSet(Arrays.asList("/sr_res", "/rs_resp"));

    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        Iterator it = A01.iterator();
        while (it.hasNext()) {
            builder.put(new SubscribeTopic((String) it.next(), C0C1.A00(C0RG.A01)), C26O.A02);
        }
        return builder.build();
    }
}
