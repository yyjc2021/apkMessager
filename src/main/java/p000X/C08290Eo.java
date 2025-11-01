package p000X;

import android.view.View;
import java.util.Arrays;

/* renamed from: X.0Eo */
/* loaded from: classes.dex */
public class C08290Eo {
    public static final C0A1 A01 = new C0A3().A00.A00().A00.A06().A00.A07().A00.A08();
    public final C0A1 A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C08290Eo) {
                C08290Eo c08290Eo = (C08290Eo) obj;
                if (A0I() != c08290Eo.A0I() || A0A() != c08290Eo.A0A() || !C0FU.A00(A0B(), c08290Eo.A0B()) || !C0FU.A00(A02(), c08290Eo.A02()) || !C0FU.A00(A05(), c08290Eo.A05())) {
                }
            }
            return false;
        }
        return true;
    }

    public C0PO A02() {
        return C0PO.A04;
    }

    public C0UL A05() {
        return null;
    }

    public C0A1 A06() {
        return this.A00;
    }

    public C0A1 A07() {
        return this.A00;
    }

    public C0A1 A08() {
        return this.A00;
    }

    public boolean A0A() {
        return false;
    }

    public C0PO A0B() {
        return C0PO.A04;
    }

    public C0PO A0D(int i) {
        if ((i & 8) == 0) {
            return C0PO.A04;
        }
        throw AnonymousClass001.A0L("Unable to query the maximum insets for IME");
    }

    public boolean A0I() {
        return false;
    }

    public C08290Eo(C0A1 c0a1) {
        this.A00 = c0a1;
    }

    public C0PO A01() {
        return A0B();
    }

    public C0PO A03() {
        return A0B();
    }

    public C0PO A04() {
        return A0B();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(A0I()), Boolean.valueOf(A0A()), A0B(), A02(), A05()});
    }

    public C0A1 A0E(int i, int i2, int i3, int i4) {
        return A01;
    }

    public void A09(C0PO c0po) {
    }

    public C0PO A0C(int i) {
        return C0PO.A04;
    }

    public void A0F(View view) {
    }

    public void A0G(C0A1 c0a1) {
    }

    public void A0H(C0PO[] c0poArr) {
    }

    public boolean A0J(int i) {
        return true;
    }
}
