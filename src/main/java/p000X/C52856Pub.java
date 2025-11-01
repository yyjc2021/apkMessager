package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Pub, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52856Pub {
    public long A00;
    public InterfaceC55991Rts A01;
    public AtomicInteger A02;

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof C52856Pub) && this.A01.equals(((C52856Pub) obj).A01);
    }

    public int hashCode() {
        return this.A01.toString().hashCode();
    }

    public String toString() {
        return this.A01.toString();
    }
}
