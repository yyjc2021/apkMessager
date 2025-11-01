package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.5Nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C112265Nr {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C112265Nr A03;
    public final Object A04;
    public final Throwable A05;

    public C112265Nr(C112265Nr c112265Nr, Object obj, Throwable th, int i, int i2) {
        this.A04 = obj;
        this.A05 = th;
        this.A02 = i;
        this.A00 = i2;
        this.A03 = c112265Nr != null ? new C112265Nr(null, c112265Nr.A04, c112265Nr.A05, c112265Nr.A02, c112265Nr.A00) : null;
        int i3 = (this.A02 + 31) * 31;
        Object obj2 = this.A04;
        int iHashCode = (i3 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Throwable th2 = this.A05;
        int iHashCode2 = ((iHashCode + (th2 != null ? th2.hashCode() : 0)) * 31) + this.A00;
        C112265Nr c112265Nr2 = this.A03;
        if (c112265Nr2 != this) {
            iHashCode2 = (iHashCode2 * 31) + (c112265Nr2 != null ? c112265Nr2.hashCode() : 0);
        }
        this.A01 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340022508720135L) ? iHashCode2 : this.A01;
    }

    private boolean A00() {
        boolean zA1U = AbstractC93754aD.A1U(this.A02, 2);
        if (!zA1U || this.A00 != 1) {
            C112265Nr c112265Nr = this.A03;
            if (c112265Nr == null) {
                return !zA1U;
            }
            if (c112265Nr.A02 != 2) {
                if (!zA1U) {
                    return true;
                }
            } else if (zA1U) {
            }
            if (this.A04 == null) {
                return false;
            }
        }
        return true;
    }

    public boolean A01() {
        return this.A04 == null && this.A05 != null;
    }

    public boolean A02(boolean z) {
        return A01() ? !z && A00() : z ? !AbstractC93754aD.A1U(this.A02, 2) : A00();
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        C112265Nr c112265Nr;
        C112265Nr c112265Nr2;
        if (obj instanceof C112265Nr) {
            C112265Nr c112265Nr3 = (C112265Nr) obj;
            if (this.A02 != c112265Nr3.A02 || this.A00 != c112265Nr3.A00 || (((obj2 = this.A04) != (obj3 = c112265Nr3.A04) && (obj2 == null || !obj2.equals(obj3))) || ((c112265Nr = this.A03) != (c112265Nr2 = c112265Nr3.A03) && (c112265Nr == null || (c112265Nr != this && !c112265Nr.equals(c112265Nr2)))))) {
                return false;
            }
            Throwable th = this.A05;
            Throwable th2 = c112265Nr3.A05;
            if (th == th2) {
                return true;
            }
            if (th != null && th.equals(th2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.A01;
    }

    public C112265Nr(Object obj, Throwable th, int i) {
        this(null, obj, th, i, 0);
    }
}
