package p000X;

import android.util.SparseArray;

/* loaded from: classes10.dex */
public final class RWP implements Runnable {
    public static final String __redex_internal_original_name = "DefaultBitmapFramePreparer$FrameDecodeRunnable";
    public final InterfaceC55966RtO A00;
    public final int A01;
    public final int A02;
    public final InterfaceC56121RwM A03;
    public final /* synthetic */ C52640Pqm A04;

    public RWP(InterfaceC56121RwM interfaceC56121RwM, InterfaceC55966RtO interfaceC55966RtO, C52640Pqm c52640Pqm, int i, int i2) {
        this.A04 = c52640Pqm;
        this.A03 = interfaceC56121RwM;
        this.A00 = interfaceC55966RtO;
        this.A02 = i;
        this.A01 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A00(int i, int i2) {
        C2D2 c2d2Abc;
        boolean z;
        int i3 = 2;
        C2D2 c2d2 = null;
        try {
            if (i2 != 1) {
                try {
                    C52640Pqm c52640Pqm = this.A04;
                    C4KU c4ku = c52640Pqm.A03;
                    InterfaceC56121RwM interfaceC56121RwM = this.A03;
                    c2d2Abc = c4ku.A04(c52640Pqm.A00, interfaceC56121RwM.AuN(), interfaceC56121RwM.AuK());
                    c2d2 = c2d2Abc;
                    i3 = -1;
                } catch (RuntimeException e) {
                    AbstractC17300kB.A02(C52640Pqm.class, "Failed to create frame bitmap", e);
                    return false;
                }
            } else {
                c2d2Abc = this.A00.Abc();
                c2d2 = c2d2Abc;
            }
            if (!C2D2.A06(c2d2Abc) || c2d2Abc == null) {
                z = false;
            } else {
                C52640Pqm c52640Pqm2 = this.A04;
                if (c52640Pqm2.A02.A00(AbstractC22357AkI.A0C(c2d2Abc), i)) {
                    synchronized (c52640Pqm2.A01) {
                        this.A00.C6x(c2d2Abc, i);
                    }
                    z = true;
                }
            }
            C2D2.A04(c2d2Abc);
            return (z || i3 == -1) ? z : A00(i, i3);
        } catch (Throwable th) {
            C2D2.A04(c2d2);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C52640Pqm c52640Pqm;
        SparseArray sparseArray;
        try {
            InterfaceC55966RtO interfaceC55966RtO = this.A00;
            int i = this.A02;
            if (interfaceC55966RtO.AI0(i)) {
                sparseArray = this.A04.A01;
                synchronized (sparseArray) {
                    sparseArray.remove(this.A01);
                }
            } else {
                if (A00(i, 1)) {
                    c52640Pqm = this.A04;
                } else {
                    c52640Pqm = this.A04;
                    Object[] objArr = {Integer.valueOf(i)};
                    InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                    if (interfaceC17310kC.BYv(6)) {
                        interfaceC17310kC.mo1e(C52640Pqm.class.getSimpleName(), String.format(null, "Could not prepare frame %d.", objArr));
                    }
                }
                sparseArray = c52640Pqm.A01;
                synchronized (sparseArray) {
                    sparseArray.remove(this.A01);
                }
            }
        } catch (Throwable th) {
            SparseArray sparseArray2 = this.A04.A01;
            synchronized (sparseArray2) {
                sparseArray2.remove(this.A01);
                throw th;
            }
        }
    }
}
