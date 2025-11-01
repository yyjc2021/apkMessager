package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2RW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2RW implements Iterator, C0SI {
    public int A00;
    public int A01;
    public final List A02;
    public final boolean A03;

    public C2RW(List list, int i, int i2, boolean z) {
        C24750yX.A0G(list, 1);
        this.A01 = i2;
        this.A03 = z;
        this.A02 = new ArrayList(list);
        this.A00 = z ? i - 1 : i + 1;
    }

    @Override // java.util.Iterator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C51612Qg next() {
        synchronized (this) {
            if (!hasNext()) {
                return null;
            }
            C51612Qg c51612Qg = (C51612Qg) this.A02.get(this.A00);
            boolean z = this.A03;
            int i = this.A00;
            int i2 = i + 1;
            if (z) {
                i2 = i - 1;
            }
            this.A00 = i2;
            this.A01--;
            return c51612Qg;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i;
        boolean z;
        while (this.A01 > 0 && (i = this.A00) >= 0) {
            List list = this.A02;
            if (i >= list.size()) {
                return false;
            }
            Object obj = list.get(this.A00);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            C51612Qg c51612Qg = (C51612Qg) obj;
            if (c51612Qg.A02().Cq6()) {
                synchronized (c51612Qg) {
                    z = c51612Qg.A07;
                }
                if (!z) {
                    return true;
                }
            }
            boolean z2 = this.A03;
            int i2 = this.A00;
            int i3 = i2 + 1;
            if (z2) {
                i3 = i2 - 1;
            }
            this.A00 = i3;
        }
        return false;
    }

    @Override // java.util.Iterator
    public void remove() {
    }
}
