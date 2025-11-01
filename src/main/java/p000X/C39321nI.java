package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1nI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39321nI implements AutoCloseable {
    public Integer A00;
    public byte[] A02;
    public byte[] A03;
    public char[] A04;
    public char[] A05;
    public byte[] A07;
    public char[] A08;
    public final C38571le A09;
    public final C38551lc A0A;
    public final C38561ld A0B;
    public final C39281nE A0C;
    public final C39311nH A0D;
    public final boolean A0E;

    @Deprecated
    public final Object A0F;
    public boolean A01 = true;
    public boolean A06 = false;

    public C39321nI(C38571le c38571le, C38551lc c38551lc, C38561ld c38561ld, C39281nE c39281nE, C39311nH c39311nH, boolean z) {
        this.A0A = c38551lc;
        this.A0B = c38561ld;
        this.A09 = c38571le;
        this.A0D = c39311nH;
        this.A0C = c39281nE;
        this.A0F = c39281nE.A00;
        this.A0E = z;
    }

    public static final void A00(Object obj) {
        if (obj != null) {
            throw AnonymousClass001.A0P("Trying to call same allocXxx() method second time");
        }
    }

    public void A01(byte[] bArr) {
        byte[] bArr2 = this.A07;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw AnonymousClass001.A0L("Trying to release buffer smaller than original");
        }
        this.A07 = null;
        this.A0D.A00(3, bArr);
    }

    public void A02(byte[] bArr) {
        byte[] bArr2 = this.A02;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw AnonymousClass001.A0L("Trying to release buffer smaller than original");
        }
        this.A02 = null;
        this.A0D.A00(0, bArr);
    }

    public void A03(byte[] bArr) {
        byte[] bArr2 = this.A03;
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw AnonymousClass001.A0L("Trying to release buffer smaller than original");
        }
        this.A03 = null;
        this.A0D.A00(1, bArr);
    }

    public void A04(char[] cArr) {
        char[] cArr2 = this.A08;
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw AnonymousClass001.A0L("Trying to release buffer smaller than original");
        }
        this.A08 = null;
        this.A0D.A01(cArr, 1);
    }

    public byte[] A05() {
        A00(this.A07);
        byte[] bArrA02 = this.A0D.A02(3, 0);
        this.A07 = bArrA02;
        return bArrA02;
    }

    @NeverInline
    public char[] A06() {
        char[] cArr = this.A08;
        if (cArr != null) {
            A00(cArr);
            throw C0RU.createAndThrow();
        }
        char[] cArrA03 = this.A0D.A03(1, 0);
        this.A08 = cArrA03;
        return cArrA03;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.A06) {
            return;
        }
        this.A06 = true;
        if (this.A01) {
            this.A01 = false;
        }
    }
}
