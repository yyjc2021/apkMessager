package p000X;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* renamed from: X.13n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC260313n {
    public C261013u A00;
    public C14Q A01;
    public ExecutorService A02;

    public synchronized Future A00(final String str) {
        Future future;
        Future futureSubmit = this.A02.submit(new Callable() { // from class: X.13m
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws C257212i {
                String str2 = str;
                AbstractC260313n abstractC260313n = this.A00;
                try {
                    C14R c14r = new C14R(str2, Arrays.asList(InetAddress.getAllByName(str2)), 0, 0);
                    synchronized (abstractC260313n) {
                        C14Q c14q = abstractC260313n.A01;
                        TreeSet treeSetA01 = c14q.A01();
                        int i = treeSetA01.isEmpty() ? 0 : ((C14R) treeSetA01.first()).A01 + 1;
                        C14R c14rA00 = c14q.A00(c14r);
                        if (c14rA00 == null) {
                            c14q.A03(new C14R(c14r.A02, c14r.A00(), i, 0));
                        } else {
                            c14q.A04(c14rA00, new C14R(c14r.A02, c14r.A00(), i, c14rA00.A00));
                        }
                        abstractC260313n.A01.A02();
                    }
                    return c14r;
                } catch (SecurityException unused) {
                    throw new C257212i(EnumC257112h.SecurityException);
                } catch (UnknownHostException unused2) {
                    throw new C257212i(EnumC257112h.UnknownHost);
                }
            }
        });
        TreeSet treeSetA01 = this.A01.A01();
        future = futureSubmit;
        if (!treeSetA01.isEmpty()) {
            C14R c14r = (C14R) treeSetA01.first();
            future = futureSubmit;
            if (c14r.A02.equals(str)) {
                future = futureSubmit;
                if (c14r.A00 <= 3) {
                    C12S c12s = new C12S();
                    c12s.A00 = c14r;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    future = c12s;
                }
            }
        }
        return future;
    }

    public synchronized void A01(C14R c14r) {
        C14Q c14q = this.A01;
        C14R c14rA00 = c14q.A00(c14r);
        if (c14rA00 != null) {
            c14q.A04(c14rA00, new C14R(c14rA00.A02, c14rA00.A00(), c14rA00.A01 - 10, c14rA00.A00 + 1));
            c14q.A02();
        }
    }
}
