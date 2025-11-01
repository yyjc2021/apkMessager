package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8gt */
/* loaded from: classes5.dex */
public final class C181708gt extends C99J implements InterfaceC22329Ajq {
    public Message A00;
    public ImmutableList A01;
    public List A02;
    public boolean A03;

    public final TypingAttributionData A00() {
        C201399h5 c201399h5 = (C201399h5) AbstractC12100Xa.A0V(this.A02);
        if (c201399h5 != null) {
            return c201399h5.A02;
        }
        return null;
    }

    @Override // p000X.InterfaceC22030AeS
    public long Auf() {
        return Long.MIN_VALUE;
    }

    @Override // p000X.InterfaceC22329Ajq
    public EnumC181448gJ BBO() {
        return EnumC181448gJ.A0Q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0047 A[RETURN] */
    @Override // p000X.InterfaceC22329Ajq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bar(InterfaceC22329Ajq interfaceC22329Ajq) {
        if (C24750yX.areEqual(AbstractC93734aB.A0z(interfaceC22329Ajq, 0), C181708gt.class)) {
            C181708gt c181708gt = (C181708gt) interfaceC22329Ajq;
            boolean zA1P = AnonymousClass001.A1P(this.A03 ? 1 : 0, c181708gt.A03 ? 1 : 0);
            List list = this.A02;
            int size = list.size();
            List list2 = c181708gt.A02;
            boolean zA1P2 = AnonymousClass001.A1P(size, list2.size());
            if (zA1P && zA1P2) {
                C066307b c066307bA1J = AbstractC16250gj.A1J(list);
                if (!(c066307bA1J instanceof Collection) || !((Collection) c066307bA1J).isEmpty()) {
                    Iterator it = c066307bA1J.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        if (!C24750yX.areEqual(list.get(iA00), list2.get(iA00))) {
                            break;
                        }
                    }
                    if (!C24750yX.areEqual(this.A01, c181708gt.A01)) {
                        return true;
                    }
                } else if (!C24750yX.areEqual(this.A01, c181708gt.A01)) {
                    break;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22329Ajq
    public boolean Bat(InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(interfaceC22329Ajq, 0);
        return EnumC181448gJ.A0Q == interfaceC22329Ajq.BBO();
    }

    public String toString() {
        SecretString secretString;
        ParticipantInfo participantInfo;
        SecretString secretString2;
        List list = this.A02;
        if (list.isEmpty()) {
            return "RowTypingItem{no users}";
        }
        C201399h5 c201399h5 = (C201399h5) AbstractC12100Xa.A0V(list);
        if (c201399h5 == null || c201399h5.A00 == null) {
            return "RowTypingItem{error: first participant is null or has no participant info}";
        }
        C201399h5 c201399h52 = (C201399h5) AbstractC12100Xa.A0V(list);
        String strA0Z = AbstractC10760Rg.A0Z("RowTypingItem{users=", (c201399h52 == null || (participantInfo = c201399h52.A00) == null || (secretString2 = participantInfo.A0A) == null) ? null : secretString2.A00);
        int size = list.size();
        for (int i = 1; i < size; i++) {
            if (((C201399h5) list.get(i)).A00 != null) {
                ParticipantInfo participantInfo2 = ((C201399h5) list.get(i)).A00;
                strA0Z = AbstractC10760Rg.A0k(strA0Z, ", ", (participantInfo2 == null || (secretString = participantInfo2.A0A) == null) ? null : secretString.A00);
            }
        }
        return AbstractC10760Rg.A0M(strA0Z, '}');
    }
}
