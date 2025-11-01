package p000X;

import com.facebook.messaging.montage.model.art.BaseItem;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public final class A0L {
    public final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static void A00(BaseItem baseItem, Object obj) {
        ((A0L) obj).A00.remove(Long.valueOf(baseItem.A01()));
    }
}
