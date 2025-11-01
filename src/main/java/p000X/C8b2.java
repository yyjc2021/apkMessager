package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.messaging.aibot.plugins.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin;
import com.facebook.messaging.bump.plugins.bump.sendercontext.BumpSenderContext;
import com.facebook.messaging.communitymessaging.plugins.takedowns.messagetakedownsendername.MessageTakedownSenderNameImplementation;
import com.facebook.messaging.editmessage.plugins.editmessage.sendercontext.EditMessageDecorationImplementation;
import com.facebook.messaging.forward.plugins.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration;
import com.facebook.messaging.forward.plugins.forward.messageindicator.MessageForwardIndicatorDecoration;
import com.facebook.messaging.groups.plugins.core.sendername.SenderNameDecoration;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.common.PlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.editwithai.message.plugins.eyebrow.EditedWithAiEyebrowTextImplementation;
import com.facebook.messaging.pinnedmessages.plugins.production.sendercontextdecoration.PinnedMessageSenderContext;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.sendercontextdecoration.BlockedUserSenderContextDecorationImplementation;
import com.facebook.presence.note.plugins.mention.mention.NoteMentionImplementation;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8b2 */
/* loaded from: classes5.dex */
public final class C8b2 {
    public final C178918b3 A00;

    public C8b2(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C178918b3(context, c0x0, fbUserSession, interfaceC187048r6, interfaceC165037nE, c181488gO);
    }

    public EnumC34131dQ A00() {
        long j;
        int iIntValue;
        C178918b3 c178918b3 = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getIcon");
        try {
            try {
                try {
                    if (C178918b3.A02(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A3Y;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0E(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.sendercontextdecoration.BlockedUserSenderContextDecorationImplementation", "getIcon");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0A(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.pinnedmessages.production.sendercontextdecoration.PinnedMessageSenderContext", "getIcon");
                        enumC34131dQ = c178918b3.A08.A02.A0l ? EnumC34131dQ.A6J : null;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0C(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.replies.replies.sendercontextv2.ReplySenderContextV2", "getIcon");
                        Integer num = c178918b3.A09.A00.A0G;
                        enumC34131dQ = (num == null || !((iIntValue = num.intValue()) == 4 || iIntValue == 5)) ? EnumC34131dQ.A6J : EnumC34131dQ.A3Y;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0B(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.replies.replies.sendercontext.ReplySenderContext", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A6J;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A03(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.bump.bump.sendercontext.BumpSenderContext", "getIcon");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0D(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.userstatus.userstatus.replysendercontext.StatusReplySenderContext", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A6J;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A06(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.forward.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A3a;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A07(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.forward.forward.messageindicator.MessageForwardIndicatorDecoration", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A3Y;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A09(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.highlightstab.message.contextsnippet.orca.sendercontext.birthday.HighlightsTabBirthdaySenderContextImplementation", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A1S;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C178918b3.A0F(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("presence.note.mention.mention.NoteMentionImplementation", "getIcon");
                        enumC34131dQ = EnumC34131dQ.A3Y;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return enumC34131dQ;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public C49332Fj A01() {
        C49332Fj c49332Fj;
        long j;
        C178918b3 c178918b3 = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getNameClickHandler");
        try {
            try {
                try {
                    if (C178918b3.A04(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.chatcaptain.chatcaptainroleclick.ChatCaptainRoleClickImplementation", "getNameClickHandler");
                        c49332Fj = AbstractC165607oQ.A0b(new C29964E3f(c178918b3.A02, 18));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!C178918b3.A05(c178918b3)) {
                            return null;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.editmessage.editmessage.sendercontext.EditMessageDecorationImplementation", "getNameClickHandler");
                        c49332Fj = new C49332Fj(new C22395Akv(c178918b3.A04, 40));
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return c49332Fj;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:548:0x00b3 A[Catch: all -> 0x0789, TryCatch #6 {all -> 0x0789, blocks: (B:508:0x0011, B:510:0x0017, B:967:0x0761, B:969:0x0769, B:975:0x0776, B:978:0x0781, B:979:0x0784, B:512:0x0035, B:514:0x003a, B:546:0x00ab, B:548:0x00b3, B:543:0x00a1, B:549:0x00b9, B:553:0x00c2, B:555:0x00d5, B:558:0x00df, B:560:0x00e5, B:570:0x0108, B:573:0x0112, B:575:0x0118, B:583:0x0143, B:586:0x014d, B:588:0x0153, B:614:0x01cd, B:617:0x01d7, B:619:0x01dd, B:638:0x0256, B:853:0x05bd, B:641:0x0260, B:643:0x0266, B:645:0x0274, B:648:0x027e, B:650:0x0284, B:687:0x0320, B:690:0x032a, B:692:0x0330, B:743:0x0400, B:746:0x040a, B:748:0x0410, B:753:0x043a, B:756:0x0444, B:758:0x044a, B:760:0x046a, B:763:0x0474, B:765:0x047a, B:778:0x04ce, B:784:0x04db, B:787:0x04e5, B:789:0x04ea, B:836:0x0587, B:838:0x058f, B:833:0x057d, B:839:0x0595, B:843:0x059c, B:847:0x05b0, B:856:0x05c7, B:858:0x05cd, B:862:0x05e1, B:865:0x05eb, B:867:0x05f1, B:869:0x05fb, B:872:0x0605, B:874:0x060a, B:894:0x064e, B:896:0x0656, B:891:0x0644, B:897:0x065c, B:901:0x0663, B:903:0x066d, B:906:0x0677, B:908:0x067d, B:913:0x0699, B:916:0x06a3, B:918:0x06a8, B:955:0x0730, B:957:0x0738, B:952:0x0724, B:958:0x073e, B:962:0x0745, B:964:0x0758, B:515:0x0044, B:517:0x004c, B:525:0x0066, B:527:0x0074, B:533:0x0082, B:535:0x0086, B:537:0x008e, B:538:0x0097, B:532:0x007f, B:518:0x0051, B:520:0x0057, B:522:0x005b, B:523:0x0060, B:540:0x009b, B:541:0x009f, B:919:0x06b2, B:921:0x06ba, B:937:0x06f2, B:939:0x06fe, B:941:0x070a, B:942:0x0715, B:922:0x06bf, B:924:0x06c5, B:926:0x06c9, B:927:0x06ce, B:933:0x06e7, B:930:0x06d4, B:932:0x06e4, B:946:0x071b, B:947:0x071e, B:949:0x0720, B:950:0x0722, B:875:0x0614, B:877:0x061c, B:885:0x0636, B:886:0x063c, B:878:0x0621, B:880:0x0627, B:882:0x062b, B:883:0x0630, B:888:0x0640, B:889:0x0642, B:511:0x001f, B:973:0x0774, B:554:0x00ca, B:561:0x00ed, B:563:0x00f5, B:565:0x00fb, B:567:0x00ff, B:568:0x0101, B:576:0x0120, B:579:0x012a, B:582:0x0138, B:589:0x015b, B:592:0x016b, B:594:0x0171, B:595:0x0174, B:597:0x017a, B:599:0x017e, B:601:0x0184, B:602:0x0188, B:603:0x018d, B:605:0x01a2, B:606:0x01b2, B:607:0x01b6, B:609:0x01be, B:611:0x01c2, B:613:0x01c8, B:644:0x026e, B:693:0x0338, B:695:0x034a, B:698:0x0350, B:700:0x0362, B:702:0x0368, B:739:0x03f0, B:742:0x03fd, B:707:0x0374, B:711:0x037d, B:713:0x0383, B:714:0x0387, B:740:0x03f5, B:741:0x03f9, B:720:0x0399, B:721:0x039d, B:724:0x03a5, B:726:0x03ab, B:732:0x03c9, B:733:0x03d4, B:728:0x03b5, B:730:0x03bb, B:737:0x03ea, B:731:0x03c1, B:736:0x03de, B:759:0x0452, B:859:0x05d5, B:909:0x0685, B:912:0x0695, B:963:0x074d, B:766:0x0482, B:768:0x04a0, B:769:0x04a3, B:776:0x04b8, B:777:0x04c0, B:782:0x04d9, B:790:0x04f4, B:792:0x04fc, B:806:0x0531, B:808:0x053c, B:810:0x054b, B:811:0x0551, B:813:0x0555, B:818:0x055e, B:820:0x0564, B:822:0x056c, B:823:0x056e, B:793:0x0501, B:795:0x0507, B:797:0x050b, B:798:0x0510, B:804:0x0529, B:801:0x0516, B:803:0x0526, B:827:0x0574, B:828:0x0577, B:830:0x0579, B:831:0x057b, B:620:0x01e5, B:632:0x0231, B:633:0x0235, B:631:0x0226, B:634:0x0239, B:636:0x023f, B:637:0x024f, B:851:0x05bb, B:651:0x028c, B:653:0x02b0, B:655:0x02b6, B:659:0x02be, B:661:0x02c4, B:683:0x0310, B:684:0x0314, B:679:0x02fe, B:665:0x02d5, B:667:0x02dc, B:668:0x02e0, B:686:0x031b, B:673:0x02ee, B:674:0x02f2, B:680:0x0303, B:682:0x0309, B:749:0x0418, B:751:0x042a, B:844:0x05a4), top: B:992:0x0011, inners: #0, #1, #2, #12, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:838:0x058f A[Catch: all -> 0x0789, TryCatch #6 {all -> 0x0789, blocks: (B:508:0x0011, B:510:0x0017, B:967:0x0761, B:969:0x0769, B:975:0x0776, B:978:0x0781, B:979:0x0784, B:512:0x0035, B:514:0x003a, B:546:0x00ab, B:548:0x00b3, B:543:0x00a1, B:549:0x00b9, B:553:0x00c2, B:555:0x00d5, B:558:0x00df, B:560:0x00e5, B:570:0x0108, B:573:0x0112, B:575:0x0118, B:583:0x0143, B:586:0x014d, B:588:0x0153, B:614:0x01cd, B:617:0x01d7, B:619:0x01dd, B:638:0x0256, B:853:0x05bd, B:641:0x0260, B:643:0x0266, B:645:0x0274, B:648:0x027e, B:650:0x0284, B:687:0x0320, B:690:0x032a, B:692:0x0330, B:743:0x0400, B:746:0x040a, B:748:0x0410, B:753:0x043a, B:756:0x0444, B:758:0x044a, B:760:0x046a, B:763:0x0474, B:765:0x047a, B:778:0x04ce, B:784:0x04db, B:787:0x04e5, B:789:0x04ea, B:836:0x0587, B:838:0x058f, B:833:0x057d, B:839:0x0595, B:843:0x059c, B:847:0x05b0, B:856:0x05c7, B:858:0x05cd, B:862:0x05e1, B:865:0x05eb, B:867:0x05f1, B:869:0x05fb, B:872:0x0605, B:874:0x060a, B:894:0x064e, B:896:0x0656, B:891:0x0644, B:897:0x065c, B:901:0x0663, B:903:0x066d, B:906:0x0677, B:908:0x067d, B:913:0x0699, B:916:0x06a3, B:918:0x06a8, B:955:0x0730, B:957:0x0738, B:952:0x0724, B:958:0x073e, B:962:0x0745, B:964:0x0758, B:515:0x0044, B:517:0x004c, B:525:0x0066, B:527:0x0074, B:533:0x0082, B:535:0x0086, B:537:0x008e, B:538:0x0097, B:532:0x007f, B:518:0x0051, B:520:0x0057, B:522:0x005b, B:523:0x0060, B:540:0x009b, B:541:0x009f, B:919:0x06b2, B:921:0x06ba, B:937:0x06f2, B:939:0x06fe, B:941:0x070a, B:942:0x0715, B:922:0x06bf, B:924:0x06c5, B:926:0x06c9, B:927:0x06ce, B:933:0x06e7, B:930:0x06d4, B:932:0x06e4, B:946:0x071b, B:947:0x071e, B:949:0x0720, B:950:0x0722, B:875:0x0614, B:877:0x061c, B:885:0x0636, B:886:0x063c, B:878:0x0621, B:880:0x0627, B:882:0x062b, B:883:0x0630, B:888:0x0640, B:889:0x0642, B:511:0x001f, B:973:0x0774, B:554:0x00ca, B:561:0x00ed, B:563:0x00f5, B:565:0x00fb, B:567:0x00ff, B:568:0x0101, B:576:0x0120, B:579:0x012a, B:582:0x0138, B:589:0x015b, B:592:0x016b, B:594:0x0171, B:595:0x0174, B:597:0x017a, B:599:0x017e, B:601:0x0184, B:602:0x0188, B:603:0x018d, B:605:0x01a2, B:606:0x01b2, B:607:0x01b6, B:609:0x01be, B:611:0x01c2, B:613:0x01c8, B:644:0x026e, B:693:0x0338, B:695:0x034a, B:698:0x0350, B:700:0x0362, B:702:0x0368, B:739:0x03f0, B:742:0x03fd, B:707:0x0374, B:711:0x037d, B:713:0x0383, B:714:0x0387, B:740:0x03f5, B:741:0x03f9, B:720:0x0399, B:721:0x039d, B:724:0x03a5, B:726:0x03ab, B:732:0x03c9, B:733:0x03d4, B:728:0x03b5, B:730:0x03bb, B:737:0x03ea, B:731:0x03c1, B:736:0x03de, B:759:0x0452, B:859:0x05d5, B:909:0x0685, B:912:0x0695, B:963:0x074d, B:766:0x0482, B:768:0x04a0, B:769:0x04a3, B:776:0x04b8, B:777:0x04c0, B:782:0x04d9, B:790:0x04f4, B:792:0x04fc, B:806:0x0531, B:808:0x053c, B:810:0x054b, B:811:0x0551, B:813:0x0555, B:818:0x055e, B:820:0x0564, B:822:0x056c, B:823:0x056e, B:793:0x0501, B:795:0x0507, B:797:0x050b, B:798:0x0510, B:804:0x0529, B:801:0x0516, B:803:0x0526, B:827:0x0574, B:828:0x0577, B:830:0x0579, B:831:0x057b, B:620:0x01e5, B:632:0x0231, B:633:0x0235, B:631:0x0226, B:634:0x0239, B:636:0x023f, B:637:0x024f, B:851:0x05bb, B:651:0x028c, B:653:0x02b0, B:655:0x02b6, B:659:0x02be, B:661:0x02c4, B:683:0x0310, B:684:0x0314, B:679:0x02fe, B:665:0x02d5, B:667:0x02dc, B:668:0x02e0, B:686:0x031b, B:673:0x02ee, B:674:0x02f2, B:680:0x0303, B:682:0x0309, B:749:0x0418, B:751:0x042a, B:844:0x05a4), top: B:992:0x0011, inners: #0, #1, #2, #12, #16, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:936:0x06f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence A02() {
        long j;
        int i;
        CharSequence charSequenceA00;
        long j2;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j3;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj2;
        boolean zA00;
        Boolean bool3;
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        int i5;
        Object[] objArr2;
        int i6;
        int i7;
        String strA00;
        StringBuilder sbA0k;
        String str;
        SecretString secretString;
        boolean zA0F;
        boolean zA002;
        Boolean bool4;
        Object obj3;
        long j4;
        boolean z;
        C178918b3 c178918b3 = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getText");
        try {
            try {
                try {
                    if (C178918b3.A02(c178918b3)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.aibot.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin", "getText");
                        AiForwardAttributionContextualSnippetPlugin aiForwardAttributionContextualSnippetPlugin = c178918b3.A00;
                        Context context = aiForwardAttributionContextualSnippetPlugin.A00;
                        C181488gO c181488gO = aiForwardAttributionContextualSnippetPlugin.A02;
                        boolean z2 = c181488gO.A0a;
                        String str2 = c181488gO.A0Q;
                        C0X0 c0x0 = aiForwardAttributionContextualSnippetPlugin.A01;
                        C24750yX.A0G(context, 0);
                        charSequenceA00 = AbstractC26270Caf.A00(context, c0x0, str2, z2);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (c178918b3.A0D == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.communitymessaging.takedowns.messagetakedownsendername.MessageTakedownSenderNameImplementation");
                            try {
                                try {
                                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.communitymessaging.plugins.takedowns.CommunitymessagingTakedownsKillSwitch");
                                    if (boolBZU != null) {
                                        zA002 = boolBZU.booleanValue();
                                    } else {
                                        int i8 = C1Y5.A00;
                                        zA002 = (C2TE.A00 != i8 || (bool4 = C2TE.A01) == null) ? C2TE.A00(c1ye, atomicInteger, i8) : bool4.booleanValue();
                                    }
                                    if (zA002) {
                                        C181488gO c181488gO2 = c178918b3.A0X;
                                        Context context2 = c178918b3.A0U;
                                        C24750yX.A0G(c181488gO2, 0);
                                        Boolean bool5 = c181488gO2.A03.A1F;
                                        if (bool5 != null) {
                                            boolean zBooleanValue3 = bool5.booleanValue();
                                            z = true;
                                            if (!zBooleanValue3) {
                                            }
                                            if (!z && !c181488gO2.A0a && !C2TH.A07(c181488gO2.A05)) {
                                                c178918b3.A03 = new MessageTakedownSenderNameImplementation(context2);
                                                obj3 = C1Y5.A02;
                                            }
                                            c178918b3.A0D = obj3;
                                            j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, -1763805368);
                                            }
                                        }
                                        z = false;
                                        if (!z) {
                                        }
                                    }
                                    obj3 = C1Y5.A03;
                                    c178918b3.A0D = obj3;
                                    j4 = c1ye.A00;
                                    if (Systrace.A0F(j4)) {
                                    }
                                } catch (Exception e) {
                                    c178918b3.A0D = C1Y5.A03;
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        Object obj4 = c178918b3.A0D;
                        Object obj5 = C1Y5.A03;
                        if (obj4 != obj5) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.takedowns.messagetakedownsendername.MessageTakedownSenderNameImplementation", "getText");
                            charSequenceA00 = C18N.A0t(c178918b3.A03.A00, 2132018594);
                            if (zA0F) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (C178918b3.A04(c178918b3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.chatcaptain.chatcaptainroleclick.ChatCaptainRoleClickImplementation", "getText");
                            C181488gO c181488gO3 = c178918b3.A02.A02;
                            charSequenceA00 = c181488gO3.A0Q;
                            if (charSequenceA00 == null) {
                                ParticipantInfo participantInfo = c181488gO3.A03.A0L;
                                charSequenceA00 = String.valueOf((participantInfo == null || (secretString = participantInfo.A0E) == null) ? null : secretString.A00);
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (C178918b3.A0E(c178918b3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.sendercontextdecoration.BlockedUserSenderContextDecorationImplementation", "getText");
                            BlockedUserSenderContextDecorationImplementation blockedUserSenderContextDecorationImplementation = c178918b3.A0A;
                            C181488gO c181488gO4 = blockedUserSenderContextDecorationImplementation.A01;
                            String str3 = c181488gO4.A0Q;
                            if (str3 == null) {
                                str3 = "";
                            }
                            charSequenceA00 = blockedUserSenderContextDecorationImplementation.A00.getString(AbstractC178588aR.A00(c181488gO4) ? 2132032881 : 2132032882, str3);
                            C24750yX.A0F(charSequenceA00);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } else if (C178918b3.A05(c178918b3)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.editmessage.editmessage.sendercontext.EditMessageDecorationImplementation", "getText");
                            EditMessageDecorationImplementation editMessageDecorationImplementation = c178918b3.A04;
                            C181488gO c181488gO5 = editMessageDecorationImplementation.A06;
                            boolean z3 = c181488gO5.A0X;
                            Context context3 = editMessageDecorationImplementation.A00;
                            charSequenceA00 = context3.getText(z3 ? 2132025964 : 2132025963);
                            if (charSequenceA00 == null) {
                                C24750yX.A0F(charSequenceA00);
                            }
                            if (!c181488gO5.A0l || (str = c181488gO5.A0P) == null || str.length() == 0) {
                                C113755Vh c113755Vh = (C113755Vh) editMessageDecorationImplementation.A03.A00.get();
                                Message message = c181488gO5.A03;
                                C24750yX.A0B(message);
                                if (c113755Vh.A01(message)) {
                                    sbA0k = AnonymousClass001.A0k();
                                    strA00 = ((AnonymousClass975) C273418w.A0D(editMessageDecorationImplementation.A04)).A00(c181488gO5);
                                } else {
                                    if (SenderNameDecoration.A00(context3, editMessageDecorationImplementation.A01, c181488gO5) && (strA00 = c181488gO5.A0N) != null && strA00.length() != 0) {
                                        sbA0k = AnonymousClass001.A0k();
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                sbA0k.append(strA00);
                            } else {
                                sbA0k = AnonymousClass001.A0n(str);
                            }
                            charSequenceA00 = AnonymousClass001.A0Z(charSequenceA00, " \u2022 ", sbA0k);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                            }
                        } else {
                            try {
                                try {
                                    if (C178918b3.A0A(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.pinnedmessages.production.sendercontextdecoration.PinnedMessageSenderContext", "getText");
                                        PinnedMessageSenderContext pinnedMessageSenderContext = c178918b3.A08;
                                        Context context4 = c178918b3.A0U;
                                        C24750yX.A0G(context4, 0);
                                        FbUserSession fbUserSession = pinnedMessageSenderContext.A00;
                                        C181488gO c181488gO6 = pinnedMessageSenderContext.A02;
                                        C113755Vh c113755Vh2 = (C113755Vh) C273418w.A0D(pinnedMessageSenderContext.A01);
                                        C24750yX.A0G(c113755Vh2, 3);
                                        boolean z4 = c181488gO6.A0l;
                                        Message message2 = c181488gO6.A03;
                                        C24750yX.A0B(message2);
                                        boolean zA01 = c113755Vh2.A01(message2);
                                        if (c181488gO6.A0a) {
                                            if (z4) {
                                                i7 = 2132030551;
                                            } else {
                                                i7 = 2132030537;
                                                if (zA01) {
                                                    i7 = 2132030550;
                                                }
                                            }
                                            charSequenceA00 = context4.getString(i7);
                                        } else {
                                            if (z4) {
                                                i6 = 2132030536;
                                            } else if (zA01) {
                                                i6 = 2132030535;
                                            } else {
                                                charSequenceA00 = SenderNameDecoration.A00(context4, fbUserSession, c181488gO6) ? AbstractC10760Rg.A0k(c181488gO6.A0N, " \u2022 ", context4.getString(2132030537)) : C18N.A0t(context4, 2132030537);
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                            charSequenceA00 = context4.getString(i6, c181488gO6.A0N);
                                        }
                                        C24750yX.A0F(charSequenceA00);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                        }
                                    } else if (C178918b3.A0C(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.replies.replies.sendercontextv2.ReplySenderContextV2", "getText");
                                        charSequenceA00 = c178918b3.A09.A00.A0P;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (C178918b3.A0B(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.replies.replies.sendercontext.ReplySenderContext", "getText");
                                        Context context5 = c178918b3.A0U;
                                        C181488gO c181488gO7 = c178918b3.A0X;
                                        C24750yX.A0I(context5, c181488gO7);
                                        C135916Yw c135916Yw = (C135916Yw) AbstractC272018e.A05(68160);
                                        Resources resourcesA0F = C18N.A0F(context5);
                                        boolean zA003 = c135916Yw.A00();
                                        Message message3 = c181488gO7.A03;
                                        MessageRepliedTo messageRepliedTo = message3.A0G;
                                        String str4 = c181488gO7.A0N;
                                        String str5 = c181488gO7.A0O;
                                        boolean z5 = c181488gO7.A0c;
                                        if (messageRepliedTo == null || messageRepliedTo.A01()) {
                                            i4 = 2132025882;
                                            charSequenceA00 = resourcesA0F.getString(i4);
                                            C24750yX.A0C(charSequenceA00);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (!c181488gO7.A0a) {
                                                String str6 = messageRepliedTo.A0B;
                                                ParticipantInfo participantInfo2 = message3.A0L;
                                                if (C24750yX.areEqual(str6, participantInfo2 != null ? participantInfo2.A0G.f3830id : null)) {
                                                    i5 = 2132025885;
                                                    objArr2 = new Object[]{str4};
                                                } else if (z5) {
                                                    i5 = 2132025887;
                                                    objArr2 = new Object[]{str4};
                                                } else {
                                                    if (!C24750yX.areEqual(str6, participantInfo2 != null ? participantInfo2.A0G.f3830id : null)) {
                                                        if (str5 != null && str5.length() != 0) {
                                                            i5 = 2132025886;
                                                            objArr2 = new Object[]{str4, str5};
                                                        }
                                                        i5 = 2132025885;
                                                        objArr2 = new Object[]{str4};
                                                    }
                                                    i4 = 2132025882;
                                                    charSequenceA00 = resourcesA0F.getString(i4);
                                                    C24750yX.A0C(charSequenceA00);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            } else if (z5 || str5 == null || str5.length() == 0) {
                                                i4 = 2132025889;
                                                if (zA003) {
                                                    i4 = 2132025890;
                                                }
                                                charSequenceA00 = resourcesA0F.getString(i4);
                                                C24750yX.A0C(charSequenceA00);
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } else {
                                                i5 = 2132025891;
                                                objArr2 = new Object[]{str5};
                                            }
                                            charSequenceA00 = resourcesA0F.getString(i5, objArr2);
                                            C24750yX.A0C(charSequenceA00);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                            }
                                        }
                                    } else if (C178918b3.A03(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.bump.bump.sendercontext.BumpSenderContext", "getText");
                                        BumpSenderContext bumpSenderContext = c178918b3.A01;
                                        AbstractC272018e.A05(147677);
                                        C181488gO c181488gO8 = bumpSenderContext.A01;
                                        Message message4 = c181488gO8.A03;
                                        SecretString secretStringA0E = message4.A0E();
                                        if (secretStringA0E == null || (charSequenceA00 = secretStringA0E.A00) == null) {
                                            Resources resourcesA0F2 = C18N.A0F(bumpSenderContext.A00);
                                            MessageRepliedTo messageRepliedTo2 = message4.A0G;
                                            String str7 = c181488gO8.A0N;
                                            String string = c181488gO8.A0O;
                                            boolean z6 = c181488gO8.A0c;
                                            if (messageRepliedTo2 == null || messageRepliedTo2.A01()) {
                                                i2 = 2132025718;
                                                charSequenceA00 = resourcesA0F2.getString(i2);
                                                C24750yX.A0C(charSequenceA00);
                                            } else {
                                                boolean z7 = c181488gO8.A0a;
                                                if (z7 && z6) {
                                                    i2 = 2132025704;
                                                } else {
                                                    if (str7 != null && str7.length() != 0) {
                                                        if (!z7) {
                                                            String str8 = messageRepliedTo2.A0B;
                                                            ParticipantInfo participantInfo3 = message4.A0L;
                                                            if (C24750yX.areEqual(str8, participantInfo3 != null ? participantInfo3.A0G.f3830id : null)) {
                                                                i3 = 2132025700;
                                                            } else if (z6) {
                                                                i3 = 2132025703;
                                                            } else {
                                                                if (!C24750yX.areEqual(str8, participantInfo3 != null ? participantInfo3.A0G.f3830id : null)) {
                                                                    if (string == null || string.length() == 0) {
                                                                        charSequenceA00 = resourcesA0F2.getString(2132025701, str7);
                                                                    } else {
                                                                        i3 = 2132025702;
                                                                        objArr = new Object[]{str7, string};
                                                                        charSequenceA00 = resourcesA0F2.getString(i3, objArr);
                                                                        C24750yX.A0C(charSequenceA00);
                                                                    }
                                                                }
                                                                i2 = 2132025718;
                                                            }
                                                            objArr = new Object[]{str7};
                                                            charSequenceA00 = resourcesA0F2.getString(i3, objArr);
                                                            C24750yX.A0C(charSequenceA00);
                                                        } else if (string == null || string.length() == 0) {
                                                            charSequenceA00 = resourcesA0F2.getString(2132025705);
                                                        } else {
                                                            i3 = 2132025706;
                                                            objArr = new Object[1];
                                                        }
                                                        C24750yX.A0F(charSequenceA00);
                                                    } else if (z7) {
                                                        i2 = 2132025705;
                                                    } else {
                                                        i3 = 2132025701;
                                                        objArr = new Object[1];
                                                        string = resourcesA0F2.getString(2132026132);
                                                    }
                                                    objArr[0] = string;
                                                    charSequenceA00 = resourcesA0F2.getString(i3, objArr);
                                                    C24750yX.A0C(charSequenceA00);
                                                }
                                                charSequenceA00 = resourcesA0F2.getString(i2);
                                                C24750yX.A0C(charSequenceA00);
                                            }
                                        }
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (C178918b3.A0D(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.userstatus.userstatus.replysendercontext.StatusReplySenderContext", "getText");
                                        C181488gO c181488gO9 = c178918b3.A0X;
                                        C24750yX.A0G(c181488gO9, 1);
                                        String strA1A = AbstractC165607oQ.A1A(c181488gO9.A03.A1C, "lightweight_status_reply");
                                        if (strA1A != null) {
                                            C18N.A18(strA1A).optString(ECE.A00(698), "");
                                        }
                                        charSequenceA00 = null;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (C178918b3.A06(c178918b3)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.forward.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration", "getText");
                                        charSequenceA00 = AbstractC93744aC.A0k((HT1) C273418w.A0D(((AnonymousClass975) AbstractC272018e.A05(67537)).A01), 2132035523);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else if (C178918b3.A07(c178918b3)) {
                                        try {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.forward.forward.messageindicator.MessageForwardIndicatorDecoration", "getText");
                                            try {
                                                MessageForwardIndicatorDecoration messageForwardIndicatorDecoration = c178918b3.A06;
                                                C181488gO c181488gO10 = c178918b3.A0X;
                                                Context context6 = c178918b3.A0U;
                                                C24750yX.A0G(c181488gO10, 0);
                                                C24750yX.A0G(context6, 1);
                                                Message message5 = c181488gO10.A03;
                                                C113755Vh c113755Vh3 = (C113755Vh) messageForwardIndicatorDecoration.A01.A00.get();
                                                FbUserSession fbUserSession2 = messageForwardIndicatorDecoration.A00;
                                                if (message5 == null) {
                                                    C24750yX.A0F(message5);
                                                }
                                                C24750yX.A0G(message5, 1);
                                                String str9 = message5.A1d;
                                                String str10 = message5.A1e;
                                                if (c113755Vh3.A03(str9, str10)) {
                                                    if (str9 == null) {
                                                        str9 = "";
                                                    }
                                                    charSequenceA00 = AbstractC188718uw.A00(context6, fbUserSession2, str9, str10 != null ? str10 : "");
                                                    C24750yX.A0F(charSequenceA00);
                                                } else {
                                                    charSequenceA00 = ((AnonymousClass975) messageForwardIndicatorDecoration.A02.A00.get()).A00(c181488gO10);
                                                }
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = 820237276;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } else {
                                        if (c178918b3.A0C == null) {
                                            try {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("messaging.business.persona.persona.sendername.PersonaSenderName");
                                                try {
                                                    Boolean boolBZU2 = c178918b3.A0V.BZU("com.facebook.messaging.business.persona.plugins.persona.BusinessPersonaPersonaKillSwitch");
                                                    if (boolBZU2 != null) {
                                                        zBooleanValue = boolBZU2.booleanValue();
                                                    } else {
                                                        int i9 = C1Y5.A00;
                                                        int i10 = AbstractC178948b6.A00;
                                                        if (i10 != i9 || (bool = AbstractC178948b6.A01) == null) {
                                                            if (AbstractC178948b6.A01 == null || i10 != i9) {
                                                                atomicInteger.getAndIncrement();
                                                                c1ye.A03("messaging.business.persona.persona.BusinessPersonaPersonaKillSwitch");
                                                                try {
                                                                    try {
                                                                        AbstractC178948b6.A01 = true;
                                                                        AbstractC178948b6.A00 = i9;
                                                                    } finally {
                                                                    }
                                                                } catch (Exception e3) {
                                                                    throw e3;
                                                                }
                                                            }
                                                            zBooleanValue = AbstractC178948b6.A01.booleanValue();
                                                        } else {
                                                            zBooleanValue = bool.booleanValue();
                                                        }
                                                    }
                                                    if (zBooleanValue) {
                                                        C181488gO c181488gO11 = c178918b3.A0X;
                                                        C24750yX.A0G(c181488gO11, 0);
                                                        Message message6 = c181488gO11.A03;
                                                        String str11 = null;
                                                        if (message6 != null) {
                                                            ImmutableMap immutableMap = message6.A1D;
                                                            C24750yX.A0C(immutableMap);
                                                            PlatformMetadata platformMetadata = (PlatformMetadata) immutableMap.get(EnumC113895Vy.A09);
                                                            if (platformMetadata != null) {
                                                                str11 = ((MessagePersonaPlatformMetadata) platformMetadata).A00.A01;
                                                            }
                                                        }
                                                        if (c181488gO11.A0Q != null && !c181488gO11.A0a && str11 != null && !C2A7.A0j(message6) && !C8ZE.A01(c181488gO11.A0F)) {
                                                            obj = C1Y5.A02;
                                                        }
                                                        c178918b3.A0C = obj;
                                                        j3 = c1ye.A00;
                                                        if (Systrace.A0F(j3)) {
                                                            C0CT.A00(j3, -1763805368);
                                                        }
                                                    }
                                                    obj = obj5;
                                                    c178918b3.A0C = obj;
                                                    j3 = c1ye.A00;
                                                    if (Systrace.A0F(j3)) {
                                                    }
                                                } catch (Exception e4) {
                                                    c178918b3.A0C = obj5;
                                                    throw e4;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (c178918b3.A0C != obj5) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.business.persona.persona.sendername.PersonaSenderName", "getText");
                                            C181488gO c181488gO12 = c178918b3.A0X;
                                            C24750yX.A0G(c181488gO12, 1);
                                            charSequenceA00 = c181488gO12.A0Q;
                                            if (charSequenceA00 == null) {
                                                charSequenceA00 = "";
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else if (C178918b3.A08(c178918b3)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.sendername.SenderNameDecoration", "getText");
                                            C181488gO c181488gO13 = c178918b3.A0X;
                                            C24750yX.A0G(c181488gO13, 0);
                                            charSequenceA00 = c181488gO13.A0Q;
                                            if (charSequenceA00 == null) {
                                                charSequenceA00 = "";
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else if (C178918b3.A09(c178918b3)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.highlightstab.message.contextsnippet.orca.sendercontext.birthday.HighlightsTabBirthdaySenderContextImplementation", "getText");
                                            charSequenceA00 = "";
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (c178918b3.A0E == null) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("messaging.highlightstab.message.contextsnippet.orca.sendercontext.htattribution.HighlightsTabReplyAttributionSenderContextImplementation");
                                                try {
                                                    try {
                                                        Boolean boolBZU3 = c178918b3.A0V.BZU("com.facebook.messaging.highlightstab.message.contextsnippet.orca.plugins.sendercontext.HighlightstabMessageContextsnippetOrcaSendercontextKillSwitch");
                                                        if (boolBZU3 != null) {
                                                            zA00 = boolBZU3.booleanValue();
                                                        } else {
                                                            int i11 = C1Y5.A00;
                                                            zA00 = (AbstractC178958b8.A00 != i11 || (bool3 = AbstractC178958b8.A01) == null) ? AbstractC178958b8.A00(c1ye, atomicInteger, i11) : bool3.booleanValue();
                                                        }
                                                        if (zA00) {
                                                            C24750yX.A0G(c178918b3.A0X, 0);
                                                        }
                                                        c178918b3.A0E = obj5;
                                                        long j5 = c1ye.A00;
                                                        if (Systrace.A0F(j5)) {
                                                            C0CT.A00(j5, -1763805368);
                                                        }
                                                    } catch (Exception e5) {
                                                        c178918b3.A0E = obj5;
                                                        throw e5;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            }
                                            if (c178918b3.A0E != obj5) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.highlightstab.message.contextsnippet.orca.sendercontext.htattribution.HighlightsTabReplyAttributionSenderContextImplementation", "getText");
                                                charSequenceA00 = "";
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else if (C178918b3.A0F(c178918b3)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("presence.note.mention.mention.NoteMentionImplementation", "getText");
                                                NoteMentionImplementation noteMentionImplementation = c178918b3.A0B;
                                                charSequenceA00 = C18N.A0t(noteMentionImplementation.A00, noteMentionImplementation.A01.A0a ? 2132034522 : 2132034520);
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else {
                                                if (c178918b3.A0F == null) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A02("messaging.msys.thread.editwithai.message.eyebrow.EditedWithAiEyebrowTextImplementation");
                                                    try {
                                                        try {
                                                            Boolean boolBZU4 = c178918b3.A0V.BZU("com.facebook.messaging.msys.thread.editwithai.message.plugins.MsysThreadEditwithaiMessageKillSwitch");
                                                            if (boolBZU4 != null) {
                                                                zBooleanValue2 = boolBZU4.booleanValue();
                                                            } else {
                                                                int i12 = C1Y5.A00;
                                                                int i13 = AbstractC178968b9.A00;
                                                                if (i13 != i12 || (bool2 = AbstractC178968b9.A01) == null) {
                                                                    if (AbstractC178968b9.A01 == null || i13 != i12) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A03("messaging.msys.thread.editwithai.message.MsysThreadEditwithaiMessageKillSwitch");
                                                                        try {
                                                                            try {
                                                                                AbstractC178968b9.A01 = true;
                                                                                AbstractC178968b9.A00 = i12;
                                                                            } finally {
                                                                            }
                                                                        } catch (Exception e6) {
                                                                            throw e6;
                                                                        }
                                                                    }
                                                                    zBooleanValue2 = AbstractC178968b9.A01.booleanValue();
                                                                } else {
                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                }
                                                            }
                                                            if (zBooleanValue2) {
                                                                C181488gO c181488gO14 = c178918b3.A0X;
                                                                C24750yX.A0G(c181488gO14, 0);
                                                                AIGeneratedMetadata aIGeneratedMetadata = c181488gO14.A03.A0n;
                                                                if (aIGeneratedMetadata == null || !aIGeneratedMetadata.A01.contains(MsgrGenAiImagineIntentFeature.A02.value)) {
                                                                    obj2 = obj5;
                                                                } else {
                                                                    c178918b3.A07 = new EditedWithAiEyebrowTextImplementation(c178918b3.A0U, c181488gO14);
                                                                    obj2 = C1Y5.A02;
                                                                }
                                                                c178918b3.A0F = obj2;
                                                                long j6 = c1ye.A00;
                                                                if (Systrace.A0F(j6)) {
                                                                    C0CT.A00(j6, -1763805368);
                                                                }
                                                            }
                                                        } catch (Exception e7) {
                                                            c178918b3.A0F = obj5;
                                                            throw e7;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (!(c178918b3.A0F != obj5)) {
                                                    return null;
                                                }
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.msys.thread.editwithai.message.eyebrow.EditedWithAiEyebrowTextImplementation", "getText");
                                                charSequenceA00 = C18N.A0t(c178918b3.A07.A00, 2132021956);
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e8) {
                                throw e8;
                            }
                        }
                    }
                    return charSequenceA00;
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    i = 820237276;
                    C0CT.A00(j, i);
                    throw th;
                }
            } catch (Exception e9) {
                throw e9;
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03() {
        C178918b3 c178918b3 = this.A00;
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getAfterTextDecoration");
        c1ye.A00();
    }

    public void A04() {
        C178918b3 c178918b3 = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "onDecorationCreated");
        try {
            if (C178918b3.A06(c178918b3)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.forward.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration", "onDecorationCreated");
                try {
                    try {
                        MessageHighlyForwardIndicatorDecoration messageHighlyForwardIndicatorDecoration = c178918b3.A05;
                        AbstractC272018e.A05(101071);
                        AbstractC272018e.A05(68351);
                        Long lA0l = C18N.A0l(C1Vd.A00(AbstractC189258vq.A00, C1CO.A08(), 5));
                        C181488gO c181488gO = messageHighlyForwardIndicatorDecoration.A01;
                        String str = c181488gO.A03.A1f;
                        ThreadSummary threadSummary = c181488gO.A05;
                        C9z6.A00(threadSummary != null ? threadSummary.A0i : null, lA0l, str);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A05() {
        boolean z;
        long j;
        C178918b3 c178918b3 = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c178918b3.A0W;
        c1ye.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "isSingleLine");
        try {
            if (C178918b3.A02(c178918b3)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.aibot.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin", "isSingleLine");
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (C178918b3.A0C(c178918b3)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.replies.replies.sendercontextv2.ReplySenderContextV2", "isSingleLine");
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (C178918b3.A0B(c178918b3)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.replies.replies.sendercontext.ReplySenderContext", "isSingleLine");
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else if (C178918b3.A07(c178918b3)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.forward.forward.messageindicator.MessageForwardIndicatorDecoration", "isSingleLine");
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!C178918b3.A08(c178918b3)) {
                    c1ye.A00();
                    return false;
                }
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.groups.core.sendername.SenderNameDecoration", "isSingleLine");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return z;
        } finally {
            c1ye.A00();
        }
    }
}
