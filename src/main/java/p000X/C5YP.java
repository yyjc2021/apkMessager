package p000X;

import com.google.common.base.Optional;
import java.util.HashMap;

/* renamed from: X.5YP, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5YP {
    public static final HashMap A00(C5YO c5yo) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("qt_locale", c5yo.A04);
        mapA0w.put("qt_user_id", c5yo.A05);
        Optional optional = c5yo.A02;
        if (optional.isPresent()) {
            Object obj = optional.get();
            C24750yX.A0C(obj);
            mapA0w.put("qt_client_checksum", obj);
        }
        return mapA0w;
    }
}
