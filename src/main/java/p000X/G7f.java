package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G7f {
    public final /* synthetic */ EW3 A00;

    public G7f(EW3 ew3) {
        this.A00 = ew3;
    }

    public void A00(ImmutableList immutableList, boolean z) {
        EW3 ew3 = this.A00;
        C273418w.A0E(ew3.A0M).execute(new RunnableC36062HDe(ew3, immutableList, z));
        Integer num = ew3.A09;
        if (num == null) {
            C24750yX.A0O("searchSurfaceType");
            throw C0RU.createAndThrow();
        }
        if (num == C0RG.A0Y || num == C0RG.A00) {
            C27743D2e.A00((C27743D2e) C273418w.A0D(ew3.A0K)).markerEnd(833032290, (short) 2);
        }
    }
}
