package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.call.gen.ParticipantMediaState;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.grid.gen.GridModel;
import com.facebook.rsys.mosaicgrid.gen.FrameSize;
import com.facebook.rsys.mosaicgrid.gen.GridParticipantMediaInfo;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.views.omnigrid.GridItemSize;
import com.facebook.rtc.views.omnigrid.GridItemType;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ki */
/* loaded from: classes5.dex */
public final class C8Ki extends AbstractC191338zW {
    public ImmutableList A00;
    public Function0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C1916791i A0H;
    public final AbstractC190198xY A0I;
    public final InterfaceC21971AdU A0J;
    public final C188478uY A0K;
    public final C0K4 A0L;
    public final Context A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C207069ry A0P;
    public final Function0 A0Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8Ki(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(context, 3);
        this.A02 = fbUserSession;
        this.A0M = context;
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 67457);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0O = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A0N = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 65970);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66079);
        this.A09 = C273318u.A01(context, 66848);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 67469);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 67453);
        this.A0Q = new C186548qD(this, 26);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0K = new C188478uY(this, 12);
        this.A0J = new InterfaceC21971AdU() { // from class: X.91O
            @Override // p000X.InterfaceC21971AdU
            public final void CcQ() {
                C8Ki c8Ki = this.A00;
                C8Ki.A04(c8Ki, AbstractC165637oT.A0k(c8Ki.A0E));
            }
        };
        this.A0I = new C1916391e(this, 3);
        this.A0P = new C207069ry();
        this.A0L = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 25));
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A00 = immutableListM410of;
        this.A0H = new C1916791i(this, 10);
    }

    private final C8J7 A00() {
        return (C8J7) this.A0N.A00.get();
    }

    public static final C8HQ A01(C8Ki c8Ki) {
        return (C8HQ) c8Ki.A0O.A00.get();
    }

    private final C9HU A02() {
        Integer numValueOf = null;
        if (!A05()) {
            return null;
        }
        Resources resources = ((InterfaceC22320Ajh) C8r3.A0N(this)).getContext().getResources();
        int i = resources.getDisplayMetrics().heightPixels;
        C0M4 c0m4 = this.A03.A00;
        InterfaceC22286Aj6 interfaceC22286Aj6 = AbstractC165627oS.A0e(c0m4).A08;
        int dimension = (int) resources.getDimension(C01882._name_removed__res_0x7f190044);
        Integer num = A0B.A00;
        if (interfaceC22286Aj6 != null) {
            Optional.fromNullable(((C8r3) this).A00).get();
        }
        float dimension2 = (resources.getDimension(C01882._name_removed__res_0x7f190014) + A00().A06.top) / (i - dimension);
        Integer num2 = C0RG.A01;
        if (AbstractC185248nT.A01(((AbstractC191338zW) this).A00) && A00().A07 == C0RG.A00 && (AbstractC165627oS.A0e(c0m4).A05 == 3 || AbstractC165627oS.A0e(c0m4).A05 == 0)) {
            numValueOf = Integer.valueOf(A00().A00 + A00().A06.top);
        }
        Integer numValueOf2 = Integer.valueOf(dimension);
        Float fValueOf = Float.valueOf(dimension2);
        C18P.A1I(num, num2);
        C9HU c9hu = new C9HU();
        c9hu.A02 = num;
        c9hu.A05 = num2;
        c9hu.A03 = numValueOf2;
        c9hu.A04 = num2;
        c9hu.A00 = 4;
        c9hu.A01 = fValueOf;
        c9hu.A06 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9hu;
    }

    /* JADX WARN: Code restructure failed: missing block: B:581:0x0106, code lost:
    
        if (r3 != 3) goto L582;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0143, code lost:
    
        if (r14 != false) goto L599;
     */
    /* JADX WARN: Removed duplicated region for block: B:1027:0x0c03 A[Catch: all -> 0x0c13, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x013d A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0140 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x017b A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:620:0x01fd A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:638:0x027c A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:651:0x02e3 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:657:0x031c A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:659:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x037a A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:683:0x03ab A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:687:0x03b7 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x03f3 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:705:0x03fd A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x0461 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:733:0x048f A[Catch: all -> 0x0c13, LOOP:1: B:731:0x0489->B:733:0x048f, LOOP_END, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:747:0x04dd A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0501 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:769:0x056d A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0595 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:779:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x05d0 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:786:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x05f1 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:791:0x0606 A[Catch: all -> 0x0c13, TryCatch #0 {all -> 0x0c13, blocks: (B:541:0x0008, B:544:0x0044, B:604:0x0150, B:605:0x0154, B:618:0x0189, B:620:0x01fd, B:622:0x0205, B:623:0x0211, B:625:0x021f, B:626:0x022b, B:628:0x0235, B:630:0x0249, B:636:0x0267, B:638:0x027c, B:643:0x02aa, B:641:0x0289, B:644:0x02ab, B:646:0x02b5, B:648:0x02c3, B:649:0x02c5, B:651:0x02e3, B:652:0x02ef, B:655:0x02fd, B:657:0x031c, B:660:0x032c, B:662:0x0346, B:664:0x034c, B:666:0x0352, B:668:0x0356, B:670:0x0367, B:671:0x036b, B:676:0x0376, B:678:0x037a, B:680:0x037e, B:681:0x0383, B:683:0x03ab, B:684:0x03ad, B:685:0x03b1, B:687:0x03b7, B:689:0x03bf, B:690:0x03c5, B:692:0x03cd, B:697:0x03e5, B:695:0x03d7, B:696:0x03e3, B:700:0x03ed, B:702:0x03f3, B:705:0x03fd, B:707:0x0407, B:709:0x040f, B:711:0x0417, B:712:0x041b, B:716:0x042a, B:718:0x042e, B:721:0x0438, B:723:0x043e, B:724:0x0449, B:720:0x0432, B:713:0x0421, B:714:0x0426, B:725:0x044c, B:730:0x0471, B:731:0x0489, B:733:0x048f, B:745:0x04c7, B:747:0x04dd, B:748:0x04e6, B:750:0x04ec, B:752:0x04f9, B:755:0x0501, B:757:0x051a, B:758:0x0524, B:760:0x052d, B:765:0x0541, B:766:0x054a, B:768:0x0550, B:775:0x0595, B:780:0x059e, B:781:0x05a0, B:783:0x05d0, B:784:0x05d2, B:789:0x05f6, B:791:0x0606, B:798:0x061e, B:995:0x0b53, B:1000:0x0b7b, B:1001:0x0b83, B:1003:0x0b89, B:1004:0x0b93, B:1008:0x0b9b, B:1009:0x0b9f, B:1011:0x0ba5, B:1012:0x0baf, B:1013:0x0bb2, B:1015:0x0bbf, B:1017:0x0bc5, B:1019:0x0bcf, B:1021:0x0be2, B:1023:0x0bea, B:1024:0x0bf9, B:1030:0x0c0c, B:1031:0x0c12, B:787:0x05f1, B:772:0x058c, B:763:0x053a, B:769:0x056d, B:771:0x0581, B:740:0x04a7, B:742:0x04b8, B:728:0x0461, B:1027:0x0c03, B:599:0x0145, B:548:0x007c, B:550:0x0084, B:553:0x0096, B:554:0x00aa, B:556:0x00b0, B:557:0x00bc, B:560:0x00c4, B:572:0x00d8, B:573:0x00e0, B:575:0x00eb, B:585:0x010e, B:587:0x0116, B:617:0x0184, B:633:0x0256, B:634:0x0261, B:616:0x0182, B:614:0x017e, B:593:0x012e, B:594:0x0139, B:596:0x013d, B:597:0x0140, B:590:0x0129, B:613:0x017b, B:603:0x014d, B:606:0x015a, B:608:0x015f, B:609:0x0163, B:611:0x0167, B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1035:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:792:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:845:0x0804 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:847:0x080e A[PHI: r26
      0x080e: PHI (r26v5 boolean) = (r26v2 boolean), (r26v6 boolean) binds: [B:846:0x080c, B:844:0x0802] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:868:0x0861 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:872:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:902:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x08ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:908:0x08f4  */
    /* JADX WARN: Removed duplicated region for block: B:915:0x0900 A[PHI: r8
      0x0900: PHI (r8v11 boolean) = (r8v5 boolean), (r8v5 boolean), (r8v5 boolean), (r8v5 boolean), (r8v5 boolean), (r8v12 boolean) binds: [B:909:0x08f5, B:910:0x08f7, B:911:0x08f9, B:912:0x08fb, B:914:0x08fe, B:907:0x08f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0906 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:921:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:925:0x0914 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:928:0x091d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:929:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:931:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x0926 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:944:0x0997 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:945:0x09a0 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:947:0x09a7 A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:948:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:957:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:960:0x09cb A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:962:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x09fd A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0aac A[Catch: all -> 0x0c0b, TryCatch #1 {all -> 0x0c0b, blocks: (B:799:0x065a, B:801:0x0660, B:804:0x066f, B:807:0x06e6, B:809:0x06f8, B:811:0x06fc, B:812:0x0700, B:814:0x0704, B:991:0x0b43, B:817:0x074b, B:988:0x0af5, B:990:0x0afb, B:821:0x0798, B:822:0x079e, B:823:0x07af, B:825:0x07b5, B:827:0x07c1, B:828:0x07c3, B:830:0x07cd, B:835:0x07d8, B:836:0x07da, B:831:0x07d0, B:837:0x07eb, B:839:0x07f3, B:841:0x07f8, B:848:0x0810, B:850:0x0814, B:864:0x083e, B:869:0x0864, B:870:0x0866, B:874:0x0872, B:878:0x087b, B:880:0x0881, B:881:0x0885, B:883:0x088c, B:887:0x08a0, B:889:0x08a4, B:891:0x08aa, B:893:0x08ba, B:895:0x08be, B:897:0x08c2, B:899:0x08cb, B:900:0x08d5, B:940:0x0938, B:926:0x0916, B:942:0x093e, B:944:0x0997, B:947:0x09a7, B:952:0x09b2, B:958:0x09c3, B:960:0x09cb, B:961:0x09cf, B:966:0x09fd, B:967:0x0a05, B:969:0x0a0b, B:971:0x0a18, B:972:0x0a1c, B:973:0x0a5a, B:975:0x0a60, B:976:0x0a76, B:977:0x0a7e, B:979:0x0a84, B:981:0x0a91, B:982:0x0a95, B:983:0x0aac, B:984:0x0ac1, B:986:0x0ac7, B:987:0x0ae3, B:951:0x09b0, B:950:0x09ad, B:945:0x09a0, B:932:0x0926, B:941:0x093b, B:936:0x092f, B:868:0x0861, B:853:0x081b, B:854:0x0820, B:856:0x0826, B:858:0x0832, B:992:0x0b48, B:993:0x0b4f, B:845:0x0804), top: B:1036:0x065a, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C8Ki c8Ki, AbstractC186988qx abstractC186988qx) {
        C194999Ho c194999Ho;
        Integer num;
        List listA07;
        Integer num2;
        Rect rect;
        boolean z;
        int i;
        C0M4 c0m4;
        boolean z2;
        int i2;
        boolean zA05;
        Iterator it;
        C186388pu c186388pu;
        Map mapA0E;
        boolean z3;
        boolean z4;
        float fSqrt;
        float f;
        boolean z5;
        boolean z6;
        Integer num3;
        AbstractC189798wn abstractC189798wn;
        C8H3 c8h3;
        C8H3 c8h32;
        C8H3 c8h33;
        C8H3 c8h34;
        AbstractC189798wn c189738wh;
        Function1 function1;
        C8H3 c8h35;
        boolean z7;
        Object next;
        GridItemSize gridItemSize;
        int i3;
        int i4;
        boolean z8;
        int i5;
        String str;
        int i6;
        GridItemSize gridItemSize2;
        String str2;
        CallParticipant callParticipant;
        int i7;
        int i8;
        CallParticipant callParticipant2;
        String str3;
        C190338xn c190338xn;
        int iA06;
        List list;
        C02M.A05("MultiParticipantRsysPresenter.doRender", 358230625);
        try {
            InterfaceC881448s interfaceC881448s = CryptoE2eeModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) abstractC186988qx.A05(interfaceC881448s);
            InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s2);
            CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s2);
            InterfaceC881448s interfaceC881448s3 = State.CONVERTER;
            C24750yX.A0D(interfaceC881448s3);
            State state = (State) abstractC186988qx.A05(interfaceC881448s3);
            InterfaceC22320Ajh interfaceC22320Ajh = (InterfaceC22320Ajh) Optional.fromNullable(((C8r3) c8Ki).A00).orNull();
            if (interfaceC22320Ajh == null) {
                i6 = -824686238;
            } else {
                Context context = interfaceC22320Ajh.getContext();
                C91V c91v = (C91V) c8Ki.A0B.A00.get();
                String str4 = ((AbstractC191338zW) c8Ki).A01;
                int i9 = A01(c8Ki).A02;
                C0M4 c0m42 = c8Ki.A0F.A00;
                boolean z9 = ((C40531pn) ((C49W) c0m42.get())).A0O;
                InterfaceC881448s interfaceC881448s4 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s4);
                CallModel callModel2 = (CallModel) abstractC186988qx.A05(interfaceC881448s4);
                if (callModel2 == null) {
                    if (z9) {
                        List list2 = C17700kr.A00;
                        num = C0RG.A0C;
                        list = list2;
                        c194999Ho = new C194999Ho(num, list);
                        c91v.A00 = c194999Ho;
                        List<String> list3 = (List) c194999Ho.A01;
                        List listA0s = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list3), new C187428rm(c8Ki, 8));
                        context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                        HashSet hashSet = new HashSet();
                        C80113nm c80113nm = ((AbstractC191338zW) c8Ki).A00;
                        boolean z10 = AbstractC185248nT.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C8CP;
                        int i10 = A01(c8Ki).A02;
                        C0M4 c0m43 = c8Ki.A09.A00;
                        boolean zA00 = ((C8G1) c0m43.get()).A00();
                        boolean z11 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                        rect = c8Ki.A00().A06;
                        if (rect != null) {
                            C2N6.A07(rect, "windowInsetsPadding");
                            throw C0RU.createAndThrow();
                        }
                        if (!hashSet.contains("windowInsetsPadding")) {
                            HashSet hashSet2 = new HashSet(hashSet);
                            hashSet = hashSet2;
                            hashSet2.add("windowInsetsPadding");
                        }
                        Integer num4 = C0RG.A00;
                        if (!hashSet.contains("gridSummaryRole")) {
                            HashSet hashSet3 = new HashSet(hashSet);
                            hashSet = hashSet3;
                            hashSet3.add("gridSummaryRole");
                        }
                        if (!c194999Ho.equals(C91W.A00) || AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01()) {
                            c0m43.get();
                            int i11 = c8Ki.A00().A06.bottom;
                            if (c8Ki.A00().A07 == num4) {
                                if (Optional.fromNullable(((C8r3) c8Ki).A00).isPresent()) {
                                    Optional.fromNullable(((C8r3) c8Ki).A00).get();
                                    iA06 = ((C8J7) ((C91Y) c8Ki.A05.A00.get()).A00.get()).A06();
                                } else {
                                    iA06 = 0;
                                }
                                i11 += iA06;
                            }
                            i = 0;
                            if (A01(c8Ki).A02 == 2 && (c190338xn = (C190338xn) AbstractC165607oQ.A0u(c80113nm).A00(C190338xn.class)) != null) {
                                i = c190338xn.A00;
                            }
                            int iMax = Math.max(i11, i);
                            C0M4 c0m44 = c8Ki.A0D.A00;
                            AbstractC198729aC abstractC198729aC = ((C8HR) c0m44.get()).A00;
                            if (!hashSet.contains("callScreenLayout")) {
                                HashSet hashSet4 = new HashSet(hashSet);
                                hashSet = hashSet4;
                                hashSet4.add("callScreenLayout");
                            }
                            boolean z12 = c8Ki.A00().A07 == num4;
                            boolean z13 = ((C8QA) c8Ki.A06.A00.get()).A08;
                            c0m4 = c8Ki.A03.A00;
                            if (((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A03 == 4) {
                                boolean z14 = ((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A05 == 4;
                                boolean z15 = !AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01();
                                ArrayList arrayListA0g = AbstractC12100Xa.A0g(listA0s);
                                if (callModel == null || !C8R2.A0H(callModel)) {
                                    z2 = false;
                                    if (callModel != null) {
                                        callParticipant2 = callModel.selfParticipant;
                                        if (callParticipant2 != null && (str3 = callParticipant2.userId) != null) {
                                            arrayListA0g.add(0, str3);
                                        }
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    C189568wO c189568wO = (C189568wO) c8Ki.A0A.A00.get();
                                    C189568wO.A00();
                                    ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c189568wO.A00);
                                    C24750yX.A0C(immutableMapCopyOf);
                                    InterfaceC881448s interfaceC881448s5 = MosaicGridModel.CONVERTER;
                                    C24750yX.A0D(interfaceC881448s5);
                                    MosaicGridModel mosaicGridModel = (MosaicGridModel) abstractC186988qx.A05(interfaceC881448s5);
                                    Map map = mosaicGridModel != null ? mosaicGridModel.gridParticipants : null;
                                    for (String str5 : list3) {
                                        GridParticipantMediaInfo gridParticipantMediaInfo = map != null ? (GridParticipantMediaInfo) map.get(str5) : null;
                                        GridItemSize gridItemSize3 = (GridItemSize) immutableMapCopyOf.get(str5);
                                        if (gridItemSize3 == null || gridItemSize3.equals(AbstractC204769ne.A00)) {
                                            if (gridParticipantMediaInfo != null) {
                                                FrameSize frameSize = gridParticipantMediaInfo.videoSize;
                                                gridItemSize3 = new GridItemSize(frameSize.width, frameSize.height);
                                            } else {
                                                gridItemSize3 = AbstractC204769ne.A00;
                                            }
                                        }
                                        linkedHashMap.put(str5, gridItemSize3);
                                    }
                                    if (!list3.isEmpty()) {
                                        linkedHashMap.put("123", AbstractC204769ne.A00);
                                    }
                                    if (z2) {
                                        CameraModel cameraModel = (CameraModel) AbstractC186988qx.A04(CameraModel.CONVERTER, abstractC186988qx);
                                        if (cameraModel != null) {
                                            if (AbstractC165617oR.A0A(context).orientation != 2 || AbstractC165637oT.A1X(c8Ki.A0C)) {
                                                i7 = cameraModel.targetCaptureResolutionHeight;
                                                i8 = cameraModel.targetCaptureResolutionWidth;
                                            } else {
                                                i7 = cameraModel.targetCaptureResolutionWidth;
                                                i8 = cameraModel.targetCaptureResolutionHeight;
                                            }
                                            gridItemSize2 = new GridItemSize(i7, i8);
                                        } else {
                                            gridItemSize2 = AbstractC204769ne.A00;
                                        }
                                        if (callModel == null || (callParticipant = callModel.selfParticipant) == null || (str2 = callParticipant.userId) == null) {
                                            str2 = ((FbUserSessionImpl) c8Ki.A02).A00;
                                        }
                                        if (linkedHashMap.get(str2) != null) {
                                            C78343kV.A03.A08("MultiParticipantRsysPresenter", "Self user ID present in remote participants. Overwriting GridItemSize with local information.", new Object[0]);
                                        }
                                        linkedHashMap.put(str2, gridItemSize2);
                                    }
                                    C189738wh c189738wh2 = new C189738wh(C01882._name_removed__res_0x7f19000e);
                                    i2 = A01(c8Ki).A02;
                                    float f2 = 1.75f;
                                    if (i2 == 0) {
                                        if (!((C8JB) c8Ki.A08.A00.get()).A0P()) {
                                            f2 = 1.0f;
                                        }
                                        zA05 = c8Ki.A05();
                                        List listA0A = C8R2.A0A(callModel, true);
                                        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0A, 10));
                                        it = listA0A.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((CallParticipant) it.next()).userId);
                                        }
                                        C207069ry c207069ry = c8Ki.A0P;
                                        if (!(AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C197679Ty)) {
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator it2 = arrayListA0g.iterator();
                                            while (it2.hasNext()) {
                                                Object next2 = it2.next();
                                                if (arrayList.contains((String) next2)) {
                                                    arrayList2.add(next2);
                                                }
                                            }
                                            arrayListA0g = arrayList2;
                                        }
                                        if (callModel != null) {
                                            String str6 = callModel.selfParticipant.userId;
                                            C24750yX.A0B(str6);
                                            c186388pu = new C186388pu(str6, AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C197679Ty ? ((C49W) c0m42.get()).BYq() : C8R2.A0H(callModel));
                                            ArrayList arrayList3 = callModel.remoteParticipants;
                                            if (arrayList3 != null) {
                                                int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayList3, 10));
                                                if (iA00 < 16) {
                                                    iA00 = 16;
                                                }
                                                mapA0E = new LinkedHashMap(iA00);
                                                Iterator it3 = arrayList3.iterator();
                                                while (it3.hasNext()) {
                                                    CallParticipant callParticipant3 = (CallParticipant) it3.next();
                                                    String str7 = callParticipant3.userId;
                                                    C24750yX.A0B(str7);
                                                    ParticipantMediaState participantMediaState = callParticipant3.mediaState;
                                                    C24750yX.A0B(participantMediaState);
                                                    mapA0E.put(str7, new C186388pu(str7, AbstractC185628o9.A01(participantMediaState)));
                                                }
                                            }
                                            int i12 = state == null ? state.callState : 0;
                                            int i13 = callModel == null ? callModel.inCallState : 0;
                                            boolean z16 = ((C40531pn) ((C49W) c0m42.get())).A0O;
                                            boolean zA01 = AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01();
                                            Function0 function0 = c8Ki.A0Q;
                                            boolean z17 = ((C8HR) c0m44.get()).A00 instanceof C8HS;
                                            C8J7 c8j7A00 = c8Ki.A00();
                                            Rect rect2 = !z17 ? c8j7A00.A06 : c8j7A00.A04;
                                            Rect rect3 = c8Ki.A00().A06;
                                            boolean zA052 = ((C8GT) c8Ki.A0G.A00.get()).A05(str4);
                                            boolean z18 = A01(c8Ki).A02 == 2;
                                            boolean zA053 = ((C40601pw) c8Ki.A0C.A00.get()).A05();
                                            C9HU c9huA02 = !zA05 ? c8Ki.A02() : null;
                                            if (f2 == 1.75f) {
                                                boolean z19 = f2 == 2.8f;
                                                c0m43.get();
                                                C189758wj c189758wj = new C189758wj(rect2, rect3, c186388pu, c9huA02, c189738wh2, c189738wh2, arrayListA0g, linkedHashMap, mapA0E, function0, i12, i13, z16, zA052, z18, zA053, zA05, z19, A01(c8Ki).D8x(), ((Boolean) c8Ki.A0L.getValue()).booleanValue(), zA01);
                                                C02M.A05("OmniGridViewModelCreator.create", 148945339);
                                                try {
                                                    C186348pq c186348pq = c207069ry.A00;
                                                    if (c186348pq == null || !C24750yX.areEqual(c207069ry.A01, c189758wj)) {
                                                        c207069ry.A01 = c189758wj;
                                                        List<String> list4 = c189758wj.A08;
                                                        Map map2 = c189758wj.A09;
                                                        C186388pu c186388pu2 = c189758wj.A04;
                                                        Map map3 = c189758wj.A0A;
                                                        int i14 = c189758wj.A00;
                                                        int i15 = c189758wj.A01;
                                                        boolean z20 = c189758wj.A0G;
                                                        Rect rect4 = c189758wj.A02;
                                                        Rect rect5 = c189758wj.A03;
                                                        Function0 function02 = c189758wj.A0B;
                                                        AbstractC189798wn abstractC189798wn2 = c189758wj.A06;
                                                        AbstractC189798wn abstractC189798wn3 = c189758wj.A07;
                                                        boolean z21 = c189758wj.A0J;
                                                        boolean z22 = c189758wj.A0E;
                                                        boolean z23 = c189758wj.A0H;
                                                        boolean z24 = c189758wj.A0F;
                                                        Object objInvoke = c189758wj.A05;
                                                        boolean z25 = c189758wj.A0L;
                                                        boolean z26 = c189758wj.A0K;
                                                        boolean z27 = c189758wj.A0D;
                                                        boolean z28 = c189758wj.A0I;
                                                        C24750yX.A0G(list4, 0);
                                                        C24750yX.A0G(map2, 1);
                                                        C24750yX.A0G(map3, 3);
                                                        C24750yX.A0G(rect4, 7);
                                                        C24750yX.A0G(rect5, 8);
                                                        C24750yX.A0G(function02, 9);
                                                        C24750yX.A0G(abstractC189798wn2, 11);
                                                        C24750yX.A0G(abstractC189798wn3, 12);
                                                        if (!z28 || c186388pu2 == null) {
                                                            if (z20 && list4.size() == 1) {
                                                                c186348pq = C8HE.A00(new C186318pn(new C8H4(null, null, null, null, null, null, null, null, null, 32767, false, false, false, false), AX4.A00), num4, C24750yX.A07(new C190058xK(GridItemType.SELF_VIEW, num4, 0, Long.parseLong(C18N.A0w(list4, 0)))), C05A.A0E());
                                                            } else if (c186388pu2 == null) {
                                                                c186348pq = C91P.A00();
                                                            } else {
                                                                String str8 = c186388pu2.A00;
                                                                ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(list4, 10));
                                                                for (String str9 : list4) {
                                                                    if (C24750yX.areEqual(str9, str8)) {
                                                                        z8 = c186388pu2.A01;
                                                                    } else {
                                                                        C186388pu c186388pu3 = (C186388pu) map3.get(str9);
                                                                        z8 = c186388pu3 != null ? c186388pu3.A01 : false;
                                                                    }
                                                                    arrayList4.add(new C190058xK(C24750yX.areEqual(str9, str8) ? GridItemType.SELF_VIEW : GridItemType.PEER_VIEW, z8 ? C0RG.A01 : num4, !C24750yX.areEqual(str9, str8) ? 1 : 0, Long.parseLong(str9)));
                                                                }
                                                                ArrayList arrayListA0g2 = AbstractC12100Xa.A0g(arrayList4);
                                                                if (!c186388pu2.A01) {
                                                                    boolean z29 = false;
                                                                    if (z21) {
                                                                        z29 = true;
                                                                        boolean z30 = list4.size() == 2;
                                                                        if (!(arrayListA0g2 instanceof Collection) || !arrayListA0g2.isEmpty()) {
                                                                            Iterator it4 = arrayListA0g2.iterator();
                                                                            int i16 = 0;
                                                                            while (it4.hasNext()) {
                                                                                if (((C190058xK) it4.next()).A03 == C0RG.A01 && (i16 = i16 + 1) < 0) {
                                                                                    AbstractC16250gj.A1K();
                                                                                    throw C0RU.createAndThrow();
                                                                                }
                                                                            }
                                                                            z3 = true;
                                                                            if (i16 != 1) {
                                                                            }
                                                                            boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C189708we) AbstractC272018e.A05(66859)).A00.A00.get())).Ac4(36326266453908497L);
                                                                            GridSelfViewLocation gridSelfViewLocation = (!z30 || zAc4) ? GridSelfViewLocation.TOP_RIGHT : GridSelfViewLocation.TOP_LEFT;
                                                                            z4 = list4.size() == 2;
                                                                            boolean z31 = !z29 && list4.size() > 2;
                                                                            if (z26 || list4.size() != 2) {
                                                                                fSqrt = 0.25f;
                                                                                f = 0.56f;
                                                                                Float fValueOf = Float.valueOf(fSqrt);
                                                                                Float fValueOf2 = Float.valueOf(f);
                                                                                float fFloatValue = fValueOf.floatValue();
                                                                                float fFloatValue2 = fValueOf2.floatValue();
                                                                                boolean z32 = i15 == 7;
                                                                                if (z4 && z3 && !z29) {
                                                                                    z5 = true;
                                                                                    if (!z32) {
                                                                                    }
                                                                                } else {
                                                                                    z5 = false;
                                                                                    if (!z4 && z3 && z29 && z32) {
                                                                                        z6 = true;
                                                                                        if (!z26) {
                                                                                        }
                                                                                        if (i14 == 4) {
                                                                                            num3 = num4;
                                                                                            if (z23) {
                                                                                            }
                                                                                            if (z6) {
                                                                                            }
                                                                                            if (z5) {
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        z6 = false;
                                                                                        if (i14 == 4 || z22 || (z23 && z21)) {
                                                                                            num3 = num4;
                                                                                            abstractC189798wn = z23 ? abstractC189798wn3 : AbstractC189798wn.A00;
                                                                                            if (z6 && zAc4) {
                                                                                                fFloatValue *= 0.536f;
                                                                                            }
                                                                                            if (z5 || z6) {
                                                                                                float f3 = zAc4 ? 1.0f : fFloatValue2;
                                                                                                C8HE c8he = new C8HE(new C190068xL(new C8H3(rect4.left), abstractC189798wn2), new C190068xL(new C8H3(rect4.top), abstractC189798wn), new C190068xL(new C8H3(rect4.right), abstractC189798wn2), new C190068xL(new C8H3(rect4.bottom), abstractC189798wn3), num3, f3, fFloatValue, zAc4);
                                                                                                int size = list4.size();
                                                                                                c8h3 = new C8H3(0);
                                                                                                c8h32 = new C8H3(0);
                                                                                                c8h33 = new C8H3(0);
                                                                                                c8h34 = new C8H3(0);
                                                                                                c189738wh = z23 ? new C189738wh(2132344837) : new C8H3(0);
                                                                                                function1 = !z23 ? C190308xk.A00 : z24 ? AX0.A00 : AX1.A00;
                                                                                                c8h35 = new C8H3(0);
                                                                                                if (z23 || size != 2) {
                                                                                                    z7 = false;
                                                                                                    if (C24750yX.areEqual(function1, AWy.A00)) {
                                                                                                        objInvoke = function02.invoke();
                                                                                                    } else if (!z24) {
                                                                                                        objInvoke = null;
                                                                                                    }
                                                                                                    C186318pn c186318pn = new C186318pn(new C8H4(gridSelfViewLocation, c8h3, c8h32, c8h33, c8h34, c189738wh, c189738wh, c8h35, objInvoke, 7296, z7, z24, false, false), function1);
                                                                                                    if (z26) {
                                                                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                                                        Iterator it5 = arrayListA0g2.iterator();
                                                                                                        while (it5.hasNext()) {
                                                                                                            Object next3 = it5.next();
                                                                                                            if (((C190058xK) next3).A02 != GridItemType.SELF_VIEW) {
                                                                                                                arrayListA0t.add(next3);
                                                                                                            }
                                                                                                        }
                                                                                                        BTQ btq = new BTQ(new C186318pn(new C8H4(null, null, null, null, null, null, null, null, null, 32767, false, false, false, false), AWz.A00), arrayListA0t);
                                                                                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C03S.A00(map2.size()));
                                                                                                        Iterator itA12 = AnonymousClass001.A12(map2);
                                                                                                        while (itA12.hasNext()) {
                                                                                                            Map.Entry entry = (Map.Entry) itA12.next();
                                                                                                            linkedHashMap2.put(C18O.A0c(AnonymousClass001.A0j(entry)), entry.getValue());
                                                                                                        }
                                                                                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                                                        Iterator it6 = arrayListA0g2.iterator();
                                                                                                        while (it6.hasNext()) {
                                                                                                            Object next4 = it6.next();
                                                                                                            if (((C190058xK) next4).A02 == GridItemType.SELF_VIEW) {
                                                                                                                arrayListA0t2.add(next4);
                                                                                                            }
                                                                                                        }
                                                                                                        c186348pq = new C186348pq(c186318pn, btq, c8he, (Integer) (-16777216), (List) arrayListA0t2, (Map) linkedHashMap2);
                                                                                                    } else {
                                                                                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C03S.A00(map2.size()));
                                                                                                        for (Map.Entry entry2 : map2.entrySet()) {
                                                                                                            linkedHashMap3.put(Long.valueOf(Long.parseLong((String) entry2.getKey())), entry2.getValue());
                                                                                                        }
                                                                                                        c186348pq = new C186348pq(c186318pn, c8he, (Integer) (-16777216), (List) arrayListA0g2, (Map) linkedHashMap3, 16);
                                                                                                    }
                                                                                                } else {
                                                                                                    z7 = true;
                                                                                                    if (!z27) {
                                                                                                    }
                                                                                                    if (C24750yX.areEqual(function1, AWy.A00)) {
                                                                                                    }
                                                                                                    C186318pn c186318pn2 = new C186318pn(new C8H4(gridSelfViewLocation, c8h3, c8h32, c8h33, c8h34, c189738wh, c189738wh, c8h35, objInvoke, 7296, z7, z24, false, false), function1);
                                                                                                    if (z26) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if ((z5 || z6) && zAc4) {
                                                                                                num3 = C0RG.A01;
                                                                                            } else if (z30 || z31) {
                                                                                                num3 = z25 ? C0RG.A0N : C0RG.A0C;
                                                                                            }
                                                                                            if (z23) {
                                                                                            }
                                                                                            if (z6) {
                                                                                                fFloatValue *= 0.536f;
                                                                                            }
                                                                                            if (z5) {
                                                                                                if (zAc4) {
                                                                                                }
                                                                                                C8HE c8he2 = new C8HE(new C190068xL(new C8H3(rect4.left), abstractC189798wn2), new C190068xL(new C8H3(rect4.top), abstractC189798wn), new C190068xL(new C8H3(rect4.right), abstractC189798wn2), new C190068xL(new C8H3(rect4.bottom), abstractC189798wn3), num3, f3, fFloatValue, zAc4);
                                                                                                int size2 = list4.size();
                                                                                                c8h3 = new C8H3(0);
                                                                                                c8h32 = new C8H3(0);
                                                                                                c8h33 = new C8H3(0);
                                                                                                c8h34 = new C8H3(0);
                                                                                                if (z23) {
                                                                                                }
                                                                                                function1 = !z23 ? C190308xk.A00 : z24 ? AX0.A00 : AX1.A00;
                                                                                                c8h35 = new C8H3(0);
                                                                                                if (z23) {
                                                                                                    z7 = false;
                                                                                                    if (C24750yX.areEqual(function1, AWy.A00)) {
                                                                                                    }
                                                                                                    C186318pn c186318pn22 = new C186318pn(new C8H4(gridSelfViewLocation, c8h3, c8h32, c8h33, c8h34, c189738wh, c189738wh, c8h35, objInvoke, 7296, z7, z24, false, false), function1);
                                                                                                    if (z26) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                Iterator it7 = arrayListA0g2.iterator();
                                                                                do {
                                                                                    next = null;
                                                                                    if (!it7.hasNext()) {
                                                                                        break;
                                                                                    } else {
                                                                                        next = it7.next();
                                                                                    }
                                                                                } while (((C190058xK) next).A02 == GridItemType.SELF_VIEW);
                                                                                C190058xK c190058xK = (C190058xK) next;
                                                                                if (c190058xK != null && c190058xK.A03 != num4 && (gridItemSize = (GridItemSize) map2.get(String.valueOf(c190058xK.A01))) != null && (i3 = gridItemSize.height) > 0 && (i4 = gridItemSize.width) > 0) {
                                                                                    f = i4 / i3;
                                                                                    if (Float.valueOf(f) != null) {
                                                                                        fSqrt = (float) Math.sqrt(0.035f / f);
                                                                                    }
                                                                                    Float fValueOf3 = Float.valueOf(fSqrt);
                                                                                    Float fValueOf22 = Float.valueOf(f);
                                                                                    float fFloatValue3 = fValueOf3.floatValue();
                                                                                    float fFloatValue22 = fValueOf22.floatValue();
                                                                                    if (i15 == 7) {
                                                                                    }
                                                                                    if (z4) {
                                                                                        z5 = false;
                                                                                        if (!z4) {
                                                                                            z6 = false;
                                                                                            if (i14 == 4) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        z3 = false;
                                                                        boolean zAc42 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C189708we) AbstractC272018e.A05(66859)).A00.A00.get())).Ac4(36326266453908497L);
                                                                        if (z30) {
                                                                            if (list4.size() == 2) {
                                                                            }
                                                                            if (z29) {
                                                                                if (z26) {
                                                                                    fSqrt = 0.25f;
                                                                                    f = 0.56f;
                                                                                    Float fValueOf32 = Float.valueOf(fSqrt);
                                                                                    Float fValueOf222 = Float.valueOf(f);
                                                                                    float fFloatValue32 = fValueOf32.floatValue();
                                                                                    float fFloatValue222 = fValueOf222.floatValue();
                                                                                    if (i15 == 7) {
                                                                                    }
                                                                                    if (z4) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c207069ry.A00 = c186348pq;
                                                            i5 = -1779313581;
                                                        } else {
                                                            long j = Long.parseLong(c186388pu2.A00);
                                                            C186388pu c186388pu4 = (C186388pu) AbstractC12100Xa.A0O(map3.values());
                                                            Long lA0c = (c186388pu4 == null || (str = c186388pu4.A00) == null) ? null : C18O.A0c(str);
                                                            if (c186388pu2.A01) {
                                                                c186348pq = C8HE.A00(new C186318pn(new C8H4(null, null, null, null, null, null, null, null, null, 32767, false, false, false, false), AX3.A00), num4, C24750yX.A07(new C190058xK(GridItemType.SELF_VIEW, C0RG.A01, 0, j)), C05A.A0E());
                                                            } else if (lA0c != null) {
                                                                c186348pq = C8HE.A00(new C186318pn(new C8H4(null, null, null, null, null, null, null, null, null, 32767, false, false, false, false), AX2.A00), num4, C24750yX.A07(new C190058xK(GridItemType.PEER_VIEW, num4, 1, lA0c.longValue())), C05A.A0E());
                                                            }
                                                            c207069ry.A00 = c186348pq;
                                                            i5 = -1779313581;
                                                        }
                                                    } else {
                                                        i5 = 1478287135;
                                                    }
                                                    C02M.A00(i5);
                                                    C189748wi c189748wi = new C189748wi(rect, c186348pq, abstractC198729aC, num4, hashSet, iMax, i10, z15, z, z12, z13, z14, z11, z10, zA00);
                                                    C8HQ c8hqA01 = A01(c8Ki);
                                                    int i17 = c194999Ho.A00;
                                                    int i18 = c8hqA01.A07;
                                                    if (i18 != i17) {
                                                        boolean z33 = i18 >= 2;
                                                        c8hqA01.A07 = i17;
                                                        Set set = c8hqA01.A0Z;
                                                        Iterator it8 = set.iterator();
                                                        while (it8.hasNext()) {
                                                            ((AbstractC190198xY) it8.next()).A02();
                                                        }
                                                        if ((c8hqA01.A07 >= 2) != z33) {
                                                            Iterator it9 = set.iterator();
                                                            while (it9.hasNext()) {
                                                                ((AbstractC190198xY) it9.next()).A05();
                                                            }
                                                        }
                                                        C8HQ.A00(c8hqA01);
                                                    }
                                                    A01(c8Ki).A04(ImmutableList.copyOf((Collection) list3));
                                                    if (cryptoE2eeModel != null && cryptoE2eeModel.mode == 2 && A01(c8Ki).A02 != 3) {
                                                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) listA0s);
                                                        C24750yX.A0C(immutableListCopyOf);
                                                        if (immutableListCopyOf.size() != c8Ki.A00.size() || !immutableListCopyOf.containsAll(c8Ki.A00)) {
                                                            ((C8BY) c8Ki.A04.A00.get()).A0q(immutableListCopyOf);
                                                            c8Ki.A00 = immutableListCopyOf;
                                                        }
                                                    }
                                                    c8Ki.A0a(c189748wi);
                                                    i6 = 1093897652;
                                                } catch (Throwable th) {
                                                    C02M.A00(-2052224427);
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            c186388pu = AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01() ? new C186388pu(((FbUserSessionImpl) c8Ki.A02).A02, true) : null;
                                        }
                                        mapA0E = C05A.A0E();
                                        if (state == null) {
                                        }
                                        if (callModel == null) {
                                        }
                                        boolean z162 = ((C40531pn) ((C49W) c0m42.get())).A0O;
                                        boolean zA012 = AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01();
                                        Function0 function03 = c8Ki.A0Q;
                                        boolean z172 = ((C8HR) c0m44.get()).A00 instanceof C8HS;
                                        C8J7 c8j7A002 = c8Ki.A00();
                                        if (!z172) {
                                        }
                                        Rect rect32 = c8Ki.A00().A06;
                                        boolean zA0522 = ((C8GT) c8Ki.A0G.A00.get()).A05(str4);
                                        if (A01(c8Ki).A02 == 2) {
                                        }
                                        boolean zA0532 = ((C40601pw) c8Ki.A0C.A00.get()).A05();
                                        if (!zA05) {
                                        }
                                        if (f2 == 1.75f) {
                                        }
                                    } else {
                                        if (i2 == 1) {
                                            c8Ki.A08.A00.get();
                                            if (c8Ki.A00().A07 != num4 || A01(c8Ki).A0A.size() < 8) {
                                            }
                                            zA05 = c8Ki.A05();
                                            List listA0A2 = C8R2.A0A(callModel, true);
                                            ArrayList arrayList5 = new ArrayList(AnonymousClass177.A1Q(listA0A2, 10));
                                            it = listA0A2.iterator();
                                            while (it.hasNext()) {
                                            }
                                            C207069ry c207069ry2 = c8Ki.A0P;
                                            if (!(AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C197679Ty)) {
                                            }
                                            if (callModel != null) {
                                            }
                                            mapA0E = C05A.A0E();
                                            if (state == null) {
                                            }
                                            if (callModel == null) {
                                            }
                                            boolean z1622 = ((C40531pn) ((C49W) c0m42.get())).A0O;
                                            boolean zA0122 = AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01();
                                            Function0 function032 = c8Ki.A0Q;
                                            boolean z1722 = ((C8HR) c0m44.get()).A00 instanceof C8HS;
                                            C8J7 c8j7A0022 = c8Ki.A00();
                                            if (!z1722) {
                                            }
                                            Rect rect322 = c8Ki.A00().A06;
                                            boolean zA05222 = ((C8GT) c8Ki.A0G.A00.get()).A05(str4);
                                            if (A01(c8Ki).A02 == 2) {
                                            }
                                            boolean zA05322 = ((C40601pw) c8Ki.A0C.A00.get()).A05();
                                            if (!zA05) {
                                            }
                                            if (f2 == 1.75f) {
                                            }
                                        } else if (i2 == 2 || i2 != 3) {
                                        }
                                        f2 = 1.0f;
                                        zA05 = c8Ki.A05();
                                        List listA0A22 = C8R2.A0A(callModel, true);
                                        ArrayList arrayList52 = new ArrayList(AnonymousClass177.A1Q(listA0A22, 10));
                                        it = listA0A22.iterator();
                                        while (it.hasNext()) {
                                        }
                                        C207069ry c207069ry22 = c8Ki.A0P;
                                        if (!(AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()) instanceof C197679Ty)) {
                                        }
                                        if (callModel != null) {
                                        }
                                        mapA0E = C05A.A0E();
                                        if (state == null) {
                                        }
                                        if (callModel == null) {
                                        }
                                        boolean z16222 = ((C40531pn) ((C49W) c0m42.get())).A0O;
                                        boolean zA01222 = AbstractC189448wA.A00((C80023nd) c80113nm.AqB().invoke()).A01();
                                        Function0 function0322 = c8Ki.A0Q;
                                        boolean z17222 = ((C8HR) c0m44.get()).A00 instanceof C8HS;
                                        C8J7 c8j7A00222 = c8Ki.A00();
                                        if (!z17222) {
                                        }
                                        Rect rect3222 = c8Ki.A00().A06;
                                        boolean zA052222 = ((C8GT) c8Ki.A0G.A00.get()).A05(str4);
                                        if (A01(c8Ki).A02 == 2) {
                                        }
                                        boolean zA053222 = ((C40601pw) c8Ki.A0C.A00.get()).A05();
                                        if (!zA05) {
                                        }
                                        if (f2 == 1.75f) {
                                        }
                                    }
                                } else {
                                    if (C8r5.A00(c80113nm) && callModel.inCallState == 0) {
                                        C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
                                        C24750yX.A0G(c80023ndA0u, 0);
                                        C189528wK c189528wKA00 = (C189528wK) c80023ndA0u.A00(C189528wK.class);
                                        if (c189528wKA00 == null) {
                                            c189528wKA00 = C189528wK.A00();
                                        }
                                        if (c189528wKA00.A00 == C93O.A03) {
                                        }
                                        callParticipant2 = callModel.selfParticipant;
                                        if (callParticipant2 != null) {
                                            arrayListA0g.add(0, str3);
                                        }
                                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                        C189568wO c189568wO2 = (C189568wO) c8Ki.A0A.A00.get();
                                        C189568wO.A00();
                                        ImmutableMap immutableMapCopyOf2 = ImmutableMap.copyOf(c189568wO2.A00);
                                        C24750yX.A0C(immutableMapCopyOf2);
                                        InterfaceC881448s interfaceC881448s52 = MosaicGridModel.CONVERTER;
                                        C24750yX.A0D(interfaceC881448s52);
                                        MosaicGridModel mosaicGridModel2 = (MosaicGridModel) abstractC186988qx.A05(interfaceC881448s52);
                                        if (mosaicGridModel2 != null) {
                                        }
                                        while (r14.hasNext()) {
                                        }
                                        if (!list3.isEmpty()) {
                                        }
                                        if (z2) {
                                        }
                                        C189738wh c189738wh22 = new C189738wh(C01882._name_removed__res_0x7f19000e);
                                        i2 = A01(c8Ki).A02;
                                        float f22 = 1.75f;
                                        if (i2 == 0) {
                                        }
                                    }
                                    z2 = true;
                                    callParticipant2 = callModel.selfParticipant;
                                    if (callParticipant2 != null) {
                                    }
                                    LinkedHashMap linkedHashMap42 = new LinkedHashMap();
                                    C189568wO c189568wO22 = (C189568wO) c8Ki.A0A.A00.get();
                                    C189568wO.A00();
                                    ImmutableMap immutableMapCopyOf22 = ImmutableMap.copyOf(c189568wO22.A00);
                                    C24750yX.A0C(immutableMapCopyOf22);
                                    InterfaceC881448s interfaceC881448s522 = MosaicGridModel.CONVERTER;
                                    C24750yX.A0D(interfaceC881448s522);
                                    MosaicGridModel mosaicGridModel22 = (MosaicGridModel) abstractC186988qx.A05(interfaceC881448s522);
                                    if (mosaicGridModel22 != null) {
                                    }
                                    while (r14.hasNext()) {
                                    }
                                    if (!list3.isEmpty()) {
                                    }
                                    if (z2) {
                                    }
                                    C189738wh c189738wh222 = new C189738wh(C01882._name_removed__res_0x7f19000e);
                                    i2 = A01(c8Ki).A02;
                                    float f222 = 1.75f;
                                    if (i2 == 0) {
                                    }
                                }
                            }
                        } else {
                            z = A01(c8Ki).A02 != 3;
                            c0m43.get();
                            int i112 = c8Ki.A00().A06.bottom;
                            if (c8Ki.A00().A07 == num4) {
                            }
                            i = 0;
                            if (A01(c8Ki).A02 == 2) {
                                i = c190338xn.A00;
                            }
                            int iMax2 = Math.max(i112, i);
                            C0M4 c0m442 = c8Ki.A0D.A00;
                            AbstractC198729aC abstractC198729aC2 = ((C8HR) c0m442.get()).A00;
                            if (!hashSet.contains("callScreenLayout")) {
                            }
                            if (c8Ki.A00().A07 == num4) {
                            }
                            boolean z132 = ((C8QA) c8Ki.A06.A00.get()).A08;
                            c0m4 = c8Ki.A03.A00;
                            if (((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A03 == 4) {
                            }
                        }
                    }
                    c194999Ho = C91W.A00;
                    c91v.A00 = c194999Ho;
                    List<String> list32 = (List) c194999Ho.A01;
                    List listA0s2 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list32), new C187428rm(c8Ki, 8));
                    context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                    HashSet hashSet5 = new HashSet();
                    C80113nm c80113nm2 = ((AbstractC191338zW) c8Ki).A00;
                    boolean z102 = AbstractC185248nT.A00((C80023nd) c80113nm2.AqB().invoke()) instanceof C8CP;
                    int i102 = A01(c8Ki).A02;
                    C0M4 c0m432 = c8Ki.A09.A00;
                    boolean zA002 = ((C8G1) c0m432.get()).A00();
                    boolean z112 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                    rect = c8Ki.A00().A06;
                    if (rect != null) {
                    }
                } else if (!C8R2.A0H(callModel2)) {
                    boolean z34 = ((C8GT) c91v.A01.A00.get()).A05(str4);
                    ArrayList arrayList6 = callModel2.remoteParticipants;
                    C24750yX.A0B(arrayList6);
                    ArrayList arrayList7 = new ArrayList(AnonymousClass177.A1Q(arrayList6, 10));
                    Iterator it10 = arrayList6.iterator();
                    while (it10.hasNext()) {
                        arrayList7.add(((CallParticipant) it10.next()).userId);
                    }
                    boolean z35 = arrayList7.size() >= 2;
                    int i19 = callModel2.inCallState;
                    if (i19 == 0) {
                        c194999Ho = c91v.A00;
                        if ((c194999Ho != null ? (Integer) c194999Ho.A02 : null) == C0RG.A01) {
                            Integer num5 = C0RG.A00;
                            List list5 = (List) c194999Ho.A01;
                            C24750yX.A0G(list5, 0);
                            C24750yX.A0G(num5, 1);
                            c194999Ho = new C194999Ho(num5, list5);
                        } else if (c194999Ho == null) {
                        }
                        c91v.A00 = c194999Ho;
                        List<String> list322 = (List) c194999Ho.A01;
                        List listA0s22 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list322), new C187428rm(c8Ki, 8));
                        context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                        HashSet hashSet52 = new HashSet();
                        C80113nm c80113nm22 = ((AbstractC191338zW) c8Ki).A00;
                        boolean z1022 = AbstractC185248nT.A00((C80023nd) c80113nm22.AqB().invoke()) instanceof C8CP;
                        int i1022 = A01(c8Ki).A02;
                        C0M4 c0m4322 = c8Ki.A09.A00;
                        boolean zA0022 = ((C8G1) c0m4322.get()).A00();
                        boolean z1122 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                        rect = c8Ki.A00().A06;
                        if (rect != null) {
                        }
                    } else if (i19 == 1) {
                        if (!z34 || z35) {
                            List list22 = C17700kr.A00;
                            num = C0RG.A0C;
                            list = list22;
                        } else {
                            num = C0RG.A00;
                            list = arrayList7;
                        }
                        c194999Ho = new C194999Ho(num, list);
                        c91v.A00 = c194999Ho;
                        List<String> list3222 = (List) c194999Ho.A01;
                        List listA0s222 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list3222), new C187428rm(c8Ki, 8));
                        context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                        HashSet hashSet522 = new HashSet();
                        C80113nm c80113nm222 = ((AbstractC191338zW) c8Ki).A00;
                        boolean z10222 = AbstractC185248nT.A00((C80023nd) c80113nm222.AqB().invoke()) instanceof C8CP;
                        int i10222 = A01(c8Ki).A02;
                        C0M4 c0m43222 = c8Ki.A09.A00;
                        boolean zA00222 = ((C8G1) c0m43222.get()).A00();
                        boolean z11222 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                        rect = c8Ki.A00().A06;
                        if (rect != null) {
                        }
                    } else if (i19 != 2) {
                        if (i19 != 4) {
                            if (i19 != 5) {
                                if (i19 != 6) {
                                    if (i19 != 7) {
                                        throw C18O.A0V("Unhandled inCallState: ", i19);
                                    }
                                }
                            }
                            InterfaceC881448s interfaceC881448s6 = CallModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s6);
                            if (abstractC186988qx.A05(interfaceC881448s6) != null) {
                                InterfaceC881448s interfaceC881448s7 = GridModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s7);
                                GridModel gridModel = (GridModel) abstractC186988qx.A05(interfaceC881448s7);
                                InterfaceC881448s interfaceC881448s8 = CryptoE2eeModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s8);
                                abstractC186988qx.A05(interfaceC881448s8);
                                if (i9 == 0) {
                                    if (gridModel == null) {
                                        C78343kV.A03.A08("ParticipantVideoDataHelperImpl", "Expected GridModel to be available but was null", new Object[0]);
                                    } else {
                                        listA07 = gridModel.peerIdsOrdered;
                                        if (listA07 != null) {
                                        }
                                        num2 = !z34 ? C0RG.A01 : C0RG.A00;
                                    }
                                    listA07 = C17700kr.A00;
                                    if (!z34) {
                                    }
                                } else if (i9 == 1) {
                                    if (gridModel == null) {
                                        C78343kV.A03.A08("ParticipantVideoDataHelperImpl", "Expected GridModel to be available but was null", new Object[0]);
                                    } else {
                                        listA07 = gridModel.peerIdsOrdered;
                                        if (listA07 == null) {
                                        }
                                        num2 = C0RG.A0C;
                                    }
                                    listA07 = C17700kr.A00;
                                    num2 = C0RG.A0C;
                                } else {
                                    if (i9 == 2) {
                                        if (gridModel != null && !gridModel.explicitlyPinnedPeerIds.isEmpty()) {
                                            HashSet hashSet6 = gridModel.explicitlyPinnedPeerIds;
                                            C24750yX.A0B(hashSet6);
                                            listA07 = C24750yX.A07(AbstractC12100Xa.A0N(hashSet6));
                                            num2 = C0RG.A00;
                                        }
                                    }
                                    c194999Ho = C91W.A00;
                                    c91v.A00 = c194999Ho;
                                    List<String> list32222 = (List) c194999Ho.A01;
                                    List listA0s2222 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list32222), new C187428rm(c8Ki, 8));
                                    context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                                    HashSet hashSet5222 = new HashSet();
                                    C80113nm c80113nm2222 = ((AbstractC191338zW) c8Ki).A00;
                                    boolean z102222 = AbstractC185248nT.A00((C80023nd) c80113nm2222.AqB().invoke()) instanceof C8CP;
                                    int i102222 = A01(c8Ki).A02;
                                    C0M4 c0m432222 = c8Ki.A09.A00;
                                    boolean zA002222 = ((C8G1) c0m432222.get()).A00();
                                    boolean z112222 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                                    rect = c8Ki.A00().A06;
                                    if (rect != null) {
                                    }
                                }
                                c194999Ho = new C194999Ho(num2, listA07);
                                c91v.A00 = c194999Ho;
                                List<String> list322222 = (List) c194999Ho.A01;
                                List listA0s22222 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list322222), new C187428rm(c8Ki, 8));
                                context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                                HashSet hashSet52222 = new HashSet();
                                C80113nm c80113nm22222 = ((AbstractC191338zW) c8Ki).A00;
                                boolean z1022222 = AbstractC185248nT.A00((C80023nd) c80113nm22222.AqB().invoke()) instanceof C8CP;
                                int i1022222 = A01(c8Ki).A02;
                                C0M4 c0m4322222 = c8Ki.A09.A00;
                                boolean zA0022222 = ((C8G1) c0m4322222.get()).A00();
                                boolean z1122222 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                                rect = c8Ki.A00().A06;
                                if (rect != null) {
                                }
                            } else {
                                c194999Ho = C91W.A00;
                                c91v.A00 = c194999Ho;
                                List<String> list3222222 = (List) c194999Ho.A01;
                                List listA0s222222 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list3222222), new C187428rm(c8Ki, 8));
                                context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                                HashSet hashSet522222 = new HashSet();
                                C80113nm c80113nm222222 = ((AbstractC191338zW) c8Ki).A00;
                                boolean z10222222 = AbstractC185248nT.A00((C80023nd) c80113nm222222.AqB().invoke()) instanceof C8CP;
                                int i10222222 = A01(c8Ki).A02;
                                C0M4 c0m43222222 = c8Ki.A09.A00;
                                boolean zA00222222 = ((C8G1) c0m43222222.get()).A00();
                                boolean z11222222 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                                rect = c8Ki.A00().A06;
                                if (rect != null) {
                                }
                            }
                        }
                        if (z34) {
                        }
                        List list222 = C17700kr.A00;
                        num = C0RG.A0C;
                        list = list222;
                        c194999Ho = new C194999Ho(num, list);
                        c91v.A00 = c194999Ho;
                        List<String> list32222222 = (List) c194999Ho.A01;
                        List listA0s2222222 = AbstractC12100Xa.A0s(AbstractC12100Xa.A0g(list32222222), new C187428rm(c8Ki, 8));
                        context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
                        HashSet hashSet5222222 = new HashSet();
                        C80113nm c80113nm2222222 = ((AbstractC191338zW) c8Ki).A00;
                        boolean z102222222 = AbstractC185248nT.A00((C80023nd) c80113nm2222222.AqB().invoke()) instanceof C8CP;
                        int i102222222 = A01(c8Ki).A02;
                        C0M4 c0m432222222 = c8Ki.A09.A00;
                        boolean zA002222222 = ((C8G1) c0m432222222.get()).A00();
                        boolean z112222222 = ((C8HU) c8Ki.A07.A00.get()).A0D;
                        rect = c8Ki.A00().A06;
                        if (rect != null) {
                        }
                    }
                }
            }
            C02M.A00(i6);
        } catch (Throwable th2) {
            C02M.A00(-1876595956);
            throw th2;
        }
    }

    private final boolean A05() {
        if (Optional.fromNullable(((C8r3) this).A00).isPresent()) {
            return ((InterfaceC22289Aj9) this.A03.A00.get()).A9S() || (AbstractC185248nT.A00((C80023nd) ((AbstractC191338zW) this).A00.AqB().invoke()) instanceof C8CP);
        }
        return false;
    }
}
