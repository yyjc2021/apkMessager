package p000X;

import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.2DV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DV {
    public int A00;
    public final int A01;
    public final Queue A02;

    public C2DV(int i, int i2, int i3) {
        if (i <= 0 || i2 < 0 || i3 < 0) {
            C0CO.A04(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = i2;
        this.A02 = new LinkedList();
        this.A00 = i3;
    }
}
