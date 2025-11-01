package p000X;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Otr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51470Otr extends AbstractC158377bj {
    public QS1 A00;
    public final C6OJ A02 = AbstractC50863Ofy.A0Q();
    public final C133336Oj A01 = new C133336Oj();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p000X.AbstractC158377bj
    public C6OY A07(C6L2 c6l2, ByteBuffer byteBuffer) {
        C51486Ou7 c51486Ou7;
        InterfaceC164057lV[] interfaceC164057lVArr;
        C51486Ou7 c51486Ou72;
        long jA00;
        List list;
        QS1 qs1 = this.A00;
        if (qs1 == null || c6l2.A00 != qs1.A01()) {
            QS1 qs12 = new QS1(((C6KI) c6l2).A00);
            this.A00 = qs12;
            qs12.A02(((C6KI) c6l2).A00 - c6l2.A00);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C6OJ c6oj = this.A02;
        c6oj.A0Z(bArrArray, iLimit);
        C133336Oj c133336Oj = this.A01;
        c133336Oj.A03 = bArrArray;
        c133336Oj.A02 = 0;
        c133336Oj.A00 = 0;
        c133336Oj.A01 = iLimit;
        c133336Oj.A07(39);
        long jA03 = (c133336Oj.A03(1) << 32) | c133336Oj.A03(32);
        c133336Oj.A07(20);
        int iA03 = c133336Oj.A03(12);
        int iA032 = c133336Oj.A03(8);
        c6oj.A0Y(14);
        if (iA032 != 0) {
            if (iA032 == 255) {
                long jA0L = c6oj.A0L();
                int i = iA03 - 4;
                byte[] bArr = new byte[i];
                c6oj.A0a(bArr, 0, i);
                C51484Ou5 c51484Ou5 = new C51484Ou5();
                c51484Ou5.A01 = jA03;
                c51484Ou5.A00 = jA0L;
                c51484Ou5.A02 = bArr;
                c51486Ou72 = c51484Ou5;
            } else if (iA032 == 4) {
                int iA0B = c6oj.A0B();
                ArrayList arrayListA0u = AnonymousClass001.A0u(iA0B);
                int iA09 = 0;
                while (iA09 < iA0B) {
                    c6oj.A0L();
                    boolean zA1N = AnonymousClass001.A1N(c6oj.A0B() & 128);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (!zA1N) {
                        int iA0B2 = c6oj.A0B();
                        boolean zA1N2 = AnonymousClass001.A1N(iA0B2 & 64);
                        boolean zA1N3 = AnonymousClass001.A1N(iA0B2 & 32);
                        if (zA1N2) {
                            c6oj.A0L();
                        } else {
                            int iA0B3 = c6oj.A0B();
                            arrayListA0t = AnonymousClass001.A0u(iA0B3);
                            for (int i2 = 0; i2 < iA0B3; i2++) {
                                c6oj.A0B();
                                c6oj.A0L();
                                arrayListA0t.add(new C52330Pkl());
                            }
                        }
                        if (zA1N3) {
                            c6oj.A0B();
                            c6oj.A0L();
                        }
                        c6oj.A0G();
                        c6oj.A0B();
                        c6oj.A0B();
                    }
                    C52358Plw c52358Plw = new C52358Plw();
                    c52358Plw.A00 = Collections.unmodifiableList(arrayListA0t);
                    iA09 = ECK.A09(c52358Plw, arrayListA0u, iA09);
                }
                C51483Ou4 c51483Ou4 = new C51483Ou4();
                c51483Ou4.A00 = Collections.unmodifiableList(arrayListA0u);
                c51486Ou72 = c51483Ou4;
            } else if (iA032 == 5) {
                QS1 qs13 = this.A00;
                c6oj.A0L();
                boolean zA1N4 = AnonymousClass001.A1N(c6oj.A0B() & 128);
                ?? EmptyList = Collections.emptyList();
                if (zA1N4) {
                    jA00 = -9223372036854775807L;
                    list = EmptyList;
                } else {
                    int iA0B4 = c6oj.A0B();
                    boolean zA1N5 = AnonymousClass001.A1N(iA0B4 & 64);
                    boolean zA1N6 = AnonymousClass001.A1N(iA0B4 & 32);
                    boolean zA1N7 = AnonymousClass001.A1N(iA0B4 & 16);
                    if (!zA1N5 || zA1N7) {
                        jA00 = -9223372036854775807L;
                        if (!zA1N5) {
                            int iA0B5 = c6oj.A0B();
                            EmptyList = AnonymousClass001.A0u(iA0B5);
                            for (int i3 = 0; i3 < iA0B5; i3++) {
                                c6oj.A0B();
                                qs13.A03(!zA1N7 ? C51487Ou8.A00(c6oj, jA03) : -9223372036854775807L);
                                EmptyList.add(new C52329Pkk());
                            }
                        }
                    } else {
                        jA00 = C51487Ou8.A00(c6oj, jA03);
                    }
                    if (zA1N6) {
                        c6oj.A0B();
                        c6oj.A0L();
                    }
                    c6oj.A0G();
                    c6oj.A0B();
                    c6oj.A0B();
                    list = EmptyList;
                }
                long jA032 = qs13.A03(jA00);
                C51485Ou6 c51485Ou6 = new C51485Ou6();
                c51485Ou6.A01 = jA00;
                c51485Ou6.A00 = jA032;
                c51485Ou6.A02 = Collections.unmodifiableList(list);
                c51486Ou72 = c51485Ou6;
            } else {
                if (iA032 != 6) {
                    interfaceC164057lVArr = new InterfaceC164057lV[0];
                    return new C6OY(interfaceC164057lVArr);
                }
                QS1 qs14 = this.A00;
                long jA002 = C51487Ou8.A00(c6oj, jA03);
                long jA033 = qs14.A03(jA002);
                C51487Ou8 c51487Ou8 = new C51487Ou8();
                c51487Ou8.A01 = jA002;
                c51487Ou8.A00 = jA033;
                c51486Ou72 = c51487Ou8;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51486Ou7 = c51486Ou72;
        } else {
            c51486Ou7 = new C51486Ou7();
        }
        interfaceC164057lVArr = new InterfaceC164057lV[]{c51486Ou7};
        return new C6OY(interfaceC164057lVArr);
    }
}
