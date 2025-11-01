package p000X;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115785cW {
    public static boolean A01;
    public static final C115785cW A02 = new C115785cW();
    public static final Deque A04 = new ArrayDeque();
    public static final Deque A03 = new ArrayDeque();
    public static final Deque A05 = new ArrayDeque();
    public static Function0 A00 = C115795cX.A00;

    public final synchronized int A00(int i) {
        int i2;
        i2 = 0;
        if (A01) {
            Deque deque = A04;
            if (!deque.isEmpty()) {
                long jA07 = AnonymousClass001.A07(A00.invoke()) - i;
                Iterator it = deque.iterator();
                C24750yX.A0C(it);
                while (it.hasNext() && AbstractC93734aB.A08(it.next()) >= jA07) {
                    i2++;
                }
            }
        }
        return i2;
    }
}
