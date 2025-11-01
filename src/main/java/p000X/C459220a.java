package p000X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.20a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C459220a {
    public final C20Z A00;
    public final C4BG A01;
    public final Object A02;
    public final Set A03 = new HashSet();

    public C459220a(C20Z c20z, C4BG c4bg, Object obj) {
        this.A01 = c4bg;
        this.A00 = c20z;
        this.A02 = obj;
    }

    public final void A00() {
        Set set = this.A03;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C20Z.A00(this.A00, ((Number) it.next()).longValue());
        }
        set.clear();
    }

    public final void A01(long j, boolean z) {
        if (!this.A03.add(Long.valueOf(j))) {
            throw AnonymousClass001.A0P("Cannot acquire the same reference more than once.");
        }
        C20Z c20z = this.A00;
        if (!z) {
            C20Z.A01(c20z, j);
            return;
        }
        C20Z.A01(c20z, j);
        C42131sw c42131sw = c20z.A05;
        if (c42131sw.A05.A06(j) == null) {
            C2IB c2ib = c42131sw.A02;
            if (c2ib == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iA02 = c2ib.A02(j);
            C2IB c2ib2 = c42131sw.A02;
            if (c2ib2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c42131sw.A0N(c2ib2.A05[iA02]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(long j, boolean z) throws Throwable {
        boolean z2;
        if (!this.A03.remove(Long.valueOf(j))) {
            throw AnonymousClass001.A0P("Trying to release a reference that wasn't acquired.");
        }
        C20Z c20z = this.A00;
        if (!z) {
            C20Z.A00(c20z, j);
            return;
        }
        if (c20z.A02) {
            Number number = (Number) c20z.A04.A06(j);
            if (number != null) {
                int iIntValue = number.intValue();
                z2 = true;
                if (iIntValue <= 0) {
                    z2 = false;
                }
            }
        } else {
            z2 = true;
        }
        C20Z.A00(c20z, j);
        if (z2 && c20z.A02) {
            Number number2 = (Number) c20z.A04.A06(j);
            if (number2 == null || number2.intValue() <= 0) {
                c20z.A05.A0H(j);
            }
        }
    }
}
