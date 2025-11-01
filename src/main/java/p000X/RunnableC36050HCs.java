package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.HCs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36050HCs implements Runnable {
    public static final String __redex_internal_original_name = "MessagingSearchCapSectionFragment$onFragmentCreate$3$onNewPYMKResult$1";
    public final /* synthetic */ EVj A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC36050HCs(EVj eVj, ImmutableList immutableList) {
        this.A00 = eVj;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EVj eVj = this.A00;
        ImmutableList immutableList = this.A01;
        if (immutableList.isEmpty()) {
            return;
        }
        eVj.A0G = immutableList;
        eVj.A1X();
        eVj.A0f.set(false);
    }
}
