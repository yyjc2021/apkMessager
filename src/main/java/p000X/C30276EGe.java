package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.avatar.avatardetails.sender.AvatarDetailMessageSender$sendReplyMessage$1;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.StoryReplyMessageSendBinder;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.EGe */
/* loaded from: classes7.dex */
public final class C30276EGe {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;

    public static void A00(C30276EGe c30276EGe, HPT hpt, int i, long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) c30276EGe.A05.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientParticipantUpdateAdminStatus");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59031Th3(iA02, i, 1, j, c1070751eA07, mailboxFeature), false), iA02);
        EDK.A03(c1070751eA07, c30276EGe, hpt, 49);
    }

    public void A01(long j, int i) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A04.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59119TiW(i, 3, j, mailboxFeature, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(InterfaceC113135Si interfaceC113135Si, Message message, String str, List list, int i, boolean z) {
        String strA01;
        String strA00;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        Integer numA0n;
        String str2;
        if (list == null || list.isEmpty()) {
            throw AnonymousClass001.A0T("Unable to retrieve contact pk for logged in user.");
        }
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            String strA13 = AbstractC93734aB.A13(message);
            if (strA13 != null) {
                C30277EGf c30277EGf = C30277EGf.A00;
                if (z) {
                    strA00 = c30277EGf.A02(this.A01, message);
                } else {
                    SentShareAttachment sentShareAttachment = message.A0S;
                    if (sentShareAttachment == null || (sendTamXMAMessageParams = sentShareAttachment.A04) == null || (strA01 = sendTamXMAMessageParams.A0F) == null) {
                        strA01 = C30277EGf.A01(strA13);
                    }
                    strA00 = C30277EGf.A00(null, null, strA01, false);
                }
                String str3 = message.A1q;
                int iHashCode = str3 == null ? 0 : str3.hashCode();
                C37781kC c37781kC = (C37781kC) this.A05.get();
                long j = threadKey.A01;
                long jA08 = ECI.A08(list, 0);
                String str4 = message.A1r;
                MessageRepliedTo messageRepliedTo = message.A0G;
                if (messageRepliedTo == null || (str2 = messageRepliedTo.A09) == null) {
                    numA0n = null;
                } else {
                    try {
                        if (Integer.parseInt(str2) > 0) {
                            numA0n = ECG.A0n(str2);
                        }
                    } catch (NumberFormatException e) {
                        AbstractC19000nL.A04("StringUtil", AbstractC10760Rg.A0Z("Failed to parse string as positive integer: ", str2), e);
                    }
                }
                String str5 = message.A1g;
                Long lA0c = str5 != null ? C18O.A0c(str5) : null;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA03 = AbstractC62092re.A03(c1070751eA07, "sendTextMessage");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C30278EGg(interfaceC113135Si, c1070751eA07, c37781kC, numA0n, lA0c, strA13, strA00, str4, str, iA03, i, iHashCode, j, jA08, z), false), iA03);
                return;
            }
            C0CO.A02(strA13);
        } else {
            C0CO.A02(threadKey);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(InterfaceC114275Yq interfaceC114275Yq, Message message, String str, List list, boolean z) {
        String str2;
        String str3;
        String str4;
        boolean z2;
        Bitmap bitmap;
        String strA01;
        String str5;
        String str6;
        C2CD c2cdA0J;
        C41739Jmk c41739Jmk;
        InterfaceC44471KxD h61;
        FGE fge;
        String str7 = str;
        if (list == null || list.isEmpty()) {
            throw AnonymousClass001.A0T("Unable to retrieve contact pk for logged in user.");
        }
        if (z && list.size() < 2) {
            throw AnonymousClass001.A0T("Unable to retrieve contact pk for story owner user.");
        }
        ThreadKey threadKey = message.A0V;
        C0CO.A02(threadKey);
        SentShareAttachment sentShareAttachment = message.A0S;
        C0CO.A02(sentShareAttachment);
        SendTamXMAMessageParams sendTamXMAMessageParams = sentShareAttachment.A04;
        Bundle bundle = sentShareAttachment.A00;
        Share share = sentShareAttachment.A02;
        if (share != null) {
            str7 = share.A0J;
            str2 = share.A0E;
            XMAInformTreatmentParams xMAInformTreatmentParams = share.A01;
            if (xMAInformTreatmentParams != null) {
                str3 = xMAInformTreatmentParams.A01;
                str4 = xMAInformTreatmentParams.A00;
            } else {
                str3 = null;
                str4 = null;
            }
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        C0CO.A02(sendTamXMAMessageParams);
        int i = sendTamXMAMessageParams.A00;
        FGE fge2 = null;
        fge = null;
        fge = null;
        FGE fge3 = null;
        if (i != 3013) {
            z2 = true;
            if (i != 2016) {
            }
            if (!Boolean.valueOf(z2).booleanValue()) {
                C33997Fzd c33997Fzd = (C33997Fzd) AbstractC272018e.A05(100918);
                long j = threadKey.A01;
                long jA08 = ECI.A08(list, 1);
                FbUserSession fbUserSession = this.A01;
                String strA13 = AbstractC93734aB.A13(message);
                C24750yX.A0G(fbUserSession, 3);
                str5 = "QuicksnapReplyMessageSendBinder";
                String str8 = sendTamXMAMessageParams.A0J;
                if (str8 == null) {
                    str6 = "Quicksnap preview uri is null.";
                } else {
                    try {
                        Uri uriA04 = C0C4.A04(str8);
                        if (uriA04 != null) {
                            c2cdA0J = AbstractC22364AkP.A0J(uriA04);
                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65700);
                            c41739Jmk = (C41739Jmk) C273418w.A0D(c33997Fzd.A00);
                            C24750yX.A0F(c2cdA0J);
                            h61 = new H60(c273418wA02, sendTamXMAMessageParams, strA13, str7, str2, j, jA08);
                            c41739Jmk.A02(c2cdA0J, h61);
                            return;
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    str6 = "Quicksnap preview uri is invalid.";
                }
                C18960nH.A0E(str5, str6);
                return;
            }
            if (z) {
                StoryReplyMessageSendBinder storyReplyMessageSendBinder = (StoryReplyMessageSendBinder) AbstractC93744aC.A0b(100919);
                AnonymousClass392 anonymousClass392 = AnonymousClass392.UNSPECIFIED;
                String string = C5QV.A0x.toString();
                ImmutableMap immutableMap = message.A1B;
                if (string.equals(immutableMap.get("montage_reply_type"))) {
                    anonymousClass392 = AnonymousClass392.QUICK_EMOJI;
                } else if (C5QV.A0y.toString().equals(immutableMap.get("montage_reply_type"))) {
                    anonymousClass392 = AnonymousClass392.SUGGESTED_REPLY;
                }
                long j2 = threadKey.A01;
                list.get(0);
                long jA082 = ECI.A08(list, 1);
                FbUserSession fbUserSession2 = this.A01;
                String strA132 = AbstractC93734aB.A13(message);
                String str9 = message.A1j;
                String str10 = message.A1m;
                String str11 = message.A1q;
                C24750yX.A0G(fbUserSession2, 4);
                String str12 = sendTamXMAMessageParams.A0J;
                str5 = "StoryReplyMessageSendBinder";
                if (str12 == null) {
                    str6 = " story preview uri is null.";
                } else {
                    try {
                        Uri uriA042 = C0C4.A04(str12);
                        if (uriA042 != null) {
                            c2cdA0J = AbstractC22364AkP.A0J(uriA042);
                            C273418w c273418wA01 = AbstractC29061Hl.A01(storyReplyMessageSendBinder.A00.A00.A00, fbUserSession2, 65700);
                            c41739Jmk = (C41739Jmk) C273418w.A0D(storyReplyMessageSendBinder.A01);
                            C24750yX.A0F(c2cdA0J);
                            h61 = new H61(fbUserSession2, c273418wA01, anonymousClass392, storyReplyMessageSendBinder, sendTamXMAMessageParams, str10, str9, strA132, str7, str2, str11, j2, jA082);
                            c41739Jmk.A02(c2cdA0J, h61);
                            return;
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                    str6 = " story preview uri is invalid.";
                }
                C18960nH.A0E(str5, str6);
                return;
            }
            if (fge2 != null) {
                C0CO.A02(bundle);
                AbstractC42681u7.A02(null, null, new AvatarDetailMessageSender$sendReplyMessage$1(fge2, (C32725FaA) C1C7.A04(this.A01, 100897), sendTamXMAMessageParams, message.A1q, str7, str2, null, null, bundle.getLong(AbstractC22351AkC.A00(755)), threadKey.A01, ECI.A08(list, 0)), AbstractC93754aD.A10(), 3);
                return;
            }
            boolean z3 = i == 2003;
            if (!threadKey.A1S()) {
                this.A09.get();
                FbUserSession fbUserSession3 = this.A01;
                if (!C18N.A1X(C1CO.A0B(fbUserSession3, 0), 36318707313555523L) || z3) {
                    AbstractC272018e.A05(100920);
                    C142156ku c142156ku = new C142156ku(this.A00, this.A01, threadKey);
                    bitmap = bundle == null ? null : (Bitmap) bundle.getParcelable("tam_xma_preview_bitmap");
                    long j3 = threadKey.A01;
                    String str13 = message.A1r;
                    String str14 = message.A1g;
                    c142156ku.A01(bitmap, interfaceC114275Yq, sendTamXMAMessageParams, false, null, str14 != null ? C18O.A0c(str14) : null, null, str13, str7, str2, str3, str4, null, null, null, null, null, j3);
                } else {
                    C28269DSp c28269DSp = new C28269DSp(3);
                    AbstractC272018e.A05(148136);
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0G(contextA00, 1);
                    H62 h62 = new H62();
                    h62.A00 = contextA00;
                    h62.A02 = fbUserSession3;
                    h62.A0B = threadKey;
                    h62.A05 = AbstractC29061Hl.A00(contextA00, fbUserSession3, 65700);
                    h62.A08 = C273518x.A00(68564);
                    h62.A04 = C273318u.A00(68563);
                    h62.A03 = C273318u.A00(101086);
                    h62.A0A = C273518x.A00(32821);
                    h62.A0C = new AnonymousClass154();
                    h62.A09 = C273318u.A00(66038);
                    h62.A07 = C273518x.A00(68501);
                    h62.A06 = C273518x.A00(67597);
                    h62.A01 = contextA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bitmap = bundle == null ? null : (Bitmap) bundle.getParcelable("tam_xma_preview_bitmap");
                    SendTamXMAMessageParams sendTamXMAMessageParams2 = sentShareAttachment.A04;
                    if (sendTamXMAMessageParams2 == null || (strA01 = sendTamXMAMessageParams2.A0F) == null) {
                        strA01 = C30277EGf.A01(AbstractC93734aB.A13(message));
                    }
                    String strA00 = C30277EGf.A00(null, null, strA01, false);
                    String strA133 = AbstractC93734aB.A13(message);
                    String str15 = message.A1r;
                    String str16 = message.A1g;
                    h62.A00(bitmap, fbUserSession3, interfaceC114275Yq, threadKey, c28269DSp, null, sendTamXMAMessageParams, str16 != null ? C18O.A0c(str16) : null, strA133, str15, str7, str2, str3, str4, strA00);
                }
            }
            if (bitmap != null) {
                bitmap.recycle();
                return;
            }
            return;
        }
        if (bundle != null) {
            String str17 = message.A1w;
            if (str17 != null) {
                FGD fgd = new FGD();
                fgd.A00 = str17;
                fge = fgd;
            } else {
                String strA134 = AbstractC93734aB.A13(message);
                if (!AbstractC29281Ij.A09(strA134)) {
                    C0CO.A02(strA134);
                    C24750yX.A0G(strA134, 1);
                    FGE fge4 = new FGE();
                    fge4.A00 = strA134;
                    fge = fge4;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fge3 = fge;
        }
        z2 = false;
        fge2 = fge3;
        if (!Boolean.valueOf(z2).booleanValue()) {
        }
    }

    public void A04(Message message, Long l, String str, String str2, List list, int i) {
        ThreadKey threadKey;
        String strA13;
        if (list == null || list.isEmpty() || (threadKey = message.A0V) == null || (strA13 = AbstractC93734aB.A13(message)) == null) {
            return;
        }
        EES ees = new EES();
        NoteMetadata noteMetadata = message.A0v;
        if (noteMetadata != null) {
            try {
                AbstractC93734aB.A1O(ees, noteMetadata.A00.A00, "note_metadata");
            } catch (JSONException unused) {
            }
        }
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            new C5WN().A6l(ees, highlightsTabMetadata);
        }
        C37781kC c37781kC = (C37781kC) this.A05.get();
        long j = threadKey.A01;
        String str3 = message.A1r;
        long jLongValue = l.longValue();
        C113765Vi c113765Vi = new C113765Vi(ees.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientNoteReply");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59093Ti6(c113765Vi, c1070751eA07, c37781kC, str3, str, str2, strA13, iA02, i, j, jLongValue), false), iA02);
    }

    public void A05(ThreadKey threadKey) {
        C18N.A1T(ThreadKey.A0f(threadKey));
        C37781kC c37781kC = (C37781kC) this.A05.get();
        long j = threadKey.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientThreadDelete");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59119TiW(c1070751eA07, c37781kC, iA02, 10, j), false), iA02);
        EDK.A03(c1070751eA07, this, threadKey, 48);
    }

    public void A06(ThreadKey threadKey) {
        C18N.A1T(ThreadKey.A0d(threadKey));
        C37781kC c37781kC = (C37781kC) this.A05.get();
        long j = threadKey.A01;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientParticipantLeaveThread");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59119TiW(c1070751eA07, c37781kC, iA02, 8, j), false), iA02);
        EDK.A03(c1070751eA07, this, threadKey, 50);
    }
}
