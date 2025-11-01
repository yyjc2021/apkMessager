package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.8DB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DB {
    public AbstractC52530Pox A01;
    public final int A02;
    public int A00 = 4;
    public final Map A04 = new HashMap();
    public final List A03 = new ArrayList();

    public C8DB(int i) {
        this.A02 = i;
    }

    public void A00(C8DA c8da, String str) {
        this.A04.put(str, c8da);
        this.A03.add(str);
    }
}
