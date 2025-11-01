package p000X;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* renamed from: X.QhR */
/* loaded from: classes10.dex */
public final class C53857QhR {
    public final Map A01 = AnonymousClass001.A0w();
    public final List A00 = AnonymousClass001.A0t();

    public static void A00(Uri uri, C53857QhR c53857QhR) {
        if (uri == null) {
            c53857QhR.A00.add("exo_redir");
            c53857QhR.A01.remove("exo_redir");
            return;
        }
        String string = uri.toString();
        Map map = c53857QhR.A01;
        AbstractC116205dI.A01(string);
        map.put("exo_redir", string);
        c53857QhR.A00.remove("exo_redir");
    }

    public static void A01(C53857QhR c53857QhR, long j) {
        Long lValueOf = Long.valueOf(j);
        Map map = c53857QhR.A01;
        AbstractC116205dI.A01(lValueOf);
        map.put("exo_len", lValueOf);
        c53857QhR.A00.remove("exo_len");
    }
}
