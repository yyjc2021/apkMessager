package p000X;

import com.google.common.collect.ArrayTable;

/* renamed from: X.In5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39327In5 extends C4GO {
    public final /* synthetic */ ArrayTable A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39327In5(final ArrayTable this$0, int size) {
        super(size, 0);
        this.A00 = this$0;
    }

    @Override // p000X.C4GO
    public /* bridge */ /* synthetic */ Object A00(final int index) {
        return new C39336InI(this.A00, index);
    }
}
