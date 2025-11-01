package p000X;

import java.io.IOException;
import java.util.Iterator;

/* renamed from: X.15Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C15Z implements Iterator, C0SI {
    public String A00;
    public boolean A01;
    public final /* synthetic */ C15Y A02;

    public C15Z(C15Y c15y) {
        this.A02 = c15y;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws IOException {
        String line = this.A00;
        if (line == null && !this.A01) {
            line = this.A02.A00.readLine();
            this.A00 = line;
            if (line == null) {
                this.A01 = true;
            }
        }
        return line != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        String str = this.A00;
        this.A00 = null;
        C24750yX.A0F(str);
        return str;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
