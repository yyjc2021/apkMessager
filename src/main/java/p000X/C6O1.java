package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.6O1 */
/* loaded from: classes4.dex */
public final class C6O1 {
    public static final AtomicLong A03 = new AtomicLong();
    public final Uri A00;
    public final C6OB A01;
    public final Map A02;

    public C6O1(C6OB c6ob) {
        Uri uri = c6ob != null ? c6ob.A06 : null;
        Map mapEmptyMap = Collections.emptyMap();
        this.A01 = c6ob;
        this.A00 = uri;
        this.A02 = mapEmptyMap;
    }

    public C6O1(Uri uri, C6OB c6ob, Map map) {
        this.A01 = c6ob;
        this.A00 = uri;
        this.A02 = map;
    }
}
