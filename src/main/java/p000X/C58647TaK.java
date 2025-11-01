package p000X;

import android.view.KeyEvent;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TaK */
/* loaded from: classes11.dex */
public final class C58647TaK implements UAS {
    public C42181tA A00;
    public C56376S3v A01;
    public UCC A02;
    public C57167ShZ A03;
    public C56410S5e A04;
    public C56410S5e A05;
    public U9B A06;
    public UCE A07;

    @Override // p000X.UAS
    public boolean AFW(int i, boolean z, boolean z2) {
        if (!z) {
            int iIntValue = AbstractC58462THf.A00(this.A05, i).intValue();
            if (iIntValue == 2 || iIntValue == 1 || iIntValue == 3) {
                return false;
            }
            if (iIntValue != 0) {
                throw C18N.A16();
            }
        }
        C56410S5e c56410S5e = this.A04;
        if (c56410S5e != null) {
            Cvy(null);
            EnumC56820SXi enumC56820SXi = EnumC56820SXi.A02;
            EnumC56820SXi enumC56820SXi2 = EnumC56820SXi.A05;
            c56410S5e.A0I(enumC56820SXi, enumC56820SXi2);
            AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
            if (!abstractC58722TbZ.A09) {
                AbstractC58463THh.A01("visitAncestors called on an unattached node");
                throw C0RU.createAndThrow();
            }
            AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
            C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
            if (c58734TblA02 != null) {
                while (true) {
                    if (TV7.A00(c58734TblA02, 1024) != 0) {
                        while (abstractC58722TbZ2 != null) {
                            if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                                C59779TxW c59779TxWA0V = null;
                                AbstractC58722TbZ abstractC58722TbZA0W = abstractC58722TbZ2;
                                do {
                                    if (abstractC58722TbZA0W instanceof C56410S5e) {
                                        ((C56410S5e) abstractC58722TbZA0W).A0I(EnumC56820SXi.A03, enumC56820SXi2);
                                    } else if ((abstractC58722TbZA0W.A01 & 1024) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                                        int i2 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                            if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC58722TbZA0W = abstractC58722TbZ3;
                                                } else {
                                                    c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                                    abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA0W);
                                                    c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA0W = TVU.A00(c59779TxWA0V);
                                } while (abstractC58722TbZA0W != null);
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                        }
                    }
                    c58734TblA02 = c58734TblA02.A0F();
                    if (c58734TblA02 == null) {
                        break;
                    }
                    TV7 tv7 = c58734TblA02.A0a;
                    abstractC58722TbZ2 = tv7 != null ? tv7.A04 : null;
                }
            }
        }
        if (z2) {
            this.A06.AFl();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:365:0x008b, code lost:
    
        if ((p000X.AbstractC56225RyY.A0R(r19) & (-9187201950435737472L)) != 0) goto L605;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x017a, code lost:
    
        if (r9 == null) goto L437;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:378:0x00db A[Catch: all -> 0x0332, TRY_ENTER, TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x012c A[Catch: all -> 0x0332, PHI: r0
      0x012c: PHI (r0v16 X.TxW) = (r0v15 X.TxW), (r0v15 X.TxW), (r0v18 X.TxW) binds: [B:391:0x0101, B:393:0x0105, B:408:0x0131] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0135 A[LOOP:19: B:388:0x00fa->B:410:0x0135, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x014d A[Catch: all -> 0x0332, TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x01c3 A[Catch: all -> 0x0332, PHI: r0
      0x01c3: PHI (r0v74 X.TxW) = (r0v73 X.TxW), (r0v73 X.TxW), (r0v76 X.TxW) binds: [B:448:0x0198, B:450:0x019c, B:465:0x01c8] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x01cc A[LOOP:15: B:445:0x0191->B:467:0x01cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x01e4 A[Catch: all -> 0x0332, TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x01ea A[Catch: all -> 0x0332, PHI: r9
      0x01ea: PHI (r9v9 X.TbZ) = (r9v8 X.TbZ), (r9v25 X.TbZ) binds: [B:479:0x01e8, B:436:0x017a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0332, blocks: (B:345:0x0008, B:347:0x0012, B:348:0x001e, B:352:0x0031, B:354:0x0035, B:356:0x003b, B:357:0x0050, B:360:0x0072, B:373:0x00ab, B:374:0x00c8, B:422:0x0153, B:425:0x015b, B:426:0x0162, B:427:0x0163, B:429:0x016a, B:431:0x016e, B:433:0x0173, B:480:0x01ea, B:482:0x01f0, B:484:0x01f9, B:487:0x0201, B:490:0x0208, B:511:0x023d, B:512:0x0241, B:513:0x0244, B:494:0x020f, B:496:0x0214, B:498:0x0218, B:500:0x0220, B:502:0x0225, B:506:0x022d, B:508:0x0233, B:509:0x0237, B:510:0x023a, B:517:0x024e, B:518:0x0251, B:520:0x0257, B:522:0x025b, B:525:0x0262, B:527:0x0268, B:530:0x0271, B:532:0x0276, B:534:0x027a, B:536:0x027f, B:538:0x0283, B:540:0x028b, B:542:0x0290, B:546:0x0298, B:548:0x029e, B:549:0x02a2, B:550:0x02a5, B:553:0x02ab, B:554:0x02b0, B:557:0x02b7, B:559:0x02bc, B:561:0x02c0, B:583:0x02fa, B:564:0x02c9, B:566:0x02ce, B:568:0x02d2, B:570:0x02da, B:572:0x02df, B:576:0x02e7, B:578:0x02ed, B:579:0x02f1, B:580:0x02f4, B:586:0x0305, B:588:0x030c, B:591:0x0319, B:437:0x017c, B:439:0x0182, B:442:0x018a, B:445:0x0191, B:447:0x0195, B:449:0x019a, B:451:0x019e, B:453:0x01a6, B:455:0x01ab, B:459:0x01b3, B:461:0x01b9, B:462:0x01bd, B:463:0x01c0, B:464:0x01c3, B:476:0x01e0, B:478:0x01e4, B:468:0x01cd, B:469:0x01d0, B:471:0x01d6, B:473:0x01da, B:378:0x00db, B:380:0x00e3, B:382:0x00eb, B:385:0x00f3, B:388:0x00fa, B:390:0x00fe, B:392:0x0103, B:394:0x0107, B:396:0x010f, B:398:0x0114, B:402:0x011c, B:404:0x0122, B:405:0x0126, B:406:0x0129, B:407:0x012c, B:419:0x0149, B:421:0x014d, B:411:0x0136, B:412:0x0139, B:414:0x013f, B:416:0x0143, B:369:0x0096, B:371:0x009a, B:372:0x00a7), top: B:603:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.TxW] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v29 */
    @Override // p000X.UAS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AOx(KeyEvent keyEvent, Function0 function0) {
        AbstractC56408S5c abstractC56408S5c;
        U6A u6a;
        AbstractC58722TbZ abstractC58722TbZA00;
        int i;
        int i2;
        int iA06;
        AbstractC56408S5c abstractC56408S5c2;
        U6A u6a2;
        AbstractC58722TbZ abstractC58722TbZA002;
        C0T6.A01("FocusOwnerImpl:dispatchKeyEvent", -1004478480);
        try {
            if (this.A03.A04) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                i = 35161577;
            } else {
                long keyCode = keyEvent.getKeyCode() << 32;
                int action = keyEvent.getAction();
                if (action == 0) {
                    C42181tA c42181tA = this.A00;
                    if (c42181tA == null) {
                        c42181tA = new C42181tA();
                        long[] jArr = AbstractC42111su.A00;
                        C42181tA.A01(c42181tA, 3);
                        this.A00 = c42181tA;
                    }
                    c42181tA.A03(keyCode);
                } else if (action == 1) {
                    C42181tA c42181tA2 = this.A00;
                    if (c42181tA2 == null || !c42181tA2.A02(keyCode)) {
                        i = 221478884;
                    } else {
                        int iA07 = AbstractC56224RyX.A07((int) (keyCode ^ (keyCode >>> 32)), -862048943);
                        int i3 = iA07 & StringTreeSet.OFFSET_BASE_ENCODING;
                        int i4 = ((AbstractC56239Ryn) c42181tA2).A00;
                        int i5 = (iA07 >>> 7) & i4;
                        int i6 = 0;
                        while (true) {
                            long[] jArr2 = c42181tA2.A03;
                            long jA06 = C18Q.A06(jArr2, i5);
                            long j = (i3 * 72340172838076673L) ^ jA06;
                            long jA0L = (j ^ (-1)) & (j - 72340172838076673L) & (-9187201950435737472L);
                            while (true) {
                                if (jA0L == 0) {
                                    break;
                                }
                                int iA01 = C18Q.A01(jA0L, i5, i4);
                                if (c42181tA2.A02[iA01] != keyCode) {
                                    jA0L = AbstractC56224RyX.A0L(jA0L);
                                } else if (iA01 >= 0) {
                                    c42181tA2.A01--;
                                    int i7 = iA01 >> 3;
                                    int i8 = (iA01 & 7) << 3;
                                    long j2 = (jArr2[i7] & ((255 << i8) ^ (-1))) | (254 << i8);
                                    jArr2[i7] = j2;
                                    C18Q.A0c(jArr2, iA01, i4, j2);
                                }
                            }
                            i6 += 8;
                            i5 = (i5 + i6) & i4;
                        }
                    }
                }
                C56410S5e c56410S5eA00 = TSR.A00(this.A05);
                String str = "visitAncestors called on an unattached node";
                if (c56410S5eA00 != null) {
                    AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5eA00).A03;
                    if (!abstractC58722TbZ.A09) {
                        str = "visitLocalDescendants called on an unattached node";
                        AbstractC58463THh.A01(str);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ;
                    AbstractC58722TbZ abstractC58722TbZ3 = null;
                    if ((abstractC58722TbZ.A00 & 9216) != 0) {
                        while (true) {
                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                            if (abstractC58722TbZ2 == null) {
                                break;
                            }
                            if ((abstractC58722TbZ2.A01 & 9216) != 0) {
                                if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                                    break;
                                }
                                abstractC58722TbZ3 = abstractC58722TbZ2;
                            }
                        }
                    }
                    C58734Tbl c58734TblA02 = TVU.A02(c56410S5eA00);
                    if (c58734TblA02 != null) {
                        loop13: while (true) {
                            if (TV7.A00(c58734TblA02, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                while (abstractC58722TbZ != null) {
                                    if ((abstractC58722TbZ.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                        C59779TxW c59779TxWA01 = null;
                                        abstractC56408S5c2 = abstractC58722TbZ;
                                        while (!(abstractC56408S5c2 instanceof UCR)) {
                                            if ((abstractC56408S5c2.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && (abstractC56408S5c2 instanceof AbstractC56408S5c)) {
                                                AbstractC58722TbZ abstractC58722TbZ4 = abstractC56408S5c2.A00;
                                                int i9 = 0;
                                                c59779TxWA01 = c59779TxWA01;
                                                abstractC58722TbZA002 = abstractC56408S5c2;
                                                while (abstractC58722TbZ4 != null) {
                                                    if ((abstractC58722TbZ4.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                        i9++;
                                                        c59779TxWA01 = c59779TxWA01;
                                                        if (i9 == 1) {
                                                            abstractC58722TbZA002 = abstractC58722TbZ4;
                                                        } else {
                                                            if (c59779TxWA01 == null) {
                                                                c59779TxWA01 = C59779TxW.A01();
                                                            }
                                                            if (abstractC58722TbZA002 != null) {
                                                                c59779TxWA01.A0E(abstractC58722TbZA002);
                                                                abstractC58722TbZA002 = null;
                                                            }
                                                            c59779TxWA01.A0E(abstractC58722TbZ4);
                                                        }
                                                    }
                                                    abstractC58722TbZ4 = abstractC58722TbZ4.A02;
                                                    c59779TxWA01 = c59779TxWA01;
                                                    abstractC58722TbZA002 = abstractC58722TbZA002;
                                                }
                                                if (i9 != 1) {
                                                }
                                                if (abstractC58722TbZA002 == null) {
                                                    break;
                                                }
                                            } else {
                                                abstractC58722TbZA002 = TVU.A00(c59779TxWA01);
                                                if (abstractC58722TbZA002 == null) {
                                                    c59779TxWA01 = c59779TxWA01;
                                                    abstractC56408S5c2 = abstractC58722TbZA002;
                                                }
                                            }
                                        }
                                        break loop13;
                                    }
                                    abstractC58722TbZ = abstractC58722TbZ.A04;
                                }
                            }
                            c58734TblA02 = c58734TblA02.A0F();
                            if (c58734TblA02 == null) {
                                break;
                            }
                            TV7 tv7 = c58734TblA02.A0a;
                            abstractC58722TbZ = tv7 != null ? tv7.A04 : null;
                        }
                        u6a2 = (UCR) abstractC56408S5c2;
                        if (u6a2 != null) {
                            C56410S5e c56410S5e = this.A05;
                            AbstractC58722TbZ abstractC58722TbZ5 = ((AbstractC58722TbZ) c56410S5e).A03;
                            if (abstractC58722TbZ5.A09) {
                                AbstractC58722TbZ abstractC58722TbZ6 = abstractC58722TbZ5.A04;
                                C58734Tbl c58734TblA022 = TVU.A02(c56410S5e);
                                if (c58734TblA022 != null) {
                                    loop17: while (true) {
                                        if (TV7.A00(c58734TblA022, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                            while (abstractC58722TbZ6 != null) {
                                                if ((abstractC58722TbZ6.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                    C59779TxW c59779TxWA012 = null;
                                                    abstractC56408S5c = abstractC58722TbZ6;
                                                    while (!(abstractC56408S5c instanceof UCR)) {
                                                        if ((abstractC56408S5c.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && (abstractC56408S5c instanceof AbstractC56408S5c)) {
                                                            AbstractC58722TbZ abstractC58722TbZ7 = abstractC56408S5c.A00;
                                                            int i10 = 0;
                                                            c59779TxWA012 = c59779TxWA012;
                                                            abstractC58722TbZA00 = abstractC56408S5c;
                                                            while (abstractC58722TbZ7 != null) {
                                                                if ((abstractC58722TbZ7.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                                    i10++;
                                                                    c59779TxWA012 = c59779TxWA012;
                                                                    if (i10 == 1) {
                                                                        abstractC58722TbZA00 = abstractC58722TbZ7;
                                                                    } else {
                                                                        if (c59779TxWA012 == null) {
                                                                            c59779TxWA012 = C59779TxW.A01();
                                                                        }
                                                                        if (abstractC58722TbZA00 != null) {
                                                                            c59779TxWA012.A0E(abstractC58722TbZA00);
                                                                            abstractC58722TbZA00 = null;
                                                                        }
                                                                        c59779TxWA012.A0E(abstractC58722TbZ7);
                                                                    }
                                                                }
                                                                abstractC58722TbZ7 = abstractC58722TbZ7.A02;
                                                                c59779TxWA012 = c59779TxWA012;
                                                                abstractC58722TbZA00 = abstractC58722TbZA00;
                                                            }
                                                            if (i10 != 1) {
                                                            }
                                                            if (abstractC58722TbZA00 == null) {
                                                                break;
                                                            }
                                                        } else {
                                                            abstractC58722TbZA00 = TVU.A00(c59779TxWA012);
                                                            if (abstractC58722TbZA00 == null) {
                                                                c59779TxWA012 = c59779TxWA012;
                                                                abstractC56408S5c = abstractC58722TbZA00;
                                                            }
                                                        }
                                                    }
                                                    break loop17;
                                                }
                                                abstractC58722TbZ6 = abstractC58722TbZ6.A04;
                                            }
                                        }
                                        c58734TblA022 = c58734TblA022.A0F();
                                        if (c58734TblA022 == null) {
                                            break;
                                        }
                                        TV7 tv72 = c58734TblA022.A0a;
                                        abstractC58722TbZ6 = tv72 != null ? tv72.A04 : null;
                                    }
                                    abstractC56408S5c = 0;
                                    u6a = (UCR) abstractC56408S5c;
                                    if (u6a != null) {
                                        abstractC58722TbZ3 = ((AbstractC58722TbZ) u6a).A03;
                                    }
                                    i = -1463617952;
                                } else {
                                    abstractC56408S5c = 0;
                                    u6a = (UCR) abstractC56408S5c;
                                    if (u6a != null) {
                                    }
                                    i = -1463617952;
                                }
                            }
                            AbstractC58463THh.A01(str);
                            throw C0RU.createAndThrow();
                        }
                        abstractC58722TbZ3 = ((AbstractC58722TbZ) u6a2).A03;
                        if (abstractC58722TbZ3 != null) {
                            AbstractC58722TbZ abstractC58722TbZ8 = abstractC58722TbZ3.A03;
                            if (abstractC58722TbZ8.A09) {
                                AbstractC58722TbZ abstractC58722TbZ9 = abstractC58722TbZ8.A04;
                                C58734Tbl c58734TblA023 = TVU.A02(abstractC58722TbZ3);
                                ArrayList arrayListA0t = null;
                                if (c58734TblA023 != null) {
                                    while (true) {
                                        if (TV7.A00(c58734TblA023, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                            while (abstractC58722TbZ9 != null) {
                                                if ((abstractC58722TbZ9.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                    AbstractC58722TbZ abstractC58722TbZA003 = abstractC58722TbZ9;
                                                    C59779TxW c59779TxWA013 = null;
                                                    do {
                                                        if (abstractC58722TbZA003 instanceof UCR) {
                                                            if (arrayListA0t == null) {
                                                                arrayListA0t = AnonymousClass001.A0t();
                                                            }
                                                            arrayListA0t.add(abstractC58722TbZA003);
                                                        } else if ((abstractC58722TbZA003.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && (abstractC58722TbZA003 instanceof AbstractC56408S5c)) {
                                                            int i11 = 0;
                                                            for (AbstractC58722TbZ abstractC58722TbZ10 = ((AbstractC56408S5c) abstractC58722TbZA003).A00; abstractC58722TbZ10 != null; abstractC58722TbZ10 = abstractC58722TbZ10.A02) {
                                                                if ((abstractC58722TbZ10.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                                    i11++;
                                                                    if (i11 == 1) {
                                                                        abstractC58722TbZA003 = abstractC58722TbZ10;
                                                                    } else {
                                                                        if (c59779TxWA013 == null) {
                                                                            c59779TxWA013 = C59779TxW.A01();
                                                                        }
                                                                        if (abstractC58722TbZA003 != null) {
                                                                            c59779TxWA013.A0E(abstractC58722TbZA003);
                                                                            abstractC58722TbZA003 = null;
                                                                        }
                                                                        c59779TxWA013.A0E(abstractC58722TbZ10);
                                                                    }
                                                                }
                                                            }
                                                            if (i11 != 1) {
                                                            }
                                                        }
                                                        abstractC58722TbZA003 = TVU.A00(c59779TxWA013);
                                                    } while (abstractC58722TbZA003 != null);
                                                }
                                                abstractC58722TbZ9 = abstractC58722TbZ9.A04;
                                            }
                                        }
                                        c58734TblA023 = c58734TblA023.A0F();
                                        if (c58734TblA023 == null) {
                                            break;
                                        }
                                        TV7 tv73 = c58734TblA023.A0a;
                                        abstractC58722TbZ9 = tv73 != null ? tv73.A04 : null;
                                    }
                                    if (arrayListA0t != null && (iA06 = ECF.A06(arrayListA0t)) >= 0) {
                                        while (true) {
                                            int i12 = iA06 - 1;
                                            arrayListA0t.get(iA06);
                                            if (i12 < 0) {
                                                break;
                                            }
                                            iA06 = i12;
                                        }
                                    }
                                }
                                AbstractC58722TbZ abstractC58722TbZA004 = abstractC58722TbZ3.A03;
                                C59779TxW c59779TxWA014 = null;
                                while (abstractC58722TbZA004 != null) {
                                    if (!(abstractC58722TbZA004 instanceof UCR) && (abstractC58722TbZA004.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && (abstractC58722TbZA004 instanceof AbstractC56408S5c)) {
                                        int i13 = 0;
                                        for (AbstractC58722TbZ abstractC58722TbZ11 = ((AbstractC56408S5c) abstractC58722TbZA004).A00; abstractC58722TbZ11 != null; abstractC58722TbZ11 = abstractC58722TbZ11.A02) {
                                            if ((abstractC58722TbZ11.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    abstractC58722TbZA004 = abstractC58722TbZ11;
                                                } else {
                                                    if (c59779TxWA014 == null) {
                                                        c59779TxWA014 = C59779TxW.A01();
                                                    }
                                                    if (abstractC58722TbZA004 != null) {
                                                        c59779TxWA014.A0E(abstractC58722TbZA004);
                                                        abstractC58722TbZA004 = null;
                                                    }
                                                    c59779TxWA014.A0E(abstractC58722TbZ11);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    abstractC58722TbZA004 = TVU.A00(c59779TxWA014);
                                }
                                if (AbstractC165627oS.A1a(function0)) {
                                    i2 = 257135696;
                                } else {
                                    AbstractC56408S5c abstractC56408S5cA00 = abstractC58722TbZ3.A03;
                                    ?? A01 = 0;
                                    while (true) {
                                        if (abstractC56408S5cA00 != 0) {
                                            if (abstractC56408S5cA00 instanceof UCR) {
                                                if (((UCR) abstractC56408S5cA00).CAo(keyEvent)) {
                                                    i2 = -1301619834;
                                                    break;
                                                }
                                            } else if ((abstractC56408S5cA00.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                                                AbstractC58722TbZ abstractC58722TbZ12 = abstractC56408S5cA00.A00;
                                                int i14 = 0;
                                                abstractC56408S5cA00 = abstractC56408S5cA00;
                                                A01 = A01;
                                                while (abstractC58722TbZ12 != null) {
                                                    if ((abstractC58722TbZ12.A01 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                                                        i14++;
                                                        A01 = A01;
                                                        if (i14 == 1) {
                                                            abstractC56408S5cA00 = abstractC58722TbZ12;
                                                        } else {
                                                            if (A01 == 0) {
                                                                A01 = C59779TxW.A01();
                                                            }
                                                            if (abstractC56408S5cA00 != 0) {
                                                                A01.A0E(abstractC56408S5cA00);
                                                                abstractC56408S5cA00 = 0;
                                                            }
                                                            A01.A0E(abstractC58722TbZ12);
                                                        }
                                                    }
                                                    abstractC58722TbZ12 = abstractC58722TbZ12.A02;
                                                    abstractC56408S5cA00 = abstractC56408S5cA00;
                                                    A01 = A01;
                                                }
                                                if (i14 == 1) {
                                                }
                                            }
                                            abstractC56408S5cA00 = TVU.A00(A01);
                                        } else if (arrayListA0t != null) {
                                            int size = arrayListA0t.size();
                                            for (int i15 = 0; i15 < size; i15++) {
                                                if (((UCR) arrayListA0t.get(i15)).CAo(keyEvent)) {
                                                    i2 = -1653716947;
                                                }
                                            }
                                        }
                                    }
                                }
                                C0T6.A00(i2);
                                return true;
                            }
                            AbstractC58463THh.A01(str);
                            throw C0RU.createAndThrow();
                        }
                        i = -1463617952;
                    } else {
                        abstractC56408S5c2 = 0;
                        u6a2 = (UCR) abstractC56408S5c2;
                        if (u6a2 != null) {
                        }
                        if (abstractC58722TbZ3 != null) {
                        }
                        i = -1463617952;
                    }
                }
            }
            C0T6.A00(i);
            return false;
        } catch (Throwable th) {
            C0T6.A00(423218646);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:451:0x01e3, code lost:
    
        p000X.TVU.A06(r5, r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:374:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0193 A[EDGE_INSN: B:454:0x0193->B:378:0x0193 BREAK  A[LOOP:0: B:337:0x011d->B:457:0x011d], SYNTHETIC] */
    @Override // p000X.UAS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean AVA(TNO tno, Function1 function1, int i) {
        String str;
        boolean zA1U;
        C58523TKu c58523TKu;
        AbstractC58722TbZ abstractC58722TbZA03;
        C56410S5e c56410S5eA00 = TSR.A00(this.A05);
        if (c56410S5eA00 != null) {
            EnumC56738STv enumC56738STv = (EnumC56738STv) ((AndroidComposeView) this.A07).A0U.getValue();
            C58648TaL c58648TaLA0F = c56410S5eA00.A0F();
            if (i == 1) {
                c58523TKu = c58648TaLA0F.A03;
            } else if (i == 2) {
                c58523TKu = c58648TaLA0F.A04;
            } else if (i == 5) {
                c58523TKu = c58648TaLA0F.A07;
            } else if (i == 6) {
                c58523TKu = c58648TaLA0F.A00;
            } else if (AnonymousClass001.A1P(i, 3)) {
                int iOrdinal = enumC56738STv.ordinal();
                if (iOrdinal == 0) {
                    c58523TKu = c58648TaLA0F.A06;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    c58523TKu = c58648TaLA0F.A01;
                }
                if (c58523TKu == C58523TKu.A02) {
                    c58523TKu = c58648TaLA0F.A02;
                }
            } else if (i == 4) {
                int iOrdinal2 = enumC56738STv.ordinal();
                if (iOrdinal2 == 0) {
                    c58523TKu = c58648TaLA0F.A01;
                } else {
                    if (iOrdinal2 != 1) {
                        throw C18N.A16();
                    }
                    c58523TKu = c58648TaLA0F.A06;
                }
                if (c58523TKu == C58523TKu.A02) {
                    c58523TKu = c58648TaLA0F.A05;
                }
            } else {
                boolean z = true;
                if (i != 7) {
                    z = false;
                    if (i != 8) {
                        throw AnonymousClass001.A0P("invalid FocusDirection");
                    }
                }
                SZ5 sz5 = new SZ5();
                C58647TaK c58647TaKA01 = TVU.A01(c56410S5eA00);
                C56410S5e c56410S5e = c58647TaKA01.A04;
                (z ? c58648TaLA0F.A08 : c58648TaLA0F.A09).invoke(sz5);
                c58523TKu = c56410S5e != c58647TaKA01.A04 ? C58523TKu.A03 : C58523TKu.A02;
            }
            C58523TKu c58523TKu2 = C58523TKu.A01;
            if (!C24750yX.areEqual(c58523TKu, c58523TKu2)) {
                if (C24750yX.areEqual(c58523TKu, C58523TKu.A03)) {
                    C56410S5e c56410S5eA002 = TSR.A00(this.A05);
                    if (c56410S5eA002 != null) {
                        return (Boolean) function1.invoke(c56410S5eA002);
                    }
                } else {
                    C58523TKu c58523TKu3 = C58523TKu.A02;
                    if (!C24750yX.areEqual(c58523TKu, c58523TKu3)) {
                        if (c58523TKu == c58523TKu3) {
                            throw AnonymousClass001.A0P("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        if (c58523TKu == c58523TKu2) {
                            throw AnonymousClass001.A0P("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                        }
                        C59779TxW c59779TxW = c58523TKu.A00;
                        int i2 = c59779TxW.A00;
                        zA1U = false;
                        if (i2 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = c59779TxW.A01;
                            for (int i3 = 0; i3 < i2; i3++) {
                                U6A u6a = (UCN) objArr[i3];
                                if (!((AbstractC58722TbZ) u6a).A03.A09) {
                                    str = "visitChildren called on an unattached node";
                                    AbstractC58463THh.A01(str);
                                    throw C0RU.createAndThrow();
                                }
                                C59779TxW c59779TxWA01 = C59779TxW.A01();
                                AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) u6a).A03;
                                AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A02;
                                if (abstractC58722TbZ2 != null) {
                                    c59779TxWA01.A0E(abstractC58722TbZ2);
                                    while (true) {
                                        int i4 = c59779TxWA01.A00;
                                        if (i4 != 0) {
                                            abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i4);
                                            if ((abstractC58722TbZA03.A00 & 1024) != 0) {
                                                while (true) {
                                                    if ((abstractC58722TbZA03.A01 & 1024) != 0) {
                                                        C59779TxW c59779TxWA0V = null;
                                                        do {
                                                            if (abstractC58722TbZA03 instanceof C56410S5e) {
                                                                C56410S5e c56410S5e2 = (C56410S5e) abstractC58722TbZA03;
                                                                if (c56410S5e2.A0F().A0A ? AbstractC165627oS.A1Z(c56410S5e2, function1) : TVy.A06(c56410S5e2, function1, 7)) {
                                                                    zA1U = true;
                                                                    break;
                                                                }
                                                            } else if ((abstractC58722TbZA03.A01 & 1024) != 0 && (abstractC58722TbZA03 instanceof AbstractC56408S5c)) {
                                                                int i5 = 0;
                                                                for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA03).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                                                    if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                                                        i5++;
                                                                        if (i5 == 1) {
                                                                            abstractC58722TbZA03 = abstractC58722TbZ3;
                                                                        } else {
                                                                            c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                                                            if (abstractC58722TbZA03 != null) {
                                                                                c59779TxWA0V.A0E(abstractC58722TbZA03);
                                                                                abstractC58722TbZA03 = null;
                                                                            }
                                                                            c59779TxWA0V.A0E(abstractC58722TbZ3);
                                                                        }
                                                                    }
                                                                }
                                                                if (i5 == 1) {
                                                                }
                                                            }
                                                            abstractC58722TbZA03 = TVU.A00(c59779TxWA0V);
                                                        } while (abstractC58722TbZA03 != null);
                                                    } else {
                                                        abstractC58722TbZA03 = abstractC58722TbZA03.A02;
                                                        if (abstractC58722TbZA03 != null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                TVU.A06(c59779TxWA01, abstractC58722TbZA03);
                            }
                        }
                        return Boolean.valueOf(zA1U);
                    }
                }
            }
            return null;
        }
        c56410S5eA00 = null;
        C56410S5e c56410S5eA003 = this.A05;
        EnumC56738STv enumC56738STv2 = (EnumC56738STv) ((AndroidComposeView) this.A07).A0U.getValue();
        C29972E3n c29972E3n = new C29972E3n(2, c56410S5eA00, function1, this);
        if (i == 1) {
            zA1U = TU2.A03(c56410S5eA003, c29972E3n);
        } else {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5 && i != 6) {
                    if (i == 7) {
                        int iOrdinal3 = enumC56738STv2.ordinal();
                        if (iOrdinal3 == 0) {
                            i = 4;
                        } else {
                            if (iOrdinal3 != 1) {
                                throw C18N.A16();
                            }
                            i = 3;
                        }
                        c56410S5eA003 = TSR.A00(c56410S5eA003);
                        if (c56410S5eA003 == null) {
                            return null;
                        }
                    } else {
                        if (i != 8) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Focus search invoked with invalid FocusDirection ");
                            sbA0k.append((Object) TGF.A00(i));
                            throw AbstractC50864Ofz.A0q(sbA0k);
                        }
                        C56410S5e c56410S5eA004 = TSR.A00(c56410S5eA003);
                        if (c56410S5eA004 != null) {
                            AbstractC58722TbZ abstractC58722TbZ4 = ((AbstractC58722TbZ) c56410S5eA004).A03;
                            if (!abstractC58722TbZ4.A09) {
                                str = "visitAncestors called on an unattached node";
                                AbstractC58463THh.A01(str);
                                throw C0RU.createAndThrow();
                            }
                            AbstractC58722TbZ abstractC58722TbZ5 = abstractC58722TbZ4.A04;
                            C58734Tbl c58734TblA02 = TVU.A02(c56410S5eA004);
                            while (true) {
                                if (c58734TblA02 == null) {
                                    break;
                                }
                                if (TV7.A00(c58734TblA02, 1024) != 0) {
                                    while (abstractC58722TbZ5 != null) {
                                        if ((abstractC58722TbZ5.A01 & 1024) != 0) {
                                            AbstractC58722TbZ abstractC58722TbZA0W = abstractC58722TbZ5;
                                            C59779TxW c59779TxWA0V2 = null;
                                            do {
                                                if (abstractC58722TbZA0W instanceof C56410S5e) {
                                                    C56410S5e c56410S5e3 = (C56410S5e) abstractC58722TbZA0W;
                                                    if (c56410S5e3.A0F().A0A) {
                                                        if (!c56410S5e3.equals(c56410S5eA003)) {
                                                            zA1U = AnonymousClass001.A1U(c29972E3n.invoke(c56410S5e3));
                                                        }
                                                    }
                                                } else if ((abstractC58722TbZA0W.A01 & 1024) != 0 && (abstractC58722TbZA0W instanceof AbstractC56408S5c)) {
                                                    int i6 = 0;
                                                    for (AbstractC58722TbZ abstractC58722TbZ6 = ((AbstractC56408S5c) abstractC58722TbZA0W).A00; abstractC58722TbZ6 != null; abstractC58722TbZ6 = abstractC58722TbZ6.A02) {
                                                        if ((abstractC58722TbZ6.A01 & 1024) != 0) {
                                                            i6++;
                                                            if (i6 == 1) {
                                                                abstractC58722TbZA0W = abstractC58722TbZ6;
                                                            } else {
                                                                c59779TxWA0V2 = AbstractC56226RyZ.A0V(c59779TxWA0V2);
                                                                abstractC58722TbZA0W = AbstractC56225RyY.A0W(c59779TxWA0V2, abstractC58722TbZA0W);
                                                                c59779TxWA0V2.A0E(abstractC58722TbZ6);
                                                            }
                                                        }
                                                    }
                                                    if (i6 == 1) {
                                                    }
                                                }
                                                abstractC58722TbZA0W = TVU.A00(c59779TxWA0V2);
                                            } while (abstractC58722TbZA0W != null);
                                        }
                                        abstractC58722TbZ5 = abstractC58722TbZ5.A04;
                                    }
                                    c58734TblA02 = c58734TblA02.A0F();
                                    if (c58734TblA02 != null) {
                                        break;
                                    }
                                    TV7 tv7 = c58734TblA02.A0a;
                                    abstractC58722TbZ5 = tv7 != null ? tv7.A04 : null;
                                } else {
                                    c58734TblA02 = c58734TblA02.A0F();
                                    if (c58734TblA02 != null) {
                                    }
                                }
                            }
                            zA1U = false;
                        } else {
                            zA1U = false;
                        }
                    }
                }
                return TVy.A02(c56410S5eA003, tno, c29972E3n, i);
            }
            zA1U = TU2.A02(c56410S5eA003, c29972E3n);
        }
        return Boolean.valueOf(zA1U);
    }

    @Override // p000X.UAS
    public void Cvy(C56410S5e c56410S5e) {
        C58734Tbl c58734TblA02;
        C59567Tsa c59567TsaBCx;
        C58734Tbl c58734TblA022;
        C59567Tsa c59567TsaBCx2;
        C56410S5e c56410S5e2 = this.A04;
        this.A04 = c56410S5e;
        C56376S3v c56376S3v = this.A01;
        Object[] objArr = c56376S3v.A01;
        int i = c56376S3v.A00;
        for (int i2 = 0; i2 < i; i2++) {
            A8Q a8q = (A8Q) ((InterfaceC21859Abe) objArr[i2]);
            if (c56410S5e2 != null && (c58734TblA022 = TVU.A02(c56410S5e2)) != null && (c59567TsaBCx2 = c58734TblA022.BCx()) != null && c59567TsaBCx2.A03.A05(AbstractC58316T9g.A09)) {
                ((C58645TaI) a8q.A04).A00.notifyViewExited(a8q.A01, c58734TblA022.A02);
            }
            if (c56410S5e != null && (c58734TblA02 = TVU.A02(c56410S5e)) != null && (c59567TsaBCx = c58734TblA02.BCx()) != null && c59567TsaBCx.A03.A05(AbstractC58316T9g.A09)) {
                int i3 = c58734TblA02.A02;
                a8q.A06.A04.A01(new U58(a8q, i3), i3);
            }
        }
    }
}
