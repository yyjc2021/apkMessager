package p000X;

import android.app.Activity;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.8Ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175778Ig implements InterfaceC21924Aci {
    public final InterfaceC21924Aci A02;
    public final ReentrantLock A01 = new ReentrantLock();
    public final WeakHashMap A00 = new WeakHashMap();

    public C175778Ig(InterfaceC21924Aci interfaceC21924Aci) {
        this.A02 = interfaceC21924Aci;
    }

    @Override // p000X.InterfaceC21924Aci
    public void Cex(Activity activity, C1920993o c1920993o) {
        C24750yX.A0G(activity, 0);
        ReentrantLock reentrantLock = this.A01;
        reentrantLock.lock();
        try {
            WeakHashMap weakHashMap = this.A00;
            if (C24750yX.areEqual(c1920993o, (C1920993o) weakHashMap.get(activity))) {
                return;
            }
            weakHashMap.put(activity, c1920993o);
            reentrantLock.unlock();
            this.A02.Cex(activity, c1920993o);
        } finally {
            reentrantLock.unlock();
        }
    }
}
