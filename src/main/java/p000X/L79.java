package p000X;

import com.facebook.device.DeviceConditionHelper;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public abstract class L79 {
    public InterfaceC50455OTl A00;
    public final C4EH A01;
    public final C1I5 A04;
    public volatile int A05;
    public final AtomicReference A03 = new AtomicReference();
    public final AtomicReference A02 = new AtomicReference();

    public L79(C4EH c4eh, C1I5 c1i5) {
        this.A01 = c4eh;
        this.A04 = c1i5;
    }

    public Object A00() {
        boolean z;
        ListenableFuture listenableFutureSubmit;
        int i = this.A05;
        if (i == 2) {
            return this.A02.get();
        }
        if (i == 0) {
            A01();
            i = this.A05;
        }
        AtomicReference atomicReference = this.A03;
        Future future = (Future) atomicReference.get();
        if (future == null) {
            C1I5 c1i5 = this.A04;
            C4EH c4eh = this.A01;
            if (c4eh.A01 == null) {
                synchronized (c4eh) {
                    if (c4eh.A01 == null) {
                        c4eh.A01 = c4eh.A03();
                    }
                }
            }
            C54642c5 c54642c5A03 = c4eh.A01;
            if (c54642c5A03 == null) {
                c54642c5A03 = c4eh.A03();
            }
            List list = AbstractC54662c7.A01;
            if (list.contains(c54642c5A03)) {
                listenableFutureSubmit = null;
            } else {
                list.add(c54642c5A03);
                Object obj = c1i5.A02.get();
                C24750yX.A0C(obj);
                listenableFutureSubmit = ((AnonymousClass469) obj).submit(new L7R(c54642c5A03, c1i5, 13));
            }
            if (C1GT.A00(atomicReference, null, listenableFutureSubmit)) {
                c1i5.A03 = this;
                C1I4 c1i4 = (C1I4) this;
                ((DeviceConditionHelper) c1i4.A00.A00.get()).A02.put(c1i4, true);
            }
        } else if (future.isDone()) {
            try {
                C54912ca c54912ca = (C54912ca) future.get();
                if (c54912ca != null) {
                    Object objAIN = this.A01.A05().AIN(c54912ca.A00);
                    AtomicReference atomicReference2 = this.A02;
                    synchronized (atomicReference2) {
                        if (i == this.A05) {
                            atomicReference2.set(objAIN);
                            this.A05 = 2;
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z && !c54912ca.A01) {
                        C1I4 c1i42 = (C1I4) this;
                        ((DeviceConditionHelper) c1i42.A00.A00.get()).A02.remove(c1i42);
                    }
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return this.A02.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01() {
        File file;
        if (this.A05 == 0) {
            C4E9 c4e9 = this.A04.A01;
            C1I3 c1i3A04 = ((C4EH) c4e9).A04();
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c1i3A04.A02.A00.get();
            C28051Cd c28051CdA00 = c1i3A04.A00;
            if (c28051CdA00 == null) {
                c28051CdA00 = c1i3A04.A00("location");
                c1i3A04.A00 = c28051CdA00;
                if (c28051CdA00 == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
            }
            String strBGH = fbSharedPreferences.BGH(c28051CdA00);
            if (strBGH != null) {
                file = new File(strBGH);
                if (file.isFile()) {
                    c4e9.A00(5);
                } else {
                    file = null;
                }
            }
            Object objAIN = this.A01.A05().AIN(file);
            AtomicReference atomicReference = this.A02;
            synchronized (atomicReference) {
                if (this.A05 == 0) {
                    this.A05 = 1;
                    if (objAIN != null) {
                        C1GT.A00(atomicReference, null, objAIN);
                    }
                }
            }
        }
    }
}
