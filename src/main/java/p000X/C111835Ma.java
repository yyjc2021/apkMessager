package p000X;

import com.facebook.common.dextricks.Constants;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111835Ma {
    public int A00;
    public int A01;
    public C111835Ma A02;
    public C111835Ma A03;
    public byte[] A06 = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
    public boolean A04 = true;
    public boolean A05 = false;

    public C111835Ma() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final C111835Ma A00() {
        C111835Ma c111835Ma = this.A02;
        C111835Ma c111835Ma2 = null;
        if (c111835Ma != this) {
            c111835Ma2 = c111835Ma;
        }
        C111835Ma c111835Ma3 = this.A03;
        c111835Ma3.A02 = c111835Ma;
        this.A02.A03 = c111835Ma3;
        this.A02 = null;
        this.A03 = null;
        return c111835Ma2;
    }

    public final C111835Ma A01() {
        this.A05 = true;
        byte[] bArr = this.A06;
        int i = this.A01;
        int i2 = this.A00;
        C111835Ma c111835Ma = new C111835Ma();
        c111835Ma.A06 = bArr;
        c111835Ma.A01 = i;
        c111835Ma.A00 = i2;
        c111835Ma.A05 = true;
        c111835Ma.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c111835Ma;
    }

    public final void A02(C111835Ma c111835Ma) {
        c111835Ma.A03 = this;
        c111835Ma.A02 = this.A02;
        this.A02.A03 = c111835Ma;
        this.A02 = c111835Ma;
    }

    public final void A03(C111835Ma c111835Ma, int i) {
        if (!c111835Ma.A04) {
            throw new IllegalArgumentException();
        }
        int i2 = c111835Ma.A00;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (c111835Ma.A05) {
                throw new IllegalArgumentException();
            }
            int i4 = c111835Ma.A01;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c111835Ma.A06;
            System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
            i2 = c111835Ma.A00 - c111835Ma.A01;
            c111835Ma.A00 = i2;
            c111835Ma.A01 = 0;
        }
        System.arraycopy(this.A06, this.A01, c111835Ma.A06, i2, i);
        c111835Ma.A00 += i;
        this.A01 += i;
    }
}
