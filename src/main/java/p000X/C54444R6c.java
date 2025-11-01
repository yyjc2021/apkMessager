package p000X;

import android.graphics.Bitmap;

/* renamed from: X.R6c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54444R6c implements InterfaceC55999Ru2, InterfaceC55910RsC {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public Bitmap A04;
    public QPw A05;
    public C53554QNu A06;
    public C52376PmE A0A;
    public boolean A0B;
    public boolean A0C;
    public volatile EnumC52162Pdq A0D;
    public volatile Boolean A0E;
    public int A09 = -1;
    public int A08 = -1;
    public boolean A07 = false;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(int i, int i2, boolean z) {
        QPw qPw = this.A05;
        if (qPw != null && this.A09 == i && this.A08 == i2 && this.A07 == z) {
            return;
        }
        this.A09 = i;
        this.A08 = i2;
        this.A07 = z;
        Boolean boolValueOf = Boolean.valueOf(z);
        Bitmap bitmap = this.A04;
        if (qPw != null) {
            C52664PrG c52664PrG = qPw.A02;
            if (c52664PrG.A03 != i || c52664PrG.A01 != i2 || c52664PrG.A04 != boolValueOf.booleanValue()) {
                qPw.A01();
                C53901QiH c53901QiH = new C53901QiH();
                c53901QiH.A03 = 3553;
                c53901QiH.A04 = i;
                c53901QiH.A02 = i2;
                c53901QiH.A00 = 6408;
                c53901QiH.A09 = boolValueOf.booleanValue();
                c53901QiH.A08 = true;
                C53901QiH.A01(c53901QiH);
                if (bitmap != null) {
                    c53901QiH.A05 = bitmap;
                    c53901QiH.A06 = false;
                }
                qPw = new QPw(c53901QiH);
            }
        } else {
            C53901QiH c53901QiH2 = new C53901QiH();
            c53901QiH2.A03 = 3553;
            c53901QiH2.A04 = i;
            c53901QiH2.A02 = i2;
            c53901QiH2.A00 = 6408;
            c53901QiH2.A09 = boolValueOf.booleanValue();
            c53901QiH2.A08 = true;
            C53901QiH.A01(c53901QiH2);
            if (bitmap != null) {
            }
            qPw = new QPw(c53901QiH2);
        }
        this.A05 = qPw;
    }

    public void A01(InterfaceC55999Ru2 interfaceC55999Ru2) {
        this.A06 = interfaceC55999Ru2.BOC();
        this.A03 = interfaceC55999Ru2.getTimestamp();
        this.A0B = interfaceC55999Ru2.BXs();
        this.A01 = interfaceC55999Ru2.Ajq();
        this.A02 = interfaceC55999Ru2.B3o();
        this.A00 = interfaceC55999Ru2.Af8();
        this.A0A = interfaceC55999Ru2.ArD();
        this.A0C = interfaceC55999Ru2.BbE();
        this.A0E = interfaceC55999Ru2.BaT();
        this.A0D = interfaceC55999Ru2.BJs();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        QPw qPw = this.A05;
        if (qPw != null) {
            qPw.A01();
        }
        this.A05 = null;
        this.A09 = -1;
        this.A08 = -1;
        this.A07 = false;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Af8() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Ajq() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55999Ru2
    public C52376PmE ArD() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int B3o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55999Ru2
    public EnumC52162Pdq BJs() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC55999Ru2
    public C53554QNu BOC() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BXs() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC55999Ru2
    public Boolean BaT() {
        return this.A0E;
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BbE() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC55999Ru2
    public QPw getTexture() {
        QPw qPw = this.A05;
        AnonymousClass066.A00(qPw);
        return qPw;
    }

    @Override // p000X.InterfaceC55999Ru2
    public long getTimestamp() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }
}
