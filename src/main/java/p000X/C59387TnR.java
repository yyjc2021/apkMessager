package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.TnR */
/* loaded from: classes11.dex */
public final class C59387TnR implements OVT {
    public final /* synthetic */ C60412od A00;

    public C59387TnR(C60412od c60412od) {
        this.A00 = c60412od;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        String strA00;
        C24750yX.A0G(anonymousClass416, 0);
        if (anonymousClass416.A0F()) {
            Object objA05 = anonymousClass416.A05();
            if (objA05 == null) {
                throw AnonymousClass001.A0O();
            }
            strA00 = String.format("%d states", Arrays.copyOf(AnonymousClass001.A1Z(((List) objA05).size()), 1));
            C24750yX.A0C(strA00);
        } else {
            strA00 = AbstractC57683StI.A00(anonymousClass416);
        }
        this.A00.A01("getSessionStates completed: %s ", strA00);
    }
}
