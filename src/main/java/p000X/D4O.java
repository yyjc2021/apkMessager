package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* loaded from: classes6.dex */
public final class D4O {
    public CS2 A00;
    public List A01;

    public D4O(String str) {
        CS2 cs2 = new CS2();
        cs2.A00 = str;
        cs2.A01 = "";
        this.A00 = cs2;
        this.A01 = AnonymousClass001.A0t();
    }

    public final void A00(String str, String str2) {
        List list = this.A01;
        if (str2 == null) {
            str2 = StrictModeDI.empty;
        }
        CS2 cs2 = new CS2();
        cs2.A00 = str;
        cs2.A01 = str2;
        list.add(cs2);
    }

    public D4O(String str, String str2) {
        str2 = str2 == null ? StrictModeDI.empty : str2;
        CS2 cs2 = new CS2();
        cs2.A00 = str;
        cs2.A01 = str2;
        this.A00 = cs2;
        this.A01 = AnonymousClass001.A0t();
    }
}
