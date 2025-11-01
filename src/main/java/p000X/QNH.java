package p000X;

import java.util.Map;
import java.util.TreeSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QNH {
    public final Map A00 = AnonymousClass001.A0w();
    public final TreeSet A01 = new TreeSet();

    public final synchronized void A00(C139526g2 c139526g2, C116825eJ c116825eJ, String str, String str2) {
        this.A01.add(c116825eJ);
        Map map = this.A00;
        C52537Pp5 c52537Pp5 = new C52537Pp5();
        c52537Pp5.A00 = c139526g2;
        c52537Pp5.A02 = str;
        c52537Pp5.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(c116825eJ, c52537Pp5);
    }
}
