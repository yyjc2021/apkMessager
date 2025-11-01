package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Set;

/* renamed from: X.26V */
/* loaded from: classes2.dex */
public final class C26V {
    public ImmutableList A00;
    public final C0M4 A01 = ((C26X) C272118f.A01(65983)).A00;

    public synchronized ImmutableList A00() {
        ImmutableList immutableListCopyOf;
        immutableListCopyOf = this.A00;
        if (immutableListCopyOf == null) {
            immutableListCopyOf = ImmutableList.copyOf(AnonymousClass272.A02(new C62792sn(C26O.A02, 2), A01()).keySet());
            this.A00 = immutableListCopyOf;
        }
        return immutableListCopyOf;
    }

    public ImmutableMap A01() {
        HashMap map = new HashMap();
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (InterfaceC89244Ed interfaceC89244Ed : (Set) this.A01.get()) {
            ImmutableMap immutableMap = interfaceC89244Ed.get();
            C4GG it = immutableMap.keySet().iterator();
            while (it.hasNext()) {
                SubscribeTopic subscribeTopic = (SubscribeTopic) it.next();
                String str = subscribeTopic.A01;
                Object objPut = map.put(str, interfaceC89244Ed);
                if (objPut != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Duplicate topics not allowed at this time: ");
                    sbA0k.append(str);
                    sbA0k.append(", ");
                    sbA0k.append(objPut);
                    throw C18P.A0d(interfaceC89244Ed, ", ", sbA0k);
                }
                builder.put(subscribeTopic, immutableMap.get(subscribeTopic));
            }
        }
        return builder.build();
    }
}
