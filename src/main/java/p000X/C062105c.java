package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.05c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062105c {
    public final int A00;
    public final int A01;
    public final AnonymousClass100 A02;
    public final AnonymousClass101 A03;
    public final ByteBuffer A04;
    public final byte[] A05;

    public void A02(AnonymousClass100 anonymousClass100, AnonymousClass101 anonymousClass101, C05h c05h) {
        if (anonymousClass100.isEmpty()) {
            throw AnonymousClass001.A0L("Can't insert record with an empty key. EmptyKey is reserved for NOT_FOUND case");
        }
        A01(anonymousClass100, this.A02, anonymousClass101, this.A03, c05h, 0, 0);
    }

    public boolean A03(AnonymousClass100 anonymousClass100, AnonymousClass101 anonymousClass101) {
        int i = 0;
        do {
            int iA00 = ((i * this.A01) + A00(anonymousClass100, i)) * this.A00;
            ByteBuffer byteBuffer = this.A04;
            byteBuffer.position(iA00);
            AnonymousClass100 anonymousClass1002 = this.A02;
            anonymousClass1002.Cko(byteBuffer);
            if (!anonymousClass1002.isEmpty() && anonymousClass100.equals(anonymousClass1002)) {
                anonymousClass101.Cko(byteBuffer);
                return true;
            }
            i++;
        } while (i < 3);
        return false;
    }

    public boolean A04(AnonymousClass100 anonymousClass100, AnonymousClass101 anonymousClass101) {
        int i = 0;
        do {
            int iA00 = ((i * this.A01) + A00(anonymousClass100, i)) * this.A00;
            ByteBuffer byteBuffer = this.A04;
            byteBuffer.position(iA00);
            AnonymousClass100 anonymousClass1002 = this.A02;
            anonymousClass1002.Cko(byteBuffer);
            if (anonymousClass100.equals(anonymousClass1002)) {
                anonymousClass101.Cko(byteBuffer);
                byteBuffer.position(iA00);
                byteBuffer.put(this.A05);
                return true;
            }
            i++;
        } while (i < 3);
        return false;
    }

    private int A00(AnonymousClass100 anonymousClass100, int i) {
        int iAbs;
        int i2;
        if (i == 0) {
            iAbs = Math.abs(anonymousClass100.BS5(i));
            i2 = this.A01;
        } else if (i != 1) {
            if (i != 2) {
                throw AnonymousClass001.A0L("Supporting only 3 hashes at the moment");
            }
            iAbs = Math.abs(anonymousClass100.BS5(i));
            i2 = this.A01;
        } else {
            int iBS5 = anonymousClass100.BS5(i);
            i2 = this.A01;
            iAbs = Math.abs(iBS5 / i2);
        }
        return iAbs % i2;
    }

    private void A01(AnonymousClass100 anonymousClass100, AnonymousClass100 anonymousClass1002, AnonymousClass101 anonymousClass101, AnonymousClass101 anonymousClass1012, C05h c05h, int i, int i2) {
        int i3;
        int i4;
        ByteBuffer byteBuffer;
        if (i2 >= 5) {
            if (c05h != null) {
                c05h.A00.ClT(((C061905a) anonymousClass100).A01, ((C062005b) anonymousClass101).A00);
                return;
            }
            return;
        }
        int i5 = 0;
        do {
            int iA00 = A00(anonymousClass100, i5);
            i3 = this.A01;
            i4 = this.A00;
            int i6 = ((i5 * i3) + iA00) * i4;
            byteBuffer = this.A04;
            byteBuffer.position(i6);
            anonymousClass1002.Cko(byteBuffer);
            if (!anonymousClass1002.isEmpty() && anonymousClass100.equals(anonymousClass1002)) {
                anonymousClass101.DM7(byteBuffer);
                return;
            }
            i5++;
        } while (i5 < 3);
        int iA002 = ((i * i3) + A00(anonymousClass100, i)) * i4;
        byteBuffer.position(iA002);
        anonymousClass1002.Cko(byteBuffer);
        boolean zIsEmpty = anonymousClass1002.isEmpty();
        if (!zIsEmpty) {
            anonymousClass1012.Cko(byteBuffer);
        }
        byteBuffer.position(iA002);
        anonymousClass100.DM7(byteBuffer);
        anonymousClass101.DM7(byteBuffer);
        if (zIsEmpty) {
            return;
        }
        A01(anonymousClass1002, anonymousClass100, anonymousClass1012, anonymousClass101, c05h, (i + 1) % 3, i2 + 1);
    }

    public C062105c(AnonymousClass100 anonymousClass100, AnonymousClass101 anonymousClass101, ByteBuffer byteBuffer, int i) {
        int i2 = i + 8;
        int iLimit = (byteBuffer.limit() / i2) / 3;
        if (iLimit <= 0) {
            throw AnonymousClass001.A0L("Buffer should be greater then 0");
        }
        int i3 = iLimit * 3 * i2;
        if (byteBuffer.limit() < i3) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i3, byteBuffer.limit(), "Buffer is too small. MinimumSize=", ", but got "));
        }
        this.A01 = iLimit;
        this.A00 = i2;
        this.A04 = byteBuffer;
        this.A05 = new byte[i2];
        this.A02 = anonymousClass100;
        this.A03 = anonymousClass101;
    }
}
