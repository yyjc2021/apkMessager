package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class J7A {
    public int A00;
    public List A01;

    public final String A00(int i) {
        List list = this.A01;
        return (i >= list.size() || i < 0) ? "off" : ((J8V) list.get(i)).A02;
    }
}
