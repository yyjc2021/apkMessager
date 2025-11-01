package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.base.Function;

/* loaded from: classes7.dex */
public final class H7Z implements Function {
    public static final H7Z A00 = new H7Z();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ThreadParticipant threadParticipant = (ThreadParticipant) obj;
        if (threadParticipant == null) {
            throw AnonymousClass001.A0O();
        }
        String strA02 = C2NN.A02(threadParticipant);
        EnumC32503FMv enumC32503FMv = EnumC32503FMv.A0A;
        ParticipantInfo participantInfo = threadParticipant.A05;
        String str = participantInfo.A0A.A00;
        C1CS c1cs = participantInfo.A0J;
        C24750yX.A0B(c1cs);
        return AbstractC34256GFa.A00(threadParticipant.A00(), enumC32503FMv, c1cs, strA02, str, null, null, null, 0L);
    }
}
