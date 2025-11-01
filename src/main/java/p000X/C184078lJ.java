package p000X;

import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.8lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184078lJ {
    public C41681s6 A00;
    public C181488gO A01;
    public boolean A02;

    public final synchronized void A00(C41681s6 c41681s6, C181488gO c181488gO) {
        C8Z7 c8z7;
        this.A00 = c41681s6;
        C181488gO c181488gO2 = this.A01;
        if (c181488gO2 != null && (c8z7 = c181488gO2.A06) != null) {
            synchronized (c8z7) {
                try {
                    CopyOnWriteArrayList copyOnWriteArrayList = c8z7.A02;
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.remove(this);
                    }
                } finally {
                }
            }
        }
        this.A01 = c181488gO;
        if (c181488gO != null && this.A02) {
            C8Z7 c8z72 = c181488gO.A06;
            synchronized (c8z72) {
                try {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = c8z72.A02;
                    if (copyOnWriteArrayList2 == null) {
                        copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                        c8z72.A02 = copyOnWriteArrayList2;
                    }
                    if (!copyOnWriteArrayList2.contains(this)) {
                        c8z72.A02.add(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void A01(C41681s6 c41681s6, C181488gO c181488gO, boolean z) {
        this.A02 = z;
        A00(c41681s6, c181488gO);
    }
}
