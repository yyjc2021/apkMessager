package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QNY {
    public int A00;
    public int A01;
    public Map A02;

    public QNY() {
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        mapA0w.clear();
        this.A00 = 0;
        this.A01 = 0;
        MapboxTTRC.sStyleImageMissingCount = 1;
    }

    public int A00(String str) {
        Map map = this.A02;
        if (map.get(str) != null) {
            return AbstractC50866Og1.A0A(str, map);
        }
        C18960nH.A0E("MapboxTTRC", "Trying to get request number for a URL that's never been seen");
        return 999;
    }
}
