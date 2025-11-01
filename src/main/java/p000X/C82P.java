package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.82P */
/* loaded from: classes5.dex */
public final class C82P {
    public int A00;
    public final C83R A01;

    public C82P(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C83R c83r = new C83R();
        c83r.A03 = false;
        c83r.A02 = linkedHashMap;
        c83r.A00 = null;
        c83r.A01 = null;
        this.A01 = c83r;
        this.A00 = 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = this.A01;
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                C83R c83r2 = (C83R) obj;
                if (c83r2.A02.get(Character.valueOf(cCharAt)) == null) {
                    Map map = c83r2.A02;
                    Character chValueOf = Character.valueOf(cCharAt);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    C83R c83r3 = new C83R();
                    c83r3.A03 = false;
                    c83r3.A02 = linkedHashMap2;
                    c83r3.A00 = null;
                    c83r3.A01 = chValueOf;
                    c83r3.A00 = c83r2;
                    map.put(chValueOf, c83r3);
                    this.A00++;
                }
                obj = c83r2.A02.get(Character.valueOf(cCharAt));
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
            }
            ((C83R) obj).A03 = true;
        }
    }
}
