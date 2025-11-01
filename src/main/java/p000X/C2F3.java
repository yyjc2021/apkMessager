package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.requestprioritization.FBHttpPriorityContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.params.HttpClientParams;

/* renamed from: X.2F3 */
/* loaded from: classes2.dex */
public final class C2F3 extends C4GP {
    public final C273418w A03;
    public final C273418w A05;
    public final C273418w A08;
    public final Map A0B;
    public final Set A0C;
    public final C273418w A0D;
    public final C273418w A09 = C273518x.A00(49259);
    public final C273418w A01 = C273518x.A00(131140);
    public final C273418w A04 = C273518x.A00(16900);
    public final C273418w A07 = C273518x.A00(16903);
    public final C273418w A0A = C273518x.A00(16901);
    public final C273418w A00 = C273518x.A00(65870);
    public final C273418w A02 = C273518x.A00(16831);
    public final C273418w A06 = C273518x.A00(65750);

    public C2F3() {
        Set setA02 = C272118f.A02(46);
        C24750yX.A0C(setA02);
        this.A0C = setA02;
        this.A0D = C273518x.A00(131091);
        this.A05 = C273518x.A00(32784);
        this.A08 = C273518x.A00(65733);
        this.A03 = C273518x.A00(65727);
        this.A0B = new LinkedHashMap();
    }

    public static final InterfaceC90164Io A00(C2F3 c2f3) {
        return (InterfaceC90164Io) c2f3.A0D.A00.get();
    }

    private final void A01(C42z c42z, Set set, int i) {
        CallerContext callerContext;
        if (((MobileConfigUnsafeContext) A00(this)).Ac4(36310688616350968L)) {
            callerContext = c42z.A03;
        } else {
            Object obj = ((C46J) ((C4N3) c42z).A03).A08;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.common.callercontext.CallerContext");
            callerContext = (CallerContext) obj;
        }
        if (callerContext == null) {
            callerContext = CallerContext.A08;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C4J3 c4j3 = (C4J3) it.next();
            C4Hb c4Hb = ((C4N3) c42z).A03;
            C2CD c2cd = ((C46J) c4Hb).A07;
            C24750yX.A0F(callerContext);
            boolean zBaC = c4Hb.BaC();
            boolean z = false;
            if (c42z.A01 != -1) {
                z = true;
            }
            c4j3.CH5(callerContext, c2cd, i, zBaC, z);
        }
    }

    public static final void A02(C2F3 c2f3, String str, int i) {
        Map map = c2f3.A0B;
        synchronized (map) {
            Set<C85723yy> set = (Set) map.get(str);
            if (set != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(set);
                for (C85723yy c85723yy : set) {
                    C61402qR c61402qR = c85723yy.A01;
                    C61252q9 c61252q9 = FBHttpPriorityContext.Companion;
                    FBHttpPriorityContext fBHttpPriorityContextA00 = C61252q9.A00(c61402qR);
                    fBHttpPriorityContextA00.setDistanceToViewport(i);
                    ((TigonHttpClientAdapterImpl) c85723yy.A00.A03.get()).updateHttpPriorityContext(c61402qR.A03, fBHttpPriorityContextA00);
                    arrayListA1R.add(C0Es.A00);
                }
            }
        }
    }

    private final void A03(C4Hb c4Hb, Object obj, String str) {
        if (!((MobileConfigUnsafeContext) A00(this)).Ac4(36312432365868217L) || obj == null) {
            return;
        }
        c4Hb.Ck4(str, obj);
    }

    private final boolean A04(Object obj) {
        CallerContext callerContext;
        if ((obj instanceof CallerContext) && (callerContext = (CallerContext) obj) != null) {
            String str = callerContext.A04;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            if (str.equals("disable_cdn_rmd_tag")) {
                return false;
            }
        }
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36317242727674034L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String[] A05(Object obj, Object obj2) {
        String[] strArr = new String[4];
        strArr[0] = obj;
        strArr[1] = obj2;
        return strArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String[] A06(Object obj, Object obj2) {
        String[] strArr = new String[3];
        strArr[0] = obj;
        strArr[1] = obj2;
        return strArr;
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ C4N3 A07(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C24750yX.A0G(interfaceC877346o, 0);
        C24750yX.A0G(c4Hb, 1);
        return new C42z(interfaceC877346o, c4Hb, ((C0Js) this.A06.A00.get()).now());
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ Map A08(C4N3 c4n3, int i) {
        String str;
        C42z c42z = (C42z) c4n3;
        C24750yX.A0G(c42z, 0);
        long j = c42z.A00;
        long j2 = c42z.A05;
        long j3 = j - j2;
        long j4 = c42z.A01 - j2;
        C0M4 c0m4 = this.A02.A00;
        double dA02 = ((FbDataConnectionManager) c0m4.get()).A02();
        Integer num = c42z.A04;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("responseLatency", String.valueOf(j3));
        builderA0O.put("result_content_length", String.valueOf(i));
        builderA0O.put("rtt_ms", String.valueOf(((FbDataConnectionManager) c0m4.get()).A03()));
        builderA0O.put("average_bandwidth_kbit", String.valueOf(dA02));
        builderA0O.put("dropped_bytes", String.valueOf(0L));
        if (c42z.A01 != -1) {
            builderA0O.put("cancellation_time_ms", String.valueOf(j4));
        }
        if (num != C0RG.A0u && num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "FB_CDN_CACHE_MISS";
                    break;
                case 2:
                    str = "AKAMAI_CDN_CACHE_EDGE_HIT";
                    break;
                case 3:
                    str = "AKAMAI_CDN_CACHE_MIDGRESS_HIT";
                    break;
                case 4:
                    str = "AKAMAI_CDN_CACHE_MISS";
                    break;
                case 5:
                    str = "NO_HEADER";
                    break;
                case 6:
                    str = "NOT_IN_GK";
                    break;
                default:
                    str = "FB_CDN_CACHE_HIT";
                    break;
            }
            builderA0O.put("cdnHeaderResponse", str);
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ void A09(C4N3 c4n3, int i) {
        C42z c42z = (C42z) c4n3;
        C24750yX.A0G(c42z, 0);
        ((C0Js) this.A06.A00.get()).now();
        A01(c42z, this.A0C, i);
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C24750yX.A0G(fbUserSessionA02, 0);
        A01(c42z, AbstractC29061Hl.A07(fbUserSessionA02, 129), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:465:0x0205 A[PHI: r1
      0x0205: PHI (r1v30 java.lang.String) = 
      (r1v28 java.lang.String)
      (r1v29 java.lang.String)
      (r1v4 java.lang.String)
      (r1v4 java.lang.String)
      (r1v4 java.lang.String)
     binds: [B:462:0x01cb, B:464:0x01df, B:449:0x0185, B:454:0x01a9, B:457:0x01b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0284 A[Catch: Exception -> 0x0a68, TryCatch #3 {Exception -> 0x0a68, blocks: (B:432:0x00c7, B:435:0x00df, B:444:0x0109, B:447:0x0132, B:448:0x015d, B:450:0x0187, B:452:0x0193, B:453:0x0197, B:455:0x01ab, B:458:0x01b4, B:467:0x020a, B:468:0x0241, B:470:0x0252, B:472:0x026d, B:474:0x0274, B:673:0x0818, B:676:0x081e, B:680:0x082b, B:682:0x0831, B:683:0x0833, B:690:0x0846, B:691:0x084b, B:693:0x0850, B:695:0x0853, B:696:0x0861, B:698:0x0872, B:700:0x087c, B:701:0x0884, B:702:0x08a3, B:703:0x08a4, B:704:0x08a5, B:709:0x08b7, B:710:0x08e7, B:712:0x08ed, B:713:0x08f7, B:715:0x0906, B:717:0x090e, B:718:0x091a, B:720:0x0995, B:719:0x091d, B:722:0x099c, B:724:0x09b4, B:726:0x09ba, B:727:0x09bf, B:728:0x09c4, B:731:0x09d0, B:733:0x09d6, B:734:0x09da, B:736:0x09ee, B:737:0x09f0, B:742:0x0a04, B:758:0x0a66, B:759:0x0a67, B:743:0x0a05, B:745:0x0a16, B:748:0x0a24, B:753:0x0a30, B:754:0x0a33, B:684:0x0838, B:679:0x0826, B:477:0x0284, B:479:0x0288, B:480:0x028c, B:483:0x0296, B:485:0x02a6, B:487:0x02ae, B:489:0x02b6, B:491:0x02bd, B:493:0x02ca, B:495:0x02d2, B:496:0x02d8, B:497:0x02db, B:500:0x02e1, B:501:0x0315, B:502:0x0318, B:532:0x042c, B:535:0x0435, B:503:0x0322, B:504:0x032b, B:505:0x0332, B:506:0x033b, B:507:0x0344, B:508:0x034d, B:509:0x0356, B:510:0x0360, B:511:0x0368, B:512:0x0372, B:513:0x037c, B:514:0x0386, B:515:0x0390, B:516:0x0398, B:517:0x03a2, B:518:0x03ac, B:519:0x03b6, B:520:0x03c0, B:521:0x03ca, B:522:0x03d4, B:523:0x03dc, B:524:0x03e6, B:525:0x03ee, B:526:0x03f8, B:527:0x0402, B:528:0x040c, B:529:0x0416, B:530:0x0420, B:536:0x0439, B:645:0x0763, B:537:0x043f, B:604:0x0646, B:538:0x0445, B:625:0x06f5, B:649:0x077d, B:539:0x044f, B:540:0x0455, B:541:0x045b, B:643:0x075b, B:542:0x0465, B:543:0x046b, B:562:0x0509, B:589:0x05df, B:612:0x067e, B:544:0x0471, B:545:0x047b, B:546:0x0486, B:547:0x048c, B:548:0x0492, B:549:0x049c, B:550:0x04a2, B:551:0x04ac, B:552:0x04b4, B:553:0x04bc, B:554:0x04c2, B:555:0x04ce, B:556:0x04da, B:557:0x04e2, B:558:0x04f0, B:629:0x0709, B:559:0x04f8, B:647:0x0773, B:560:0x04fe, B:571:0x0551, B:561:0x0505, B:563:0x050d, B:564:0x051b, B:565:0x0521, B:566:0x0527, B:567:0x0533, B:568:0x0539, B:569:0x0543, B:570:0x0549, B:572:0x0557, B:573:0x0561, B:574:0x0567, B:575:0x0575, B:576:0x057a, B:577:0x0580, B:578:0x0586, B:579:0x058c, B:580:0x0592, B:581:0x059a, B:582:0x05a6, B:583:0x05ac, B:584:0x05b4, B:606:0x0651, B:585:0x05bd, B:586:0x05c7, B:587:0x05d3, B:634:0x071f, B:588:0x05db, B:590:0x05e3, B:591:0x05e7, B:592:0x05f3, B:593:0x05f9, B:594:0x05ff, B:595:0x0605, B:596:0x060a, B:597:0x0616, B:598:0x0622, B:599:0x0628, B:600:0x062e, B:603:0x0644, B:601:0x0637, B:610:0x0675, B:602:0x063e, B:605:0x064a, B:607:0x0655, B:608:0x0662, B:609:0x066f, B:611:0x0678, B:613:0x0682, B:614:0x068e, B:615:0x0698, B:616:0x06a2, B:617:0x06a8, B:618:0x06ae, B:619:0x06bc, B:627:0x06fd, B:620:0x06c5, B:621:0x06d3, B:622:0x06d9, B:623:0x06e3, B:624:0x06ea, B:626:0x06f9, B:628:0x0701, B:630:0x070c, B:631:0x0711, B:632:0x0716, B:633:0x071b, B:635:0x0723, B:636:0x0728, B:637:0x072d, B:640:0x073f, B:638:0x0733, B:639:0x073a, B:641:0x0744, B:642:0x0751, B:644:0x075f, B:646:0x0767, B:648:0x0777, B:650:0x0781, B:651:0x078b, B:652:0x0793, B:653:0x079d, B:654:0x07a9, B:655:0x07af, B:656:0x07b5, B:657:0x07bb, B:658:0x07c1, B:659:0x07c7, B:660:0x07cd, B:661:0x07d3, B:662:0x07d9, B:663:0x07df, B:664:0x07e5, B:665:0x07eb, B:666:0x07f3, B:667:0x07f9, B:668:0x0801, B:669:0x0807, B:670:0x080d, B:462:0x01cb, B:464:0x01df, B:437:0x00e4, B:439:0x00ec, B:440:0x00f3, B:442:0x0104, B:756:0x0a5e, B:738:0x09f1, B:740:0x09f7, B:741:0x09ff), top: B:767:0x00c7, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0435 A[Catch: Exception -> 0x0a68, TryCatch #3 {Exception -> 0x0a68, blocks: (B:432:0x00c7, B:435:0x00df, B:444:0x0109, B:447:0x0132, B:448:0x015d, B:450:0x0187, B:452:0x0193, B:453:0x0197, B:455:0x01ab, B:458:0x01b4, B:467:0x020a, B:468:0x0241, B:470:0x0252, B:472:0x026d, B:474:0x0274, B:673:0x0818, B:676:0x081e, B:680:0x082b, B:682:0x0831, B:683:0x0833, B:690:0x0846, B:691:0x084b, B:693:0x0850, B:695:0x0853, B:696:0x0861, B:698:0x0872, B:700:0x087c, B:701:0x0884, B:702:0x08a3, B:703:0x08a4, B:704:0x08a5, B:709:0x08b7, B:710:0x08e7, B:712:0x08ed, B:713:0x08f7, B:715:0x0906, B:717:0x090e, B:718:0x091a, B:720:0x0995, B:719:0x091d, B:722:0x099c, B:724:0x09b4, B:726:0x09ba, B:727:0x09bf, B:728:0x09c4, B:731:0x09d0, B:733:0x09d6, B:734:0x09da, B:736:0x09ee, B:737:0x09f0, B:742:0x0a04, B:758:0x0a66, B:759:0x0a67, B:743:0x0a05, B:745:0x0a16, B:748:0x0a24, B:753:0x0a30, B:754:0x0a33, B:684:0x0838, B:679:0x0826, B:477:0x0284, B:479:0x0288, B:480:0x028c, B:483:0x0296, B:485:0x02a6, B:487:0x02ae, B:489:0x02b6, B:491:0x02bd, B:493:0x02ca, B:495:0x02d2, B:496:0x02d8, B:497:0x02db, B:500:0x02e1, B:501:0x0315, B:502:0x0318, B:532:0x042c, B:535:0x0435, B:503:0x0322, B:504:0x032b, B:505:0x0332, B:506:0x033b, B:507:0x0344, B:508:0x034d, B:509:0x0356, B:510:0x0360, B:511:0x0368, B:512:0x0372, B:513:0x037c, B:514:0x0386, B:515:0x0390, B:516:0x0398, B:517:0x03a2, B:518:0x03ac, B:519:0x03b6, B:520:0x03c0, B:521:0x03ca, B:522:0x03d4, B:523:0x03dc, B:524:0x03e6, B:525:0x03ee, B:526:0x03f8, B:527:0x0402, B:528:0x040c, B:529:0x0416, B:530:0x0420, B:536:0x0439, B:645:0x0763, B:537:0x043f, B:604:0x0646, B:538:0x0445, B:625:0x06f5, B:649:0x077d, B:539:0x044f, B:540:0x0455, B:541:0x045b, B:643:0x075b, B:542:0x0465, B:543:0x046b, B:562:0x0509, B:589:0x05df, B:612:0x067e, B:544:0x0471, B:545:0x047b, B:546:0x0486, B:547:0x048c, B:548:0x0492, B:549:0x049c, B:550:0x04a2, B:551:0x04ac, B:552:0x04b4, B:553:0x04bc, B:554:0x04c2, B:555:0x04ce, B:556:0x04da, B:557:0x04e2, B:558:0x04f0, B:629:0x0709, B:559:0x04f8, B:647:0x0773, B:560:0x04fe, B:571:0x0551, B:561:0x0505, B:563:0x050d, B:564:0x051b, B:565:0x0521, B:566:0x0527, B:567:0x0533, B:568:0x0539, B:569:0x0543, B:570:0x0549, B:572:0x0557, B:573:0x0561, B:574:0x0567, B:575:0x0575, B:576:0x057a, B:577:0x0580, B:578:0x0586, B:579:0x058c, B:580:0x0592, B:581:0x059a, B:582:0x05a6, B:583:0x05ac, B:584:0x05b4, B:606:0x0651, B:585:0x05bd, B:586:0x05c7, B:587:0x05d3, B:634:0x071f, B:588:0x05db, B:590:0x05e3, B:591:0x05e7, B:592:0x05f3, B:593:0x05f9, B:594:0x05ff, B:595:0x0605, B:596:0x060a, B:597:0x0616, B:598:0x0622, B:599:0x0628, B:600:0x062e, B:603:0x0644, B:601:0x0637, B:610:0x0675, B:602:0x063e, B:605:0x064a, B:607:0x0655, B:608:0x0662, B:609:0x066f, B:611:0x0678, B:613:0x0682, B:614:0x068e, B:615:0x0698, B:616:0x06a2, B:617:0x06a8, B:618:0x06ae, B:619:0x06bc, B:627:0x06fd, B:620:0x06c5, B:621:0x06d3, B:622:0x06d9, B:623:0x06e3, B:624:0x06ea, B:626:0x06f9, B:628:0x0701, B:630:0x070c, B:631:0x0711, B:632:0x0716, B:633:0x071b, B:635:0x0723, B:636:0x0728, B:637:0x072d, B:640:0x073f, B:638:0x0733, B:639:0x073a, B:641:0x0744, B:642:0x0751, B:644:0x075f, B:646:0x0767, B:648:0x0777, B:650:0x0781, B:651:0x078b, B:652:0x0793, B:653:0x079d, B:654:0x07a9, B:655:0x07af, B:656:0x07b5, B:657:0x07bb, B:658:0x07c1, B:659:0x07c7, B:660:0x07cd, B:661:0x07d3, B:662:0x07d9, B:663:0x07df, B:664:0x07e5, B:665:0x07eb, B:666:0x07f3, B:667:0x07f9, B:668:0x0801, B:669:0x0807, B:670:0x080d, B:462:0x01cb, B:464:0x01df, B:437:0x00e4, B:439:0x00ec, B:440:0x00f3, B:442:0x0104, B:756:0x0a5e, B:738:0x09f1, B:740:0x09f7, B:741:0x09ff), top: B:767:0x00c7, inners: #2, #4 }] */
    @Override // p000X.C4GP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0A(C4N3 c4n3, InterfaceC55861RrF interfaceC55861RrF) {
        C1075553i c1075553i;
        CallerContext callerContextA0B;
        HashMap mapA03;
        String[] strArrA05;
        String hexString;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        C867842a c867842a;
        int i;
        String strA0L;
        Object obj;
        CallerContext callerContext;
        C42z c42z = (C42z) c4n3;
        C24750yX.A0G(c42z, 0);
        C4Hb c4Hb = ((C4N3) c42z).A03;
        Map mapAnh = c4Hb.Anh();
        Object obj2 = mapAnh.get("viewport");
        ContextChain contextChain = null;
        AnonymousClass431 anonymousClass431 = obj2 instanceof AnonymousClass431 ? (AnonymousClass431) obj2 : null;
        Object obj3 = mapAnh.get("scaletype");
        InterfaceC84623wX interfaceC84623wX = obj3 instanceof InterfaceC84623wX ? (InterfaceC84623wX) obj3 : null;
        Object obj4 = mapAnh.get("sizing_hint");
        AnonymousClass432 anonymousClass432 = obj4 instanceof AnonymousClass432 ? (AnonymousClass432) obj4 : null;
        if (anonymousClass431 == null || interfaceC84623wX == null) {
            c1075553i = null;
        } else {
            int i2 = anonymousClass431.A01;
            int i3 = anonymousClass431.A00;
            if (anonymousClass432 == null) {
                anonymousClass432 = AnonymousClass432.A02;
            }
            c1075553i = new C1075553i(interfaceC84623wX, anonymousClass432, i2, i3);
        }
        InterfaceC876446e interfaceC876446e = C2CW.A00;
        Uri uriA00 = c42z.A00();
        C46J c46j = (C46J) c4Hb;
        Object obj5 = c46j.A08;
        boolean z2 = obj5 instanceof CallerContext;
        if (z2 && (callerContext = (CallerContext) obj5) != null) {
            contextChain = callerContext.A01;
        }
        C4IM c4imBkR = interfaceC876446e.BkR(uriA00, contextChain, c1075553i, obj5);
        if (c4imBkR instanceof AnonymousClass434) {
            AnonymousClass434 anonymousClass434 = (AnonymousClass434) c4imBkR;
            c42z.A02 = anonymousClass434.A00;
            c4Hb.Ck4("smart_adaptive", c4imBkR.A01());
            if (anonymousClass434 instanceof C31N) {
                obj = ((C31N) c4imBkR).A00;
            } else if (anonymousClass434 instanceof C31O) {
                obj = "max";
            } else if (anonymousClass434 instanceof C31M) {
                obj = "se";
            } else {
                if (!(anonymousClass434 instanceof C31L)) {
                    throw C18N.A16();
                }
                obj = "q";
            }
            c4Hb.Ck4("smart_variation", obj);
        } else {
            c4Hb.Ck4("smart_aiq", c4imBkR.toString());
        }
        C2CD c2cd = c46j.A07;
        c42z.A00();
        C3La c3La = c2cd.A06;
        synchronized (c4Hb) {
        }
        Uri uriA002 = c42z.A00();
        try {
            String str7 = null;
            if (((MobileConfigUnsafeContext) A00(this)).Ac4(36310688616350968L)) {
                if (!z2 || (callerContextA0B = (CallerContext) obj5) == null) {
                    callerContextA0B = C24750yX.areEqual(obj5, C46J.A0D) ? CallerContext.A0B("WRONG_CALLER_CONTEXT: UNSET") : CallerContext.A0B(AnonymousClass001.A0Z(obj5, "WRONG_CALLER_CONTEXT: ", AnonymousClass001.A0k()));
                }
            } else if (!z2 || (callerContextA0B = (CallerContext) obj5) == null) {
                throw AnonymousClass001.A0L("Please provide image attribution by setting the caller context. The caller context should be an instance of the CallerContext class.");
            }
            c42z.A03 = callerContextA0B;
            RequestPriority requestPriorityA00 = AnonymousClass435.A00(c4Hb.B7Z());
            boolean zA02 = C0CU.A02(C0C4.A04(uriA002.toString()));
            A03(c4Hb, Boolean.valueOf(zA02), "urlRefreshIsUrlExpired");
            if (A04(obj5) && zA02) {
                mapA03 = C05A.A03(C18N.A17(AbstractC44809L6o.A00(128), ConstantsKt.CAMERA_ID_BACK));
                final String strA03 = C24750yX.A03(uriA002);
                InterfaceC93664a3 interfaceC93664a3 = new InterfaceC93664a3() { // from class: X.2xa
                    public static final String __redex_internal_original_name = "FbImageNetworkFetcher$Companion$createPostCdnRmdUrlRefreshMethod$1";

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ C864740u BAG(Object obj6) {
                        byte[] bytes = strA03.getBytes(AnonymousClass062.A05);
                        C24750yX.A0C(bytes);
                        HashMap mapA032 = C05A.A03(C18N.A17(TraceFieldType.ContentType, "image"), C18N.A17("exp_url", Base64.encodeToString(bytes, 0)));
                        C864640t c864640t = new C864640t();
                        c864640t.A0F = "cdn_rmd_url_refresh";
                        c864640t.A0D = "FbImageNetworkFetcher";
                        c864640t.A0E = "POST";
                        c864640t.A07(mapA032);
                        c864640t.A06 = C0RG.A01;
                        return c864640t.A01();
                    }

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a2, Object obj6) {
                        C24750yX.A0G(c867842a2, 1);
                        return c867842a2;
                    }
                };
                C0M4 c0m4 = this.A06.A00;
                long jNow = ((C0Js) c0m4.get()).now();
                try {
                    c867842a = (C867842a) ((C1UK) C273418w.A0D(this.A08)).A05(CallerContext.A0B("FbImageNetworkFetcher"), interfaceC93664a3, null, null);
                    i = c867842a.A00;
                    Integer numValueOf = Integer.valueOf(i);
                    C18N.A1K(numValueOf, "refresh_response_code", mapA03);
                    A03(c4Hb, numValueOf, "urlRefreshResponseCode");
                } catch (C79183m8 e) {
                    str7 = "ApiException";
                    C18N.A1K("ApiException", "refresh_api_error_type", mapA03);
                    C18N.A1K(Integer.valueOf(e.statusCode), "refresh_api_error_status_code", mapA03);
                    C18N.A1K(e.getMessage(), "refresh_api_error_message", mapA03);
                    C18960nH.A0Q("FbImageNetworkFetcher", e, "Unable to refresh expired image URL");
                } catch (IOException e2) {
                    str7 = "IOException";
                    C18N.A1K("IOException", "refresh_api_error_type", mapA03);
                    C18N.A1K(e2.getMessage(), "refresh_api_error_message", mapA03);
                }
                if (i != 200) {
                    z = false;
                    long jNow2 = ((C0Js) c0m4.get()).now();
                    C18N.A1K(Long.valueOf(jNow2 - jNow), "refresh_time_ms", mapA03);
                    A03(c4Hb, Long.valueOf(jNow), "urlRefreshRequestStartTime");
                    A03(c4Hb, Long.valueOf(jNow2), "urlRefreshRequestEndTime");
                    A03(c4Hb, Boolean.valueOf(z), "urlRefreshIsUrlRefreshed");
                    A03(c4Hb, str7, "urlRefreshApiErrorType");
                } else {
                    AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("ursn");
                    String strA0L2 = abstractC38141kxA0G != null ? abstractC38141kxA0G.A0L() : null;
                    C18N.A1K(strA0L2, "refresh_usrn", mapA03);
                    A03(c4Hb, strA0L2, "urlRefreshResponseUrsn");
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA01.A0G("new_url");
                    if (abstractC38141kxA0G2 != null && (strA0L = abstractC38141kxA0G2.A0L()) != null) {
                        Uri uriA01 = C0C4.A01(new C83953vD(C273418w.A06(this.A03), "FbImageNetworkFetcher"), strA0L);
                        z = false;
                        if (uriA01 != null) {
                            uriA002 = uriA01;
                            z = true;
                        }
                    }
                    long jNow22 = ((C0Js) c0m4.get()).now();
                    C18N.A1K(Long.valueOf(jNow22 - jNow), "refresh_time_ms", mapA03);
                    A03(c4Hb, Long.valueOf(jNow), "urlRefreshRequestStartTime");
                    A03(c4Hb, Long.valueOf(jNow22), "urlRefreshRequestEndTime");
                    A03(c4Hb, Boolean.valueOf(z), "urlRefreshIsUrlRefreshed");
                    A03(c4Hb, str7, "urlRefreshApiErrorType");
                }
            } else {
                mapA03 = null;
            }
            if (((MobileConfigUnsafeContext) A00(this)).Ac4(36316289246047224L)) {
                strArrA05 = null;
            } else {
                C24750yX.A0F(callerContextA0B);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (!mobileConfigUnsafeContext.Ac4(36316289245588471L)) {
                    strArrA05 = AnonymousClass436.A00(callerContextA0B);
                    if (strArrA05.length <= 0) {
                        ContextChain contextChain2 = callerContextA0B.A01;
                        String strValueOf = contextChain2 != null ? String.valueOf(contextChain2) : null;
                        String strA0G = callerContextA0B.A0G();
                        String str8 = callerContextA0B.A02;
                        if (str8 == null) {
                            str8 = XplatRemoteAsset.UNKNOWN;
                        }
                        if (mobileConfigUnsafeContext.Ac4(36316289246178297L) && (AbstractC18130li.A0V(str8, "forTrayPreviewMedia", false) || AbstractC18130li.A0V(str8, "native_storiestray", false))) {
                            strArrA05 = new String[]{"NewsFeedFragment:native_newsfeed"};
                        } else {
                            String str9 = "StoryViewerActivity:fb_stories";
                            if (mobileConfigUnsafeContext.Ac4(36316289246243834L) && AbstractC18130li.A0V(str8, "forViewerMedia", false)) {
                                strArrA05 = new String[2];
                                strArrA05[0] = "StoryViewerActivity:fb_stories";
                                str6 = "fb_stories";
                            } else {
                                Locale locale = Locale.ROOT;
                                if (strValueOf == null) {
                                    strValueOf = "";
                                }
                                String str10 = String.format(locale, "%s-%s", Arrays.copyOf(new Object[]{strA0G, strValueOf}, 2));
                                C24750yX.A0C(str10);
                                String str11 = "StoryPermalinkFragment:story_view";
                                switch (str10.hashCode()) {
                                    case -2140779014:
                                    case -2024710653:
                                    case -2010672759:
                                    case -1983693918:
                                    case -1983442916:
                                    case -1969696801:
                                    case -1966939764:
                                    case -1941724371:
                                    case -1909412432:
                                    case -1879768219:
                                    case -1815025084:
                                    case -1761450039:
                                    case -1699312078:
                                    case -1619506013:
                                    case -1609299487:
                                    case -1604494793:
                                    case -1569274882:
                                    case -1554187233:
                                    case -1515515522:
                                    case -1506066504:
                                    case -1393679577:
                                    case -1386615138:
                                    case -1355771442:
                                    case -1319100842:
                                    case -1104493164:
                                    case -828322037:
                                    case -758441200:
                                    case -679381628:
                                    case -603211815:
                                    case -575928961:
                                    case -558962188:
                                    case -489818707:
                                    case -481471108:
                                    case -394807624:
                                    case -319754511:
                                    case -299749596:
                                    case -263280757:
                                    case -251435588:
                                    case -180391977:
                                    case -156807058:
                                    case -95897284:
                                    case -83124907:
                                    case 41562240:
                                    case 142614634:
                                    case 169228698:
                                    case 170192266:
                                    case 188041685:
                                    case 199456332:
                                    case 211564002:
                                    case 395511677:
                                    case 489673961:
                                    case 515307443:
                                    case 564680384:
                                    case 635312101:
                                    case 643289841:
                                    case 682390878:
                                    case 703931080:
                                    case 840038466:
                                    case 868838379:
                                    case 924047635:
                                    case 937365171:
                                    case 940605625:
                                    case 941041215:
                                    case 962617434:
                                    case 1026362166:
                                    case 1061761156:
                                    case 1074897845:
                                    case 1129753620:
                                    case 1148270289:
                                    case 1149833764:
                                    case 1151413282:
                                    case 1369921703:
                                    case 1435538180:
                                    case 1468017751:
                                    case 1580602269:
                                    case 1655950807:
                                    case 1686842484:
                                    case 1697421579:
                                    case 1719048832:
                                    case 1764910717:
                                    case 1779005648:
                                    case 1831436923:
                                    case 1902222007:
                                    case 2007731487:
                                    case 2026654197:
                                    case 2081755212:
                                    case 2143078315:
                                        strArrA05 = new String[]{"FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed"};
                                        break;
                                    case -2126274858:
                                    case -1865179734:
                                    case -1102131487:
                                    case -1053249463:
                                    case 1101545809:
                                    case 1353046616:
                                    case 1688372546:
                                    case 1699469137:
                                        strArrA05 = new String[1];
                                        str9 = "ProfileFragment:profile_vnext_tab_posts";
                                        strArrA05[0] = str9;
                                        break;
                                    case -2116256817:
                                    case -2092510638:
                                    case -1981556206:
                                    case -1957032972:
                                    case -1808182471:
                                    case -1710528015:
                                    case -1460207835:
                                    case -1431403600:
                                    case -1410599163:
                                    case -1031566910:
                                    case -924044716:
                                    case -879977987:
                                    case -532615462:
                                    case -341098368:
                                    case -291201171:
                                    case -122680963:
                                    case 167895083:
                                    case 589125034:
                                    case 862308808:
                                    case 874173341:
                                    case 964541189:
                                    case 973268531:
                                    case 1074409900:
                                    case 1286596745:
                                    case 1323841918:
                                    case 1324720280:
                                    case 1387030602:
                                    case 1439779765:
                                    case 1820006263:
                                    case 2113915115:
                                        strArrA05 = new String[]{"ProfileFragment:timeline"};
                                        break;
                                    case -2113916559:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "PagesSurfaceFragment:pages_public_view";
                                        strArrA05[1] = "PagesSurfaceFragment:page_tab_content_fragment";
                                        str11 = "ComposerActivity:composer";
                                        strArrA05[2] = str11;
                                        break;
                                    case -2066663667:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "AudiencePickerActivity";
                                        strArrA05[1] = "FriendSuggestionsAndSelectorActivity:friend_suggestions_and_selector";
                                        str11 = "EditStoryPrivacyActivity";
                                        strArrA05[2] = str11;
                                        break;
                                    case -2060814057:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "MarketplaceHomeFragment:marketplace";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "VideoHomeRootFragment:video_home_root";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -2050109858:
                                    case 1141386516:
                                        strArrA05 = A06("VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root");
                                        str11 = "webview";
                                        strArrA05[2] = str11;
                                        break;
                                    case -2047989277:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "VideoHomeRootFragment:warion";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "VideoHomeRootFragment:video_home_root";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -2045854369:
                                    case -1821668619:
                                    case -1300333879:
                                    case -1122018840:
                                    case -429832700:
                                    case -110340719:
                                    case -8827098:
                                    case 81741574:
                                    case 582546599:
                                    case 858242548:
                                        strArrA05 = new String[]{"CarouselInstantArticleFragment:native_article_story"};
                                        break;
                                    case -2037041730:
                                        strArrA05 = new String[]{"ImmersiveActivity:birthday_center", "FbScreenFragment:birthday_center", "SearchResultsFragment:graph_search_results_page_blended"};
                                        break;
                                    case -2017616175:
                                        strArrA05 = new String[1];
                                        str9 = "LiveEventCommentDialogFragment:dialog";
                                        strArrA05[0] = str9;
                                        break;
                                    case -2012494446:
                                    case -1553236706:
                                    case -343744788:
                                    case 1694859233:
                                        strArrA05 = new String[1];
                                        str9 = "FriendingJewelFragment:friend_requests";
                                        strArrA05[0] = str9;
                                        break;
                                    case -2002452483:
                                    case -1098032024:
                                    case -697788146:
                                    case -690775547:
                                    case -244648787:
                                    case 40919715:
                                    case 1432459152:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "GroupsTargetedTabMainFragment:groups_targeted_tab";
                                        strArrA05[1] = "GroupsTabBaseFragment:groups_targeted_tab";
                                        break;
                                    case -1981103460:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "ProfileFragment:profile_vnext_tab_posts";
                                        str6 = "MediaGalleryFragment:photo_viewer";
                                        break;
                                    case -1980207473:
                                        strArrA05 = new String[]{"PagesSurfaceFragment:pages_public_view", "PagesSurfaceFragment:page_tab_content_fragment", "CarouselInstantArticleFragment:native_article_story"};
                                        break;
                                    case -1958444812:
                                    case -1458533950:
                                    case -699102889:
                                    case 104844826:
                                    case 1067940233:
                                    case 1655851299:
                                    case 1925653954:
                                        strArrA05 = new String[]{"SimpleUFIPopoverFragment:story_feedback_flyout", "PermalinkDialogFragment:story_view"};
                                        break;
                                    case -1936164476:
                                    case -1867497623:
                                    case -1864381837:
                                    case -1816625436:
                                    case -1804840738:
                                    case -1285331797:
                                    case -658187649:
                                    case -636272395:
                                    case -280354885:
                                    case -271025240:
                                    case -164486155:
                                    case 323683415:
                                    case 366893336:
                                    case 432797395:
                                    case 517861470:
                                    case 982498408:
                                    case 998003250:
                                    case 1030421657:
                                    case 1034222507:
                                    case 1058894990:
                                    case 1097334089:
                                    case 1117057070:
                                    case 1191557386:
                                    case 1242026570:
                                    case 1647533698:
                                    case 1789189706:
                                    case 1942091769:
                                    case 1948129267:
                                    case 1982109846:
                                        strArrA05 = new String[]{"VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root"};
                                        break;
                                    case -1925707764:
                                    case -1724225679:
                                    case 986269553:
                                        strArrA05 = new String[1];
                                        str9 = "fb_stories_viewersheet";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1920157725:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "live_video_fullscreen_player";
                                        str6 = "vod_fullscreen_player";
                                        break;
                                    case -1908935032:
                                    case -1868883676:
                                    case -1264798483:
                                    case -1251169066:
                                    case -883041400:
                                    case -862008895:
                                    case -713071633:
                                    case 29155410:
                                    case 92087946:
                                    case 131164317:
                                    case 433078960:
                                    case 797176949:
                                    case 1010392264:
                                    case 1074541824:
                                    case 1075045507:
                                    case 1082584477:
                                    case 1087689298:
                                    case 1269696526:
                                    case 1396102830:
                                    case 1617027951:
                                    case 1876321425:
                                        strArrA05 = new String[]{"PermalinkDialogFragment:group_feed", "GroupsFeedFragment:group_feed"};
                                        break;
                                    case -1865236755:
                                    case -410184475:
                                    case -148715663:
                                        strArrA05 = new String[1];
                                        str9 = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1845262378:
                                    case -1079427191:
                                    case -655021870:
                                    case -119061709:
                                        strArrA05 = new String[1];
                                        str9 = "SproutsDrawerFragment:dialog";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1827073038:
                                    case -1380751136:
                                    case 213635831:
                                    case 1043703464:
                                    case 1632823381:
                                        strArrA05 = A05("GroupsTargetedTabMainFragment:groups_targeted_tab", "GroupsTabBaseFragment:groups_targeted_tab");
                                        strArrA05[2] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1824529550:
                                        strArrA05 = A06("StoryPermalinkFragment:story_view", "PermalinkDialogFragment:story_view");
                                        strArrA05[2] = "PagesSurfaceFragment:pages_public_view";
                                        break;
                                    case -1824404935:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "DiodeMessengerActivity:diode_messenger_activity";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        str9 = "InspirationCameraActivity:live_video_composer";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1773467678:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed");
                                        str11 = "live_video_fullscreen_player";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1758657245:
                                        strArrA05 = new String[]{"PagesSurfaceFragment:pages_public_view"};
                                        break;
                                    case -1733053623:
                                        strArrA05 = A05("FeedFiltersFragment:native_newsfeed", "GroupsTargetedTabMainFragment:groups_targeted_tab");
                                        strArrA05[2] = "ProfileFragment:timeline";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1693260654:
                                    case -76988353:
                                    case 1570935935:
                                        strArrA05 = new String[1];
                                        str9 = "PandoraTabPagerActivity:photos_tabs";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1682708780:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FbReactFragment:react_ProfileAboutRoute";
                                        strArrA05[1] = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        str11 = "FbReactFragment:react_ActivityLogRoute";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1657315836:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "SearchResultsFragment:graph_search_results_page_blended";
                                        strArrA05[1] = "GraphSearchFragment:search_typeahead";
                                        strArrA05[2] = "PagesSurfaceFragment:pages_public_view";
                                        break;
                                    case -1617729641:
                                    case -273020190:
                                    case 18059414:
                                    case 538659024:
                                    case 802437857:
                                    case 1347784684:
                                        strArrA05 = new String[]{"VideoHomeRootFragment:video_home_root"};
                                        break;
                                    case -1612047897:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "live_video_fullscreen_player";
                                        strArrA05[1] = "gaming_video_fullscreen_player";
                                        str11 = "vod_fullscreen_player";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1596032577:
                                    case 1184150602:
                                    case 1991570903:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed");
                                        strArrA05[2] = str11;
                                        break;
                                    case -1560597616:
                                    case -941412337:
                                    case -464905592:
                                    case -327677563:
                                        strArrA05 = new String[1];
                                        str9 = "BookmarkComponentsFragment:bookmarks";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1530945375:
                                        strArrA05 = A06("PermalinkDialogFragment:group_feed", "GroupsFeedFragment:group_feed");
                                        str11 = "GroupsAboutFragment:group_about";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1515337711:
                                    case 607551673:
                                        strArrA05 = A06("PagesSurfaceFragment:pages_public_view", "PermalinkDialogFragment:story_view");
                                        str11 = "PagesSurfaceFragment:page_tab_content_fragment";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1510395638:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "GroupMemberListHostingActivity:group_mall_member_list_hosting_activity";
                                        str6 = "GroupsMembershipOneSectionFullListFragment:group_mall_membership_tabs";
                                        break;
                                    case -1479836385:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[1] = "PermalinkDialogFragment:story_view";
                                        str11 = "FbMainTabActivity";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1474397988:
                                    case 77077752:
                                    case 77834295:
                                    case 1228186167:
                                    case 1832299255:
                                    case 2002069239:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "ProfileFragment:timeline");
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1442635867:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FeedFiltersFragment:native_newsfeed";
                                        str = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[1] = str;
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1380210767:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "DeviceBasedLoginActivity";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        str9 = "ActivateDeviceBasedLoginNuxActivity";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1352099285:
                                    case -982409773:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "PhotoAnimationDialogFragment:photos_feed";
                                        str6 = "PhotoAnimationDialogFragment:photo_viewer";
                                        break;
                                    case -1347435324:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "gaming_video_fullscreen_player";
                                        str6 = "live_video_fullscreen_player";
                                        break;
                                    case -1343398601:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "InstantShoppingDocumentFragment:instant_shopping";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        str9 = "video";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1322293359:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "VideoHomeRootFragment:video_home_root";
                                        str2 = "GamesTabFeedFragment:games_tab_native_feed";
                                        strArrA05[1] = str2;
                                        strArrA05[2] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1315528780:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "SimpleUFIPopoverFragment:story_feedback_flyout";
                                        str3 = "ComposerActivity:composer";
                                        strArrA05[1] = str3;
                                        strArrA05[2] = "PermalinkDialogFragment:story_view";
                                        break;
                                    case -1311058475:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FeedFiltersFragment:native_newsfeed";
                                        str = "SimpleLoginActivity";
                                        strArrA05[1] = str;
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1309151762:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FbReactFragmentWithSearchTitleBar:react_MarketplaceBuySellGroupHomeRoute";
                                        str3 = "IMContextualProfileActivity:group_contextual_profile";
                                        strArrA05[1] = str3;
                                        strArrA05[2] = "PermalinkDialogFragment:story_view";
                                        break;
                                    case -1306632776:
                                        strArrA05 = new String[1];
                                        str9 = "FacecastShareDialog:dialog";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1227600133:
                                    case -990334163:
                                    case 293300589:
                                        strArrA05 = new String[1];
                                        str9 = "GraphSearchFragment:search_typeahead";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1225525672:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "PagesSurfaceFragment:pages_public_view";
                                        strArrA05[1] = "ProfileFragment:profile_vnext_tab_videos";
                                        str11 = "PagesSurfaceFragment:page_tab_content_fragment";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1213214879:
                                    case -520752410:
                                    case 601094636:
                                    case 1793549978:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "GoodwillMemoriesPermalinkFragment:goodwill_throwback";
                                        strArrA05[1] = "SearchResultsFragment:graph_search_results_page_blended";
                                        str11 = "SearchTopicDeepDiveMainFragment:graph_search_topic_deep_dive_main";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1190542704:
                                    case 1845342730:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "StoryViewerActivity:fb_stories");
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1186253065:
                                    case 1050337952:
                                    case 1283091904:
                                        strArrA05 = new String[1];
                                        str9 = "MediaGalleryFragment:photo_viewer";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1174972596:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "BookmarkComponentsFragment:bookmarks";
                                        str6 = "DeviceBasedLoginActivity";
                                        break;
                                    case -1169715218:
                                        strArrA05 = new String[1];
                                        str9 = "ReactActivity:react_GemstoneNonSelfProfileRoute";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1150232678:
                                        strArrA05 = new String[]{"SimpleUFIPopoverFragment:story_feedback_flyout"};
                                        break;
                                    case -1103011019:
                                    case -835442876:
                                    case -458619448:
                                    case -403721884:
                                    case -49290762:
                                        strArrA05 = new String[1];
                                        str9 = "FbShortsViewerActivity:fb_shorts_viewer_activity";
                                        strArrA05[0] = str9;
                                        break;
                                    case -1083362788:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "SearchResultsFragment:graph_search_results_page_blended";
                                        strArrA05[1] = "SearchTopicDeepDiveMainFragment:graph_search_topic_deep_dive_main";
                                        str11 = "GoodwillMemoriesPermalinkFragment:goodwill_throwback";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1081928012:
                                    case -471099347:
                                    case -164647089:
                                    case 73210702:
                                    case 73786146:
                                    case 878854532:
                                    case 1299998483:
                                    case 1373204836:
                                    case 1633101991:
                                    case 1716851252:
                                    case 2043084482:
                                        strArrA05 = new String[1];
                                        strArrA05[0] = str9;
                                        break;
                                    case -1045187580:
                                    case 2007723855:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "CarouselInstantArticleFragment:native_article_story";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -1044163922:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "GroupsTabGroupListFragment:groups_targeted_tab_group_list";
                                        strArrA05[1] = "GroupsTabBaseFragment:groups_targeted_tab";
                                        break;
                                    case -1028522627:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "StoryViewerActivity:fb_stories";
                                        str6 = "InspirationComposerActivity:inspiration_composer_modal";
                                        break;
                                    case -1023708510:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "SearchResultsFragment:graph_search_results_page_blended";
                                        strArrA05[1] = "GamesTabFeedFragment:games_tab_native_feed";
                                        str11 = "SearchResultsMainFragment:graph_search_results_page_blended";
                                        strArrA05[2] = str11;
                                        break;
                                    case -1009086501:
                                        strArrA05 = new String[]{"VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root", "NewsFeedFragment:native_newsfeed", "FeedFiltersFragment:native_newsfeed"};
                                        break;
                                    case -940407010:
                                    case -811487809:
                                    case -549999903:
                                    case -352200859:
                                        strArrA05 = new String[]{"MarketplaceHomeFragment:marketplace"};
                                        break;
                                    case -913188317:
                                        strArrA05 = A06("SearchResultsFragment:graph_search_results_page_blended", "PagesSurfaceFragment:pages_public_view");
                                        str11 = "PagesSurfaceFragment:page_tab_content_fragment";
                                        strArrA05[2] = str11;
                                        break;
                                    case -889867878:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "SimpleUFIPopoverFragment:story_feedback_flyout";
                                        str2 = "live_video_fullscreen_player";
                                        strArrA05[1] = str2;
                                        strArrA05[2] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -803224986:
                                    case 574574147:
                                    case 810022604:
                                        strArrA05 = A06("VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root");
                                        str11 = "video";
                                        strArrA05[2] = str11;
                                        break;
                                    case -761657439:
                                        strArrA05 = new String[]{"VideoHomeRootFragment:video_home_root", "VideoHomeRootFragment:warion"};
                                        break;
                                    case -754767626:
                                    case 699071188:
                                    case 1160898342:
                                    case 2053658100:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "InspirationComposerActivity:inspiration_composer_modal";
                                        str6 = "InspirationCameraActivity:inspiration_camera_modal";
                                        break;
                                    case -682834606:
                                    case 191243150:
                                        strArrA05 = new String[1];
                                        str9 = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        strArrA05[0] = str9;
                                        break;
                                    case -606460053:
                                    case 1446872243:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "ProfileFragment:timeline";
                                        str6 = "BirthdayCardActivity:profile_birthday_card";
                                        break;
                                    case -580260478:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        strArrA05[1] = "MarketplaceHomeFragment:marketplace";
                                        str11 = "MarketplaceSearchResultsFragment:react_MarketplaceSearchRoute";
                                        strArrA05[2] = str11;
                                        break;
                                    case -566750749:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "MinutiaeTabbedPickerActivity:minutiae_tabbed_picker";
                                        str6 = "MinutiaeFeelingsFragment";
                                        break;
                                    case -565243157:
                                        strArrA05 = A06("PermalinkDialogFragment:story_view", "StoryPermalinkFragment:story_view");
                                        str11 = "FbReactFragmentWithSearchTitleBar:react_MarketplaceBuySellGroupHomeRoute";
                                        strArrA05[2] = str11;
                                        break;
                                    case -444914849:
                                    case 839020738:
                                    case 1263311789:
                                    case 1659000621:
                                        strArrA05 = new String[1];
                                        str9 = "IMContextualProfileActivity:group_contextual_profile";
                                        strArrA05[0] = str9;
                                        break;
                                    case -414562045:
                                        strArrA05 = A05("VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root");
                                        strArrA05[2] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -331365860:
                                    case 509152059:
                                    case 1137089358:
                                        strArrA05 = new String[1];
                                        str9 = "PhotoAnimationDialogFragment:photos_feed";
                                        strArrA05[0] = str9;
                                        break;
                                    case -329385003:
                                        strArrA05 = new String[1];
                                        str9 = "MemberRequestsComponentsListFragment:pending_members";
                                        strArrA05[0] = str9;
                                        break;
                                    case -324165349:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "VideoHomeRootFragment:video_home_root";
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -234764691:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "ImmersiveActivity:public_connections_discovery";
                                        strArrA05[1] = "FbScreenFragment:public_connections_discovery";
                                        str11 = "ImmersiveActivity:outgoing_friend_requests_list";
                                        strArrA05[2] = str11;
                                        break;
                                    case -216428019:
                                    case 245102350:
                                    case 568425876:
                                    case 1314024983:
                                        strArrA05 = new String[]{"SearchResultsFragment:graph_search_results_page_blended"};
                                        break;
                                    case -190886100:
                                        strArrA05 = new String[1];
                                        str9 = "InboxInterstitialActivity";
                                        strArrA05[0] = str9;
                                        break;
                                    case -122743111:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "ImmersiveActivity:permalink_reactors_list";
                                        str6 = "PermalinkReactorsListFragment:permalink_reactors_list";
                                        break;
                                    case -96327005:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "GraphSearchFragment:search_typeahead";
                                        str6 = "SuggestionsFragment:search_typeahead";
                                        break;
                                    case -82329802:
                                        strArrA05 = new String[]{"GroupsTargetedTabMainFragment:groups_targeted_tab"};
                                        break;
                                    case -45798297:
                                        strArrA05 = A05("FeedFiltersFragment:native_newsfeed", "ProfileFragment:timeline");
                                        strArrA05[2] = "PermalinkDialogFragment:group_feed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case -31919042:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        str4 = "FbShortsProfileTabFragment";
                                        strArrA05[1] = str4;
                                        strArrA05[2] = "MarketplaceHomeFragment:marketplace";
                                        break;
                                    case -6989746:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "NewUserPromotionActivity";
                                        str6 = "FriendingJewelFragment:friend_requests";
                                        break;
                                    case 15543991:
                                        strArrA05 = new String[1];
                                        str9 = "mib_thread_view_dating";
                                        strArrA05[0] = str9;
                                        break;
                                    case 32882158:
                                    case 294264290:
                                        strArrA05 = A06("SimpleUFIPopoverFragment:story_feedback_flyout", "PermalinkDialogFragment:story_view");
                                        str11 = "PermalinkDialogFragment:threaded_comment_permalink";
                                        strArrA05[2] = str11;
                                        break;
                                    case 57650825:
                                    case 490053127:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "SproutsDrawerFragment:dialog";
                                        str6 = "LiveEventCommentDialogFragment:dialog";
                                        break;
                                    case 94789867:
                                    case 195653577:
                                        strArrA05 = new String[1];
                                        str9 = "BirthdayCardActivity:profile_birthday_card";
                                        strArrA05[0] = str9;
                                        break;
                                    case 105263738:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "GamesTabFeedFragment:games_tab_native_feed";
                                        strArrA05[1] = "SearchResultsFragment:graph_search_results_page_blended";
                                        str11 = "GamesActivity:games_destination";
                                        strArrA05[2] = str11;
                                        break;
                                    case 240536794:
                                        strArrA05 = new String[1];
                                        str9 = "SearchResultsPhotoViewerFragment:graph_search_results_photo_viewer";
                                        strArrA05[0] = str9;
                                        break;
                                    case 312396416:
                                        strArrA05 = new String[1];
                                        str9 = "FbReactFragment:react_ProfileAboutRoute";
                                        strArrA05[0] = str9;
                                        break;
                                    case 313199591:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "live_video_fullscreen_player";
                                        strArrA05[1] = "InspirationCameraActivity:live_video_broadcasting";
                                        str11 = "LiveEventCommentDialogFragment:dialog";
                                        strArrA05[2] = str11;
                                        break;
                                    case 332452188:
                                    case 1247592291:
                                        strArrA05 = new String[3];
                                        str5 = "BookmarkComponentsFragment:bookmarks";
                                        strArrA05[0] = str5;
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 409542950:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "MarketplaceSearchResultsFragment:react_MarketplaceSearchRoute";
                                        str6 = "FbReactFragmentWithSearchTitleBar:react_MarketplaceSearchRoute";
                                        break;
                                    case 415901817:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "SearchResultsFragment:graph_search_results_page_blended";
                                        str4 = "GraphSearchFragment:search_typeahead";
                                        strArrA05[1] = str4;
                                        strArrA05[2] = "MarketplaceHomeFragment:marketplace";
                                        break;
                                    case 417807518:
                                    case 789114147:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed");
                                        strArrA05[2] = str9;
                                        break;
                                    case 467227985:
                                        strArrA05 = A05("PermalinkDialogFragment:group_feed", "GroupsFeedFragment:group_feed");
                                        strArrA05[2] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 474916166:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "vod_fullscreen_player";
                                        strArrA05[1] = "live_video_fullscreen_player";
                                        str11 = "video";
                                        strArrA05[2] = str11;
                                        break;
                                    case 494018736:
                                    case 818427758:
                                    case 1321389392:
                                        strArrA05 = A06("SimpleUFIPopoverFragment:story_feedback_flyout", "PermalinkDialogFragment:story_view");
                                        strArrA05[2] = str11;
                                        break;
                                    case 521213385:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "ProfileFragment:timeline";
                                        str6 = "MediaGalleryFragment:photo_viewer";
                                        break;
                                    case 613467333:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "MarketplaceHomeFragment:marketplace";
                                        strArrA05[1] = "ReactActivity:react_GemstoneNonSelfProfileRoute";
                                        str11 = "FbReactFragmentWithSearchTitleBar:react_MarketplaceCategoryRoute";
                                        strArrA05[2] = str11;
                                        break;
                                    case 661286511:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "StoriesArchiveActivity";
                                        str6 = "StoriesHighlightsActivity";
                                        break;
                                    case 697612061:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "live_video_fullscreen_player";
                                        strArrA05[1] = "SearchResultsFragment:graph_search_results_page_blended";
                                        str11 = "PageIdentityFragment:pages_public_view";
                                        strArrA05[2] = str11;
                                        break;
                                    case 797391680:
                                        strArrA05 = new String[1];
                                        str9 = "FDSMultiSelectPatternActivity:friend_suggestions_and_selector";
                                        strArrA05[0] = str9;
                                        break;
                                    case 810923031:
                                        strArrA05 = new String[]{"SearchResultsFragment:graph_search_results_page_blended", "VideoHomeRootFragment:video_home_root", "VideoHomeRootFragment:warion"};
                                        break;
                                    case 840927426:
                                        strArrA05 = new String[]{"BookmarkComponentsFragment:bookmarks", "NewsFeedFragment:native_newsfeed", "FeedFiltersFragment:native_newsfeed"};
                                        break;
                                    case 863524848:
                                        strArrA05 = new String[]{"NewsFeedFragment:native_newsfeed", "FeedFiltersFragment:native_newsfeed"};
                                        break;
                                    case 864243463:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "FriendFinderHostingActivity";
                                        str6 = "NDXActivity";
                                        break;
                                    case 890687074:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "AlbumFragment:photos_album";
                                        str6 = "ProfileFragment:profile_vnext_tab_photos";
                                        break;
                                    case 946716907:
                                        strArrA05 = A05("VideoHomeRootFragment:video_home_root", "FeedFiltersFragment:native_newsfeed");
                                        strArrA05[2] = "VideoHomeRootFragment:warion";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 948852364:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed");
                                        str11 = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[2] = str11;
                                        break;
                                    case 970227121:
                                        strArrA05 = A05("GroupsTargetedTabMainFragment:groups_targeted_tab", "FeedFiltersFragment:native_newsfeed");
                                        str9 = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 987508047:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "GroupSelectorActivity";
                                        str6 = "NewUserPromotionActivity";
                                        break;
                                    case 1003339593:
                                    case 1026523088:
                                    case 1427846419:
                                        strArrA05 = new String[1];
                                        str9 = "ComposerActivity:composer";
                                        strArrA05[0] = str9;
                                        break;
                                    case 1025341602:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "MarketplaceHomeFragment:marketplace";
                                        str6 = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        break;
                                    case 1089804743:
                                        strArrA05 = new String[]{"FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute", "MarketplaceHomeFragment:marketplace"};
                                        break;
                                    case 1160701075:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "PhotoAnimationDialogFragment:photo_viewer";
                                        strArrA05[1] = "PagesSurfaceFragment:pages_public_view";
                                        strArrA05[2] = "PermalinkDialogFragment:story_view";
                                        break;
                                    case 1171646365:
                                        strArrA05 = A06("FeedFiltersFragment:native_newsfeed", "NewsFeedFragment:native_newsfeed");
                                        strArrA05[2] = "PermalinkDialogFragment:story_view";
                                        break;
                                    case 1307005019:
                                        strArrA05 = new String[1];
                                        str9 = "FDSMultiSelectPatternActivity:add_member";
                                        strArrA05[0] = str9;
                                        break;
                                    case 1318758630:
                                        strArrA05 = new String[4];
                                        strArrA05[0] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[1] = "NotificationsConnectionControllerFragment:notifications";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 1354213565:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "PagesSurfaceFragment:pages_public_view";
                                        strArrA05[1] = "PagesSurfaceFragment:page_tab_content_fragment";
                                        strArrA05[2] = str11;
                                        break;
                                    case 1441412894:
                                    case 1935743755:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "InspirationCameraActivity:inspiration_camera_modal";
                                        str6 = "InspirationComposerActivity:inspiration_composer_modal";
                                        break;
                                    case 1470881237:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "InboxActivity:mib_inbox_INBOX";
                                        str6 = "InboxActivity:gemstone_message_inbox";
                                        break;
                                    case 1565424592:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        str6 = "FbReactFragmentWithSearchTitleBar:react_MarketplaceCategoryRoute";
                                        break;
                                    case 1576118332:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "webview";
                                        str6 = "BrowserLiteCallbackServiceBase$BrowserLiteActivity:webview";
                                        break;
                                    case 1593049916:
                                    case 1764150417:
                                        strArrA05 = new String[3];
                                        str5 = "FriendingJewelFragment:friend_requests";
                                        strArrA05[0] = str5;
                                        strArrA05[1] = "FeedFiltersFragment:native_newsfeed";
                                        strArrA05[2] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 1597665920:
                                        strArrA05 = new String[1];
                                        str9 = "StoriesAllowlistBlocklistSelectionFragment";
                                        strArrA05[0] = str9;
                                        break;
                                    case 1615301275:
                                        strArrA05 = A06("SimpleUFIPopoverFragment:story_feedback_flyout", "PermalinkDialogFragment:story_view");
                                        str11 = "SproutsDrawerFragment:dialog";
                                        strArrA05[2] = str11;
                                        break;
                                    case 1638650314:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "FbReactFragmentWithSearchTitleBar:react_MarketplaceSimilarProductsFeedRoute";
                                        str6 = "FbReactFragment:react_MarketplacePropertyRentalsRoute";
                                        break;
                                    case 1645103307:
                                        strArrA05 = new String[]{"PermalinkDialogFragment:story_view", "StoryPermalinkFragment:story_view"};
                                        break;
                                    case 1645354309:
                                    case 1659100424:
                                        strArrA05 = A05("PermalinkDialogFragment:story_view", "FeedFiltersFragment:native_newsfeed");
                                        strArrA05[2] = "StoryPermalinkFragment:story_view";
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 1726000511:
                                    case 1853885225:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "StoryViewerActivity:fb_stories";
                                        str6 = "fb_stories_viewersheet";
                                        break;
                                    case 1831369264:
                                        strArrA05 = new String[1];
                                        str9 = "GifPickerActivity";
                                        strArrA05[0] = str9;
                                        break;
                                    case 1839791009:
                                        strArrA05 = new String[3];
                                        strArrA05[0] = "FbReactFragment:react_MarketplaceProductDetailsNonIPadRoute";
                                        strArrA05[1] = "ImmersiveActivity:product_details_page_bloks";
                                        str9 = "ImmersiveActivity:com.bloks.www.minishops.link.app";
                                        strArrA05[2] = str9;
                                        break;
                                    case 2051274687:
                                        strArrA05 = new String[1];
                                        str9 = "FriendPageFragment:profile_friends_page";
                                        strArrA05[0] = str9;
                                        break;
                                    case 2069603439:
                                        strArrA05 = new String[2];
                                        strArrA05[0] = "NotificationsConnectionControllerFragment:notifications";
                                        str6 = "FbMainTabActivity";
                                        break;
                                    case 2086077752:
                                        strArrA05 = A05("FeedFiltersFragment:native_newsfeed", "SimpleUFIPopoverFragment:story_feedback_flyout");
                                        str9 = "live_video_fullscreen_player";
                                        strArrA05[2] = str9;
                                        strArrA05[3] = "NewsFeedFragment:native_newsfeed";
                                        break;
                                    case 2138632212:
                                        strArrA05 = A06("VideoHomeRootFragment:warion", "VideoHomeRootFragment:video_home_root");
                                        strArrA05[2] = "PermalinkDialogFragment:story_view";
                                        break;
                                    case 2140910694:
                                        strArrA05 = new String[1];
                                        str9 = "UserAccountNUXActivity:nux";
                                        strArrA05[0] = str9;
                                        break;
                                    default:
                                        if (mobileConfigUnsafeContext.Ac4(36316289245588471L)) {
                                            strArrA05 = AnonymousClass436.A00(callerContextA0B);
                                            if (strArrA05.length <= 0) {
                                                strArrA05 = new String[0];
                                                break;
                                            } else {
                                                break;
                                            }
                                        }
                                }
                            }
                            strArrA05[1] = str6;
                        }
                    }
                }
            }
            String str12 = c46j.A09;
            String strA0G2 = callerContextA0B.A0G();
            String str13 = callerContextA0B.A02;
            if (str13 == null) {
                str13 = XplatRemoteAsset.UNKNOWN;
            }
            String str14 = callerContextA0B.A04;
            if (str14 == null) {
                str14 = XplatRemoteAsset.UNKNOWN;
            }
            ContextChain contextChain3 = callerContextA0B.A01;
            Map map = callerContextA0B.A06;
            HashMap c52792Wy = map == null ? null : new C52792Wy(map);
            String str15 = (c4Hb.BaC() ? C0RG.A01 : C0RG.A0C).intValue() != 1 ? "fetch" : "prefetch";
            if (c52792Wy == null) {
                c52792Wy = new HashMap();
            }
            c52792Wy.put("purpose", str15);
            if (strArrA05 != null && strArrA05.length != 0) {
                String strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strArrA05);
                C0CO.A02(strJoin);
                c52792Wy.put("surface", strJoin);
            }
            if (((MobileConfigUnsafeContext) A00(this)).Ac4(36316289245260790L)) {
                hexString = Integer.toHexString(uriA002.hashCode());
                if (hexString != null) {
                    c52792Wy.put("contentId", hexString);
                    c52792Wy.put("contentId", hexString);
                }
            } else {
                hexString = null;
            }
            C0CO.A02(strA0G2);
            CallerContext callerContext2 = new CallerContext(contextChain3, strA0G2, str13, XplatRemoteAsset.UNKNOWN, str14, c52792Wy);
            c42z.A03 = callerContext2;
            uriA002.hashCode();
            uriA002.hashCode();
            Arrays.toString(strArrA05);
            synchronized (c4Hb) {
            }
            this.A01.A00.get();
            String str16 = callerContext2.A02;
            if (str16 == null) {
                str16 = XplatRemoteAsset.UNKNOWN;
            }
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) str16);
            Preconditions.checkNotNull(immutableListM411of);
            Preconditions.checkArgument(!immutableListM411of.isEmpty());
            HttpGet httpGet = new HttpGet(URI.create(uriA002.toString()));
            Uri.Builder builderAuthority = new Uri.Builder().scheme("fbapp").authority("256002347743983");
            C4GG it = immutableListM411of.iterator();
            while (it.hasNext()) {
                builderAuthority.appendPath((String) it.next());
            }
            httpGet.addHeader("Referer", builderAuthority.build().toString());
            if (c3La != null) {
                int i4 = c3La.A00;
                httpGet.addHeader("Range", i4 > 0 ? new C3La(i4 - 1, c3La.A01).A00() : c3La.A00());
            }
            HttpClientParams.setRedirecting(httpGet.getParams(), true);
            C0M4 c0m42 = this.A0A.A00;
            ((C60212oG) c0m42.get()).A08(uriA002.toString());
            C2q2 c2q2A00 = AbstractC85523yc.A00("image", new C41K(uriA002, (C60212oG) c0m42.get(), (OZF) this.A00.A00.get(), (C60222oI) this.A07.A00.get(), this.A09, new InterfaceC162827jS() { // from class: X.41L
                public final /* synthetic */ C2F3 A01;
                public final /* synthetic */ InterfaceC55861RrF A02;

                public C41L(C2F3 this, InterfaceC55861RrF interfaceC55861RrF2) {
                    c2f3 = this;
                    interfaceC55861RrF = interfaceC55861RrF2;
                }

                @Override // p000X.InterfaceC162827jS
                public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) {
                    C24750yX.A0G(inputStream, 0);
                    C24750yX.A0G(num, 2);
                    C42z c42z2 = c42z;
                    c42z2.A04 = num;
                    c42z2.A00 = ((C0Js) c2f3.A06.A00.get()).now();
                    ((C4N3) c42z2).A01 = null;
                    interfaceC55861RrF.CQ5(inputStream, (int) j);
                    return C0Es.A00;
                }
            }), httpGet);
            c2q2A00.A05 = callerContext2;
            c2q2A00.A07 = requestPriorityA00;
            c2q2A00.A01(C0RG.A01);
            c2q2A00.A08 = EnumC61472qa.A0A;
            if (((MobileConfigUnsafeContext) A00(this)).Ac4(36312685768086965L)) {
                String hexString2 = Integer.toHexString(uriA002.hashCode());
                C24750yX.A0C(hexString2);
                c2q2A00.A0A = new C4M1("image-uri-hash", hexString2, "");
            }
            if (str12 != null) {
                Map map2 = c2q2A00.A0D;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                c2q2A00.A0D = map2;
                map2.put("drawee_request_id", str12);
            }
            if (A04(c42z.A03) && mapA03 != null && !mapA03.isEmpty()) {
                c2q2A00.A0C = mapA03;
            }
            C85723yy c85723yyA00 = ((C60192oE) this.A04.A00.get()).A00(c2q2A00.A00());
            if (hexString != null) {
                Map map3 = this.A0B;
                synchronized (map3) {
                    try {
                        Object linkedHashSet = map3.get(hexString);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet();
                            map3.put(hexString, linkedHashSet);
                        }
                        ((Set) linkedHashSet).add(c85723yyA00);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (!((MobileConfigUnsafeContext) A00(this)).Ac4(36316113152846392L) && ((MobileConfigUnsafeContext) A00(this)).Ac4(36316289245260790L) && hexString != null) {
                int iOrdinal = requestPriorityA00.ordinal();
                int i5 = 1;
                if (iOrdinal == 0) {
                    i5 = 0;
                } else if (iOrdinal != 1) {
                    i5 = 2;
                }
                A02(this, hexString, i5);
            }
            AbstractC85763z2.A01(new C63992v7(uriA002, c85723yyA00, this, interfaceC55861RrF2, hexString, 0), c85723yyA00.A02, C85753z1.A00);
            c4Hb.A5V(new AnonymousClass437(uriA002, c42z, this, c4Hb, hexString));
        } catch (Exception e3) {
            interfaceC55861RrF2.onFailure(e3);
        }
    }

    @Override // p000X.C4GP
    public /* bridge */ /* synthetic */ boolean A0B() {
        if (((C50642Kz) this.A05.A00.get()).A04) {
            return true;
        }
        EnumC57652i8 enumC57652i8A06 = ((FbDataConnectionManager) this.A02.A00.get()).A06();
        C24750yX.A0C(enumC57652i8A06);
        return enumC57652i8A06 == EnumC57652i8.A06 || enumC57652i8A06 == EnumC57652i8.A05;
    }
}
