package p000X;

import java.util.Queue;

/* renamed from: X.P5g, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51827P5g extends C116405dc {
    public final long A00;
    public final /* synthetic */ C116395db A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51827P5g(C116395db c116395db, C116395db c116395db2, int i, int i2, long j) {
        super(c116395db2, i, i2);
        this.A01 = c116395db;
        this.A00 = j;
    }

    @Override // p000X.C116405dc
    public void A0D(C118845ii c118845ii, boolean z) {
        Queue queue = this.A01.A06;
        if (queue.size() >= this.A00) {
            c118845ii.A0m(z);
            return;
        }
        c118845ii.A0c();
        c118845ii.A0i(new S10());
        queue.add(c118845ii);
    }
}
