package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.common.p034ui.widgets.text.RowReceiptTextView;
import com.facebook.messaging.deliveryreceipt.RowReceiptParticipant;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.messaging.threadview.messagelist.item.adminmessage.CoalescedAdminMessageGameUpdateView;
import com.facebook.messaging.xma.hscroll.HScrollAttachmentContainer;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.FbImageView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IXl */
/* loaded from: classes8.dex */
public final class C38748IXl extends C3CP {
    public final /* synthetic */ C6TK A00;
    public final /* synthetic */ InterfaceC22329Ajq A01;

    public C38748IXl(C6TK c6tk, InterfaceC22329Ajq interfaceC22329Ajq) {
        this.A00 = c6tk;
        this.A01 = interfaceC22329Ajq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:725:0x05bb, code lost:
    
        if (r0 == null) goto L726;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:683:0x04d5 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x05d7 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:746:0x05fb A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0606 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:764:0x064c A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:807:0x0795 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:809:0x07b1 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0818 A[Catch: all -> 0x0861, TryCatch #2 {all -> 0x0861, blocks: (B:438:0x0015, B:439:0x001f, B:441:0x0024, B:442:0x0036, B:443:0x003f, B:525:0x0259, B:524:0x0251, B:768:0x066c, B:526:0x0261, B:528:0x0272, B:530:0x0282, B:532:0x028a, B:652:0x042a, B:654:0x043d, B:655:0x0451, B:657:0x0457, B:659:0x0470, B:661:0x047a, B:663:0x0488, B:665:0x048f, B:667:0x0499, B:669:0x049d, B:671:0x04ab, B:672:0x04ae, B:674:0x04b2, B:676:0x04b9, B:678:0x04c8, B:680:0x04ce, B:681:0x04d1, B:683:0x04d5, B:685:0x04f4, B:687:0x0507, B:689:0x051c, B:694:0x0533, B:696:0x0541, B:697:0x0545, B:703:0x0558, B:705:0x055c, B:744:0x05f7, B:746:0x05fb, B:747:0x05fd, B:748:0x0606, B:706:0x0561, B:716:0x0579, B:718:0x057d, B:720:0x0586, B:722:0x05af, B:724:0x05b6, B:743:0x05f4, B:710:0x0568, B:712:0x056c, B:729:0x05c5, B:731:0x05cc, B:733:0x05d0, B:734:0x05d3, B:736:0x05d7, B:738:0x05db, B:740:0x05df, B:742:0x05ef, B:749:0x0609, B:751:0x060d, B:753:0x0619, B:755:0x0629, B:763:0x0648, B:758:0x0638, B:760:0x063c, B:715:0x0575, B:727:0x05c0, B:728:0x05c4, B:764:0x064c, B:693:0x0526, B:534:0x0290, B:536:0x0294, B:538:0x029a, B:645:0x0401, B:651:0x0427, B:650:0x041d, B:546:0x02ba, B:548:0x02be, B:550:0x02c4, B:552:0x02c8, B:556:0x02d4, B:649:0x0410, B:564:0x02f0, B:582:0x032a, B:606:0x0375, B:590:0x0344, B:607:0x0383, B:609:0x0389, B:611:0x038d, B:613:0x0391, B:615:0x0399, B:623:0x03ae, B:624:0x03b7, B:632:0x03cd, B:635:0x03d7, B:638:0x03e6, B:642:0x03f3, B:646:0x0406, B:726:0x05bd, B:765:0x0651, B:766:0x0665, B:767:0x0668, B:769:0x066d, B:771:0x067c, B:772:0x0682, B:805:0x0779, B:807:0x0795, B:827:0x081d, B:826:0x0818, B:776:0x0694, B:777:0x069a, B:803:0x0766, B:804:0x0772, B:778:0x06ac, B:780:0x06b9, B:781:0x06bf, B:783:0x06d8, B:784:0x06e7, B:786:0x06f2, B:788:0x06ff, B:789:0x0701, B:791:0x070b, B:793:0x0715, B:795:0x071e, B:797:0x0724, B:799:0x072d, B:801:0x0752, B:802:0x0762, B:808:0x079a, B:828:0x0820, B:829:0x0824, B:830:0x0825, B:831:0x0829, B:809:0x07b1, B:811:0x07bb, B:812:0x07cc, B:814:0x07d0, B:816:0x07d4, B:818:0x07d8, B:820:0x07dc, B:821:0x07e8, B:823:0x07ee, B:824:0x0806, B:832:0x082a, B:833:0x082e, B:834:0x082f, B:835:0x0833, B:836:0x0834, B:837:0x0838, B:838:0x0839, B:840:0x0841, B:847:0x0857, B:444:0x004d, B:446:0x0051, B:448:0x005c, B:456:0x00bb, B:458:0x00d5, B:460:0x00e4, B:461:0x00e8, B:477:0x0108, B:478:0x0110, B:479:0x016c, B:481:0x016f, B:482:0x0170, B:484:0x017b, B:486:0x0181, B:488:0x019e, B:490:0x01a2, B:492:0x01ad, B:493:0x01b1, B:495:0x01c2, B:522:0x024f, B:496:0x01c8, B:498:0x01d5, B:500:0x01d9, B:502:0x01e3, B:504:0x01fd, B:506:0x0201, B:521:0x024b, B:513:0x0231, B:507:0x0210, B:512:0x022a, B:510:0x0220, B:514:0x0236, B:515:0x023b, B:520:0x0244, B:449:0x0067, B:451:0x0079, B:453:0x007d, B:455:0x0087), top: B:857:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:846:0x0854  */
    @Override // p000X.C3CP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(View view) {
        int i;
        List list;
        ThreadKey threadKey;
        ArrayList arrayListA01;
        RowReceiptTextView rowReceiptTextView;
        J53 j53;
        String string;
        Context context;
        int i2;
        Object[] objArr;
        int i3;
        int i4;
        int i5;
        Resources resources;
        int i6;
        Integer num;
        int i7;
        String string2;
        Integer num2;
        Integer num3;
        int i8;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i9;
        int i10;
        MontageTileView montageTileView;
        MontageCard montageCard;
        MontageTileView montageTileView2;
        float f;
        View view2;
        int i11;
        C118265hN c118265hNBG0;
        int i12;
        int i13;
        C181488gO c181488gO;
        C24750yX.A0G(view, 0);
        C6TK c6tk = this.A00;
        InterfaceC22329Ajq interfaceC22329Ajq = this.A01;
        C02M.A05("MessageListItemViewBinder#bindView", 1617933197);
        try {
            switch (c6tk.A09.A00(interfaceC22329Ajq).ordinal()) {
                case 6:
                    C39186IiB c39186IiB = (C39186IiB) view;
                    C197449Rs c197449Rs = (C197449Rs) interfaceC22329Ajq;
                    FbUserSession fbUserSession = c6tk.A06;
                    C24750yX.A0G(c197449Rs, 1);
                    c39186IiB.A0A = c197449Rs;
                    TextView textView = c39186IiB.A02;
                    String str = "message";
                    if (textView != null) {
                        Message message = c197449Rs.A01;
                        ImmutableMap immutableMap = message.A1C;
                        String strA00 = ECE.A00(612);
                        if (!immutableMap.containsKey(strA00) || (string2 = (String) immutableMap.get(strA00)) == null || string2.length() == 0) {
                            ThreadKey threadKey2 = message.A0V;
                            if (threadKey2 == null || !threadKey2.A1L()) {
                                String str2 = message.A1l;
                                if (str2 == null || !((num2 = message.A1P) == (num3 = C0RG.A01) || num2 == C0RG.A0C)) {
                                    Integer num4 = message.A1P;
                                    Integer num5 = C0RG.A00;
                                    if (num4 == num5 && ((num = message.A1N) == num5 || num == C0RG.A01)) {
                                        str2 = c197449Rs.A04;
                                        Message message2 = c197449Rs.A01;
                                        boolean z = c197449Rs.A06;
                                        if (str2 == null) {
                                            Integer num6 = message2.A1N;
                                            if (z) {
                                                i7 = 2132034875;
                                                if (num6 == num5) {
                                                    i7 = 2132034871;
                                                }
                                            } else {
                                                i7 = 2132034873;
                                                if (num6 == num5) {
                                                    i7 = 2132034869;
                                                }
                                            }
                                            string2 = c39186IiB.getResources().getString(i7);
                                            C24750yX.A0F(string2);
                                        } else {
                                            Integer num7 = message2.A1N;
                                            if (z) {
                                                i5 = 2132034874;
                                                if (num7 == num5) {
                                                    i5 = 2132034870;
                                                }
                                            } else {
                                                i5 = 2132034872;
                                                if (num7 == num5) {
                                                    i5 = 2132034868;
                                                }
                                            }
                                        }
                                    } else {
                                        boolean zA02 = AbstractC139246fZ.A02(message);
                                        str2 = c197449Rs.A04;
                                        if (zA02) {
                                            if (str2 == null) {
                                                resources = c39186IiB.getResources();
                                                i6 = 2132034863;
                                                if (c197449Rs.A06) {
                                                    i6 = 2132034864;
                                                }
                                                string2 = resources.getString(i6);
                                            } else {
                                                i5 = 2132034866;
                                                if (c197449Rs.A06) {
                                                    i5 = 2132034865;
                                                }
                                            }
                                        } else if (str2 == null) {
                                            resources = c39186IiB.getResources();
                                            i6 = 2132034860;
                                            if (c197449Rs.A06) {
                                                i6 = 2132034861;
                                            }
                                            string2 = resources.getString(i6);
                                        } else {
                                            i5 = 2132034867;
                                            if (c197449Rs.A06) {
                                                i5 = 2132034862;
                                            }
                                        }
                                        C24750yX.A0F(string2);
                                    }
                                    string2 = c39186IiB.getResources().getString(i5, str2);
                                    C24750yX.A0F(string2);
                                } else {
                                    String str3 = c197449Rs.A04;
                                    Integer num8 = message.A1N;
                                    Integer num9 = C0RG.A00;
                                    if (str3 == null) {
                                        if (num8 == num9 || num8 == num3) {
                                            Message message3 = c197449Rs.A01;
                                            boolean z2 = c197449Rs.A06;
                                            Integer num10 = message3.A1O;
                                            Integer num11 = message3.A1N;
                                            if (z2) {
                                                if (num10 == num9) {
                                                    i5 = 2132034857;
                                                    if (num11 == num9) {
                                                        i5 = 2132034841;
                                                    }
                                                } else {
                                                    i5 = 2132034859;
                                                    if (num11 == num9) {
                                                        i5 = 2132034843;
                                                    }
                                                }
                                            } else if (num10 == num9) {
                                                i5 = 2132034853;
                                                if (num11 == num9) {
                                                    i5 = 2132034837;
                                                }
                                            } else {
                                                i5 = 2132034855;
                                                if (num11 == num9) {
                                                    i5 = 2132034839;
                                                }
                                            }
                                        } else {
                                            Message message4 = c197449Rs.A01;
                                            boolean z3 = c197449Rs.A06;
                                            Integer num12 = message4.A1O;
                                            if (z3) {
                                                i5 = 2132034851;
                                                if (num12 == num9) {
                                                    i5 = 2132034849;
                                                }
                                            } else {
                                                i5 = 2132034847;
                                                if (num12 == num9) {
                                                    i5 = 2132034845;
                                                }
                                            }
                                        }
                                        string2 = c39186IiB.getResources().getString(i5, str2);
                                        C24750yX.A0F(string2);
                                    } else {
                                        if (num8 == num9 || num8 == num3) {
                                            Message message5 = c197449Rs.A01;
                                            boolean z4 = c197449Rs.A06;
                                            Integer num13 = message5.A1O;
                                            Integer num14 = message5.A1N;
                                            if (z4) {
                                                if (num13 == num9) {
                                                    i8 = 2132034856;
                                                    if (num14 == num9) {
                                                        i8 = 2132034840;
                                                    }
                                                } else {
                                                    i8 = 2132034858;
                                                    if (num14 == num9) {
                                                        i8 = 2132034842;
                                                    }
                                                }
                                            } else if (num13 == num9) {
                                                i8 = 2132034852;
                                                if (num14 == num9) {
                                                    i8 = 2132034836;
                                                }
                                            } else {
                                                i8 = 2132034854;
                                                if (num14 == num9) {
                                                    i8 = 2132034838;
                                                }
                                            }
                                        } else {
                                            Message message6 = c197449Rs.A01;
                                            boolean z5 = c197449Rs.A06;
                                            Integer num15 = message6.A1O;
                                            if (z5) {
                                                i8 = 2132034850;
                                                if (num15 == num9) {
                                                    i8 = 2132034848;
                                                }
                                            } else {
                                                i8 = 2132034846;
                                                if (num15 == num9) {
                                                    i8 = 2132034844;
                                                }
                                            }
                                        }
                                        string2 = c39186IiB.getResources().getString(i8, str3, str2);
                                        C24750yX.A0F(string2);
                                    }
                                }
                            } else {
                                boolean z6 = c197449Rs.A06;
                                resources = c39186IiB.getResources();
                                Integer num16 = c197449Rs.A03;
                                Integer num17 = C0RG.A01;
                                if (z6) {
                                    i6 = 2132034832;
                                    if (num16 == num17) {
                                        i6 = 2132034833;
                                    }
                                    string2 = resources.getString(i6);
                                    C24750yX.A0F(string2);
                                } else {
                                    string2 = resources.getString(num16 == num17 ? 2132034835 : 2132034834, c197449Rs.A04);
                                    C24750yX.A0F(string2);
                                }
                            }
                        }
                        textView.setText(string2);
                        Resources resources2 = c39186IiB.getResources();
                        int iA0A = AbstractC36436HSr.A0A(resources2);
                        int iA07 = AbstractC36436HSr.A07(resources2);
                        if (c197449Rs.A06) {
                            dimensionPixelSize2 = resources2.getDimensionPixelSize(2132344837) + resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                            dimensionPixelSize = 0;
                            i9 = 53;
                            i10 = iA07;
                            iA07 = iA0A;
                        } else {
                            dimensionPixelSize = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190043);
                            dimensionPixelSize2 = 0;
                            i9 = 51;
                            i10 = iA0A;
                        }
                        MontageTileView montageTileView3 = c39186IiB.A08;
                        if (montageTileView3 != null) {
                            C64S c64s = montageTileView3.A00;
                            float f2 = iA0A;
                            float f3 = i10;
                            float f4 = iA07;
                            new C127185yz().A01(f2, f2, f3, f4);
                            C64S.A05(null, C53U.A01(f2, f2, f3, f4), c64s);
                            MontageTileView montageTileView4 = c39186IiB.A08;
                            if (montageTileView4 != null) {
                                montageTileView4.A00.A0K = true;
                                CustomLinearLayout customLinearLayout = c39186IiB.A0B;
                                String str4 = "contentsContainer";
                                if (customLinearLayout != null) {
                                    FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(customLinearLayout);
                                    layoutParamsA0J.gravity = i9;
                                    ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = dimensionPixelSize;
                                    ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin = dimensionPixelSize2;
                                    CustomLinearLayout customLinearLayout2 = c39186IiB.A0B;
                                    if (customLinearLayout2 != null) {
                                        customLinearLayout2.setLayoutParams(layoutParamsA0J);
                                        MontageCard montageCard2 = c197449Rs.A02;
                                        if (montageCard2 != null) {
                                            boolean z7 = true;
                                            if (EIF.A01(montageCard2.A0J)) {
                                                CustomLinearLayout customLinearLayout3 = c39186IiB.A0B;
                                                if (customLinearLayout3 != null) {
                                                    customLinearLayout3.setMinimumHeight(resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c));
                                                    CustomLinearLayout customLinearLayout4 = c39186IiB.A0B;
                                                    if (customLinearLayout4 != null) {
                                                        customLinearLayout4.setClickable(false);
                                                    }
                                                }
                                            } else {
                                                z7 = false;
                                            }
                                            TextView textView2 = c39186IiB.A02;
                                            if (textView2 != null) {
                                                textView2.setGravity(i9);
                                                MontageTileView montageTileView5 = c39186IiB.A08;
                                                if (montageTileView5 != null) {
                                                    ViewGroup.LayoutParams layoutParams = montageTileView5.getLayoutParams();
                                                    C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                                                    if (layoutParams2.gravity != i9) {
                                                        layoutParams2.gravity = i9;
                                                        MontageTileView montageTileView6 = c39186IiB.A08;
                                                        if (montageTileView6 != null) {
                                                            montageTileView6.setLayoutParams(layoutParams2);
                                                            montageTileView = c39186IiB.A08;
                                                            if (montageTileView != null) {
                                                                ViewGroup.LayoutParams layoutParams3 = montageTileView.getLayoutParams();
                                                                C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                                                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                                                                ((ViewGroup.LayoutParams) layoutParams4).width = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19012e);
                                                                ((ViewGroup.LayoutParams) layoutParams4).height = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190090);
                                                                MontageTileView montageTileView7 = c39186IiB.A08;
                                                                if (montageTileView7 != null) {
                                                                    montageTileView7.setLayoutParams(layoutParams4);
                                                                    Message message7 = c197449Rs.A01;
                                                                    if (((C51432Pj) C273418w.A0D(c39186IiB.A06)).A00 == C02P.A0X) {
                                                                        boolean z8 = false;
                                                                        ImmutableMap immutableMap2 = message7.A1C;
                                                                        C24750yX.A0C(immutableMap2);
                                                                        CharSequence charSequence = (CharSequence) immutableMap2.get(AbstractC93724aA.A00(183));
                                                                        if (charSequence != null && charSequence.length() != 0) {
                                                                            try {
                                                                                String str5 = (String) immutableMap2.get(ECE.A00(610));
                                                                                if (str5 == null) {
                                                                                    z8 = false;
                                                                                } else if (C273418w.A00(c39186IiB.A04) <= Long.parseLong(str5)) {
                                                                                    z8 = true;
                                                                                }
                                                                            } catch (NumberFormatException unused) {
                                                                            }
                                                                        }
                                                                        if (!z7) {
                                                                            if (c197449Rs.A02 == null && !z8) {
                                                                                MontageTileView montageTileView8 = c39186IiB.A08;
                                                                                if (montageTileView8 != null) {
                                                                                    montageTileView8.setVisibility(8);
                                                                                    TextView textView3 = c39186IiB.A03;
                                                                                    str = "montageTileNullState";
                                                                                    if (textView3 != null) {
                                                                                        AbstractC36436HSr.A14(resources2, textView3, 2132027328);
                                                                                        Drawable drawable = c39186IiB.getContext().getDrawable(C01903.montage_reply_context_null_state_background);
                                                                                        C24750yX.A0K(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                                                                                        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                                                                                        float[] fArr = new float[8];
                                                                                        fArr[0] = f2;
                                                                                        AbstractC22360AkL.A1U(fArr, f2);
                                                                                        AbstractC36439HSu.A1Y(fArr, f3, f4);
                                                                                        gradientDrawable.setCornerRadii(fArr);
                                                                                        TextView textView4 = c39186IiB.A03;
                                                                                        if (textView4 != null) {
                                                                                            textView4.setBackground(gradientDrawable);
                                                                                            TextView textView5 = c39186IiB.A03;
                                                                                            if (textView5 != null) {
                                                                                                textView5.setGravity(i9);
                                                                                                View view3 = c39186IiB.A03;
                                                                                                view2 = view3;
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                MontageTileView montageTileView9 = c39186IiB.A08;
                                                                                if (montageTileView9 != null) {
                                                                                    montageTileView9.setVisibility(0);
                                                                                    TextView textView6 = c39186IiB.A03;
                                                                                    if (textView6 == null) {
                                                                                        str4 = "montageTileNullState";
                                                                                    } else {
                                                                                        textView6.setVisibility(8);
                                                                                        MontageCard montageCard3 = c197449Rs.A02;
                                                                                        if (montageCard3 == null) {
                                                                                            montageCard = c197449Rs.A02;
                                                                                            if (montageCard != null) {
                                                                                                MontageMetadata montageMetadata = montageCard.A0A;
                                                                                                if (montageMetadata == null || montageMetadata.A06 == null) {
                                                                                                    String str6 = montageCard.A0J;
                                                                                                    if (str6 == null || !str6.equalsIgnoreCase(C18M.A00(124))) {
                                                                                                        MontageTileView montageTileView10 = c39186IiB.A08;
                                                                                                        if (montageTileView10 != null) {
                                                                                                            montageTileView10.A01.setVisibility(4);
                                                                                                            montageTileView2 = c39186IiB.A08;
                                                                                                            if (montageTileView2 != null) {
                                                                                                                f = 1.0f;
                                                                                                                montageTileView2.setAlpha(f);
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        int iA04 = AbstractC165617oR.A0D(c39186IiB.A05).A04(EnumC34131dQ.A7J);
                                                                                                        MontageTileView montageTileView11 = c39186IiB.A08;
                                                                                                        if (montageTileView11 != null) {
                                                                                                            FbImageView fbImageView = montageTileView11.A01;
                                                                                                            fbImageView.setImageResource(iA04);
                                                                                                            fbImageView.setVisibility(0);
                                                                                                            montageTileView2 = c39186IiB.A08;
                                                                                                            if (montageTileView2 != null) {
                                                                                                                f = 0.5f;
                                                                                                                montageTileView2.setAlpha(f);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    int iA042 = AbstractC165617oR.A0D(c39186IiB.A05).A04(EnumC34131dQ.A31);
                                                                                                    MontageTileView montageTileView12 = c39186IiB.A08;
                                                                                                    if (montageTileView12 != null) {
                                                                                                        FbImageView fbImageView2 = montageTileView12.A01;
                                                                                                        fbImageView2.setImageResource(iA042);
                                                                                                        view2 = fbImageView2;
                                                                                                        view2.setVisibility(0);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            AbstractC36438HSt.A1C(c39186IiB, c39186IiB.getPaddingLeft(), c197449Rs.A05 ? c39186IiB.A00 : c39186IiB.A01);
                                                                                        } else {
                                                                                            MontageTileView montageTileView13 = c39186IiB.A08;
                                                                                            if (montageTileView13 != null) {
                                                                                                montageTileView13.A0U(fbUserSession, montageCard3, false, false);
                                                                                                montageCard = c197449Rs.A02;
                                                                                                if (montageCard != null) {
                                                                                                }
                                                                                                AbstractC36438HSt.A1C(c39186IiB, c39186IiB.getPaddingLeft(), c197449Rs.A05 ? c39186IiB.A00 : c39186IiB.A01);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C02M.A00(-1814277016);
                                                                            return;
                                                                        }
                                                                        MontageTileView montageTileView14 = c39186IiB.A08;
                                                                        if (montageTileView14 != null) {
                                                                            montageTileView14.setVisibility(8);
                                                                            AbstractC36438HSt.A1C(c39186IiB, c39186IiB.getPaddingLeft(), c197449Rs.A05 ? c39186IiB.A00 : c39186IiB.A01);
                                                                            C02M.A00(-1814277016);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        montageTileView = c39186IiB.A08;
                                                        if (montageTileView != null) {
                                                        }
                                                    }
                                                }
                                                C24750yX.A0O("montageTileView");
                                            }
                                            C24750yX.A0O(str);
                                        }
                                    }
                                }
                                C24750yX.A0O(str4);
                            } else {
                                C24750yX.A0O("montageTileView");
                            }
                        }
                    } else {
                        C24750yX.A0O(str);
                    }
                    throw C0RU.createAndThrow();
                case 8:
                    C39190IiF c39190IiF = (C39190IiF) view;
                    C8WP c8wp = (C8WP) interfaceC22329Ajq;
                    C24750yX.A0G(c8wp, 0);
                    c39190IiF.A08 = c8wp;
                    c39190IiF.setPadding(0, c39190IiF.A00, 0, 0);
                    switch (c8wp.A04.ordinal()) {
                        case 0:
                            i3 = 2132021180;
                            C39190IiF.A00(c39190IiF, (String) null, i3);
                            Resources resources3 = c39190IiF.getResources();
                            int dimensionPixelSize3 = resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize4 = resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J2 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).leftMargin = dimensionPixelSize3;
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).rightMargin = 0;
                                i4 = 3;
                            } else {
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).leftMargin = 0;
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).rightMargin = dimensionPixelSize4;
                                i4 = 5;
                            }
                            layoutParamsA0J2.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 1:
                            C8WP c8wp2 = c39190IiF.A08;
                            C24750yX.A0F(c8wp2);
                            long j = c8wp2.A02.A05;
                            C39190IiF.A00(c39190IiF, j != -1 ? C2VJ.A01(c39190IiF.A09, j, true) : "", 2132025967);
                            Resources resources32 = c39190IiF.getResources();
                            int dimensionPixelSize32 = resources32.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize42 = resources32.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J22 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                            }
                            layoutParamsA0J22.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 2:
                            i3 = 2132032854;
                            C39190IiF.A00(c39190IiF, (String) null, i3);
                            Resources resources322 = c39190IiF.getResources();
                            int dimensionPixelSize322 = resources322.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize422 = resources322.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J222 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                            }
                            layoutParamsA0J222.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 3:
                            string = c39190IiF.A07.A00(c39190IiF.A08);
                            rowReceiptTextView = c39190IiF.A04;
                            C24750yX.A0F(string);
                            j53 = new J53();
                            j53.A01 = string;
                            arrayListA01 = null;
                            j53.A00 = null;
                            j53.A02 = null;
                            j53.A03 = arrayListA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            rowReceiptTextView.A09(j53);
                            Resources resources3222 = c39190IiF.getResources();
                            int dimensionPixelSize3222 = resources3222.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize4222 = resources3222.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J2222 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                            }
                            layoutParamsA0J2222.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 4:
                            C8WP c8wp3 = c39190IiF.A08;
                            C24750yX.A0F(c8wp3);
                            long j2 = c8wp3.A01;
                            String strA01 = j2 != -1 ? C2VJ.A01(c39190IiF.A09, j2, true) : "";
                            rowReceiptTextView = c39190IiF.A04;
                            Context context2 = c39190IiF.getContext();
                            C24750yX.A0F(context2);
                            string = context2.getString(2132025954, strA01);
                            j53 = new J53();
                            j53.A01 = string;
                            arrayListA01 = null;
                            j53.A00 = null;
                            j53.A02 = null;
                            j53.A03 = arrayListA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            rowReceiptTextView.A09(j53);
                            Resources resources32222 = c39190IiF.getResources();
                            int dimensionPixelSize32222 = resources32222.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize42222 = resources32222.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J22222 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                            }
                            layoutParamsA0J22222.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 5:
                            rowReceiptTextView = c39190IiF.A04;
                            Context context3 = c39190IiF.getContext();
                            C24750yX.A0F(context3);
                            string = context3.getString(2132025760);
                            j53 = new J53();
                            j53.A01 = string;
                            arrayListA01 = null;
                            j53.A00 = null;
                            j53.A02 = null;
                            j53.A03 = arrayListA01;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            rowReceiptTextView.A09(j53);
                            Resources resources322222 = c39190IiF.getResources();
                            int dimensionPixelSize322222 = resources322222.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                            int dimensionPixelSize422222 = resources322222.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                            FrameLayout.LayoutParams layoutParamsA0J222222 = AbstractC165627oS.A0J(c39190IiF.A01);
                            if (c8wp.A06) {
                            }
                            layoutParamsA0J222222.gravity = i4;
                            C02M.A00(-1814277016);
                            return;
                        case 6:
                            C8WP c8wp4 = c39190IiF.A08;
                            C24750yX.A0F(c8wp4);
                            List list2 = c8wp4.A05;
                            if (list2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int size = list2.size();
                            C8WP c8wp5 = c39190IiF.A08;
                            C24750yX.A0F(c8wp5);
                            if (!c8wp5.A06) {
                                size++;
                            }
                            C8WP c8wp6 = c39190IiF.A08;
                            C24750yX.A0F(c8wp6);
                            if (c8wp6.A00 - 1 == size) {
                                C8WP c8wp7 = c39190IiF.A08;
                                C24750yX.A0F(c8wp7);
                                if (c8wp7.A00 == 3) {
                                    C8WP c8wp8 = c39190IiF.A08;
                                    C24750yX.A0F(c8wp8);
                                    List list3 = c8wp8.A05;
                                    if (list3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (list3.size() == 1) {
                                        C8WP c8wp9 = c39190IiF.A08;
                                        C24750yX.A0F(c8wp9);
                                        List list4 = c8wp9.A05;
                                        if (list4 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        RowReceiptParticipant rowReceiptParticipant = (RowReceiptParticipant) list4.get(0);
                                        C36611i3 c36611i3 = (C36611i3) C273418w.A0D(c39190IiF.A03);
                                        C8WP c8wp10 = c39190IiF.A08;
                                        C24750yX.A0F(c8wp10);
                                        String strA09 = c36611i3.A09(rowReceiptParticipant.A01, c8wp10.A02.A0V);
                                        long j3 = rowReceiptParticipant.A00;
                                        if (j3 == -1) {
                                            rowReceiptTextView = c39190IiF.A04;
                                            context = c39190IiF.getContext();
                                            C24750yX.A0F(context);
                                            i2 = 2132025958;
                                            objArr = new Object[]{strA09};
                                        } else {
                                            String strA012 = C2VJ.A01(c39190IiF.A09, j3, true);
                                            rowReceiptTextView = c39190IiF.A04;
                                            context = c39190IiF.getContext();
                                            C24750yX.A0F(context);
                                            i2 = 2132025959;
                                            objArr = new Object[]{strA09, strA012};
                                        }
                                        string = context.getString(i2, objArr);
                                    } else {
                                        C8WP c8wp11 = c39190IiF.A08;
                                        C24750yX.A0F(c8wp11);
                                        if (c8wp11.A00 - 1 == size) {
                                            rowReceiptTextView = c39190IiF.A04;
                                            Context context4 = c39190IiF.getContext();
                                            C24750yX.A0F(context4);
                                            string = context4.getString(2132025955);
                                        } else {
                                            C8WP c8wp12 = c39190IiF.A08;
                                            if (c8wp12 == null || (list = c8wp12.A05) == null) {
                                                throw AnonymousClass001.A0L("Required value was null.");
                                            }
                                            Message message8 = c8wp12.A02;
                                            if (message8 == null || (threadKey = message8.A0V) == null) {
                                                throw AnonymousClass001.A0L("Required value was null.");
                                            }
                                            arrayListA01 = AbstractC29301Ir.A01(list.size());
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                arrayListA01.add(((C36611i3) C273418w.A0D(c39190IiF.A03)).A09(((RowReceiptParticipant) it.next()).A01, threadKey));
                                            }
                                            rowReceiptTextView = c39190IiF.A04;
                                            j53 = new J53();
                                            j53.A01 = null;
                                            j53.A00 = threadKey;
                                            j53.A02 = list;
                                            j53.A03 = arrayListA01;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            rowReceiptTextView.A09(j53);
                                            Resources resources3222222 = c39190IiF.getResources();
                                            int dimensionPixelSize3222222 = resources3222222.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                                            int dimensionPixelSize4222222 = resources3222222.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                                            FrameLayout.LayoutParams layoutParamsA0J2222222 = AbstractC165627oS.A0J(c39190IiF.A01);
                                            if (c8wp.A06) {
                                            }
                                            layoutParamsA0J2222222.gravity = i4;
                                        }
                                    }
                                    j53 = new J53();
                                    j53.A01 = string;
                                    arrayListA01 = null;
                                    j53.A00 = null;
                                    j53.A02 = null;
                                    j53.A03 = arrayListA01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    rowReceiptTextView.A09(j53);
                                    Resources resources32222222 = c39190IiF.getResources();
                                    int dimensionPixelSize32222222 = resources32222222.getDimensionPixelSize(C01882._name_removed__res_0x7f190018);
                                    int dimensionPixelSize42222222 = resources32222222.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
                                    FrameLayout.LayoutParams layoutParamsA0J22222222 = AbstractC165627oS.A0J(c39190IiF.A01);
                                    if (c8wp.A06) {
                                    }
                                    layoutParamsA0J22222222.gravity = i4;
                                }
                            }
                            C02M.A00(-1814277016);
                            return;
                        default:
                            throw C18N.A16();
                    }
                case 12:
                    C38996IeI c38996IeI = (C38996IeI) view;
                    C2U3 c2u3 = ((C197429Rq) interfaceC22329Ajq).A01;
                    if (c2u3 != null) {
                        C3EB c3eb = C3EB.$redex_init_class;
                        int iOrdinal = c2u3.ordinal();
                        if (iOrdinal != 1) {
                            i = 2132027084;
                            if (iOrdinal != 2) {
                                i = 2132027085;
                            }
                        } else {
                            i = 2132027083;
                        }
                        c38996IeI.setText(i);
                    }
                    C02M.A00(-1814277016);
                    return;
                case 24:
                    C39204IjA c39204IjA = (C39204IjA) view;
                    C181488gO c181488gO2 = (C181488gO) interfaceC22329Ajq;
                    InterfaceC187048r6 interfaceC187048r6 = c6tk.A01;
                    C02M.A05("MessageHScrollAttachmentView.setRowMessageItem", 733314508);
                    try {
                        c39204IjA.A07 = c181488gO2;
                        if (c181488gO2 != null) {
                            boolean z9 = c181488gO2.A0a;
                            UserTileView userTileView = c39204IjA.A0C;
                            C24750yX.A0F(userTileView);
                            userTileView.setVisibility(AbstractC36437HSs.A04(z9 ? 1 : 0));
                            C02M.A05("MessageHScrollAttachmentView.updateUserTile", -248325478);
                            try {
                                UserTileView userTileView2 = c39204IjA.A0C;
                                C24750yX.A0F(userTileView2);
                                FrameLayout.LayoutParams layoutParamsA0J3 = AbstractC165627oS.A0J(userTileView2);
                                layoutParamsA0J3.gravity = 83;
                                userTileView2.setLayoutParams(layoutParamsA0J3);
                                if (!z9 && (c181488gO = c39204IjA.A07) != null) {
                                    int iA03 = AbstractC36437HSs.A03(C8ZE.A00(c181488gO.A0F) ? 1 : 0);
                                    c39204IjA.A00 = iA03;
                                    userTileView2.setVisibility(iA03);
                                    C181488gO c181488gO3 = c39204IjA.A07;
                                    C24750yX.A0F(c181488gO3);
                                    Message message9 = c181488gO3.A03;
                                    C273418w.A0G(c39204IjA.A03);
                                    String strA002 = C8XI.A00(message9);
                                    C51282Os c51282Os = (C51282Os) C273418w.A0D(c39204IjA.A04);
                                    C24750yX.A0F(c51282Os);
                                    ThreadKey threadKey3 = message9.A0V;
                                    C24750yX.A0F(threadKey3);
                                    ParticipantInfo participantInfo = message9.A0L;
                                    C24750yX.A0F(participantInfo);
                                    userTileView2.A03(C51282Os.A00(threadKey3, c51282Os, participantInfo.A0G, strA002, null));
                                }
                                C02M.A00(1463744322);
                                C24750yX.A0F(c39204IjA.A09);
                                Resources resourcesA08 = AbstractC165607oQ.A08(c39204IjA);
                                C181488gO c181488gO4 = c39204IjA.A07;
                                C24750yX.A0F(c181488gO4);
                                Integer num18 = c181488gO4.A0F;
                                C40786JSg c40786JSg = c39204IjA.A08;
                                if (c40786JSg != null) {
                                    int dimensionPixelOffset = resourcesA08.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a);
                                    int dimensionPixelOffset2 = resourcesA08.getDimensionPixelOffset(2132344832);
                                    if (num18 != null) {
                                        switch (num18.intValue()) {
                                            case 2:
                                            case 3:
                                                i13 = dimensionPixelOffset;
                                                if (!z9) {
                                                    i13 = dimensionPixelOffset2;
                                                    dimensionPixelOffset2 = dimensionPixelOffset;
                                                }
                                                i12 = dimensionPixelOffset2;
                                                dimensionPixelOffset2 = dimensionPixelOffset;
                                                break;
                                            case 4:
                                            case 5:
                                                int i14 = dimensionPixelOffset;
                                                if (!z9) {
                                                    i14 = dimensionPixelOffset2;
                                                    dimensionPixelOffset2 = dimensionPixelOffset;
                                                }
                                                i12 = dimensionPixelOffset;
                                                dimensionPixelOffset = i14;
                                                i13 = i12;
                                                break;
                                            case 6:
                                            case 7:
                                                i13 = dimensionPixelOffset2;
                                                if (z9) {
                                                    i13 = dimensionPixelOffset;
                                                    dimensionPixelOffset = dimensionPixelOffset2;
                                                }
                                                dimensionPixelOffset2 = dimensionPixelOffset;
                                                i12 = dimensionPixelOffset;
                                                dimensionPixelOffset = i13;
                                                break;
                                            default:
                                                dimensionPixelOffset2 = dimensionPixelOffset;
                                                i12 = dimensionPixelOffset;
                                                i13 = i12;
                                                break;
                                        }
                                        c40786JSg.A02 = dimensionPixelOffset;
                                        c40786JSg.A03 = dimensionPixelOffset2;
                                        c40786JSg.A01 = i12;
                                        c40786JSg.A00 = i13;
                                    } else {
                                        dimensionPixelOffset2 = dimensionPixelOffset;
                                        i12 = dimensionPixelOffset;
                                        i13 = i12;
                                        c40786JSg.A02 = dimensionPixelOffset;
                                        c40786JSg.A03 = dimensionPixelOffset2;
                                        c40786JSg.A01 = i12;
                                        c40786JSg.A00 = i13;
                                    }
                                    C02M.A00(-1814277016);
                                    return;
                                }
                                HScrollAttachmentContainer hScrollAttachmentContainer = c39204IjA.A0B;
                                C24750yX.A0F(hScrollAttachmentContainer);
                                C24750yX.A0F(c40786JSg);
                                int i15 = c40786JSg.A02;
                                int i16 = c40786JSg.A03;
                                int i17 = c40786JSg.A01;
                                int i18 = c40786JSg.A00;
                                int[] iArr = hScrollAttachmentContainer.A0U().A0D;
                                iArr[0] = i15;
                                iArr[1] = i16;
                                iArr[2] = i17;
                                iArr[3] = i18;
                                C37625Hty c37625HtyA0U = hScrollAttachmentContainer.A0U();
                                C183008jN c183008jN = (C183008jN) C273418w.A0D(c39204IjA.A05);
                                FbUserSession fbUserSession2 = c39204IjA.A01;
                                C181488gO c181488gO5 = c39204IjA.A07;
                                C24750yX.A0F(c181488gO5);
                                Message message10 = c181488gO5.A03;
                                C6TL c6tl = c39204IjA.A0A;
                                C24750yX.A0G(fbUserSession2, 0);
                                c37625HtyA0U.A05 = new C183018jO(fbUserSession2, message10, null, c183008jN, c6tl);
                                C37625Hty c37625HtyA0U2 = hScrollAttachmentContainer.A0U();
                                C24750yX.A0F(interfaceC187048r6);
                                C24750yX.A0G(interfaceC187048r6, 0);
                                c37625HtyA0U2.A02 = interfaceC187048r6;
                                C181488gO c181488gO6 = c39204IjA.A07;
                                C24750yX.A0F(c181488gO6);
                                C181488gO c181488gO7 = c39204IjA.A07;
                                C24750yX.A0F(c181488gO7);
                                C8Z7 c8z7 = c181488gO7.A06;
                                synchronized (c8z7) {
                                    try {
                                        i11 = c8z7.A00;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                C24750yX.A0G(c181488gO6, 1);
                                InterfaceC22304AjR interfaceC22304AjR = c181488gO6.A03.A09;
                                if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null) {
                                    String strA0m = ((C6GM) interfaceC22304AjR).A0m();
                                    AnonymousClass066.A03(strA0m);
                                    hScrollAttachmentContainer.A07 = strA0m;
                                    C37625Hty c37625HtyA0U3 = hScrollAttachmentContainer.A0U();
                                    ImmutableList immutableListA0z = c118265hNBG0.A0z();
                                    c37625HtyA0U3.A03 = c181488gO6;
                                    if (!c37625HtyA0U3.A0A.isEmpty() && c37625HtyA0U3.A04 != null) {
                                        c37625HtyA0U3.A0A = ImmutableList.m410of();
                                        c37625HtyA0U3.A06();
                                    }
                                    if (immutableListA0z == null) {
                                        immutableListA0z = C18N.A0c();
                                    }
                                    c37625HtyA0U3.A0A = immutableListA0z;
                                    c37625HtyA0U3.A04 = c37625HtyA0U3.A06.A00(immutableListA0z);
                                    c37625HtyA0U3.A06();
                                    C39247IkO c39247IkO = hScrollAttachmentContainer.A05;
                                    if (c39247IkO == null) {
                                        C24750yX.A0O("viewPager");
                                    } else {
                                        c39247IkO.A0S(i11, false);
                                        if (hScrollAttachmentContainer.A0U().A0D() != 0) {
                                            C40858JVk c40858JVk = hScrollAttachmentContainer.A03;
                                            if (c40858JVk == null) {
                                                C24750yX.A0O("hScrollAnalyticsListenerManager");
                                            } else {
                                                ImmutableList immutableListBGY = ((InterfaceC22305AjS) AbstractC93744aC.A0g(hScrollAttachmentContainer.A0U().A0A, 0)).BGY();
                                                C24750yX.A0C(immutableListBGY);
                                                c40858JVk.A00(immutableListBGY);
                                                String str7 = hScrollAttachmentContainer.A07;
                                                if (str7 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                J8R j8r = hScrollAttachmentContainer.A04;
                                                if (j8r == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                j8r.A01(fbUserSession2, (InterfaceC22305AjS) AbstractC93744aC.A0g(hScrollAttachmentContainer.A0U().A0A, 0), str7, 0);
                                            }
                                        }
                                        C24750yX.A0F((C178388a4) C273418w.A0D(c39204IjA.A02));
                                        userTileView.setVisibility(z9 ? 8 : AbstractC36437HSs.A03(C8ZE.A00(c181488gO2.A0F) ? 1 : 0));
                                        C39204IjA.A00(c39204IjA, c181488gO2);
                                    }
                                    throw C0RU.createAndThrow();
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            } catch (Throwable th2) {
                                C02M.A00(1397119262);
                                throw th2;
                            }
                        }
                        C02M.A00(-1651419822);
                        C02M.A00(-1814277016);
                        return;
                    } catch (Throwable th3) {
                        C02M.A00(-1347960092);
                        throw th3;
                    }
                case 36:
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    ((InterfaceC164317lx) view).AC1((C181488gO) interfaceC22329Ajq);
                    C02M.A00(-1814277016);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    FbUserSession fbUserSession3 = c6tk.A06;
                    CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView = (CoalescedAdminMessageGameUpdateView) view;
                    AEF aef = (AEF) interfaceC22329Ajq;
                    C24750yX.A0G(aef, 1);
                    coalescedAdminMessageGameUpdateView.A06 = aef;
                    coalescedAdminMessageGameUpdateView.A01 = fbUserSession3;
                    CoalescedAdminMessageGameUpdateView.A01(coalescedAdminMessageGameUpdateView);
                    C02M.A00(-1814277016);
                    return;
                default:
                    C02M.A00(-1814277016);
                    return;
            }
        } catch (Throwable th4) {
            C02M.A00(-1046431523);
            throw th4;
        }
        C02M.A00(-1046431523);
        throw th4;
    }
}
