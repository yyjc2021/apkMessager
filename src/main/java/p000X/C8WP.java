package p000X;

import com.facebook.messaging.deliveryreceipt.RowReceiptParticipant;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8WP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8WP extends C99J implements InterfaceC22329Ajq {
    public final int A00;
    public final long A01;
    public final Message A02;
    public final ParticipantInfo A03;
    public final C8WO A04;
    public final List A05;
    public final boolean A06;
    public final boolean A07;
    public final long A08;

    public C8WP(Message message, ParticipantInfo participantInfo, C8WO c8wo, List list, int i, long j, boolean z, boolean z2) {
        if (list != null && participantInfo != null) {
            throw AbstractC93744aC.A0V();
        }
        this.A04 = c8wo;
        this.A02 = message;
        this.A03 = participantInfo;
        this.A05 = list;
        this.A01 = j;
        this.A00 = i;
        this.A06 = z;
        this.A07 = z2;
        this.A08 = C0CV.A03(C8WP.class, c8wo, message.A1q, participantInfo, Long.valueOf(j));
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0M;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        String str;
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C8WP.class)) {
            return false;
        }
        C8WP c8wp = (C8WP) interfaceC22329Ajq;
        Message message = this.A02;
        Message message2 = c8wp.A02;
        ImmutableList immutableList = C2A7.A06;
        String str2 = message.A1f;
        if (((str2 == null || !str2.equals(message2.A1f)) && ((str = message.A1q) == null || !str.equals(message2.A1q))) || this.A04 != c8wp.A04) {
            return false;
        }
        List list = c8wp.A05;
        List list2 = this.A05;
        if (list2 == null) {
            if (list != null) {
                return false;
            }
        } else {
            if (list == null || list2.size() != list.size()) {
                return false;
            }
            Iterable iterableA1J = AbstractC16250gj.A1J(list2);
            if (!(iterableA1J instanceof Collection) || !((Collection) iterableA1J).isEmpty()) {
                Iterator it = iterableA1J.iterator();
                while (it.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it).A00();
                    ParticipantInfo participantInfo = ((RowReceiptParticipant) list2.get(iA00)).A01;
                    ParticipantInfo participantInfo2 = ((RowReceiptParticipant) list.get(iA00)).A01;
                    if (participantInfo == null) {
                        if (participantInfo2 != null) {
                            return false;
                        }
                    } else if (participantInfo2 == null || !C24750yX.areEqual(participantInfo.A09.A00, participantInfo2.A09.A00) || !C24750yX.areEqual(participantInfo.A0G, participantInfo2.A0G) || !C24750yX.areEqual(participantInfo.A0A.A00, participantInfo2.A0A.A00)) {
                        return false;
                    }
                }
            }
        }
        return this.A07 == c8wp.A07;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0M == interfaceC22329Ajq.BBO() && C24750yX.areEqual(interfaceC22329Ajq.getClass(), C8WP.class) && this.A08 == ((C8WP) interfaceC22329Ajq).A08;
    }

    public String toString() {
        String string;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RowReceiptItem{, readers=");
        Object obj = this.A05;
        if (obj == null) {
            obj = C17700kr.A00;
        }
        sbA0k.append(obj);
        sbA0k.append(", senderOrDeliveree=");
        ParticipantInfo participantInfo = this.A03;
        if (participantInfo == null || (string = participantInfo.toString()) == null) {
            string = "";
        }
        sbA0k.append(string);
        sbA0k.append(", messageSource='");
        Message message = this.A02;
        sbA0k.append(message.A1v);
        sbA0k.append("', type=");
        sbA0k.append(this.A04);
        sbA0k.append(", messageId='");
        sbA0k.append(message.A1f);
        sbA0k.append("', offlineThreadingId='");
        sbA0k.append(message.A1q);
        sbA0k.append("', timestampMs=");
        sbA0k.append(message.A05);
        sbA0k.append(", sentTimestampMs=");
        sbA0k.append(message.A04);
        sbA0k.append(", receiptTimestampMs=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
