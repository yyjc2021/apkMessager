package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class S6H extends AbstractC58722TbZ implements InterfaceC50573Oao, UCW, UCT {
    public long A00;
    public long A01;
    public AbstractC57225SjC A02;
    public AbstractC57225SjC A03;
    public InterfaceC60085U7f A04;
    public InterfaceC60085U7f A05;
    public EnumC56738STv A06;

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
    }

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        AbstractC57225SjC abstractC57225SjC;
        UBQ ubq;
        InterfaceC60085U7f interfaceC60085U7f = this.A05;
        if (interfaceC60085U7f == AbstractC57760Sui.A00) {
            long j = this.A00;
            if (j != TVs.A05) {
                AbstractC57400Sme.A00(null, ucd, 0.0f, 126, j, 0L);
            }
        } else {
            if (ucd.BEG() == this.A01 && ucd.Avp() == this.A06 && C24750yX.areEqual(this.A04, interfaceC60085U7f)) {
                abstractC57225SjC = this.A02;
                C24750yX.A0F(abstractC57225SjC);
            } else {
                AbstractC57411Smp.A00(this, new C59816Ty8(this, ucd, 1));
                abstractC57225SjC = this.A03;
                this.A03 = null;
            }
            this.A02 = abstractC57225SjC;
            this.A01 = ucd.BEG();
            this.A06 = ucd.Avp();
            this.A04 = this.A05;
            C24750yX.A0F(abstractC57225SjC);
            long j2 = this.A00;
            if (j2 != TVs.A05) {
                C56430S6d c56430S6d = C56430S6d.A00;
                if (abstractC57225SjC instanceof S6R) {
                    TNO tno = ((S6R) abstractC57225SjC).A00;
                    float f = tno.A01;
                    float f2 = tno.A03;
                    ucd.APo(null, c56430S6d, 1.0f, j2, (AbstractC56224RyX.A0H(f) << 32) | (AbstractC56224RyX.A0H(f2) & KeyPairVersion.UINT32MAX), AbstractC56226RyZ.A0T(tno.A02 - f, tno.A00 - f2));
                } else {
                    if (abstractC57225SjC instanceof S6S) {
                        S6S s6s = (S6S) abstractC57225SjC;
                        ubq = s6s.A01;
                        if (ubq == null) {
                            TN6 tn6 = s6s.A00;
                            float fA01 = AbstractC36439HSu.A01(tn6.A04);
                            float f3 = tn6.A01;
                            float f4 = tn6.A03;
                            long jA0H = (AbstractC56224RyX.A0H(f3) << 32) | (AbstractC56224RyX.A0H(f4) & KeyPairVersion.UINT32MAX);
                            long jA0S = AbstractC56226RyZ.A0S(tn6.A02 - f3, tn6.A00 - f4);
                            long jA0H2 = AbstractC56224RyX.A0H(fA01);
                            ucd.APq(c56430S6d, j2, jA0H, jA0S, (jA0H2 & KeyPairVersion.UINT32MAX) | (jA0H2 << 32));
                        }
                    } else {
                        if (!(abstractC57225SjC instanceof S6Q)) {
                            throw C18N.A16();
                        }
                        ubq = ((S6Q) abstractC57225SjC).A00;
                    }
                    ucd.APm(ubq, c56430S6d, j2);
                }
            }
        }
        ucd.APe();
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public boolean BYF() {
        return false;
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }

    @Override // p000X.UCT
    public void CIA() {
        this.A01 = 9205357640488583168L;
        this.A06 = null;
        this.A02 = null;
        this.A04 = null;
        AbstractC57407Sml.A00(this);
    }
}
