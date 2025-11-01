package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ALB implements InterfaceC22055Aer {
    public final /* synthetic */ InterfaceC89104Dm A00;

    public ALB(InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC22055Aer
    public final void C5J(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        this.A00.resumeWith(immutableList);
    }
}
