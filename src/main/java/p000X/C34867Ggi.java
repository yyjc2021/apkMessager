package p000X;

import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ggi */
/* loaded from: classes7.dex */
public final class C34867Ggi implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f1835$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C34867Ggi(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1835$t = i;
        this.A03 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:408:0x0095 A[Catch: all -> 0x05b2, TryCatch #0 {all -> 0x05b2, blocks: (B:392:0x001d, B:394:0x0025, B:397:0x0039, B:399:0x0051, B:400:0x005e, B:402:0x0064, B:404:0x0077, B:406:0x0087, B:408:0x0095, B:409:0x00a6, B:411:0x00ac, B:413:0x00bf, B:415:0x00d1, B:417:0x00d7, B:419:0x00e0, B:421:0x00e9, B:424:0x00f5, B:427:0x00ff, B:429:0x010c, B:435:0x011a, B:436:0x011c, B:438:0x0124, B:434:0x0117, B:439:0x0128, B:441:0x013a, B:442:0x014a, B:443:0x0156, B:445:0x015c, B:447:0x0175, B:450:0x0181, B:453:0x0188, B:456:0x0199, B:459:0x01ad, B:462:0x01be, B:464:0x01c8, B:639:0x0577, B:465:0x01d2, B:467:0x01d9, B:483:0x01fa, B:484:0x01fd, B:485:0x0236, B:487:0x023c, B:488:0x0240, B:490:0x0246, B:493:0x0255, B:495:0x025d, B:497:0x0266, B:499:0x026c, B:500:0x0270, B:502:0x0276, B:504:0x027f, B:506:0x0285, B:507:0x0289, B:509:0x02a8, B:511:0x02b2, B:523:0x02d9, B:525:0x02df, B:527:0x02e7, B:528:0x02ee, B:530:0x02f4, B:531:0x02fb, B:533:0x0301, B:539:0x030e, B:541:0x0314, B:543:0x034d, B:544:0x0357, B:545:0x035f, B:547:0x0365, B:549:0x0379, B:551:0x0383, B:552:0x0390, B:553:0x0394, B:555:0x039a, B:556:0x03a2, B:558:0x03b0, B:562:0x03be, B:564:0x03c4, B:567:0x03cc, B:569:0x03da, B:570:0x03dc, B:572:0x03f2, B:574:0x03fb, B:576:0x0401, B:577:0x0409, B:579:0x040f, B:580:0x0416, B:592:0x048b, B:593:0x048d, B:582:0x043f, B:583:0x0444, B:585:0x044f, B:586:0x0456, B:588:0x0470, B:589:0x0477, B:512:0x02b7, B:514:0x02bd, B:516:0x02c6, B:492:0x0253, B:594:0x0495, B:596:0x04a2, B:598:0x04b1, B:600:0x04b7, B:601:0x04bb, B:603:0x04c1, B:605:0x04ca, B:607:0x04d0, B:608:0x04d4, B:610:0x04e2, B:612:0x04e8, B:614:0x04ee, B:616:0x04f7, B:619:0x0502, B:621:0x0512, B:622:0x0514, B:623:0x051b, B:624:0x0520, B:626:0x0530, B:628:0x0539, B:630:0x0544, B:632:0x054a, B:634:0x0563, B:636:0x056d, B:637:0x056f, B:641:0x0581, B:642:0x0589, B:644:0x0598, B:647:0x059f, B:640:0x057e), top: B:708:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:640:0x057e A[Catch: all -> 0x05b2, TryCatch #0 {all -> 0x05b2, blocks: (B:392:0x001d, B:394:0x0025, B:397:0x0039, B:399:0x0051, B:400:0x005e, B:402:0x0064, B:404:0x0077, B:406:0x0087, B:408:0x0095, B:409:0x00a6, B:411:0x00ac, B:413:0x00bf, B:415:0x00d1, B:417:0x00d7, B:419:0x00e0, B:421:0x00e9, B:424:0x00f5, B:427:0x00ff, B:429:0x010c, B:435:0x011a, B:436:0x011c, B:438:0x0124, B:434:0x0117, B:439:0x0128, B:441:0x013a, B:442:0x014a, B:443:0x0156, B:445:0x015c, B:447:0x0175, B:450:0x0181, B:453:0x0188, B:456:0x0199, B:459:0x01ad, B:462:0x01be, B:464:0x01c8, B:639:0x0577, B:465:0x01d2, B:467:0x01d9, B:483:0x01fa, B:484:0x01fd, B:485:0x0236, B:487:0x023c, B:488:0x0240, B:490:0x0246, B:493:0x0255, B:495:0x025d, B:497:0x0266, B:499:0x026c, B:500:0x0270, B:502:0x0276, B:504:0x027f, B:506:0x0285, B:507:0x0289, B:509:0x02a8, B:511:0x02b2, B:523:0x02d9, B:525:0x02df, B:527:0x02e7, B:528:0x02ee, B:530:0x02f4, B:531:0x02fb, B:533:0x0301, B:539:0x030e, B:541:0x0314, B:543:0x034d, B:544:0x0357, B:545:0x035f, B:547:0x0365, B:549:0x0379, B:551:0x0383, B:552:0x0390, B:553:0x0394, B:555:0x039a, B:556:0x03a2, B:558:0x03b0, B:562:0x03be, B:564:0x03c4, B:567:0x03cc, B:569:0x03da, B:570:0x03dc, B:572:0x03f2, B:574:0x03fb, B:576:0x0401, B:577:0x0409, B:579:0x040f, B:580:0x0416, B:592:0x048b, B:593:0x048d, B:582:0x043f, B:583:0x0444, B:585:0x044f, B:586:0x0456, B:588:0x0470, B:589:0x0477, B:512:0x02b7, B:514:0x02bd, B:516:0x02c6, B:492:0x0253, B:594:0x0495, B:596:0x04a2, B:598:0x04b1, B:600:0x04b7, B:601:0x04bb, B:603:0x04c1, B:605:0x04ca, B:607:0x04d0, B:608:0x04d4, B:610:0x04e2, B:612:0x04e8, B:614:0x04ee, B:616:0x04f7, B:619:0x0502, B:621:0x0512, B:622:0x0514, B:623:0x051b, B:624:0x0520, B:626:0x0530, B:628:0x0539, B:630:0x0544, B:632:0x054a, B:634:0x0563, B:636:0x056d, B:637:0x056f, B:641:0x0581, B:642:0x0589, B:644:0x0598, B:647:0x059f, B:640:0x057e), top: B:708:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0598 A[Catch: all -> 0x05b2, TryCatch #0 {all -> 0x05b2, blocks: (B:392:0x001d, B:394:0x0025, B:397:0x0039, B:399:0x0051, B:400:0x005e, B:402:0x0064, B:404:0x0077, B:406:0x0087, B:408:0x0095, B:409:0x00a6, B:411:0x00ac, B:413:0x00bf, B:415:0x00d1, B:417:0x00d7, B:419:0x00e0, B:421:0x00e9, B:424:0x00f5, B:427:0x00ff, B:429:0x010c, B:435:0x011a, B:436:0x011c, B:438:0x0124, B:434:0x0117, B:439:0x0128, B:441:0x013a, B:442:0x014a, B:443:0x0156, B:445:0x015c, B:447:0x0175, B:450:0x0181, B:453:0x0188, B:456:0x0199, B:459:0x01ad, B:462:0x01be, B:464:0x01c8, B:639:0x0577, B:465:0x01d2, B:467:0x01d9, B:483:0x01fa, B:484:0x01fd, B:485:0x0236, B:487:0x023c, B:488:0x0240, B:490:0x0246, B:493:0x0255, B:495:0x025d, B:497:0x0266, B:499:0x026c, B:500:0x0270, B:502:0x0276, B:504:0x027f, B:506:0x0285, B:507:0x0289, B:509:0x02a8, B:511:0x02b2, B:523:0x02d9, B:525:0x02df, B:527:0x02e7, B:528:0x02ee, B:530:0x02f4, B:531:0x02fb, B:533:0x0301, B:539:0x030e, B:541:0x0314, B:543:0x034d, B:544:0x0357, B:545:0x035f, B:547:0x0365, B:549:0x0379, B:551:0x0383, B:552:0x0390, B:553:0x0394, B:555:0x039a, B:556:0x03a2, B:558:0x03b0, B:562:0x03be, B:564:0x03c4, B:567:0x03cc, B:569:0x03da, B:570:0x03dc, B:572:0x03f2, B:574:0x03fb, B:576:0x0401, B:577:0x0409, B:579:0x040f, B:580:0x0416, B:592:0x048b, B:593:0x048d, B:582:0x043f, B:583:0x0444, B:585:0x044f, B:586:0x0456, B:588:0x0470, B:589:0x0477, B:512:0x02b7, B:514:0x02bd, B:516:0x02c6, B:492:0x0253, B:594:0x0495, B:596:0x04a2, B:598:0x04b1, B:600:0x04b7, B:601:0x04bb, B:603:0x04c1, B:605:0x04ca, B:607:0x04d0, B:608:0x04d4, B:610:0x04e2, B:612:0x04e8, B:614:0x04ee, B:616:0x04f7, B:619:0x0502, B:621:0x0512, B:622:0x0514, B:623:0x051b, B:624:0x0520, B:626:0x0530, B:628:0x0539, B:630:0x0544, B:632:0x054a, B:634:0x0563, B:636:0x056d, B:637:0x056f, B:641:0x0581, B:642:0x0589, B:644:0x0598, B:647:0x059f, B:640:0x057e), top: B:708:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:705:0x0758  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        MutableLiveData mutableLiveData;
        boolean z;
        C22G c22g;
        EnumC94414bQ enumC94414bQApw;
        C26145CUa c26145CUa;
        C30353EJl c30353EJl;
        C22G c22g2;
        Object objValueOf;
        HT4 ht4A0I;
        C31325Ekk c31325Ekk;
        C31334Ekt c31334Ekt;
        List listA0e;
        InterfaceC44249KtV interfaceC44249KtVBGv;
        boolean z2;
        EnumC32535FOl enumC32535FOlValueOf;
        EEv eEv;
        C31329Eko c31329EkoA0x;
        String strA0t;
        Long lA0g;
        Long lA0g2;
        C2TI c2ti;
        C31328Ekn c31328EknA0w;
        String strA0t2;
        Long lA0g3;
        C30246EEu c30246EEuA02;
        String strA0z;
        String strA0t3;
        Long lA0g4;
        String strA0z2;
        String strA0t4;
        String strA0t5;
        Long lA0g5;
        String strA0t6;
        Long lA0g6;
        String strA0t7;
        String strA0t8;
        Integer num;
        InterfaceC44249KtV interfaceC44249KtVBGv2;
        switch (this.f1835$t) {
            case 0:
                if (interfaceC50532OXf != null) {
                    Object objBAr = interfaceC50532OXf.BAr();
                    HT4 ht4 = (HT4) objBAr;
                    if (ht4 == null || AbstractC165607oQ.A0x(ht4, C31077Egg.class, 1754948465, -1277396087).isEmpty() || (enumC94414bQApw = interfaceC50532OXf.Apw()) == EnumC94414bQ.A07) {
                        C22G c22gA0G = AbstractC22357AkI.A0G(((C26145CUa) this.A03).A03);
                        mutableLiveData = (MutableLiveData) this.A01;
                        z = false;
                        c22g = c22gA0G;
                    } else {
                        z = true;
                        if (enumC94414bQApw != EnumC94414bQ.A06) {
                            c26145CUa = (C26145CUa) this.A03;
                        } else {
                            if (objBAr == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ImmutableMap immutableMapA00 = AbstractC33140Fkd.A00((C31076Egf) AbstractC165607oQ.A0H((HT4) AbstractC12100Xa.A0U(AbstractC165607oQ.A0x(ht4, C31077Egg.class, 1754948465, -1277396087)), C31076Egf.class, -1617913894, 9800360));
                            c26145CUa = (C26145CUa) this.A03;
                            FbUserSession fbUserSession = (FbUserSession) this.A00;
                            C2MQ c2mqA0n = ECF.A0n((ThreadSummary) this.A02);
                            c2mqA0n.A0F(immutableMapA00);
                            ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
                            ((C101074nl) AbstractC29061Hl.A06(fbUserSession, 98466)).A0c(threadSummaryA0q);
                            ((C1OF) C273418w.A0D(c26145CUa.A04)).A09(fbUserSession, threadSummaryA0q.A0i, "MagicWordsRepository");
                        }
                        C22G c22gA0G2 = AbstractC22357AkI.A0G(c26145CUa.A03);
                        mutableLiveData = (MutableLiveData) this.A01;
                        c22g = c22gA0G2;
                    }
                    objValueOf = Boolean.valueOf(z);
                    c22g2 = c22g;
                    break;
                }
                break;
            case 1:
                EJW ejw = (EJW) this.A03;
                C30355EJn c30355EJnA0w = (interfaceC50532OXf == null || (c30353EJl = (C30353EJl) interfaceC50532OXf.BAr()) == null) ? null : c30353EJl.A0w();
                EJX ejx = (EJX) this.A01;
                EJW.A01((FbUserSession) this.A00, c30355EJnA0w, ejx, ejw);
                ((EGJ) this.A02).A1f(ejx.A00);
                return;
            case 2:
                if (interfaceC50532OXf != null && (ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf)) != null && !AbstractC165607oQ.A0x(ht4A0I, C30953Eeg.class, 1754948465, -1885562332).isEmpty() && interfaceC50532OXf.Apw() != EnumC94414bQ.A07) {
                    HT4 ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0I, C30953Eeg.class, 1754948465, -1885562332), 0);
                    if (ht4A0G == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ImmutableList immutableListA0c = ht4A0G.A0c(-1928147864, C30952Eef.class, 979781411);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    Iterator<E> it = immutableListA0c.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0J = C18N.A0J(AbstractC93734aB.A0V(it), C30951Eee.class, 954925063, -1558559146);
                        if (ht4A0J != null) {
                            arrayListA0y.add(AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, 794436917, -1030923629));
                        }
                    }
                    C26169CVr c26169CVr = (C26169CVr) this.A03;
                    MessagesCollection messagesCollectionA07 = ((C34440GSa) C273418w.A0D(c26169CVr.A01)).A07((FbUserSession) this.A00, (ThreadKey) this.A02, ECH.A0i(c26169CVr.A04), ImmutableList.copyOf((Collection) arrayListA0y), false, false);
                    C22G c22gA0G3 = AbstractC22357AkI.A0G(c26169CVr.A03);
                    mutableLiveData = (MutableLiveData) this.A01;
                    C24750yX.A0F(messagesCollectionA07);
                    C5M c5m = new C5M();
                    c5m.A00 = messagesCollectionA07;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objValueOf = c5m;
                    c22g2 = c22gA0G3;
                    break;
                } else {
                    C22G c22gA0G4 = AbstractC22357AkI.A0G(((C26169CVr) this.A03).A03);
                    mutableLiveData = (MutableLiveData) this.A01;
                    objValueOf = C5N.A00;
                    c22g2 = c22gA0G4;
                    break;
                }
            default:
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                C32787Fbn c32787Fbn = (C32787Fbn) this.A03;
                C31768EsK c31768EsK = (C31768EsK) this.A01;
                Object c0ak = null;
                if (interfaceC50532OXf != null) {
                    try {
                        C23760BKr c23760BKr = (C23760BKr) interfaceC50532OXf.BAr();
                        if (c23760BKr != null) {
                            GJW gjw = C31760EsA.A05;
                            FbUserSession fbUserSession2 = c32787Fbn.A01;
                            GPf gPf = c32787Fbn.A05;
                            String strA00 = AbstractC33301FnH.A00(EnumC32535FOl.A04._loggingName);
                            if (strA00 == null) {
                                strA00 = "";
                            }
                            gPf.A03 = new ELV(strA00);
                            C31334Ekt c31334Ekt2 = (C31334Ekt) c23760BKr.A0L(-236375919, C31334Ekt.class, 117877730);
                            EEv eEvA01 = null;
                            Integer numValueOf = null;
                            eEvA01 = null;
                            eEvA01 = null;
                            if (c31334Ekt2 != null) {
                                Iterator<E> it2 = AbstractC22354AkF.A0q(c31334Ekt2, C31333Eks.class, -2116760537).iterator();
                                while (it2.hasNext()) {
                                    C31332Ekr c31332Ekr = (C31332Ekr) ((C31333Eks) it2.next()).A0T(C31332Ekr.class, 88830102);
                                    if (c31332Ekr != null && (c31325Ekk = (C31325Ekk) c31332Ekr.A0L(69151746, C31325Ekk.class, -388777820)) != null) {
                                        c31334Ekt = (C31334Ekt) c23760BKr.A0L(-236375919, C31334Ekt.class, 117877730);
                                        if (c31334Ekt != null) {
                                            ImmutableList immutableListA0b = c31334Ekt.A0b(-2116760537, C31333Eks.class);
                                            ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0b);
                                            Iterator<E> it3 = immutableListA0b.iterator();
                                            while (it3.hasNext()) {
                                                C31332Ekr c31332Ekr2 = (C31332Ekr) ((C31333Eks) it3.next()).A0T(C31332Ekr.class, 88830102);
                                                if (c31332Ekr2 != null) {
                                                    arrayListA0y2.add(AbstractC165607oQ.A0x(c31332Ekr2, C31677Eqe.class, 1252597855, 1496216316));
                                                }
                                            }
                                            ArrayList arrayListA1T = AnonymousClass177.A1T(arrayListA0y2);
                                            if (c31325Ekk != null && (strA0t7 = c31325Ekk.A0t(-243562735)) != null && (strA0t8 = c31325Ekk.A0t(332531117)) != null) {
                                                String strA0t9 = c31325Ekk.A0t(1763018969);
                                                if (strA0t9 == null) {
                                                    strA0t9 = "";
                                                }
                                                String strA0t10 = c31325Ekk.A0t(1762784166);
                                                String str = strA0t10 != null ? strA0t10 : "";
                                                FM6 fm6 = (FM6) c31325Ekk.A0h(FM6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 372840943);
                                                if (fm6 != null) {
                                                    int iOrdinal = fm6.ordinal();
                                                    if (iOrdinal == 1) {
                                                        num = C0RG.A01;
                                                    } else if (iOrdinal != 2) {
                                                        numValueOf = null;
                                                    } else {
                                                        num = C0RG.A00;
                                                    }
                                                    numValueOf = Integer.valueOf(AbstractC22358AkJ.A1Z(num.intValue()) ? 1 : 0);
                                                }
                                                C32731FaG c32731FaG = new C32731FaG();
                                                c32731FaG.A04 = strA0t7;
                                                c32731FaG.A03 = strA0t8;
                                                c32731FaG.A02 = strA0t9;
                                                c32731FaG.A01 = str;
                                                c32731FaG.A00 = numValueOf;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C30246EEu c30246EEuA05 = C30246EEu.A05(ClientDataSourceIdentifier.A10, C51b.A0T);
                                                c30246EEuA05.A00 = c32731FaG;
                                                eEvA01 = EEv.A01(EL0.A0E, c30246EEuA05);
                                            }
                                            List listA1F = AbstractC16250gj.A1F(eEvA01);
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Iterator it4 = arrayListA1T.iterator();
                                            while (it4.hasNext()) {
                                                C31677Eqe c31677Eqe = (C31677Eqe) it4.next();
                                                C24750yX.A0F(c31677Eqe);
                                                C31331Ekq c31331Ekq = (C31331Ekq) c31677Eqe.A0L(-849141943, C31331Ekq.class, -223737241);
                                                if (c31331Ekq != null) {
                                                    String strA0t11 = c31331Ekq.A0t(1273617316);
                                                    if (strA0t11 == null) {
                                                        strA0t11 = "";
                                                    }
                                                    String strA002 = AbstractC33301FnH.A00(strA0t11);
                                                    if (strA002 == null) {
                                                        strA002 = "";
                                                    }
                                                    ELV elv = new ELV(strA002);
                                                    gPf.A03 = elv;
                                                    String strA0t12 = c31331Ekq.A0t(1615086568);
                                                    if (strA0t12 == null) {
                                                        strA0t12 = "";
                                                    }
                                                    Integer numA00 = AbstractC33314FnU.A00(gPf.A03.AxF());
                                                    String strA0t13 = c31331Ekq.A0t(1516249966);
                                                    if (strA0t13 == null) {
                                                        strA0t13 = "";
                                                    }
                                                    G3Q g3qA00 = G3Q.A00(gPf.A03, numA00, strA0t12, strA0t13);
                                                    String strA0t14 = c31331Ekq.A0t(1273617316);
                                                    if (strA0t14 == null) {
                                                        strA0t14 = "";
                                                    }
                                                    try {
                                                        enumC32535FOlValueOf = EnumC32535FOl.valueOf(AbstractC93754aD.A0t(strA0t14));
                                                    } catch (IllegalArgumentException unused) {
                                                        enumC32535FOlValueOf = null;
                                                    }
                                                    eEv = new EEv(elv, enumC32535FOlValueOf, g3qA00, null, null);
                                                } else {
                                                    C31328Ekn c31328EknA0w2 = c31677Eqe.A0w();
                                                    if (c31328EknA0w2 != null) {
                                                        int intValue = c31328EknA0w2.getIntValue(-537064932);
                                                        if (intValue != 1 && intValue != 2) {
                                                            if (intValue != 3) {
                                                                if (intValue != 4) {
                                                                    if (intValue == 5) {
                                                                        C31328Ekn c31328EknA0w3 = c31677Eqe.A0w();
                                                                        Integer numA0q = c31328EknA0w3 != null ? ECH.A0q(c31328EknA0w3, -537064932) : null;
                                                                        C31328Ekn c31328EknA0w4 = c31677Eqe.A0w();
                                                                        if (c31328EknA0w4 == null || (c2ti = (C2TI) c31328EknA0w4.A0h(C2TI.A0W, 1931046991)) == null) {
                                                                            c2ti = C2TI.A0W;
                                                                        }
                                                                        FbUserSession fbUserSession3 = gPf.A00;
                                                                        C31328Ekn c31328EknA0w5 = c31677Eqe.A0w();
                                                                        long jLongValue = (c31328EknA0w5 == null || (strA0t5 = c31328EknA0w5.A0t(-1819551619)) == null || (lA0g5 = AbstractC18180ln.A0g(strA0t5)) == null) ? -1L : lA0g5.longValue();
                                                                        C31329Eko c31329EkoA0x2 = c31677Eqe.A0x();
                                                                        long jLongValue2 = ((c31329EkoA0x2 == null || (strA0t4 = c31329EkoA0x2.A0t(1333068768)) == null || (lA0g3 = AbstractC18180ln.A0g(strA0t4)) == null) && ((c31328EknA0w = c31677Eqe.A0w()) == null || (strA0t2 = c31328EknA0w.A0t(-1819551619)) == null || (lA0g3 = AbstractC18180ln.A0g(strA0t2)) == null)) ? -1L : lA0g3.longValue();
                                                                        C273418w.A0G(gPf.A02);
                                                                        ThreadKey threadKeyA00 = GPf.A00(c2ti, fbUserSession3, gPf, numA0q, jLongValue, jLongValue2, C18N.A1X(AbstractC93734aB.A0o(fbUserSession3, 0), 72342084082933983L));
                                                                        if (threadKeyA00 != null) {
                                                                            ThreadSummary threadSummaryA01 = GPf.A01(threadKeyA00, c31677Eqe);
                                                                            C31330Ekp c31330EkpA0y = c31677Eqe.A0y();
                                                                            if (c31330EkpA0y == null || (strA0z = ECG.A0z(c31330EkpA0y)) == null || strA0z.length() == 0) {
                                                                                G60 g60 = new G60();
                                                                                C31330Ekp c31330EkpA0y2 = c31677Eqe.A0y();
                                                                                g60.A00 = c31330EkpA0y2 != null ? c31330EkpA0y2.getIntValue(1972790805) : 0;
                                                                                C51b c51bA01 = C1070551c.A01(threadSummaryA01);
                                                                                g60.A03 = c51bA01;
                                                                                C2N6.A07(c51bA01, "resultType");
                                                                                g60.A02 = threadSummaryA01;
                                                                                C2N6.A07(threadSummaryA01, "threadSummary");
                                                                                C31328Ekn c31328EknA0w6 = c31677Eqe.A0w();
                                                                                g60.A08 = c31328EknA0w6 != null ? c31328EknA0w6.A0t(1116694660) : null;
                                                                                c30246EEuA02 = C30246EEu.A02(null, ClientDataSourceIdentifier.A07, C51b.A0K, new MessageSearchThreadModel(g60));
                                                                            } else {
                                                                                C31330Ekp c31330EkpA0y3 = c31677Eqe.A0y();
                                                                                String strA0t15 = c31330EkpA0y3 != null ? c31330EkpA0y3.A0t(-734848570) : null;
                                                                                C31330Ekp c31330EkpA0y4 = c31677Eqe.A0y();
                                                                                String strA0t16 = c31330EkpA0y4 != null ? c31330EkpA0y4.A0t(876023251) : null;
                                                                                ImmutableList.Builder builder = ImmutableList.builder();
                                                                                if (strA0t15 != null && strA0t15.length() != 0 && strA0t16 != null && strA0t16.length() != 0) {
                                                                                    Object[] array = AbstractC18130li.A0N(AbstractC93744aC.A0r(strA0t15), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0).toArray(new String[0]);
                                                                                    Object[] array2 = AbstractC18130li.A0N(AbstractC93744aC.A0r(strA0t16), new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0).toArray(new String[0]);
                                                                                    C24750yX.A0G(array, 0);
                                                                                    C24750yX.A0G(array2, 1);
                                                                                    int iMin = Math.min(array.length, array2.length);
                                                                                    ArrayList arrayListA0u = AnonymousClass001.A0u(iMin);
                                                                                    for (int i = 0; i < iMin; i++) {
                                                                                        AbstractC22356AkH.A1V(array[i], array2[i], arrayListA0u);
                                                                                    }
                                                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                                    Iterator it5 = arrayListA0u.iterator();
                                                                                    while (it5.hasNext()) {
                                                                                        C03R c03r = (C03R) it5.next();
                                                                                        String str2 = (String) c03r.first;
                                                                                        String str3 = (String) c03r.second;
                                                                                        Integer numA0e = AbstractC18180ln.A0e(str2);
                                                                                        if (numA0e != null) {
                                                                                            int iIntValue = numA0e.intValue();
                                                                                            Integer numA0e2 = AbstractC18180ln.A0e(str3);
                                                                                            if (numA0e2 != null) {
                                                                                                arrayListA0t2.add(new MessageSearchMatchRangesModel(numA0e2.intValue(), iIntValue));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    Iterator it6 = arrayListA0t2.iterator();
                                                                                    while (it6.hasNext()) {
                                                                                        builder.add(it6.next());
                                                                                    }
                                                                                }
                                                                                ImmutableList immutableListA01 = C1C4.A01(builder);
                                                                                Boolean bool = Boolean.FALSE;
                                                                                String str4 = "";
                                                                                C31328Ekn c31328EknA0w7 = c31677Eqe.A0w();
                                                                                String strA0t17 = c31328EknA0w7 != null ? c31328EknA0w7.A0t(1116694660) : null;
                                                                                if (strA0t17 == null) {
                                                                                    strA0t17 = "";
                                                                                }
                                                                                C31330Ekp c31330EkpA0y5 = c31677Eqe.A0y();
                                                                                if (c31330EkpA0y5 != null && (strA0z2 = ECG.A0z(c31330EkpA0y5)) != null) {
                                                                                    str4 = strA0z2;
                                                                                }
                                                                                C51b c51bA012 = ECH.A0R(gPf.A02).A0F(gPf.A00) ? C51b.A0K : C1070551c.A01(threadSummaryA01);
                                                                                C2N6.A07(c51bA012, "resultType");
                                                                                String string = threadSummaryA01.A0i.toString();
                                                                                C2N6.A07(string, "threadKey");
                                                                                C31330Ekp c31330EkpA0y6 = c31677Eqe.A0y();
                                                                                long jA07 = (c31330EkpA0y6 == null || (strA0t3 = c31330EkpA0y6.A0t(200672990)) == null || (lA0g4 = AbstractC18180ln.A0g(strA0t3)) == null) ? 0L : AbstractC93734aB.A07(lA0g4.longValue());
                                                                                C31328Ekn c31328EknA0w8 = c31677Eqe.A0w();
                                                                                c30246EEuA02 = C30246EEu.A01(null, ClientDataSourceIdentifier.A07, C51b.A0K, new MessageSearchMessageModel(threadSummaryA01, c51bA012, immutableListA01, bool, null, null, c31328EknA0w8 != null ? c31328EknA0w8.A0t(1116694660) : null, strA0t17, str4, null, null, null, null, null, string, jA07, false));
                                                                            }
                                                                            if (c31768EsK != null) {
                                                                                c30246EEuA02.A01 = c31768EsK;
                                                                            }
                                                                            eEv = EEv.A00(gPf.A03, null, c30246EEuA02);
                                                                        }
                                                                    } else if (intValue != 16) {
                                                                        if (intValue != 17) {
                                                                            if (intValue != 23) {
                                                                                switch (intValue) {
                                                                                    case 12:
                                                                                    case 13:
                                                                                    case 14:
                                                                                        break;
                                                                                    default:
                                                                                        C33886Fxb c33886Fxb = (C33886Fxb) C273418w.A0D(gPf.A01);
                                                                                        int intValue2 = c31328EknA0w2.getIntValue(-537064932);
                                                                                        C18960nH.A0E("QuickPerformanceLogger", AbstractC10760Rg.A0V("Unknown SearchResultType: ", intValue2));
                                                                                        C0M4 c0m4 = c33886Fxb.A00.A00;
                                                                                        C18N.A0W(c0m4).markerStart(282145108, 0);
                                                                                        C18N.A0W(c0m4).markerAnnotate(282145108, 0, "result_type", intValue2);
                                                                                        C18N.A0W(c0m4).markerEnd(282145108, 0, (short) 2);
                                                                                        continue;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C2TI c2ti2 = (C2TI) c31328EknA0w2.A0h(C2TI.A0W, 1931046991);
                                                            if (c2ti2 != null) {
                                                                Integer numA0q2 = ECH.A0q(c31328EknA0w2, -537064932);
                                                                FbUserSession fbUserSession4 = gPf.A00;
                                                                String strA0t18 = c31328EknA0w2.A0t(-1819551619);
                                                                long jLongValue3 = (strA0t18 == null || (lA0g2 = AbstractC18180ln.A0g(strA0t18)) == null) ? -1L : lA0g2.longValue();
                                                                C31329Eko c31329EkoA0x3 = c31677Eqe.A0x();
                                                                ThreadKey threadKeyA002 = GPf.A00(c2ti2, fbUserSession4, gPf, numA0q2, jLongValue3, (c31329EkoA0x3 == null || (strA0t = c31329EkoA0x3.A0t(1333068768)) == null || (lA0g = AbstractC18180ln.A0g(strA0t)) == null) ? -1L : lA0g.longValue(), true);
                                                                if (threadKeyA002 != null) {
                                                                    if (threadKeyA002.A12() && (c31329EkoA0x = c31677Eqe.A0x()) != null && c31329EkoA0x.getBooleanValue(-245399544)) {
                                                                        eEv = GPf.A02(c31768EsK, c31677Eqe, gPf);
                                                                    } else {
                                                                        ThreadSummary threadSummaryA012 = GPf.A01(threadKeyA002, c31677Eqe);
                                                                        C30246EEu c30246EEuA00 = C30246EEu.A00(null, threadSummaryA012, ClientDataSourceIdentifier.A07, C1070551c.A01(threadSummaryA012));
                                                                        if (c31768EsK != null) {
                                                                            c30246EEuA00.A01 = c31768EsK;
                                                                        }
                                                                        eEv = EEv.A00(gPf.A03, null, c30246EEuA00);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        eEv = GPf.A02(c31768EsK, c31677Eqe, gPf);
                                                    } else {
                                                        C31326Ekl c31326Ekl = (C31326Ekl) c31677Eqe.A0L(-1264878818, C31326Ekl.class, 1535743278);
                                                        if (c31326Ekl != null && (strA0t6 = c31326Ekl.A0t(-1649486200)) != null) {
                                                            Integer num2 = C0RG.A01;
                                                            String strA0t19 = c31326Ekl.A0t(-948826733);
                                                            if (strA0t19 != null && (lA0g6 = AbstractC18180ln.A0g(strA0t19)) != null) {
                                                                long jLongValue4 = lA0g6.longValue();
                                                                C18P.A1I(strA0t6, num2);
                                                                G3O g3o = new G3O();
                                                                g3o.A03 = strA0t6;
                                                                g3o.A01 = num2;
                                                                g3o.A02 = "";
                                                                g3o.A00 = jLongValue4;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C30246EEu c30246EEuA04 = C30246EEu.A04(g3o, ClientDataSourceIdentifier.A07, C51b.A03);
                                                                if (c31768EsK != null) {
                                                                    c30246EEuA04.A01 = c31768EsK;
                                                                }
                                                                eEv = EEv.A00(gPf.A03, null, c30246EEuA04);
                                                            }
                                                        }
                                                    }
                                                }
                                                if (eEv != null) {
                                                    arrayListA0t.add(eEv);
                                                }
                                            }
                                            listA0e = AbstractC12100Xa.A0e(arrayListA0t, listA1F);
                                        } else {
                                            listA0e = C17700kr.A00;
                                        }
                                        C31760EsA c31760EsAA01 = gjw.A01(fbUserSession2, listA0e);
                                        interfaceC44249KtVBGv = interfaceC50532OXf.BGv();
                                        z2 = false;
                                        if (interfaceC44249KtVBGv != null && interfaceC44249KtVBGv.isFinal()) {
                                            z2 = true;
                                        }
                                        c0ak = new C43241vC(interfaceC89424Fb.DGA(new BTN(19, c31760EsAA01, z2)));
                                    }
                                }
                                c31325Ekk = null;
                                c31334Ekt = (C31334Ekt) c23760BKr.A0L(-236375919, C31334Ekt.class, 117877730);
                                if (c31334Ekt != null) {
                                }
                                C31760EsA c31760EsAA012 = gjw.A01(fbUserSession2, listA0e);
                                interfaceC44249KtVBGv = interfaceC50532OXf.BGv();
                                z2 = false;
                                if (interfaceC44249KtVBGv != null) {
                                    z2 = true;
                                }
                                c0ak = new C43241vC(interfaceC89424Fb.DGA(new BTN(19, c31760EsAA012, z2)));
                            } else {
                                c31325Ekk = null;
                                c31334Ekt = (C31334Ekt) c23760BKr.A0L(-236375919, C31334Ekt.class, 117877730);
                                if (c31334Ekt != null) {
                                }
                                C31760EsA c31760EsAA0122 = gjw.A01(fbUserSession2, listA0e);
                                interfaceC44249KtVBGv = interfaceC50532OXf.BGv();
                                z2 = false;
                                if (interfaceC44249KtVBGv != null) {
                                }
                                c0ak = new C43241vC(interfaceC89424Fb.DGA(new BTN(19, c31760EsAA0122, z2)));
                            }
                        }
                    } catch (Throwable th) {
                        c0ak = new C0AK(th);
                    }
                }
                if ((!(c0ak instanceof C0AK)) && interfaceC50532OXf != null && (interfaceC44249KtVBGv2 = interfaceC50532OXf.BGv()) != null && interfaceC44249KtVBGv2.isFinal()) {
                    interfaceC89424Fb.AGG(null);
                }
                Function1 function1 = (Function1) this.A02;
                Throwable thA00 = C0AW.A00(c0ak);
                if (thA00 != null) {
                    function1.invoke(thA00);
                    interfaceC89424Fb.AGG(thA00);
                    return;
                }
                return;
        }
        c22g2.A00(mutableLiveData, objValueOf);
    }
}
