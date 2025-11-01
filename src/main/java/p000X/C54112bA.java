package p000X;

import java.io.IOException;

/* renamed from: X.2bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54112bA {
    public static int A05;
    public static C54112bA A06;
    public static final Object A07 = new Object();
    public long A00;
    public InterfaceC90034Hy A01;
    public IOException A02;
    public Integer A03;
    public C54112bA A04;

    public static C54112bA A00() {
        synchronized (A07) {
            C54112bA c54112bA = A06;
            if (c54112bA == null) {
                return new C54112bA();
            }
            A06 = c54112bA.A04;
            c54112bA.A04 = null;
            A05--;
            return c54112bA;
        }
    }

    public void A01() {
        synchronized (A07) {
            int i = A05;
            if (i < 5) {
                this.A01 = null;
                this.A00 = 0L;
                this.A02 = null;
                this.A03 = null;
                A05 = i + 1;
                C54112bA c54112bA = A06;
                if (c54112bA != null) {
                    this.A04 = c54112bA;
                }
                A06 = this;
            }
        }
    }
}
