package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.MYs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46973MYs {
    public FbUserSession A00;
    public Map A01;
    public Map A02;
    public Map A03;

    public final synchronized void A00(String str) {
        Map map = this.A02;
        C46087Lpo c46087Lpo = (C46087Lpo) map.get(str);
        if (c46087Lpo != null) {
            this.A01.put(str, c46087Lpo);
            map.remove(str);
        }
    }

    public final synchronized boolean A01(String str) {
        return this.A02.containsKey(str);
    }
}
