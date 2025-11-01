package p000X;

import android.net.Uri;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxSDKVideoAttachment;
import com.facebook.msys.mca.MailboxSDKVideoAttachmentMessageOptionalParams;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$OpenThreadCreationOptions;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.sdk.mca.MailboxSDK$SendTextMessageOptionalParams;
import com.facebook.sdk.mca.MailboxSDK$TamThreadCreationOptions;
import com.facebook.sdk.mca.MailboxSDK$XMASendOptions;
import com.facebook.sdk.mca.MailboxSDK$XMASenderCopyOptions;
import com.facebook.sdk.mca.MailboxSDKJNI;
import dalvik.annotation.optimization.NeverInline;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* renamed from: X.46l */
/* loaded from: classes3.dex */
public final class C877146l extends MailboxFeature {
    public static L7B A00 = new L7B() { // from class: X.795
        @Override // p000X.L7B
        public List A01() {
            return MailboxSDKJNI.getHeaderFields();
        }
    };

    public static boolean A00(AbstractC62092re abstractC62092re, AbstractC62092re abstractC62092re2, InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback) {
        boolean zCtE = interfaceExecutorC879147r.CtE(mailboxCallback);
        if (!zCtE) {
            abstractC62092re.cancel(false);
            abstractC62092re2.cancel(false);
        }
        return zCtE;
    }

    public C1070751e A01(LoggingOption loggingOption, Number number, Number number2, Number number3, String str, String str2, String str3) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("reactToMessageWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new L9P(c1070751e, AbstractC1070851f.A01(loggingOption), this, number, number2, number3, str, str2, str3, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A02(MailboxSDK$OpenThreadCreationOptions mailboxSDK$OpenThreadCreationOptions, MailboxSDK$TamThreadCreationOptions mailboxSDK$TamThreadCreationOptions, String str, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "createGroupThread");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new GxW(c1070751eA07, mailboxSDK$OpenThreadCreationOptions, mailboxSDK$TamThreadCreationOptions, this, str, list, iA03), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A03(Number number) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("createThread", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C44879L9t(c1070751e, this, number, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A04(Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "demoteParticipantFromAdminInGroupWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new LAA(c1070751eA07, this, number, str, iA03, 0), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A05(Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("markAsReadThreadWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new LAA(c1070751e, this, number, str, iA00, 5));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A06(Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "promoteParticipantAsAdminInGroupWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new LAA(c1070751eA07, this, number, str, iA03, 1), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A07(Number number, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "removeParticipantFromGroupWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new LAA(c1070751eA07, this, number, str, iA03, 2), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A08(Number number, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "setThreadParticipantNicknameWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C49660Nsu(c1070751eA07, this, number, str, str2, iA03, 1), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A09(Number number, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "updateEmojiForThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C49660Nsu(c1070751eA07, this, number, str, str2, iA03, 0), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0A(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "archiveThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 2), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0B(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "deleteThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 3), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0C(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "leaveGroupWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 1), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0D(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "markAsUnreadThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 4), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0E(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "unarchiveThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 5), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0F(String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "updateNameForThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns9(c1070751eA07, this, str, str2, iA03), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0G(String str, Date date, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "muteThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new NsJ(c1070751eA07, this, str, date, iA03, i), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0H(String str, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "deleteMessagesWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new LAA(c1070751eA07, this, list, str, iA03, 3), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0I(String str, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "unsendMessagesWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new LAA(c1070751eA07, this, list, str, iA03, 4), false), iA03);
        return c1070751eA07;
    }

    public C1070751e A0J(String str, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("setTypingIndicatorForThreadWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C80S(c1070751e, this, str, iA00, z));
        if (!zCtE) {
            c1070751e.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return c1070751e;
    }

    public C1070751e A0K(Map map) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "deleteThreadsWithThreadIdentifiers");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Gx0(c1070751eA07, AbstractC1070851f.A01(null), this, map, iA03), false), iA03);
        return c1070751eA07;
    }

    public C5Qk A0L(Uri uri, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, String str5, String str6) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendExternalAttachmentMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35674Gxx(uri, mailboxFutureImpl, c1070751eA07, AbstractC1070851f.A01(loggingOption), mailboxSDK$MediaSendOptions, mailboxSDK$Reply, this, number, number2, number3, str, str2, str3, str4, str5, str6, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0M(InterfaceC113135Si interfaceC113135Si, MailboxSDKVideoAttachment mailboxSDKVideoAttachment, MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendVideoAttachmentMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35663Gxm(interfaceC113135Si, mailboxFutureImpl, c1070751eA07, mailboxSDKVideoAttachment, mailboxSDKVideoAttachmentMessageOptionalParams, AbstractC1070851f.A01(loggingOption), mailboxSDK$MediaSendOptions, mailboxSDK$Reply, this, str, str2, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0N(InterfaceC113135Si interfaceC113135Si, LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, MailboxSDK$Reply mailboxSDK$Reply, Number number, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("sendImageAttachmentMessageWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new EEU(interfaceC113135Si, mailboxFutureImpl, c1070751e, AbstractC1070851f.A01(loggingOption), mailboxSDK$MediaSendOptions, mailboxSDK$MentionsParams, mailboxSDK$Reply, this, number, str, str2, str3, list, list2, list3, list4, list5, list6, list7, list8, list9, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
            mailboxFutureImpl.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return new C5Qk(c1070751e, mailboxFutureImpl);
    }

    public C5Qk A0O(LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, String str4) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendStickerAttachmentMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35671Gxu(mailboxFutureImpl, c1070751eA07, AbstractC1070851f.A01(loggingOption), mailboxSDK$MediaSendOptions, mailboxSDK$Reply, this, number, number2, number3, number4, str, str2, str3, str4, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0P(LoggingOption loggingOption, MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions, MailboxSDK$Reply mailboxSDK$Reply, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, String str5, String str6) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("sendAudioAttachmentMessageWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new EEW(mailboxFutureImpl, c1070751e, AbstractC1070851f.A01(loggingOption), mailboxSDK$MediaSendOptions, mailboxSDK$Reply, this, number, number2, number3, str, str2, str3, str4, str5, str6, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
            mailboxFutureImpl.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return new C5Qk(c1070751e, mailboxFutureImpl);
    }

    public C5Qk A0Q(LoggingOption loggingOption, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions, MailboxSDK$XMASenderCopyOptions mailboxSDK$XMASenderCopyOptions, Number number, String str, String str2, String str3, String str4, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendStandaloneXMAAttachmentMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35670Gxt(mailboxFutureImpl, c1070751eA07, AbstractC1070851f.A01(loggingOption), mailboxSDK$MentionsParams, mailboxSDK$XMASendOptions, mailboxSDK$XMASenderCopyOptions, this, number, str, str2, str3, str4, iA03, i)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0R(LoggingOption loggingOption, MailboxSDK$Reply mailboxSDK$Reply, Number number, String str, String str2, String str3, String str4, String str5) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "sendFileAttachmentMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35664Gxn(mailboxFutureImpl, c1070751eA07, AbstractC1070851f.A01(loggingOption), mailboxSDK$Reply, this, number, str, str2, str3, str4, str5, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0S(LoggingOption loggingOption, MailboxSDK$Reply mailboxSDK$Reply, String str, String str2, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("sendHotEmojiMessageWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new EET(mailboxFutureImpl, c1070751e, AbstractC1070851f.A01(loggingOption), mailboxSDK$Reply, this, str, str2, iA00, i));
        if (!zCtE) {
            c1070751e.cancel(false);
            mailboxFutureImpl.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return new C5Qk(c1070751e, mailboxFutureImpl);
    }

    public C5Qk A0T(LoggingOption loggingOption, MailboxSDK$SendTextMessageOptionalParams mailboxSDK$SendTextMessageOptionalParams, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA00 = AbstractC1070851f.A00("sendTextMessageWithThreadIdentifier", "mca");
        c1070751e.A00 = iA00;
        boolean zCtE = interfaceExecutorC879147rARm.CtE(new C126975ya(mailboxFutureImpl, c1070751e, AbstractC1070851f.A01(loggingOption), mailboxSDK$SendTextMessageOptionalParams, this, str, str2, iA00));
        if (!zCtE) {
            c1070751e.cancel(false);
            mailboxFutureImpl.cancel(false);
        }
        AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
        return new C5Qk(c1070751e, mailboxFutureImpl);
    }

    public C5Qk A0U(LoggingOption loggingOption, MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions, Number number, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr, boolean z, boolean z2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "forwardMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C35673Gxw(mailboxFutureImpl, c1070751eA07, AbstractC1070851f.A01(loggingOption), mailboxSDK$XMASendOptions, this, number, str, str2, str3, str4, str5, str6, bArr, iA03, z, z2)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0V(String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "deleteMessageWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new C49660Nsu(mailboxFutureImpl, c1070751eA07, this, str, str2, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public C5Qk A0W(String str, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "addParticipantsToGroupWithThreadIdentifier");
        C18N.A1U(A00(c1070751eA07, mailboxFutureImpl, interfaceExecutorC879147rARm, new NsH(mailboxFutureImpl, c1070751eA07, this, str, list, iA03)), iA03);
        return new C5Qk(c1070751eA07, mailboxFutureImpl);
    }

    public void A0X(MailboxCallback mailboxCallback, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, AbstractC22351AkC.A00(589));
        c1070751eA07.D4A(mailboxCallback);
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new NsA(c1070751eA07, this, iA03, i, j), false), iA03);
    }

    @NeverInline
    public void A0Y(Number number, Number number2, String str, boolean z, boolean z2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "transcodeOrUploadImage");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35658Gxh(c1070751eA07, this, number, number2, str, iA03, z, z2), false), iA03);
    }

    @NeverInline
    public void A0Z(String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, AbstractC50862Ofx.A00(295));
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns3(c1070751eA07, this, str, iA03, 0), false), iA03);
    }
}
