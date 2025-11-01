package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2Ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50462Ke implements InterfaceC88784By {
    public final InterfaceC88784By A00;
    public final InterfaceC90384Js A01;
    public final C4KP A02;

    public C50462Ke(InterfaceC90384Js interfaceC90384Js, C4KP c4kp, InterfaceC88784By interfaceC88784By) {
        this.A01 = interfaceC90384Js;
        this.A02 = c4kp;
        this.A00 = interfaceC88784By;
    }

    public static boolean A00(C2CF c2cf, C2CD c2cd) {
        if (!c2cd.A0M) {
            return false;
        }
        C3La c3LaA00 = C3DO.A00(c2cf.A05() - 1);
        C3La c3La = c2cd.A06;
        boolean z = false;
        if (c3La != null && 0 <= c3La.A00 && c3La.A01 <= c3LaA00.A01) {
            z = true;
        }
        return !z;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C46J c46j = (C46J) c4Hb;
        C2CD c2cd = c46j.A07;
        if ((c2cd.A00 & 16) == 0) {
            InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
            interfaceC90394Jt.CMi(c4Hb, "DiskCacheProducer");
            InterfaceC90034Hy interfaceC90034HyAm0 = this.A02.Am0(c2cd, c46j.A08);
            C4K8 c4k8 = (C4K8) this.A01.get();
            C52292Tj c52292TjA00 = AbstractC53002Ya.A00(c4k8.BEQ(), c4k8.Axj(), c2cd, c4k8.Akw());
            if (c52292TjA00 != null) {
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                c52292TjA00.A05(interfaceC90034HyAm0, atomicBoolean).A05(new C62492sJ(1, interfaceC877346o, this, interfaceC90394Jt, c4Hb));
                c4Hb.A5V(new C63722uY(this, atomicBoolean, 0));
                return;
            }
            interfaceC90394Jt.CMe(c4Hb, "DiskCacheProducer", C62182ro.A00(c2cd), null);
        }
        if (c46j.A06.mValue < EnumC49242Fa.DISK_CACHE.mValue) {
            this.A00.CjS(interfaceC877346o, c4Hb);
        } else {
            c4Hb.CkD("disk", "nil-result_read");
            interfaceC877346o.CHQ(null, 1);
        }
    }
}
