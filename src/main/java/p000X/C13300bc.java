package p000X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0bc */
/* loaded from: classes.dex */
public final class C13300bc implements InterfaceC12890ax {
    public static final Map A08 = AnonymousClass001.A0w();
    public long A00;
    public InterfaceC13270bZ A01;
    public C13330bf A02;
    public boolean A03;
    public boolean A04;
    public InterfaceC13250bX[] A05;
    public C13320be A06;
    public Thread A07;

    @Override // p000X.InterfaceC12890ax
    public void AUk() {
        AUh(null);
    }

    @Override // p000X.InterfaceC12890ax
    public void DCS() {
        DC2(null);
    }

    @Override // p000X.InterfaceC12890ax
    public void AUh(Message message) {
        C13320be c13320be = this.A06;
        if (c13320be != null) {
            ((C13160bO) c13320be).A05 = SystemClock.uptimeMillis();
            ((C13160bO) c13320be).A04 = SystemClock.currentThreadTimeMillis();
            if (this.A04) {
                C13320be.A0F = null;
            }
            C13320be c13320be2 = this.A06;
            c13320be2.A0B = true;
            if (this.A03 && c13320be2.A01() >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                c13320be2.A06 = C13130bL.A02.A01.get() ? C0RG.A0C : C0RG.A01;
            }
            this.A01.Cj0(this.A06);
            this.A06 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC12890ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DC2(Message message) {
        C13320be c13320be;
        C13330bf c13330bf = this.A02;
        LinkedList linkedList = c13330bf.A00;
        if (!linkedList.isEmpty()) {
            c13320be = (C13320be) linkedList.pollLast();
            if (c13320be == null) {
            }
            Thread thread = this.A07;
            long j = this.A00;
            this.A00 = 1 + j;
            c13320be.A09 = thread;
            c13320be.A05 = j;
            c13320be.A04(message);
            c13320be.A02();
            c13320be.A01 = 0;
            c13320be.A07 = !C13130bL.A02.A01.get() ? C0RG.A0C : C0RG.A01;
            c13320be.A0C = true;
            if (this.A04) {
                C13320be.A0F = c13320be;
            }
            this.A01.Cj0(c13320be);
            this.A06 = c13320be;
            if (this.A00 >= 0) {
                this.A00 = 0L;
                return;
            }
            return;
        }
        c13320be = null;
        AtomicInteger atomicInteger = c13330bf.A02;
        if (atomicInteger.get() > 0) {
            LinkedList linkedList2 = c13330bf.A01;
            synchronized (linkedList2) {
                if (!linkedList2.isEmpty()) {
                    c13320be = (C13320be) linkedList2.pollLast();
                    linkedList.addAll(linkedList2);
                    linkedList2.clear();
                    atomicInteger.set(linkedList2.size());
                }
            }
            if (c13320be == null) {
                c13320be = new C13320be(c13330bf);
            }
        }
        Thread thread2 = this.A07;
        long j2 = this.A00;
        this.A00 = 1 + j2;
        c13320be.A09 = thread2;
        c13320be.A05 = j2;
        c13320be.A04(message);
        c13320be.A02();
        c13320be.A01 = 0;
        c13320be.A07 = !C13130bL.A02.A01.get() ? C0RG.A0C : C0RG.A01;
        c13320be.A0C = true;
        if (this.A04) {
        }
        this.A01.Cj0(c13320be);
        this.A06 = c13320be;
        if (this.A00 >= 0) {
        }
    }

    @Override // p000X.InterfaceC12890ax
    public void DCH(Looper looper, String str) {
        this.A07 = looper.getThread();
        C13330bf c13330bf = this.A02;
        int i = 100;
        do {
            c13330bf.A00.add(new C13320be(c13330bf));
            i--;
        } while (i >= 0);
        for (InterfaceC13250bX interfaceC13250bX : this.A05) {
            if (interfaceC13250bX instanceof InterfaceC13260bY) {
                ((InterfaceC13260bY) interfaceC13250bX).Bpf(str);
            }
        }
        this.A01.start();
    }
}
