package p000X;

import android.os.Handler;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.9xZ */
/* loaded from: classes5.dex */
public final class C209439xZ {
    public final Handler A03;
    public final InterfaceC55800Rpu A04;
    public final AtomicInteger A06 = new AtomicInteger(0);
    public final LinkedList A05 = new LinkedList();
    public int A00 = 0;
    public boolean A01 = false;
    public boolean A02 = false;

    public C209439xZ(InterfaceC55800Rpu interfaceC55800Rpu, Handler handler) {
        this.A04 = interfaceC55800Rpu;
        this.A03 = handler;
    }

    public synchronized AFM A00() {
        if (this.A01) {
            throw AnonymousClass001.A0P("Cannot generate callbacks after complete is called");
        }
        this.A00++;
        return new AFM(this, 2);
    }

    public synchronized void A01() {
        try {
            this.A01 = true;
            if (this.A06.get() == this.A00) {
                AbstractC53611QSv.A01(this.A04, this.A03);
            }
        } finally {
        }
    }
}
