package p000X;

import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class D1J {
    public static final CQB A00(C4CT c4ct, MetaAiVoiceState metaAiVoiceState) {
        C24750yX.A0G(c4ct, 0);
        if ((c4ct instanceof C43311vL) || (c4ct instanceof C43321vM)) {
            return C25867CHn.A00;
        }
        if (c4ct instanceof BWA) {
            boolean z = !((BWA) c4ct).A02;
            C25865CHl c25865CHl = new C25865CHl();
            c25865CHl.A00 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c25865CHl;
        }
        if (!(c4ct instanceof C43301vK)) {
            throw C18N.A16();
        }
        if (metaAiVoiceState != null) {
            int i = metaAiVoiceState.state;
            if (Integer.valueOf(i) != null) {
                if (i == 1) {
                    return C25868CHo.A00;
                }
                if (i == 2) {
                    return C25870CHq.A00;
                }
                if (i == 3) {
                    return C25869CHp.A00;
                }
            }
        }
        return C25866CHm.A00;
    }

    public static final boolean A01(CQB cqb) {
        C24750yX.A0G(cqb, 0);
        return cqb.equals(C25866CHm.A00) || cqb.equals(C25868CHo.A00) || cqb.equals(C25870CHq.A00) || cqb.equals(C25869CHp.A00);
    }
}
