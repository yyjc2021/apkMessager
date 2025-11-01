package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* renamed from: X.5Lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111595Lc {
    public static C111595Lc A05;
    public ArrayList A00;
    public ArrayList A01;
    public final Object A02;
    public final Handler A03;
    public final Runnable A04;

    public C111595Lc(int i) {
    }

    public static synchronized C111595Lc A00() {
        C111595Lc c111595Lc;
        c111595Lc = A05;
        if (c111595Lc == null) {
            c111595Lc = new C111595Lc();
            A05 = c111595Lc;
        }
        return c111595Lc;
    }

    public void A01(InterfaceC162107iC interfaceC162107iC) {
        synchronized (this.A02) {
            this.A00.remove(interfaceC162107iC);
        }
    }

    public void A02(InterfaceC162107iC interfaceC162107iC) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            interfaceC162107iC.release();
            return;
        }
        synchronized (this.A02) {
            if (this.A00.contains(interfaceC162107iC)) {
                return;
            }
            ArrayList arrayList = this.A00;
            arrayList.add(interfaceC162107iC);
            boolean z = arrayList.size() == 1;
            if (z) {
                this.A03.post(this.A04);
            }
        }
    }

    public C111595Lc() {
        this.A02 = new Object();
        this.A04 = new Runnable() { // from class: X.5Ld
            public static final String __redex_internal_original_name = "DeferredReleaserConcurrentImpl$1";

            @Override // java.lang.Runnable
            public void run() {
                C111595Lc c111595Lc = this.A00;
                synchronized (c111595Lc.A02) {
                    ArrayList arrayList = c111595Lc.A01;
                    c111595Lc.A01 = c111595Lc.A00;
                    c111595Lc.A00 = arrayList;
                }
                int size = c111595Lc.A01.size();
                int i = 0;
                while (true) {
                    ArrayList arrayList2 = c111595Lc.A01;
                    if (i >= size) {
                        arrayList2.clear();
                        return;
                    } else {
                        ((InterfaceC162107iC) arrayList2.get(i)).release();
                        i++;
                    }
                }
            }
        };
        this.A00 = new ArrayList();
        this.A01 = new ArrayList();
        this.A03 = new Handler(Looper.getMainLooper());
    }
}
