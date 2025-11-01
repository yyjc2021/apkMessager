package p000X;

import androidx.media3.common.util.Util;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RI6 implements InterfaceC55963RtL, InterfaceC55891Rrs {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public C6OJ A0B;
    public ImmutableList A0C;
    public InterfaceC56085Rva A0D;
    public C54203QyH A0E;
    public boolean A0F;
    public boolean A0G;
    public PrA[] A0H;
    public long[][] A0I;
    public final int A0J;
    public final C6OJ A0K;
    public final C6OJ A0L;
    public final C6OJ A0M;
    public final C6OJ A0N;
    public final C53683QWq A0O;
    public final ArrayDeque A0P;
    public final List A0Q;
    public final InterfaceC56086Rvb A0R;

    public RI6(InterfaceC56086Rvb interfaceC56086Rvb, int i) {
        this.A0R = interfaceC56086Rvb;
        this.A0J = i;
        this.A0C = ImmutableList.m410of();
        this.A04 = (i & 4) != 0 ? 3 : 0;
        this.A0O = new C53683QWq();
        this.A0Q = AnonymousClass001.A0t();
        this.A0K = AbstractC50863Ofy.A0R(16);
        this.A0P = AbstractC50863Ofy.A11();
        this.A0M = AbstractC50865Og0.A0P(AbstractC54069Qnd.A01);
        this.A0L = AbstractC50863Ofy.A0R(6);
        this.A0N = AbstractC50863Ofy.A0Q();
        this.A08 = -1;
        this.A0D = InterfaceC56085Rva.A00;
        this.A0H = new PrA[0];
    }

    public static int A00(C6OJ c6oj) {
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385) {
            c6oj.A0Y(8);
            int i = iA06 - 16;
            if (i == 1) {
                return c6oj.A0B();
            }
            if (i == 2) {
                return c6oj.A0G();
            }
            if (i == 3) {
                return c6oj.A0D();
            }
            if (i == 4 && (c6oj.A02[c6oj.A01] & 255 & 128) == 0) {
                return c6oj.A0E();
            }
        }
        AbstractC116545dq.A04("MetadataUtil", AbstractC93724aA.A00(690));
        return -1;
    }

    public static PcN A01(C6OJ c6oj, String str, int i) {
        int iA0A;
        int iA06 = c6oj.A06();
        if (c6oj.A06() != 1684108385 || iA06 < 22 || (iA0A = AbstractC50863Ofy.A0A(c6oj, 10)) <= 0) {
            A03(i, AbstractC93724aA.A00(691));
            return null;
        }
        String strA0V = AbstractC10760Rg.A0V("", iA0A);
        int iA0G = c6oj.A0G();
        if (iA0G > 0) {
            strA0V = AbstractC10760Rg.A0h(strA0V, "/", iA0G);
        }
        return new PcN(str, null, ImmutableList.m411of((Object) strA0V));
    }

    public static PcN A02(C6OJ c6oj, String str, int i) {
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385) {
            c6oj.A0Y(8);
            return new PcN(str, null, ImmutableList.m411of((Object) c6oj.A0O(iA06 - 16)));
        }
        A03(i, "Failed to parse text attribute: ");
        return null;
    }

    public static void A03(int i, String str) {
        AbstractC116545dq.A04("MetadataUtil", AbstractC10760Rg.A0Z(str, QMm.A00(i)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:512:0x0162, code lost:
    
        r12.A0X(r7);
        r7 = r7 + r3;
        r12.A0Y(8);
        r25 = p000X.AnonymousClass001.A0t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x016d, code lost:
    
        r6 = r12.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x016f, code lost:
    
        if (r6 >= r7) goto L848;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0171, code lost:
    
        r6 = r6 + r12.A06();
        r1 = r12.A06();
        r2 = (r1 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0180, code lost:
    
        if (r2 == 169) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0184, code lost:
    
        if (r2 == 253) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0189, code lost:
    
        if (r1 != 1735291493) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x018b, code lost:
    
        r2 = A00(r12) - 1;
        r0 = p000X.T8M.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0193, code lost:
    
        if (r2 < 0) goto L526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0195, code lost:
    
        r1 = p000X.T8M.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x019b, code lost:
    
        if (r2 >= r0.size()) goto L526;
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x019d, code lost:
    
        r0 = p000X.C18N.A0w(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x01a2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x01a3, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x01a4, code lost:
    
        if (r0 == null) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x01a6, code lost:
    
        r0 = new p000X.PcN("TCON", null, com.google.common.collect.ImmutableList.m411of((java.lang.Object) r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x01b3, code lost:
    
        p000X.AbstractC116545dq.A04("MetadataUtil", p000X.AbstractC93724aA.A00(692));
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x01c3, code lost:
    
        if (r1 != 1684632427) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x01c5, code lost:
    
        r1 = A01(r12, "TPOS", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x01d0, code lost:
    
        if (r1 != 1953655662) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x01d2, code lost:
    
        r1 = A01(r12, "TRCK", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x01dd, code lost:
    
        if (r1 != 1953329263) goto L543;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x01df, code lost:
    
        r3 = A00(r12);
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x01e6, code lost:
    
        if (r3 < 0) goto L542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x01e8, code lost:
    
        r3 = new p000X.PcN("TBPM", null, com.google.common.collect.ImmutableList.m411of((java.lang.Object) java.lang.Integer.toString(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x01f7, code lost:
    
        A03(1953329263, "Failed to parse uint8 attribute: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0201, code lost:
    
        if (r1 != 1668311404) goto L549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0203, code lost:
    
        r3 = java.lang.Math.min(1, A00(r12));
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x020e, code lost:
    
        if (r3 < 0) goto L548;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0210, code lost:
    
        r3 = new p000X.PcN("TCMP", null, com.google.common.collect.ImmutableList.m411of((java.lang.Object) java.lang.Integer.toString(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x021f, code lost:
    
        A03(1668311404, "Failed to parse uint8 attribute: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0229, code lost:
    
        if (r1 != 1668249202) goto L563;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x022b, code lost:
    
        r14 = r12.A06();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0239, code lost:
    
        if (r12.A06() != 1684108385) goto L561;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x023b, code lost:
    
        r1 = r12.A06() & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0245, code lost:
    
        if (r1 != 13) goto L557;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x0247, code lost:
    
        r13 = "image/jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x0249, code lost:
    
        r12.A0Y(4);
        r2 = r14 - 16;
        r1 = new byte[r2];
        r12.A0a(r1, 0, r2);
        r0 = new p000X.PcK("APIC");
        r0.A02 = r13;
        r0.A01 = null;
        r0.A00 = 3;
        r0.A03 = r1;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x026b, code lost:
    
        if (r1 != 14) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x026d, code lost:
    
        r13 = "image/png";
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x0270, code lost:
    
        r0 = p000X.AbstractC10760Rg.A0V(p000X.AbstractC93724aA.A00(893), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x027b, code lost:
    
        r0 = p000X.AbstractC93724aA.A00(689);
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x0281, code lost:
    
        p000X.AbstractC116545dq.A04("MetadataUtil", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x0289, code lost:
    
        if (r1 != 1631670868) goto L566;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x028b, code lost:
    
        r1 = A02(r12, "TPE2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x0296, code lost:
    
        if (r1 != 1936682605) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x0298, code lost:
    
        r1 = A02(r12, "TSOT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x02a3, code lost:
    
        if (r1 != 1936679276) goto L572;
     */
    /* JADX WARN: Code restructure failed: missing block: B:571:0x02a5, code lost:
    
        r1 = A02(r12, "TSOA", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x02b0, code lost:
    
        if (r1 != 1936679282) goto L575;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x02b2, code lost:
    
        r1 = A02(r12, "TSOP", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x02bd, code lost:
    
        if (r1 != 1936679265) goto L578;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x02bf, code lost:
    
        r1 = A02(r12, "TSO2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x02ca, code lost:
    
        if (r1 != 1936679791) goto L581;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x02cc, code lost:
    
        r1 = A02(r12, "TSOC", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x02d7, code lost:
    
        if (r1 != 1920233063) goto L587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x02d9, code lost:
    
        r1 = p000X.AbstractC93724aA.A00(724);
        r3 = A00(r12);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x02e4, code lost:
    
        if (r3 < 0) goto L586;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x02e6, code lost:
    
        r3 = new p000X.PcM("und", r1, java.lang.Integer.toString(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x02f4, code lost:
    
        A03(1920233063, "Failed to parse uint8 attribute: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x02fe, code lost:
    
        if (r1 != 1885823344) goto L593;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0300, code lost:
    
        r1 = p000X.AbstractC93724aA.A00(725);
        r3 = java.lang.Math.min(1, A00(r12));
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x030f, code lost:
    
        if (r3 < 0) goto L592;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0311, code lost:
    
        r3 = new p000X.PcM("und", r1, java.lang.Integer.toString(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x031f, code lost:
    
        A03(1885823344, "Failed to parse uint8 attribute: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0329, code lost:
    
        if (r1 != 1936683886) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x032b, code lost:
    
        r1 = A02(r12, "TVSHOWSORT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0336, code lost:
    
        if (r1 != 1953919848) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0338, code lost:
    
        r1 = A02(r12, "TVSHOW", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x0343, code lost:
    
        if (r1 != 757935405) goto L849;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x0345, code lost:
    
        r3 = 0;
        r3 = 0;
        r3 = 0;
        r15 = null;
        r13 = null;
        r2 = -1;
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x034c, code lost:
    
        r0 = r12.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x0350, code lost:
    
        if (r0 >= r6) goto L884;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0352, code lost:
    
        r22 = r12.A06();
        r0 = r12.A06();
        r12.A0Y(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x0360, code lost:
    
        if (r0 != 1835360622) goto L885;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0362, code lost:
    
        r15 = r12.A0O(r22 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x036c, code lost:
    
        if (r0 != 1851878757) goto L886;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x036e, code lost:
    
        r13 = r12.A0O(r22 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x0378, code lost:
    
        if (r0 != 1684108385) goto L613;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x037a, code lost:
    
        r2 = r0;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x037e, code lost:
    
        r12.A0Y(r22 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0384, code lost:
    
        if (r15 == null) goto L619;
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x0386, code lost:
    
        if (r13 == null) goto L619;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x038a, code lost:
    
        if (r2 == (-1)) goto L619;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x038c, code lost:
    
        r12.A0X(r2);
        r12.A0Y(16);
        r1 = r12.A0O(r1 - 16);
        r3 = new p000X.PcJ("----");
        r3.A01 = r15;
        r3.A00 = r13;
        r3.A02 = r1;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x03a8, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x03ab, code lost:
    
        r2 = 16777215 & r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x03b2, code lost:
    
        if (r2 != 6516084) goto L626;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x03b4, code lost:
    
        r3 = r12.A06();
     */
    /* JADX WARN: Code restructure failed: missing block: B:623:0x03bf, code lost:
    
        if (r12.A06() != 1684108385) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x03c1, code lost:
    
        r12.A0Y(8);
        r2 = r12.A0O(r3 - 16);
        r1 = new p000X.PcM("und", r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x03d4, code lost:
    
        A03(r1, p000X.AbstractC93724aA.A00(688));
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x03e3, code lost:
    
        if (r2 == 7233901) goto L874;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x03e8, code lost:
    
        if (r2 == 7631467) goto L875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:631:0x03ed, code lost:
    
        if (r2 == 6516589) goto L876;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x03f2, code lost:
    
        if (r2 == 7828084) goto L877;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x03f7, code lost:
    
        if (r2 != 6578553) goto L637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:636:0x03f9, code lost:
    
        r1 = A02(r12, "TDRC", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x0403, code lost:
    
        if (r2 != 4280916) goto L640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:639:0x0405, code lost:
    
        r1 = A02(r12, "TPE1", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:641:0x040f, code lost:
    
        if (r2 != 7630703) goto L643;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0411, code lost:
    
        r1 = A02(r12, "TSSE", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x041b, code lost:
    
        if (r2 != 6384738) goto L646;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x041d, code lost:
    
        r1 = A02(r12, "TALB", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x0427, code lost:
    
        if (r2 != 7108978) goto L649;
     */
    /* JADX WARN: Code restructure failed: missing block: B:648:0x0429, code lost:
    
        r1 = A02(r12, "USLT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x0433, code lost:
    
        if (r2 != 6776174) goto L652;
     */
    /* JADX WARN: Code restructure failed: missing block: B:651:0x0435, code lost:
    
        r1 = A02(r12, "TCON", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:0x043f, code lost:
    
        if (r2 != 6779504) goto L850;
     */
    /* JADX WARN: Code restructure failed: missing block: B:654:0x0441, code lost:
    
        r1 = A02(r12, "TIT1", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:655:0x0448, code lost:
    
        p000X.AbstractC116545dq.A01(p000X.AbstractC10760Rg.A0Z(p000X.AbstractC93724aA.A00(845), p000X.QMm.A00(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x0459, code lost:
    
        r12.A0X(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x045e, code lost:
    
        r1 = A02(r12, "TCOM", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x0465, code lost:
    
        r1 = A02(r12, "TIT2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:659:0x046c, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x046d, code lost:
    
        r12.A0X(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:661:0x0470, code lost:
    
        if (r1 == null) goto L882;
     */
    /* JADX WARN: Code restructure failed: missing block: B:662:0x0472, code lost:
    
        r25.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:664:0x047d, code lost:
    
        if (r25.isEmpty() != false) goto L837;
     */
    /* JADX WARN: Code restructure failed: missing block: B:665:0x047f, code lost:
    
        r1 = new p000X.C6OY(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:807:0x079e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:808:0x079f, code lost:
    
        r12.A0X(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:809:0x07a2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:836:0x04e9, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:716:0x057d  */
    /* JADX WARN: Type inference failed for: r0v206, types: [X.PcK, X.QyL] */
    /* JADX WARN: Type inference failed for: r3v17, types: [X.PcN] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20, types: [X.PcN] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23, types: [X.PcM] */
    /* JADX WARN: Type inference failed for: r3v25, types: [X.PcM] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [X.PcJ, X.QyL] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(long j) throws NumberFormatException {
        C6OY c6oy;
        C6OY c6oy2;
        int i;
        int i2;
        boolean z;
        C6OY c6oy3;
        int iA0C;
        while (true) {
            ArrayDeque arrayDeque = this.A0P;
            if (arrayDeque.isEmpty() || ((Pbf) arrayDeque.peek()).A00 != j) {
                break;
            }
            Pbf pbf = (Pbf) arrayDeque.pop();
            if (((QMm) pbf).A00 == 1836019574) {
                Pbf pbfA00 = pbf.A00(1835365473);
                if (pbfA00 != null) {
                    byte[] bArr = AbstractC54027QmX.A00;
                    Pbe pbeA01 = pbfA00.A01(1751411826);
                    Pbe pbeA012 = pbfA00.A01(1801812339);
                    Pbe pbeA013 = pbfA00.A01(1768715124);
                    c6oy = null;
                    if (pbeA01 != null && pbeA012 != null && pbeA013 != null && AbstractC50865Og0.A0C(pbeA01.A00, 16) == 1835299937) {
                        C6OJ c6oj = pbeA012.A00;
                        int iA0C2 = AbstractC50865Og0.A0C(c6oj, 12);
                        String[] strArr = new String[iA0C2];
                        for (int i3 = 0; i3 < iA0C2; i3++) {
                            int iA06 = c6oj.A06();
                            c6oj.A0Y(4);
                            strArr[i3] = c6oj.A0Q(StandardCharsets.UTF_8, iA06 - 8);
                        }
                        C6OJ c6oj2 = pbeA013.A00;
                        c6oj2.A0X(8);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        while (c6oj2.A05() > 8) {
                            int i4 = c6oj2.A01;
                            int iA062 = c6oj2.A06();
                            int iA063 = c6oj2.A06() - 1;
                            if (iA063 < 0 || iA063 >= iA0C2) {
                                AbstractC116545dq.A04("BoxParsers", AbstractC10760Rg.A0V(AbstractC93724aA.A00(844), iA063));
                            } else {
                                String str = strArr[iA063];
                                int i5 = i4 + iA062;
                                while (true) {
                                    int i6 = c6oj2.A01;
                                    if (i6 < i5) {
                                        int iA064 = c6oj2.A06();
                                        if (c6oj2.A06() == 1684108385) {
                                            arrayListA0t.add(new C54208QyM(str, AbstractC50866Og1.A1Z(c6oj2, iA064 - 16), c6oj2.A06(), c6oj2.A06()));
                                            break;
                                        }
                                        c6oj2.A0X(i6 + iA064);
                                    }
                                }
                            }
                            int i7 = i4 + iA062;
                        }
                        if (!arrayListA0t.isEmpty()) {
                            c6oy = new C6OY(arrayListA0t);
                        }
                    }
                } else {
                    c6oy = null;
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                boolean zA1P = AnonymousClass001.A1P(this.A02, 1);
                QYW qyw = new QYW();
                Pbe pbeA014 = pbf.A01(1969517665);
                if (pbeA014 != null) {
                    byte[] bArr2 = AbstractC54027QmX.A00;
                    C6OJ c6oj3 = pbeA014.A00;
                    c6oj3.A0X(8);
                    c6oy2 = new C6OY(new InterfaceC164057lV[0]);
                    while (c6oj3.A05() >= 8) {
                        int i8 = c6oj3.A01;
                        int iA065 = c6oj3.A06();
                        int iA066 = c6oj3.A06();
                        if (iA066 == 1835365473) {
                            c6oj3.A0X(i8);
                            int i9 = i8 + iA065;
                            c6oj3.A0Y(8);
                            int i10 = c6oj3.A01;
                            if (AbstractC50865Og0.A0B(c6oj3, 4) != 1751411826) {
                                i10 += 4;
                            }
                            while (true) {
                                c6oj3.A0X(i10);
                                int i11 = c6oj3.A01;
                                if (i11 < i9) {
                                    int iA067 = c6oj3.A06();
                                    if (c6oj3.A06() == 1768715124) {
                                        break;
                                    } else {
                                        i10 = i11 + iA067;
                                    }
                                }
                            }
                        } else if (iA066 == 1936553057) {
                            c6oj3.A0X(i8);
                            int i12 = i8 + iA065;
                            c6oj3.A0Y(12);
                            while (true) {
                                int i13 = c6oj3.A01;
                                if (i13 < i12) {
                                    int iA068 = c6oj3.A06();
                                    if (c6oj3.A06() != 1935766900) {
                                        c6oj3.A0X(i13 + iA068);
                                    } else if (iA068 >= 16) {
                                        c6oj3.A0Y(4);
                                        int i14 = -1;
                                        int i15 = 0;
                                        int i16 = 0;
                                        do {
                                            int iA0B = c6oj3.A0B();
                                            int iA0B2 = c6oj3.A0B();
                                            if (iA0B == 0) {
                                                i14 = iA0B2;
                                            } else if (iA0B == 1) {
                                                i16 = iA0B2;
                                            }
                                            i15++;
                                        } while (i15 < 2);
                                        if (i14 == 12) {
                                            iA0C = 240;
                                        } else if (i14 == 13) {
                                            iA0C = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
                                        } else if (i14 == 21 && c6oj3.A05() >= 8 && c6oj3.A01 + 8 <= i12) {
                                            int iA069 = c6oj3.A06();
                                            int iA0610 = c6oj3.A06();
                                            if (iA069 >= 12 && iA0610 == 1936877170) {
                                                iA0C = c6oj3.A0C();
                                            }
                                        }
                                        float f = iA0C;
                                        C54198QyC c54198QyC = new C54198QyC();
                                        c54198QyC.A00 = f;
                                        c54198QyC.A01 = i16;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c6oy3 = new C6OY(c54198QyC);
                                    }
                                }
                            }
                        } else if (iA066 == -1451722374) {
                            short sA0T = c6oj3.A0T();
                            c6oj3.A0Y(2);
                            String strA0Q = c6oj3.A0Q(StandardCharsets.UTF_8, sA0T);
                            int iMax = Math.max(strA0Q.lastIndexOf(43), strA0Q.lastIndexOf(45));
                            try {
                                float f2 = Float.parseFloat(strA0Q.substring(0, iMax));
                                float f3 = Float.parseFloat(strA0Q.substring(iMax, AbstractC44810L6p.A03(strA0Q, 1)));
                                C54197QyB c54197QyB = new C54197QyB();
                                if (f2 < -90.0f || f2 > 90.0f || f3 < -180.0f) {
                                    z = false;
                                    AbstractC116205dI.A07(z, AbstractC93724aA.A00(743));
                                    c54197QyB.A00 = f2;
                                    c54197QyB.A01 = f3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c6oy3 = new C6OY(c54197QyB);
                                    c6oy2 = c6oy2.A00(c6oy3.A01);
                                } else {
                                    z = true;
                                    if (f3 > 180.0f) {
                                    }
                                    AbstractC116205dI.A07(z, AbstractC93724aA.A00(743));
                                    c54197QyB.A00 = f2;
                                    c54197QyB.A01 = f3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c6oy3 = new C6OY(c54197QyB);
                                    c6oy2 = c6oy2.A00(c6oy3.A01);
                                }
                            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            }
                        }
                        int i17 = i8 + iA065;
                    }
                    qyw.A00(c6oy2);
                } else {
                    c6oy2 = null;
                }
                Pbe pbeA015 = pbf.A01(1836476516);
                AbstractC116205dI.A01(pbeA015);
                C6OY c6oy4 = new C6OY(AbstractC54027QmX.A01(pbeA015.A00));
                int i18 = this.A0J;
                ArrayList arrayListA03 = AbstractC54027QmX.A03(null, new C51154Ol6(9), pbf, qyw, -9223372036854775807L, zA1P);
                String strA00 = AbstractC53285QAm.A00(arrayListA03);
                int size = -1;
                int i19 = 0;
                long jMax = -9223372036854775807L;
                for (int i20 = 0; i20 < arrayListA03.size(); i20++) {
                    QOX qox = (QOX) arrayListA03.get(i20);
                    if (qox.A01 != 0) {
                        C52798PtY c52798PtY = qox.A03;
                        int i21 = i19 + 1;
                        InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A0D.DFQ(i19, c52798PtY.A03);
                        PrA prA = new PrA();
                        prA.A03 = c52798PtY;
                        prA.A04 = qox;
                        prA.A01 = interfaceC56102RvsDFQ;
                        prA.A02 = "audio/true-hd".equals(c52798PtY.A08.A0b) ? new QRA() : null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        long j2 = c52798PtY.A04;
                        if (j2 == -9223372036854775807L) {
                            j2 = qox.A02;
                        }
                        jMax = Math.max(jMax, j2);
                        C132756Mc c132756Mc = c52798PtY.A08;
                        boolean zEquals = "audio/true-hd".equals(c132756Mc.A0b);
                        int i22 = qox.A00;
                        int i23 = i22 + 30;
                        if (zEquals) {
                            i23 = i22 * 16;
                        }
                        C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756Mc);
                        c133136NoA0N.A0C = i23;
                        int i24 = c52798PtY.A03;
                        if (i24 == 2) {
                            int i25 = c52798PtY.A08.A0J;
                            if ((i18 & 8) != 0) {
                                i25 |= size == -1 ? 1 : 2;
                            }
                            c133136NoA0N.A0H = i25;
                        }
                        if (i24 == 1 && (i = qyw.A00) != -1 && (i2 = qyw.A01) != -1) {
                            c133136NoA0N.A09 = i;
                            c133136NoA0N.A0A = i2;
                        }
                        C6OY c6oyA00 = c52798PtY.A08.A0U;
                        List list = this.A0Q;
                        C6OY[] c6oyArr = {list.isEmpty() ? null : new C6OY(list), c6oy2, c6oy4};
                        int i26 = 0;
                        if (c6oyA00 == null) {
                            c6oyA00 = new C6OY(new InterfaceC164057lV[0]);
                        }
                        if (c6oy != null) {
                            int i27 = 0;
                            while (true) {
                                InterfaceC164057lV[] interfaceC164057lVArr = c6oy.A01;
                                if (i27 >= interfaceC164057lVArr.length) {
                                    break;
                                }
                                InterfaceC164057lV interfaceC164057lV = interfaceC164057lVArr[i27];
                                if (interfaceC164057lV instanceof C54208QyM) {
                                    C54208QyM c54208QyM = (C54208QyM) interfaceC164057lV;
                                    if (!c54208QyM.A02.equals(AbstractC93724aA.A00(314)) || i24 == 2) {
                                        c6oyA00 = c6oyA00.A00(c54208QyM);
                                    }
                                }
                                i27++;
                            }
                        }
                        do {
                            C6OY c6oy5 = c6oyArr[i26];
                            if (c6oy5 != null) {
                                c6oyA00 = c6oyA00.A00(c6oy5.A01);
                            }
                            i26++;
                        } while (i26 < 3);
                        if (c6oyA00.A01.length > 0) {
                            c133136NoA0N.A0S = c6oyA00;
                        }
                        c133136NoA0N.A01(strA00);
                        InterfaceC56102Rvs.A00(c133136NoA0N, interfaceC56102RvsDFQ);
                        if (c52798PtY.A03 == 2 && size == -1) {
                            size = arrayListA0t2.size();
                        }
                        arrayListA0t2.add(prA);
                        i19 = i21;
                    }
                }
                this.A03 = size;
                this.A0A = jMax;
                PrA[] prAArr = (PrA[]) arrayListA0t2.toArray(new PrA[0]);
                this.A0H = prAArr;
                int length = prAArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i28 = 0; i28 < length; i28++) {
                    jArr[i28] = new long[prAArr[i28].A04.A01];
                    jArr2[i28] = prAArr[i28].A04.A07[0];
                }
                long j3 = 0;
                int i29 = 0;
                while (i29 < length) {
                    long j4 = Long.MAX_VALUE;
                    int i30 = -1;
                    for (int i31 = 0; i31 < length; i31++) {
                        if (!zArr[i31]) {
                            long j5 = jArr2[i31];
                            if (j5 <= j4) {
                                i30 = i31;
                                j4 = j5;
                            }
                        }
                    }
                    int i32 = iArr[i30];
                    long[] jArr3 = jArr[i30];
                    jArr3[i32] = j3;
                    QOX qox2 = prAArr[i30].A04;
                    j3 += qox2.A05[i32];
                    int i33 = i32 + 1;
                    iArr[i30] = i33;
                    if (i33 < jArr3.length) {
                        jArr2[i30] = qox2.A07[i33];
                    } else {
                        zArr[i30] = true;
                        i29++;
                    }
                }
                this.A0I = jArr;
                this.A0D.ARX();
                this.A0D.CuW(this);
                arrayDeque.clear();
                this.A04 = 2;
            } else if (!arrayDeque.isEmpty()) {
                ((Pbf) arrayDeque.peek()).A01.add(pbf);
            }
        }
        if (this.A04 != 2) {
            this.A04 = 0;
            this.A00 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0035, code lost:
    
        if (r8 == (-1)) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53740Qa6 A05(int i, long j) {
        C53745QaB c53745QaB;
        long jMin;
        long j2;
        long jMin2;
        long j3;
        int iA00;
        PrA[] prAArr = this.A0H;
        if (prAArr.length == 0) {
            c53745QaB = C53745QaB.A02;
        } else {
            int i2 = i != -1 ? i : this.A03;
            if (i2 != -1) {
                QOX qox = prAArr[i2].A04;
                int iA07 = Util.A07(qox.A07, j, false);
                while (true) {
                    if (iA07 >= 0) {
                        if ((qox.A04[iA07] & 1) != 0) {
                            break;
                        }
                        iA07--;
                    } else {
                        iA07 = qox.A00(j);
                    }
                }
                long[] jArr = qox.A07;
                j2 = jArr[iA07];
                long[] jArr2 = qox.A06;
                jMin = jArr2[iA07];
                if (j2 < j && iA07 < qox.A01 - 1 && (iA00 = qox.A00(j)) != -1 && iA00 != iA07) {
                    j3 = jArr[iA00];
                    jMin2 = jArr2[iA00];
                }
                if (i == -1) {
                    int i3 = 0;
                    while (true) {
                        PrA[] prAArr2 = this.A0H;
                        if (i3 >= prAArr2.length) {
                            break;
                        }
                        if (i3 != this.A03) {
                            QOX qox2 = prAArr2[i3].A04;
                            int iA072 = Util.A07(qox2.A07, j2, false);
                            while (true) {
                                if (iA072 >= 0) {
                                    if ((qox2.A04[iA072] & 1) != 0) {
                                        break;
                                    }
                                    iA072--;
                                } else {
                                    iA072 = qox2.A00(j2);
                                    if (iA072 != -1) {
                                        break;
                                    }
                                }
                            }
                            jMin = Math.min(qox2.A06[iA072], jMin);
                            if (j3 != -9223372036854775807L) {
                                int iA073 = Util.A07(qox2.A07, j3, false);
                                while (true) {
                                    if (iA073 >= 0) {
                                        if ((qox2.A04[iA073] & 1) != 0) {
                                            break;
                                        }
                                        iA073--;
                                    } else {
                                        iA073 = qox2.A00(j3);
                                        if (iA073 == -1) {
                                        }
                                    }
                                }
                                jMin2 = Math.min(qox2.A06[iA073], jMin2);
                            }
                        }
                        i3++;
                    }
                }
                c53745QaB = new C53745QaB(j2, jMin);
                if (j3 != -9223372036854775807L) {
                    return C53740Qa6.A00(c53745QaB, j3, jMin2);
                }
            } else {
                jMin = Long.MAX_VALUE;
                j2 = j;
            }
            jMin2 = -1;
            j3 = -9223372036854775807L;
            if (i == -1) {
            }
            c53745QaB = new C53745QaB(j2, jMin);
            if (j3 != -9223372036854775807L) {
            }
        }
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        return A05(-1, j);
    }

    @Override // p000X.InterfaceC55963RtL
    public /* bridge */ /* synthetic */ List BEZ() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        if ((this.A0J & 16) == 0) {
            interfaceC56085Rva = new RIE(interfaceC56085Rva, this.A0R);
        }
        this.A0D = interfaceC56085Rva;
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:428:0x0066, code lost:
    
        r0 = "Invalid SEF name";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:448:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x01bb A[PHI: r1
      0x01bb: PHI (r1v8 boolean) = (r1v10 boolean), (r1v12 boolean) binds: [B:494:0x01b9, B:492:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x06a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:806:0x01c9 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws C152217Ae, NumberFormatException {
        int i;
        int i2;
        int iA00;
        String str;
        boolean z;
        char c;
        boolean z2;
        boolean z3;
        int i3;
        long jB6d;
        Pbf pbf;
        long j;
        long j2;
        C6OJ c6ojA0R;
        while (true) {
            int i4 = this.A04;
            if (i4 == 0) {
                if (this.A00 == 0) {
                    C6OJ c6oj = this.A0K;
                    if (!interfaceC56108Rw8.Ckv(c6oj.A02, 0, 8, true)) {
                        if (this.A02 != 2 || (this.A0J & 2) == 0) {
                            return -1;
                        }
                        InterfaceC56102Rvs interfaceC56102RvsDFQ = this.A0D.DFQ(0, 4);
                        C54203QyH c54203QyH = this.A0E;
                        C6OY c6oy = c54203QyH == null ? null : new C6OY(c54203QyH);
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A0S = c6oy;
                        InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
                        this.A0D.ARX();
                        RIS.A00(this.A0D);
                        return -1;
                    }
                    this.A00 = 8;
                    c6oj.A0X(0);
                    this.A09 = c6oj.A0L();
                    this.A01 = c6oj.A06();
                }
                long j3 = this.A09;
                if (j3 == 1) {
                    C6OJ c6oj2 = this.A0K;
                    interfaceC56108Rw8.readFully(c6oj2.A02, 8, 8);
                    this.A00 += 8;
                    jB6d = c6oj2.A0M();
                } else {
                    if (j3 == 0) {
                        long length = interfaceC56108Rw8.getLength();
                        if (length == -1 && (pbf = (Pbf) this.A0P.peek()) != null) {
                            length = pbf.A00;
                        }
                        if (length != -1) {
                            jB6d = (length - interfaceC56108Rw8.B6d()) + this.A00;
                        }
                    }
                    j = this.A09;
                    int i5 = this.A00;
                    j2 = i5;
                    if (j >= j2) {
                        throw C152217Ae.A01("Atom size less than header length (unsupported).");
                    }
                    int i6 = this.A01;
                    if (i6 == 1836019574 || i6 == 1953653099 || i6 == 1835297121 || i6 == 1835626086 || i6 == 1937007212 || i6 == 1701082227 || i6 == 1835365473 || i6 == 1635284069) {
                        long jB6d2 = (interfaceC56108Rw8.B6d() + j) - j2;
                        if (j != j2 && i6 == 1835365473) {
                            C6OJ c6oj3 = this.A0N;
                            InterfaceC56108Rw8.A02(c6oj3, interfaceC56108Rw8, 8, 0);
                            byte[] bArr = AbstractC54027QmX.A00;
                            int i7 = c6oj3.A01;
                            if (AbstractC50865Og0.A0B(c6oj3, 4) != 1751411826) {
                                i7 += 4;
                            }
                            c6oj3.A0X(i7);
                            interfaceC56108Rw8.DB5(c6oj3.A01);
                            interfaceC56108Rw8.Cs1();
                        }
                        this.A0P.push(new Pbf(this.A01, jB6d2));
                        if (this.A09 == this.A00) {
                            A04(jB6d2);
                        } else {
                            this.A04 = 0;
                            this.A00 = 0;
                        }
                    } else {
                        if (i6 == 1835296868 || i6 == 1836476516 || i6 == 1751411826 || i6 == 1937011556 || i6 == 1937011827 || i6 == 1937011571 || i6 == 1668576371 || i6 == 1701606260 || i6 == 1937011555 || i6 == 1937011578 || i6 == 1937013298 || i6 == 1937007471 || i6 == 1668232756 || i6 == 1953196132 || i6 == 1718909296 || i6 == 1969517665 || i6 == 1801812339 || i6 == 1768715124) {
                            AbstractC116205dI.A06(AnonymousClass001.A1P(i5, 8));
                            AbstractC116205dI.A06(ECH.A1Z((j > 2147483647L ? 1 : (j == 2147483647L ? 0 : -1))));
                            c6ojA0R = AbstractC50863Ofy.A0R((int) j);
                            System.arraycopy(this.A0K.A02, 0, c6ojA0R.A02, 0, 8);
                        } else {
                            long jB6d3 = interfaceC56108Rw8.B6d() - j2;
                            if (i6 == 1836086884) {
                                C54203QyH c54203QyH2 = new C54203QyH();
                                c54203QyH2.A02 = 0L;
                                c54203QyH2.A01 = jB6d3;
                                c54203QyH2.A00 = -9223372036854775807L;
                                c54203QyH2.A04 = jB6d3 + j2;
                                c54203QyH2.A03 = j - j2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0E = c54203QyH2;
                            }
                            c6ojA0R = null;
                        }
                        this.A0B = c6ojA0R;
                        this.A04 = 1;
                    }
                }
                this.A09 = jB6d;
                j = this.A09;
                int i52 = this.A00;
                j2 = i52;
                if (j >= j2) {
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        C53683QWq c53683QWq = this.A0O;
                        List list = this.A0Q;
                        int i8 = c53683QWq.A00;
                        long jB6d4 = 0;
                        if (i8 != 0) {
                            if (i8 == 1) {
                                C6OJ c6ojA0R2 = AbstractC50863Ofy.A0R(8);
                                interfaceC56108Rw8.readFully(c6ojA0R2.A02, 0, 8);
                                c53683QWq.A01 = c6ojA0R2.A07() + 8;
                                if (c6ojA0R2.A06() == 1397048916) {
                                    jB6d4 = interfaceC56108Rw8.B6d() - (r4 - 12);
                                    c53417QGi.A00 = jB6d4;
                                    c53683QWq.A00 = 2;
                                }
                                c53417QGi.A00 = 0L;
                                this.A04 = 0;
                                this.A00 = 0;
                            } else if (i8 != 2) {
                                long jB6d5 = interfaceC56108Rw8.B6d();
                                int length2 = (int) ((interfaceC56108Rw8.getLength() - jB6d5) - c53683QWq.A01);
                                C6OJ c6ojA0R3 = AbstractC50863Ofy.A0R(length2);
                                int i9 = 0;
                                interfaceC56108Rw8.readFully(c6ojA0R3.A02, 0, length2);
                                while (true) {
                                    List list2 = c53683QWq.A02;
                                    if (i9 < list2.size()) {
                                        C52504PoW c52504PoW = (C52504PoW) list2.get(i9);
                                        c6ojA0R3.A0X((int) (c52504PoW.A01 - jB6d5));
                                        c6ojA0R3.A0Y(4);
                                        int iA07 = c6ojA0R3.A07();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String strA0Q = c6ojA0R3.A0Q(charset, iA07);
                                        switch (strA0Q.hashCode()) {
                                            case -1711564334:
                                                if (!strA0Q.equals("SlowMotion_Data")) {
                                                    break;
                                                } else {
                                                    c = '\u0890';
                                                    int i10 = c52504PoW.A00 - (iA07 + 8);
                                                    if (c == '\u0890') {
                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                        List listSplitToList = C53683QWq.A03.splitToList(c6ojA0R3.A0Q(charset, i10));
                                                        for (int i11 = 0; i11 < listSplitToList.size(); i11++) {
                                                            List listSplitToList2 = C53683QWq.A04.splitToList(AbstractC50863Ofy.A0d(listSplitToList, i11));
                                                            if (listSplitToList2.size() != 3) {
                                                                throw C152217Ae.A00(null);
                                                            }
                                                            try {
                                                                long j4 = Long.parseLong(C18N.A0w(listSplitToList2, 0));
                                                                long j5 = Long.parseLong(C18N.A0w(listSplitToList2, 1));
                                                                int i12 = 1 << (Integer.parseInt(C18N.A0w(listSplitToList2, 2)) - 1);
                                                                C52860Pug c52860Pug = new C52860Pug();
                                                                AbstractC116205dI.A05(AbstractC93754aD.A1S((j4 > j5 ? 1 : (j4 == j5 ? 0 : -1))));
                                                                c52860Pug.A02 = j4;
                                                                c52860Pug.A01 = j5;
                                                                c52860Pug.A00 = i12;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                arrayListA0t.add(c52860Pug);
                                                            } catch (NumberFormatException e) {
                                                                throw new C152217Ae(null, e, 1, true);
                                                            }
                                                        }
                                                        Qy9 qy9 = new Qy9();
                                                        qy9.A00 = arrayListA0t;
                                                        if (arrayListA0t.isEmpty()) {
                                                            z2 = false;
                                                            AbstractC116205dI.A05(!z2);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            list.add(qy9);
                                                        } else {
                                                            long j6 = ((C52860Pug) arrayListA0t.get(0)).A01;
                                                            for (int i13 = 1; i13 < arrayListA0t.size(); i13++) {
                                                                if (((C52860Pug) arrayListA0t.get(i13)).A02 < j6) {
                                                                    z2 = true;
                                                                    AbstractC116205dI.A05(!z2);
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    list.add(qy9);
                                                                } else {
                                                                    j6 = ((C52860Pug) arrayListA0t.get(i13)).A01;
                                                                }
                                                            }
                                                            z2 = false;
                                                            AbstractC116205dI.A05(!z2);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            list.add(qy9);
                                                        }
                                                    } else if (c != '\u0b00' && c != '\u0b01' && c != '\u0b03' && c != '\u0b04') {
                                                        throw AbstractC50863Ofy.A0g();
                                                    }
                                                    i9++;
                                                }
                                                break;
                                            case -1332107749:
                                                if (!strA0Q.equals("Super_SlowMotion_Edit_Data")) {
                                                    break;
                                                } else {
                                                    c = '\u0b03';
                                                    int i102 = c52504PoW.A00 - (iA07 + 8);
                                                    if (c == '\u0890') {
                                                    }
                                                    i9++;
                                                }
                                                break;
                                            case -1251387154:
                                                if (!strA0Q.equals("Super_SlowMotion_Data")) {
                                                    break;
                                                } else {
                                                    c = '\u0b00';
                                                    int i1022 = c52504PoW.A00 - (iA07 + 8);
                                                    if (c == '\u0890') {
                                                    }
                                                    i9++;
                                                }
                                                break;
                                            case -830665521:
                                                if (!strA0Q.equals("Super_SlowMotion_Deflickering_On")) {
                                                    break;
                                                } else {
                                                    c = '\u0b04';
                                                    int i10222 = c52504PoW.A00 - (iA07 + 8);
                                                    if (c == '\u0890') {
                                                    }
                                                    i9++;
                                                }
                                                break;
                                            case 1760745220:
                                                if (!strA0Q.equals("Super_SlowMotion_BGM")) {
                                                    break;
                                                } else {
                                                    c = '\u0b01';
                                                    int i102222 = c52504PoW.A00 - (iA07 + 8);
                                                    if (c == '\u0890') {
                                                    }
                                                    i9++;
                                                }
                                                break;
                                        }
                                    }
                                }
                            } else {
                                long length3 = interfaceC56108Rw8.getLength();
                                int i14 = (c53683QWq.A01 - 12) - 8;
                                C6OJ c6ojA0R4 = AbstractC50863Ofy.A0R(i14);
                                interfaceC56108Rw8.readFully(c6ojA0R4.A02, 0, i14);
                                for (int i15 = 0; i15 < i14 / 12; i15++) {
                                    c6ojA0R4.A0Y(2);
                                    short sA0S = c6ojA0R4.A0S();
                                    if (sA0S == 2192 || sA0S == 2816 || sA0S == 2817 || sA0S == 2819 || sA0S == 2820) {
                                        int iA072 = c6ojA0R4.A07();
                                        List list3 = c53683QWq.A02;
                                        C52504PoW c52504PoW2 = new C52504PoW();
                                        c52504PoW2.A01 = (length3 - c53683QWq.A01) - c6ojA0R4.A07();
                                        c52504PoW2.A00 = iA072;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        list3.add(c52504PoW2);
                                    } else {
                                        c6ojA0R4.A0Y(8);
                                    }
                                }
                                List list4 = c53683QWq.A02;
                                if (!list4.isEmpty()) {
                                    c53683QWq.A00 = 3;
                                    jB6d4 = ((C52504PoW) list4.get(0)).A01;
                                }
                                c53417QGi.A00 = jB6d4;
                            }
                            return 1;
                        }
                        long length4 = interfaceC56108Rw8.getLength();
                        if (length4 != -1 && length4 >= 8) {
                            jB6d4 = length4 - 8;
                        }
                        c53417QGi.A00 = jB6d4;
                        c53683QWq.A00 = 1;
                        if (jB6d4 == 0) {
                            this.A04 = 0;
                            this.A00 = 0;
                        }
                        return 1;
                    }
                    long jB6d6 = interfaceC56108Rw8.B6d();
                    int i16 = this.A08;
                    if (i16 == -1) {
                        i16 = -1;
                        int i17 = -1;
                        int i18 = 0;
                        long j7 = Long.MAX_VALUE;
                        boolean z4 = true;
                        long j8 = Long.MAX_VALUE;
                        boolean z5 = true;
                        long j9 = Long.MAX_VALUE;
                        while (true) {
                            PrA[] prAArr = this.A0H;
                            if (i18 >= prAArr.length) {
                                break;
                            }
                            PrA prA = prAArr[i18];
                            int i19 = prA.A00;
                            if (i19 != prA.A04.A01) {
                                long j10 = prA.A04.A06[i19];
                                long j11 = this.A0I[i18][i19];
                                long j12 = j10 - jB6d6;
                                if (j12 < 0 || j12 >= 262144) {
                                    z = true;
                                    if (true == z5) {
                                    }
                                    if (j11 < j7) {
                                        z4 = z;
                                        i16 = i18;
                                        j7 = j11;
                                    }
                                } else {
                                    z = false;
                                    if (z5) {
                                        z5 = z;
                                        j9 = j12;
                                        i17 = i18;
                                        j8 = j11;
                                        if (j11 < j7) {
                                        }
                                    }
                                }
                                if (j12 < j9) {
                                }
                                if (j11 < j7) {
                                }
                            }
                            i18++;
                        }
                        if (j7 == Long.MAX_VALUE || !z4 || j8 < j7 + 10485760) {
                            i16 = i17;
                        }
                        this.A08 = i16;
                        if (i16 == -1) {
                            return -1;
                        }
                    }
                    PrA prA2 = this.A0H[i16];
                    InterfaceC56102Rvs interfaceC56102Rvs = prA2.A01;
                    int i20 = prA2.A00;
                    QOX qox = prA2.A04;
                    long j13 = qox.A06[i20];
                    int i21 = qox.A05[i20];
                    QRA qra = prA2.A02;
                    long j14 = (j13 - jB6d6) + this.A05;
                    if (j14 < 0 || j14 >= 262144) {
                        c53417QGi.A00 = j13;
                        return 1;
                    }
                    if (prA2.A03.A02 == 1) {
                        j14 += 8;
                        i21 -= 8;
                    }
                    interfaceC56108Rw8.DB5((int) j14);
                    C52798PtY c52798PtY = prA2.A03;
                    C132756Mc c132756Mc = c52798PtY.A08;
                    String str2 = c132756Mc.A0b;
                    if (!AbstractC57752iI.A00(str2, "video/avc")) {
                        if (AbstractC57752iI.A00(str2, "video/hevc")) {
                            i = this.A0J & 128;
                        }
                        this.A0F = true;
                        i2 = c52798PtY.A01;
                        if (i2 != 0) {
                            if ("audio/ac4".equals(c132756Mc.A0b)) {
                                if (this.A06 == 0) {
                                    C6OJ c6oj4 = this.A0N;
                                    AbstractC50867Og2.A0s(c6oj4, i21);
                                    interfaceC56102Rvs.CtJ(c6oj4, 7);
                                    this.A06 += 7;
                                }
                                i21 += 7;
                            } else if (qra != null) {
                                qra.A00(interfaceC56108Rw8);
                            }
                            while (true) {
                                int i22 = this.A06;
                                if (i22 >= i21) {
                                    break;
                                }
                                int iCtI = interfaceC56102Rvs.CtI(interfaceC56108Rw8, i21 - i22, false);
                                this.A05 += iCtI;
                                this.A06 += iCtI;
                                this.A07 -= iCtI;
                            }
                        } else {
                            C6OJ c6oj5 = this.A0L;
                            byte[] bArr2 = c6oj5.A02;
                            bArr2[0] = 0;
                            bArr2[1] = 0;
                            bArr2[2] = 0;
                            int i23 = 4 - i2;
                            i21 += i23;
                            while (this.A06 < i21) {
                                int i24 = this.A07;
                                if (i24 == 0) {
                                    int i25 = i2;
                                    if (this.A0F || AbstractC54069Qnd.A00(c132756Mc) + i2 > prA2.A04.A05[i20] - this.A05) {
                                        iA00 = 0;
                                    } else {
                                        iA00 = AbstractC54069Qnd.A00(c132756Mc);
                                        i25 = i2 + iA00;
                                    }
                                    interfaceC56108Rw8.readFully(bArr2, i23, i25);
                                    this.A05 += i25;
                                    int iA0C = AbstractC50865Og0.A0C(c6oj5, 0);
                                    if (iA0C >= 0) {
                                        this.A07 = iA0C - iA00;
                                        C6OJ c6oj6 = this.A0M;
                                        c6oj6.A0X(0);
                                        interfaceC56102Rvs.CtJ(c6oj6, 4);
                                        this.A06 += 4;
                                        if (iA00 > 0) {
                                            interfaceC56102Rvs.CtJ(c6oj5, iA00);
                                            this.A06 += iA00;
                                            if (AbstractC54069Qnd.A07(c132756Mc, bArr2, iA00)) {
                                                this.A0F = true;
                                            }
                                        }
                                    } else {
                                        str = "Invalid NAL length";
                                    }
                                } else {
                                    int iCtI2 = interfaceC56102Rvs.CtI(interfaceC56108Rw8, i24, false);
                                    this.A05 += iCtI2;
                                    this.A06 += iCtI2;
                                    this.A07 -= iCtI2;
                                }
                            }
                        }
                        QOX qox2 = prA2.A04;
                        long j15 = qox2.A07[i20];
                        int i26 = qox2.A04[i20];
                        if (!this.A0F) {
                            i26 |= 67108864;
                        }
                        if (qra == null) {
                            qra.A02(null, interfaceC56102Rvs, i26, i21, 0, j15);
                            if (i20 + 1 == qox2.A01) {
                                qra.A01(null, interfaceC56102Rvs);
                            }
                        } else {
                            interfaceC56102Rvs.CtU(null, i26, i21, 0, j15);
                        }
                        prA2.A00++;
                        this.A08 = -1;
                        this.A05 = 0;
                        this.A06 = 0;
                        this.A07 = 0;
                        this.A0F = false;
                        return 0;
                    }
                    i = this.A0J & 32;
                    if (i == 0) {
                        this.A0F = true;
                    }
                    i2 = c52798PtY.A01;
                    if (i2 != 0) {
                    }
                    QOX qox22 = prA2.A04;
                    long j152 = qox22.A07[i20];
                    int i262 = qox22.A04[i20];
                    if (!this.A0F) {
                    }
                    if (qra == null) {
                    }
                    prA2.A00++;
                    this.A08 = -1;
                    this.A05 = 0;
                    this.A06 = 0;
                    this.A07 = 0;
                    this.A0F = false;
                    return 0;
                    throw C152217Ae.A00(str);
                }
                long j16 = this.A09;
                int i27 = this.A00;
                long j17 = j16 - i27;
                long jB6d7 = interfaceC56108Rw8.B6d() + j17;
                C6OJ c6oj7 = this.A0B;
                if (c6oj7 != null) {
                    interfaceC56108Rw8.readFully(c6oj7.A02, i27, (int) j17);
                    if (this.A01 == 1718909296) {
                        this.A0G = true;
                        int iA0C2 = AbstractC50865Og0.A0C(c6oj7, 8);
                        if (iA0C2 == 1751476579) {
                            i3 = 2;
                            this.A02 = i3;
                        } else if (iA0C2 != 1903435808) {
                            c6oj7.A0Y(4);
                            while (c6oj7.A05() > 0) {
                                int iA06 = c6oj7.A06();
                                if (iA06 == 1751476579) {
                                    i3 = 2;
                                    break;
                                }
                                if (iA06 == 1903435808) {
                                    i3 = 1;
                                    break;
                                }
                            }
                            i3 = 0;
                            this.A02 = i3;
                        } else {
                            i3 = 1;
                            this.A02 = i3;
                        }
                    } else {
                        ArrayDeque arrayDeque = this.A0P;
                        if (!arrayDeque.isEmpty()) {
                            Pbf pbf2 = (Pbf) arrayDeque.peek();
                            int i28 = this.A01;
                            Pbe pbe = new Pbe();
                            ((QMm) pbe).A00 = i28;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            pbe.A00 = c6oj7;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            pbf2.A02.add(pbe);
                        }
                    }
                } else {
                    if (!this.A0G && this.A01 == 1835295092) {
                        this.A02 = 1;
                    }
                    if (j17 < 262144) {
                        interfaceC56108Rw8.DB5((int) j17);
                    } else {
                        c53417QGi.A00 = jB6d7;
                        z3 = true;
                        A04(jB6d7);
                        if (z3 && this.A04 != 2) {
                            return 1;
                        }
                    }
                }
                z3 = false;
                A04(jB6d7);
                if (z3) {
                    continue;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        this.A0P.clear();
        this.A00 = 0;
        this.A08 = -1;
        this.A05 = 0;
        this.A06 = 0;
        this.A07 = 0;
        this.A0F = false;
        if (j == 0) {
            if (this.A04 != 3) {
                this.A04 = 0;
                this.A00 = 0;
                return;
            } else {
                C53683QWq c53683QWq = this.A0O;
                c53683QWq.A02.clear();
                c53683QWq.A00 = 0;
                this.A0Q.clear();
                return;
            }
        }
        for (PrA prA : this.A0H) {
            QOX qox = prA.A04;
            int iA07 = Util.A07(qox.A07, j2, false);
            while (true) {
                if (iA07 < 0) {
                    iA07 = qox.A00(j2);
                    break;
                } else if ((qox.A04[iA07] & 1) != 0) {
                    break;
                } else {
                    iA07--;
                }
            }
            prA.A00 = iA07;
            QRA qra = prA.A02;
            if (qra != null) {
                qra.A01 = false;
                qra.A00 = 0;
            }
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        Rl2 rl2A00 = AbstractC53653QUy.A00(interfaceC56108Rw8, false, AnonymousClass001.A1N(this.A0J & 2));
        this.A0C = rl2A00 != null ? ImmutableList.m411of((Object) rl2A00) : ImmutableList.m410of();
        return rl2A00 == null;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }

    @Deprecated
    public RI6() {
        this(InterfaceC56086Rvb.A00, 16);
    }
}
