package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class SkR {
    public Object A00;
    public Iterator A01;
    public boolean A02;

    public Object A00() {
        if (!this.A02) {
            return this.A01.next();
        }
        Object obj = this.A00;
        this.A02 = false;
        this.A00 = null;
        return obj;
    }

    public boolean A01() {
        return this.A02 || this.A01.hasNext();
    }
}
