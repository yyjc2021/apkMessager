package androidx.room;

import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C20440pp;
import p000X.C8q0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

/* loaded from: classes4.dex */
public final class ObservedTableVersions {
    public final C0WC A00;

    public ObservedTableVersions(int i) {
        this.A00 = new C0VW(new int[i]);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0AY A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT) {
        C8q0 c8q0;
        if (interfaceC09350Kg instanceof C8q0) {
            c8q0 = (C8q0) interfaceC09350Kg;
            if (c8q0.f424$t == 0) {
                int i = c8q0.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c8q0.A00 = i - Integer.MIN_VALUE;
                } else {
                    c8q0 = new C8q0(this, interfaceC09350Kg, 0);
                }
            }
        }
        Object obj = c8q0.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c8q0.A00;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C0WC c0wc = this.A00;
            c8q0.A00 = 1;
            if (c0wc.collect(interfaceC17470kT, c8q0) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw new C20440pp();
    }
}
