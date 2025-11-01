package p000X;

import java.util.ConcurrentModificationException;

/* renamed from: X.QMk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53523QMk {
    public Object A00;

    public void A00(Object expected, Object newValue) {
        if (this.A00 != expected) {
            throw new ConcurrentModificationException();
        }
        this.A00 = newValue;
    }
}
