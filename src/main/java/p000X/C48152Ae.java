package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.2Ae */
/* loaded from: classes2.dex */
public final class C48152Ae implements InterfaceC90424Jx {
    public C21P A00;
    public final C273418w A01 = C273518x.A00(67668);

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(43);
        c476527w.A00(41);
        c476527w.A00(42);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        ImmutableList immutableListCopyOf;
        C21O c21o;
        C24750yX.A0G(c4gi, 0);
        int iAVp = c4gi.AVp();
        if (iAVp == 43) {
            C21P c21p = this.A00;
            if (c21p == null) {
                return;
            }
            c21o = c21p.A00;
            c21o.A0D.set(true);
            C0SN c0sn = c21o.A01;
            synchronized (c0sn) {
                if (c0sn.isEmpty()) {
                    immutableListCopyOf = null;
                } else {
                    immutableListCopyOf = ImmutableList.copyOf((Collection) c0sn);
                    c0sn.clear();
                }
            }
            if (immutableListCopyOf == null || immutableListCopyOf.isEmpty()) {
                return;
            }
        } else {
            if (iAVp == 41) {
                C21P c21p2 = this.A00;
                if (c21p2 != null) {
                    c21p2.A00.A0D.set(false);
                    return;
                }
                return;
            }
            if (iAVp != 42) {
                return;
            }
            C125045uZ c125045uZ = (C125045uZ) c4gi;
            C24750yX.A0G(c125045uZ, 0);
            C21P c21p3 = this.A00;
            if (c21p3 == null) {
                return;
            }
            immutableListCopyOf = c125045uZ.A00;
            c21o = c21p3.A00;
        }
        if (immutableListCopyOf.isEmpty()) {
            return;
        }
        c21o.A09.A00.get();
    }
}
