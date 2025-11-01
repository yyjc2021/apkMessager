package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Map;

/* renamed from: X.JdI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41168JdI {
    public static final Map A00 = C05A.A03(C18N.A17(XplatRemoteAsset.UNKNOWN, -7829368), C18N.A17("network", -65536), C18N.A17("disk", -256), C18N.A17("memory_encoded", -256), C18N.A17("memory_bitmap", -16711936), C18N.A17("local", -16711936));

    public static final int A00(String str) {
        Number numberA0m = C18N.A0m(str, A00);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return -1;
    }
}
