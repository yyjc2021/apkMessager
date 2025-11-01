package p000X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.GAs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34174GAs {
    public String A00;
    public String A01;
    public String A03;
    public Set A04 = AnonymousClass001.A0x();
    public String A02 = "";

    public void A00(String str) {
        this.A03 = str;
        C2N6.A07(str, "type");
        if (this.A04.contains("type")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("type");
    }
}
