package p000X;

import android.net.Uri;
import java.util.Iterator;

/* renamed from: X.2XM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2XM implements InterfaceC76643fi {
    public InterfaceC164917my A00;
    public final C2F0 A01;
    public final C2LY A02;

    public C2XM(C2F0 c2f0, C2LY c2ly) {
        C24750yX.A0G(c2ly, 1);
        this.A02 = c2ly;
        this.A01 = c2f0;
    }

    private final InterfaceC164917my A00() {
        InterfaceC164917my interfaceC164917my = this.A00;
        if (interfaceC164917my != null) {
            return interfaceC164917my;
        }
        InterfaceC164917my interfaceC164917myAW2 = this.A02.AW2(this.A01);
        this.A00 = interfaceC164917myAW2;
        return interfaceC164917myAW2;
    }

    @Override // p000X.InterfaceC76643fi
    public void AFG() {
        A00().AFG();
    }

    @Override // p000X.InterfaceC76643fi
    public long AFk() {
        return -1L;
    }

    @Override // p000X.InterfaceC76643fi
    public String B0B(InterfaceC90034Hy interfaceC90034Hy) {
        return null;
    }

    @Override // p000X.InterfaceC76643fi
    public InterfaceC76133eY BAh(InterfaceC90034Hy interfaceC90034Hy) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        InterfaceC164917my interfaceC164917myA00 = A00();
        String strBMF = interfaceC90034Hy.BMF();
        C24750yX.A0C(strBMF);
        return interfaceC164917myA00.BAk(interfaceC90034Hy, strBMF);
    }

    @Override // p000X.InterfaceC76643fi
    public long BEF() {
        Iterator it = A00().AmQ().iterator();
        long jBEF = 0;
        while (it.hasNext()) {
            jBEF += ((InterfaceC164427m9) it.next()).BEF();
        }
        return jBEF;
    }

    @Override // p000X.InterfaceC76643fi
    public boolean BRV(InterfaceC90034Hy interfaceC90034Hy) {
        C24750yX.A0G(interfaceC90034Hy, 0);
        return BRW(interfaceC90034Hy);
    }

    @Override // p000X.InterfaceC76643fi
    public boolean BRW(InterfaceC90034Hy interfaceC90034Hy) {
        InterfaceC164917my interfaceC164917myA00 = A00();
        String strBMF = interfaceC90034Hy.BMF();
        C24750yX.A0C(strBMF);
        return interfaceC164917myA00.AI4(strBMF, interfaceC90034Hy);
    }

    @Override // p000X.InterfaceC76643fi
    public InterfaceC76133eY BUE(InterfaceC90034Hy interfaceC90034Hy, InterfaceC75553dF interfaceC75553dF) {
        C1283262k c1283262k;
        C3La c3La;
        InterfaceC76133eY interfaceC76133eYBAh = BAh(interfaceC90034Hy);
        if (interfaceC76133eYBAh != null && (!(interfaceC90034Hy instanceof C1283262k) || (c1283262k = (C1283262k) interfaceC90034Hy) == null || (c3La = c1283262k.A01) == null || interfaceC76133eYBAh.size() >= c3La.A01)) {
            C18960nH.A0F("[MP] EncryptedDiskStorageCache", "Resource already in cache, skipping insertion");
            return interfaceC76133eYBAh;
        }
        InterfaceC164917my interfaceC164917myA00 = A00();
        String strBMF = interfaceC90034Hy.BMF();
        C24750yX.A0C(strBMF);
        InterfaceC164117lc interfaceC164117lcBUF = interfaceC164917myA00.BUF(interfaceC90034Hy, strBMF);
        C24750yX.A0C(interfaceC164117lcBUF);
        interfaceC164117lcBUF.DMF(interfaceC75553dF);
        return interfaceC164117lcBUF.AGw();
    }

    @Override // p000X.InterfaceC76643fi
    public void Cnz(InterfaceC90034Hy interfaceC90034Hy) {
        C1283262k c1283262k;
        if ((interfaceC90034Hy instanceof C1283262k) && (c1283262k = (C1283262k) interfaceC90034Hy) != null) {
            Uri uri = c1283262k.A00;
            if (C24750yX.areEqual(uri != null ? uri.getQueryParameter("fresco_partial") : null, "true")) {
                return;
            }
        }
        InterfaceC164917my interfaceC164917myA00 = A00();
        String strBMF = interfaceC90034Hy.BMF();
        C24750yX.A0C(strBMF);
        interfaceC164917myA00.Cnw(strBMF);
    }

    @Override // p000X.InterfaceC76643fi
    public void D1M(InterfaceC90034Hy interfaceC90034Hy, String str) {
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToMinimum() {
    }

    @Override // p000X.InterfaceC76653fj
    public void trimToNothing() {
    }
}
