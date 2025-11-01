package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceEventType;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SOF extends SN3 {
    public int A00;
    public int A01;
    public long A02;
    public C57192SiO A03;
    public Sfg A04;
    public AbstractC57240SjS A05;
    public C56658SNp A06;
    public C56659SNq A07;
    public TLR A08;
    public C1O1 A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC59279TlO
    public void A06() {
        int i;
        Object c59328TmL;
        Object c59328TmL2;
        String str;
        int i2 = super.A00;
        String strA00 = C18M.A00(88);
        if (i2 == 0) {
            this.A0A = null;
            this.A0C = null;
            this.A03 = null;
            this.A00 = -1;
            this.A0J = true;
            this.A0I = true;
            C59293Tlh c59293Tlh = new C59293Tlh();
            c59293Tlh.A00 = strA00;
            AbstractC59279TlO.A04(this, c59293Tlh, 7);
            return;
        }
        if (i2 != 7) {
            int i3 = 9;
            if (i2 != 9) {
                if (i2 != 10) {
                    int i4 = 43;
                    if (i2 == 42) {
                        if (this.A01 != 1) {
                            i3 = 64;
                            A07(i3);
                            return;
                        } else {
                            c59328TmL2 = new C59328TmL(new C59301Tlp());
                            A08(i4, c59328TmL2);
                            return;
                        }
                    }
                    if (i2 != 43) {
                        i4 = 90;
                        if (i2 != 89) {
                            if (i2 == 90) {
                                this.A06 = (C56658SNp) super.A01;
                                C1O1 c1o1 = new C1O1();
                                this.A09 = c1o1;
                                AbstractC56224RyX.A1F(c1o1, "is_forced", Boolean.valueOf(this.A0H));
                                AbstractC56224RyX.A1F(this.A09, AbstractC76793hO.A00(176), Boolean.valueOf(this.A07.A00));
                                AbstractC56224RyX.A1F(this.A09, "reason", this.A0B);
                                A08(96, A0A(this.A06.A00, this.A09, "flow_triggered"));
                                return;
                            }
                            i4 = 97;
                            if (i2 != 96) {
                                if (i2 != 97) {
                                    switch (i2) {
                                        case 14:
                                            this.A0G = AnonymousClass001.A1U(super.A01);
                                            C59293Tlh c59293Tlh2 = new C59293Tlh();
                                            c59293Tlh2.A00 = strA00;
                                            Object c59328TmL3 = new C59328TmL(c59293Tlh2);
                                            i = 16;
                                            c59328TmL = c59328TmL3;
                                            break;
                                        case 16:
                                            boolean z = AnonymousClass001.A1U(super.A01) || this.A0G;
                                            this.A0E = z;
                                            this.A0D = z != this.A0K;
                                            this.A0K = z;
                                            this.A02 = 0L;
                                            this.A0A = this.A0C;
                                            this.A0C = "";
                                            i = 24;
                                            c59328TmL = new C59328TmL(new C59304Tls());
                                            break;
                                        case 24:
                                            this.A08 = (TLR) super.A01;
                                            int i5 = this.A01;
                                            if (i5 == 4 || i5 == 5) {
                                                this.A0B = "on_token_refreshed";
                                                if (!this.A0D || !this.A0E) {
                                                    i = 27;
                                                    c59328TmL = SN3.A00(this.A0C);
                                                    break;
                                                } else {
                                                    i3 = 29;
                                                }
                                            } else {
                                                i3 = 31;
                                            }
                                            break;
                                        case 27:
                                        case 53:
                                        case 66:
                                        case 87:
                                            break;
                                        case 29:
                                            this.A0H = true;
                                            i3 = 84;
                                        case 31:
                                            if (this.A01 != 0) {
                                                A07(42);
                                                return;
                                            }
                                            SO2 so2 = (SO2) this.A05;
                                            this.A0H = so2.A02;
                                            this.A0B = so2.A00;
                                            String str2 = so2.A01;
                                            if (str2 != null) {
                                                this.A0C = str2;
                                            }
                                            i3 = 83;
                                        case 45:
                                            boolean zA1U = AnonymousClass001.A1U(super.A01);
                                            if (this.A0F && !zA1U) {
                                                z = false;
                                            }
                                            this.A0H = z;
                                            this.A0B = TraceEventType.NetworkChange;
                                            i = 49;
                                            c59328TmL = new C59328TmL(new C59297Tll());
                                            break;
                                        case 49:
                                            if (!AnonymousClass001.A1U(super.A01)) {
                                                this.A0J = true;
                                                this.A0I = this.A0H;
                                                i = 53;
                                                c59328TmL = SN3.A00(this.A0C);
                                                break;
                                            } else {
                                                i3 = 55;
                                            }
                                        case 55:
                                            if (this.A00 == 1) {
                                                long j = this.A05.A00 - this.A08.A05;
                                                if (j < 10000) {
                                                    this.A02 = 10000 - j;
                                                }
                                            }
                                            i3 = 82;
                                        case 64:
                                            if (this.A01 == 2) {
                                                this.A0B = C18M.A00(943);
                                                if (!this.A0J) {
                                                    i = 66;
                                                    c59328TmL = SN3.A00(this.A0C);
                                                    break;
                                                } else {
                                                    i3 = 68;
                                                }
                                            } else {
                                                i3 = 71;
                                            }
                                        case 68:
                                            this.A0H = this.A0I;
                                            this.A0J = false;
                                            i3 = 81;
                                        case 71:
                                            int i6 = this.A01;
                                            if (i6 == 3) {
                                                this.A0H = true;
                                                str = "on_login";
                                            } else {
                                                if (i6 != 6) {
                                                    throw AnonymousClass001.A0T(AbstractC10760Rg.A0V("Unhandled trigger ", i6));
                                                }
                                                this.A0H = true;
                                                str = "headwind_cursor_changed";
                                            }
                                            this.A0B = str;
                                            i = 85;
                                            c59328TmL = new C59329TmM(new SOT(), C56659SNq.class);
                                            break;
                                        case 99:
                                            TLR tlr = this.A08;
                                            if (tlr.A05 + ((tlr.A0P ? tlr.A03 : tlr.A02) * 1000) > this.A05.A00) {
                                                i = 102;
                                                c59328TmL = A0B(this.A06.A00, "not_pinging_on_cooldown");
                                                break;
                                            } else {
                                                i3 = 106;
                                            }
                                        case 112:
                                            this.A03 = (C57192SiO) super.A01;
                                        default:
                                            switch (i2) {
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 84:
                                                    i = 85;
                                                    c59328TmL = new C59329TmM(new SOT(), C56659SNq.class);
                                                    break;
                                                case 85:
                                                    C56659SNq c56659SNq = (C56659SNq) super.A01;
                                                    this.A07 = c56659SNq;
                                                    if (c56659SNq.A00 && !this.A0E) {
                                                        i = 87;
                                                        c59328TmL = SN3.A00(this.A0C);
                                                        break;
                                                    } else {
                                                        A07(89);
                                                        return;
                                                    }
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 102:
                                                            i = 103;
                                                            c59328TmL = A09(this.A06.A00);
                                                            break;
                                                        case 103:
                                                            Object objA00 = SN3.A00(this.A0C);
                                                            i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                                                            c59328TmL = objA00;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 106:
                                                                case 107:
                                                                    if (this.A03 != null) {
                                                                        Object objA002 = SN3.A00(this.A0A);
                                                                        i = MinidumpReader.MODULE_FULL_SIZE;
                                                                        c59328TmL = objA002;
                                                                        break;
                                                                    } else {
                                                                        i3 = 110;
                                                                    }
                                                                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                                                                    C57192SiO c57192SiO = this.A03;
                                                                    C59325TmI c59325TmI = new C59325TmI();
                                                                    c59325TmI.A00 = c57192SiO;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    i = 109;
                                                                    c59328TmL = c59325TmI;
                                                                    break;
                                                                case 109:
                                                                case 110:
                                                                    this.A00 = this.A01;
                                                                    long j2 = this.A02;
                                                                    String str3 = this.A0B;
                                                                    Sfh sfh = this.A06.A00;
                                                                    String str4 = this.A0C;
                                                                    long j3 = this.A05.A00;
                                                                    SOG sog = new SOG();
                                                                    sog.A00 = j2;
                                                                    sog.A03 = str3;
                                                                    sog.A02 = sfh;
                                                                    sog.A04 = str4;
                                                                    sog.A01 = j3;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    C59326TmJ c59326TmJ = new C59326TmJ();
                                                                    c59326TmJ.A00 = sog;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    i = 112;
                                                                    c59328TmL = c59326TmJ;
                                                                    break;
                                                                default:
                                                                    return;
                                                            }
                                                        case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                                            A07(i3);
                                                            return;
                                                    }
                                            }
                                            break;
                                    }
                                }
                            } else if (this.A0H) {
                                i3 = 107;
                            } else {
                                if (this.A03 == null || !(!r0.A06)) {
                                    i3 = 99;
                                } else {
                                    c59328TmL2 = SN3.A00(this.A0C);
                                }
                            }
                            A07(i3);
                            return;
                        }
                        Integer num = C0RG.A00;
                        SOK sok = new SOK();
                        sok.A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c59328TmL2 = new C59329TmM(sok, C56658SNp.class);
                        A08(i4, c59328TmL2);
                        return;
                    }
                    this.A0F = AnonymousClass001.A1U(super.A01);
                    i = 45;
                    c59328TmL = new C59328TmL(AbstractC58315T9c.A07);
                } else {
                    Sfg sfg = (Sfg) super.A01;
                    this.A04 = sfg;
                    this.A05 = (AbstractC57240SjS) sfg.A01;
                    this.A01 = sfg.A00;
                    i = 14;
                    c59328TmL = new C59328TmL(AbstractC58315T9c.A00);
                }
                A08(i, c59328TmL);
                return;
            }
        } else {
            this.A0K = AnonymousClass001.A1U(super.A01);
        }
        C59330TmN c59330TmN = new C59330TmN();
        AbstractC59279TlO.A05(c59330TmN, SO2.class, 0);
        AbstractC59279TlO.A05(c59330TmN, C5Ha.class, 1);
        AbstractC59279TlO.A05(c59330TmN, C56646SNd.class, 2);
        AbstractC59279TlO.A05(c59330TmN, C56647SNe.class, 3);
        AbstractC59279TlO.A05(c59330TmN, SO0.class, 4);
        AbstractC59279TlO.A05(c59330TmN, SO1.class, 5);
        AbstractC59279TlO.A05(c59330TmN, SN8.class, 6);
        A08(10, c59330TmN);
    }
}
