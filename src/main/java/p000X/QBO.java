package p000X;

import com.facebook.common.fury.reliability.sapienz.CustomEventSerializer;
import java.util.HashMap;

/* loaded from: classes10.dex */
public abstract class QBO {
    public static final C47P A00;

    static {
        HashMap mapA0w;
        C47P c47p = new C47P();
        A00 = c47p;
        C36V c36v = new C36V();
        CustomEventSerializer customEventSerializer = new CustomEventSerializer();
        C51885PKo c51885PKo = c36v._serializers;
        if (c51885PKo == null) {
            c51885PKo = new C51885PKo();
            c36v._serializers = c51885PKo;
        }
        RKO rko = new RKO(C23670vf.class);
        if (C23670vf.class.isInterface()) {
            mapA0w = c51885PKo._interfaceMappings;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                c51885PKo._interfaceMappings = mapA0w;
            }
        } else {
            mapA0w = c51885PKo._classMappings;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                c51885PKo._classMappings = mapA0w;
            }
        }
        mapA0w.put(rko, customEventSerializer);
        c47p.A0W(c36v);
    }
}
