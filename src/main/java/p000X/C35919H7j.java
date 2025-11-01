package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;

/* renamed from: X.H7j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35919H7j implements Predicate {

    /* renamed from: $t */
    public final int f2024$t;

    public C35919H7j(int i) {
        this.f2024$t = i;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        switch (this.f2024$t) {
            case 0:
                ThreadParticipant threadParticipant = (ThreadParticipant) obj;
                return (threadParticipant == null || threadParticipant.A05.A08 == C1CR.A09) ? false : true;
            case 1:
            default:
                return false;
            case 2:
                Object objA03 = ((EEv) obj).A03(C35340GqM.A00);
                Preconditions.checkNotNull(objA03);
                return AnonymousClass001.A1U(objA03);
            case 3:
                return ((Message) obj).A04() != C2A9.A0M;
        }
    }
}
