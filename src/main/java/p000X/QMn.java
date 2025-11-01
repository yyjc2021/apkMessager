package p000X;

import java.io.EOFException;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QMn {
    public final C6OJ A00 = AbstractC50863Ofy.A0R(10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6OY A00(InterfaceC56108Rw8 interfaceC56108Rw8, C53284QAl c53284QAl) {
        InterfaceC56108Rw8 interfaceC56108Rw82;
        String strA0V;
        InterfaceC56108Rw8 interfaceC56108Rw83;
        boolean z;
        InterfaceC56108Rw8 interfaceC56108Rw84;
        InterfaceC56108Rw8 interfaceC56108Rw85;
        C6OY c6oy = null;
        int i = 0;
        while (true) {
            try {
                interfaceC56108Rw82 = interfaceC56108Rw8;
                C6OJ c6oj = this.A00;
                interfaceC56108Rw82.Cgq(c6oj.A02, 0, 10);
                c6oj.A0X(0);
                if (c6oj.A0D() != 4801587) {
                    break;
                }
                c6oj.A0Y(3);
                int iA0A = c6oj.A0A();
                int i2 = iA0A + 10;
                if (c6oy == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(c6oj.A02, 0, bArr, 0, 10);
                    interfaceC56108Rw82.Cgq(bArr, 10, iA0A);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    int iA00 = 0;
                    boolean z2 = false;
                    int i3 = 0;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C6OJ c6oj2 = new C6OJ(bArr, i2);
                    if (c6oj2.A05() < 10) {
                        strA0V = "Data too short to be an ID3 tag";
                        interfaceC56108Rw85 = interfaceC56108Rw82;
                    } else {
                        int iA0D = c6oj2.A0D();
                        boolean z3 = false;
                        if (iA0D != 4801587) {
                            strA0V = AbstractC10760Rg.A0Z("Unexpected first three bytes of ID3 tag header: 0x", String.format("%06X", AnonymousClass001.A1Z(iA0D)));
                            interfaceC56108Rw85 = interfaceC56108Rw82;
                        } else {
                            int iA0B = c6oj2.A0B();
                            int iA0B2 = AbstractC50863Ofy.A0B(c6oj2, 1);
                            int iA0A2 = c6oj2.A0A();
                            if (iA0B == 2) {
                                interfaceC56108Rw84 = iA0A2;
                                if ((iA0B2 & 64) != 0) {
                                    strA0V = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
                                    interfaceC56108Rw85 = iA0A2;
                                }
                                interfaceC56108Rw83 = interfaceC56108Rw84;
                                if ((iA0B2 & 128) != 0) {
                                    z3 = true;
                                    interfaceC56108Rw83 = interfaceC56108Rw84;
                                }
                                i3 = iA0B;
                                z2 = z3;
                                iA00 = interfaceC56108Rw83;
                                z = true;
                                interfaceC56108Rw82 = interfaceC56108Rw83;
                                c6oy = null;
                                if (!z) {
                                    int i4 = c6oj2.A01;
                                    int i5 = i3 == 2 ? 6 : 10;
                                    if (z2) {
                                        iA00 = AbstractC54060QnO.A00(c6oj2, iA00);
                                    }
                                    c6oj2.A0W(i4 + iA00);
                                    boolean z4 = false;
                                    if (AbstractC54060QnO.A06(c6oj2, i3, i5, false)) {
                                        while (c6oj2.A05() >= i5) {
                                            AbstractC54207QyL abstractC54207QyLA03 = AbstractC54060QnO.A03(c6oj2, c53284QAl, i3, i5, z4);
                                            if (abstractC54207QyLA03 != null) {
                                                arrayListA0t.add(abstractC54207QyLA03);
                                            }
                                        }
                                        c6oy = new C6OY(arrayListA0t);
                                    } else if (i3 == 4 && AbstractC54060QnO.A06(c6oj2, 4, i5, true)) {
                                        z4 = true;
                                        while (c6oj2.A05() >= i5) {
                                        }
                                        c6oy = new C6OY(arrayListA0t);
                                    } else {
                                        AbstractC50865Og0.A1U("Failed to validate ID3 tag with majorVersion=", i3, "Id3Decoder");
                                    }
                                }
                            } else if (iA0B == 3) {
                                interfaceC56108Rw84 = iA0A2;
                                if ((iA0B2 & 64) != 0) {
                                    int iA06 = c6oj2.A06();
                                    c6oj2.A0Y(iA06);
                                    interfaceC56108Rw84 = iA0A2 - (iA06 + 4);
                                }
                                interfaceC56108Rw83 = interfaceC56108Rw84;
                                if ((iA0B2 & 128) != 0) {
                                }
                                i3 = iA0B;
                                z2 = z3;
                                iA00 = interfaceC56108Rw83;
                                z = true;
                                interfaceC56108Rw82 = interfaceC56108Rw83;
                                c6oy = null;
                                if (!z) {
                                }
                            } else if (iA0B == 4) {
                                int i6 = iA0A2;
                                if ((iA0B2 & 64) != 0) {
                                    int iA0A3 = c6oj2.A0A();
                                    c6oj2.A0Y(iA0A3 - 4);
                                    i6 = iA0A2 - iA0A3;
                                }
                                interfaceC56108Rw83 = i6;
                                if ((iA0B2 & 16) != 0) {
                                    interfaceC56108Rw83 = i6 - 10;
                                }
                                i3 = iA0B;
                                z2 = z3;
                                iA00 = interfaceC56108Rw83;
                                z = true;
                                interfaceC56108Rw82 = interfaceC56108Rw83;
                                c6oy = null;
                                if (!z) {
                                }
                            } else {
                                strA0V = AbstractC10760Rg.A0V("Skipped ID3 tag with unsupported majorVersion=", iA0B);
                                interfaceC56108Rw85 = iA0A2;
                            }
                        }
                    }
                    AbstractC116545dq.A04("Id3Decoder", strA0V);
                    z = false;
                    interfaceC56108Rw82 = interfaceC56108Rw85;
                    c6oy = null;
                    if (!z) {
                    }
                } else {
                    interfaceC56108Rw82.A81(iA0A);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        interfaceC56108Rw82.Cs1();
        interfaceC56108Rw82.A81(i);
        return c6oy;
    }
}
