package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.ArrayList;

/* renamed from: X.0iG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16430iG extends ArrayList {

    /* renamed from: $t */
    public final int f6$t;

    public C16430iG(int i) {
        Object obj;
        this.f6$t = i;
        if (i != 0) {
            AnonymousClass001.A1J(this, 60);
            AnonymousClass001.A1J(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            AnonymousClass001.A1J(this, 240);
            AnonymousClass001.A1J(this, 480);
            obj = 900;
        } else {
            add(86400000L);
            add(43200000L);
            add(3600000L);
            add(1800000L);
            obj = 900000L;
        }
        add(obj);
    }
}
