package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz3 implements HQL {
    public C35807H2x A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C34051G2a A02;

    public Gz3(C34051G2a c34051G2a, long j) {
        this.A02 = c34051G2a;
        this.A01 = j;
    }

    @Override // p000X.HQL
    public boolean BXD() {
        Long l;
        C35807H2x c35807H2x = this.A00;
        if (c35807H2x == null || c35807H2x.sendSucceeded == null || (l = c35807H2x.offlineThreadingId) == null) {
            return false;
        }
        long jLongValue = l.longValue();
        return jLongValue != -1 && jLongValue == this.A01;
    }

    @Override // p000X.HQL
    public /* bridge */ /* synthetic */ Object CjO() {
        int i;
        FZx fZx;
        C34051G2a c34051G2a = this.A02;
        C35807H2x c35807H2x = this.A00;
        boolean zBooleanValue = c35807H2x.sendSucceeded.booleanValue();
        Integer num = c35807H2x.errNo;
        int iIntValue = num != null ? num.intValue() : GFm.A00(C0RG.A00);
        Boolean bool = c35807H2x.isRetryable;
        boolean zBooleanValue2 = bool != null ? bool.booleanValue() : true;
        String str = c35807H2x.errStr;
        String str2 = str != null ? str : "";
        if (zBooleanValue) {
            int iA00 = GFm.A00(C0RG.A00);
            i = 0;
            fZx = new FZx();
            fZx.A03 = true;
            fZx.A00 = iA00;
            fZx.A02 = false;
            fZx.A01 = "";
        } else {
            if (!zBooleanValue2 && AbstractC29281Ij.A0A(str2)) {
                c34051G2a.A00.DBH(new C09D(C09D.A01(C34051G2a.class.getSimpleName(), "Empty errStr for mqtt NO_RETRY error")));
            }
            i = 0;
            fZx = new FZx();
            fZx.A03 = false;
            fZx.A00 = iIntValue;
            fZx.A02 = zBooleanValue2;
            fZx.A01 = str2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        return fZx;
    }

    @Override // p000X.HQL
    public void D2d(byte[] bArr) {
        try {
            C59112li c59112liA08 = AbstractC30253EFc.A08(bArr);
            c59112liA08.A0o();
            Boolean boolA09 = null;
            Long lA0C = null;
            Boolean boolA092 = null;
            Integer numA0B = null;
            String strA0l = null;
            Boolean boolA093 = null;
            String strA0l2 = null;
            while (true) {
                C58942lE c58942lEA0h = c59112liA08.A0h();
                byte b = c58942lEA0h.A00;
                if (b != 0) {
                    switch (c58942lEA0h.A03) {
                        case 1:
                            if (b != 10) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                lA0C = AbstractC30253EFc.A0C(c59112liA08);
                                break;
                            }
                        case 2:
                            if (b != 2) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                boolA092 = AbstractC30253EFc.A09(c59112liA08);
                                break;
                            }
                        case 3:
                            if (b != 8) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                numA0B = AbstractC30253EFc.A0B(c59112liA08);
                                break;
                            }
                        case 4:
                            if (b != 11) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                strA0l = c59112liA08.A0l();
                                break;
                            }
                        case 5:
                            if (b != 2) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                boolA093 = AbstractC30253EFc.A09(c59112liA08);
                                break;
                            }
                        case 6:
                            if (b != 11) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                strA0l2 = c59112liA08.A0l();
                                break;
                            }
                        case 7:
                            if (b != 2) {
                                TIF.A00(c59112liA08, b);
                                break;
                            } else {
                                boolA09 = AbstractC30253EFc.A09(c59112liA08);
                                break;
                            }
                        default:
                            TIF.A00(c59112liA08, b);
                            break;
                    }
                } else {
                    c59112liA08.A0p();
                    C35807H2x c35807H2x = new C35807H2x();
                    c35807H2x.offlineThreadingId = lA0C;
                    c35807H2x.sendSucceeded = boolA092;
                    c35807H2x.errNo = numA0B;
                    c35807H2x.errStr = strA0l;
                    c35807H2x.isRetryable = boolA093;
                    c35807H2x.fbTraceMeta = strA0l2;
                    c35807H2x.isSICheckInMqttFailed = boolA09;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c35807H2x;
                    return;
                }
            }
        } catch (C79233mE unused) {
            this.A02.A00.DBH(new C09D(C09D.A01(C34051G2a.class.getSimpleName(), "Failed to read SendMessageResponse")));
        }
    }
}
