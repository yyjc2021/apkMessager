package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;

/* renamed from: X.Cda, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26443Cda {
    public static final boolean A00(FbUserSession fbUserSession, C36341hb c36341hb, MemoryViewModel memoryViewModel) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, memoryViewModel);
        C24750yX.A0G(c36341hb, 2);
        for (CLY cly : CLY.values()) {
            if (memoryViewModel.A0L) {
                int i = cly.buttonId;
                if (i != 0) {
                    if (i == zA0Q || i == 2) {
                        return zA0Q;
                    }
                } else if (AbstractC22361AkM.A1U()) {
                    return zA0Q;
                }
            } else if (cly.buttonId == 0) {
                return zA0Q;
            }
        }
        return false;
    }
}
