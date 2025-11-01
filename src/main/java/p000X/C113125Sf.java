package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.msys.common.translator.TempMessageReactionListUtil;
import com.facebook.messaging.msys.facebookmessaging.extensions.datatranslator.MsysFacebookMessagingTempMessageAttachmentListUtil;
import com.facebook.messenger.orca.ChildResultSetUtils;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.5Sf */
/* loaded from: classes4.dex */
public final class C113125Sf extends AbstractMsysMessagesCollectionTranslator {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
    public ParticipantInfo A06(ThreadKey threadKey, C112385Of c112385Of, Map map, int i) {
        C79113lz c79113lz;
        ThreadParticipant threadParticipant;
        SecretString secretString;
        String name = c112385Of.getName(i);
        C0C9 c0c9 = (C0C9) this.A01.get();
        String string = c112385Of.mResultSet.getString(i, 39);
        String string2 = c112385Of.mResultSet.getString(i, 38);
        Number nullableLong = c112385Of.mResultSet.getNullableLong(i, 40);
        if (nullableLong == null) {
            nullableLong = AbstractC93734aB.A10();
        }
        String strA04 = c0c9.A04(AbstractC93744aC.A0Y(nullableLong), string, string2, false);
        if (map == null || (threadParticipant = (ThreadParticipant) map.get(Long.toString(c112385Of.BCz(i)))) == null) {
            c79113lz = new C79113lz();
            c79113lz.A0A = AbstractC93744aC.A0P(c112385Of.BCz(i));
            c79113lz.A07 = AbstractMsysMessagesCollectionTranslator.A03(threadKey, c112385Of, i);
        } else {
            ParticipantInfo participantInfo = threadParticipant.A05;
            SecretString secretString2 = participantInfo.A0C;
            if (secretString2 != null && secretString2.A00 != null && (secretString = participantInfo.A0E) != null && secretString.A00 != null) {
                return participantInfo;
            }
            c79113lz = new C79113lz();
            c79113lz.A0A = participantInfo.A0G;
            c79113lz.A0E = participantInfo.A0A.A00;
            c79113lz.A0D = participantInfo.A09.A00;
            c79113lz.A0F = participantInfo.A0B.A00;
            c79113lz.A0H = participantInfo.A0K;
            c79113lz.A0K = participantInfo.A0D.A00;
            c79113lz.A0M = participantInfo.A0N;
            c79113lz.A08 = participantInfo.A08;
            c79113lz.A0B = participantInfo.A0H;
            c79113lz.A0O = participantInfo.A0P;
            c79113lz.A09 = participantInfo.A0F;
            c79113lz.A0C = participantInfo.A0J;
            c79113lz.A01 = participantInfo.A01;
            c79113lz.A00 = participantInfo.A00;
            c79113lz.A07 = participantInfo.A07;
            SecretString secretString3 = participantInfo.A0E;
            c79113lz.A0L = secretString3 == null ? null : secretString3.A00;
            c79113lz.A04 = participantInfo.A04;
            c79113lz.A03 = participantInfo.A03;
            c79113lz.A05 = participantInfo.A05;
            c79113lz.A06 = participantInfo.A06;
            c79113lz.A0N = participantInfo.A0O;
            c79113lz.A0P = participantInfo.A0Q;
            c79113lz.A0J = participantInfo.A0M;
            c79113lz.A02 = participantInfo.A02;
            c79113lz.A0I = participantInfo.A0L;
        }
        c79113lz.A0G = strA04;
        c79113lz.A0L = name;
        return c79113lz.A00();
    }

    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
    public ThreadKey A07(ThreadKey threadKey, C112385Of c112385Of, int i) {
        Integer nullableInteger;
        int iIntValue;
        if (threadKey.A1I() && (nullableInteger = c112385Of.mResultSet.getNullableInteger(i, 77)) != null && (iIntValue = nullableInteger.intValue()) != 26) {
            if (((C2M8) C272118f.A01(68565)).A00(iIntValue) == C2M9.A09) {
                return ThreadKey.A05(Long.parseLong(c112385Of.mResultSet.getString(i, 78)));
            }
            String strA00 = AbstractC165597oP.A00(479);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Encountered unexpected thread type [");
            sbA0k.append(nullableInteger);
            sbA0k.append("] for message [");
            sbA0k.append(c112385Of.AzS(i));
            C18960nH.A0G(strA00, AnonymousClass001.A0Z(threadKey, "] in thread ", sbA0k));
        }
        return threadKey;
    }

    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
    public void A08(EnumC52332Tp enumC52332Tp, FbUserSession fbUserSession, C5QF c5qf, ThreadKey threadKey, C112385Of c112385Of, Capabilities capabilities, Boolean bool, int i) {
        super.A08(enumC52332Tp, fbUserSession, c5qf, threadKey, c112385Of, capabilities, bool, i);
        this.A03.get();
        if (enumC52332Tp == null) {
            enumC52332Tp = EnumC52332Tp.A0E;
        }
        if (C113245Sz.A00(enumC52332Tp, threadKey, capabilities, bool)) {
            TempMessageReactionListUtil.A00(c5qf, ChildResultSetUtils.getOrcaTempMessageReactionsV2CountListFromOrcaTempMessageList(c112385Of, i));
        }
    }

    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
    public void A09(C5QF c5qf, C112385Of c112385Of, int i) {
        C130766Df orcaTempMessageAttachmentListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, i);
        C6S2 orcaTempMessageAttachmentItemListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentItemListFromOrcaTempMessageList(c112385Of, i);
        if (orcaTempMessageAttachmentListFromOrcaTempMessageList == null || C18N.A04(orcaTempMessageAttachmentListFromOrcaTempMessageList) == 0) {
            return;
        }
        if (orcaTempMessageAttachmentListFromOrcaTempMessageList.AZp(0) != 7) {
            ((MsysFacebookMessagingTempMessageAttachmentListUtil) this.A04.get()).A05(this.A00, c5qf, orcaTempMessageAttachmentListFromOrcaTempMessageList);
            return;
        }
        c5qf.A02(((C138696eb) this.A02.get()).A07(orcaTempMessageAttachmentItemListFromOrcaTempMessageList, orcaTempMessageAttachmentListFromOrcaTempMessageList));
        c5qf.A2D = !r1.getBooleanValue(105921034);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(C8WK c8wk, C112385Of c112385Of, String str, int i) {
        C54982cl c54982cl;
        Integer numB9x = c112385Of.B9x(i);
        String strBA3 = c112385Of.BA3(i);
        String strA04 = ((C0C9) this.A01.get()).A04(c112385Of.B9y(i), c112385Of.BA1(i), c112385Of.BA2(i), false);
        if (numB9x == null || strA04 == null) {
            c54982cl = new C54982cl("tempReplyAttachmentIdStr", str);
            c54982cl.A04 = EnumC55002cn.VIDEO;
        } else {
            int iIntValue = numB9x.intValue();
            int i2 = 2;
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    i2 = 4;
                } else if (iIntValue == 3) {
                    i2 = 3;
                } else if (iIntValue != 11) {
                    if (iIntValue != 12) {
                        i2 = 0;
                    }
                }
            }
            c54982cl = MsysFacebookMessagingTempMessageAttachmentListUtil.A00(false, false, false, c112385Of.BA0(i), c112385Of.B9z(i), null, null, null, null, null, null, null, String.valueOf(c112385Of.B9w(i)), str, null, strBA3, strA04, null, null, null, null, null, null, null, null, null, null, null, null, null, String.valueOf(c112385Of.B9v(i)), null, null, i2);
        }
        c8wk.A07 = ImmutableList.m411of((Object) new Attachment(c54982cl));
    }
}
