package p000X;

import com.facebook.fbservice.service.BlueServiceLogic;

/* renamed from: X.3LG */
/* loaded from: classes2.dex */
public final class C3LG {
    public final BlueServiceLogic A00 = (BlueServiceLogic) C272118f.A01(16478);

    public static final C3LG A00() {
        return new C3LG();
    }

    public int A01(Class cls) {
        int size;
        BlueServiceLogic blueServiceLogic = this.A00;
        int iA03 = C0DX.A03(-1874442374);
        synchronized (blueServiceLogic.A0A) {
            try {
                C1El c1El = (C1El) blueServiceLogic.A0B.get(cls);
                if (c1El == null) {
                    C0DX.A09(634447244, iA03);
                    return -1;
                }
                synchronized (c1El) {
                    size = c1El.A0F.size();
                }
                C0DX.A09(2120233255, iA03);
                return size;
            } catch (Throwable th) {
                C0DX.A09(1832667477, iA03);
                throw th;
            }
        }
    }
}
