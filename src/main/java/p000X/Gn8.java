package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gn8 implements HNC {
    public final /* synthetic */ int A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C4KG A02;
    public final /* synthetic */ C32847FdH A03;
    public final /* synthetic */ C479529d A04;
    public final /* synthetic */ C32268F8t A05;

    public Gn8(ThreadKey threadKey, C4KG c4kg, C32847FdH c32847FdH, C479529d c479529d, C32268F8t c32268F8t, int i) {
        this.A04 = c479529d;
        this.A03 = c32847FdH;
        this.A05 = c32268F8t;
        this.A00 = i;
        this.A02 = c4kg;
        this.A01 = threadKey;
    }

    @Override // p000X.HNC
    public final void Bwj(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C479529d c479529d = this.A04;
        C32847FdH c32847FdH = this.A03;
        c479529d.A00(new C22565Ank(this.A00, 2, this.A05, c32847FdH, this.A02, this.A01), true, false).invoke(immutableList);
    }
}
