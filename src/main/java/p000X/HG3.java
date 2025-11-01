package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class HG3 implements Comparator {
    public static final HG3 A00 = new HG3();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        ThreadParticipant threadParticipant = (ThreadParticipant) obj;
        ThreadParticipant threadParticipant2 = (ThreadParticipant) obj2;
        C24750yX.A0F(threadParticipant);
        String strA01 = C2NN.A01(threadParticipant);
        C24750yX.A0F(threadParticipant2);
        String strA012 = C2NN.A01(threadParticipant2);
        if (strA01 == null || strA012 == null) {
            return 0;
        }
        return strA01.compareTo(strA012);
    }
}
