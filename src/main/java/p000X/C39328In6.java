package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.In6 */
/* loaded from: classes8.dex */
public final class C39328In6 extends C4GO {
    public final /* synthetic */ AbstractC39332InD A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39328In6(final AbstractC39332InD this$0, int size) {
        super(size, 0);
        this.A00 = this$0;
    }

    @Override // p000X.C4GO
    public /* bridge */ /* synthetic */ Object A00(final int index) {
        AbstractC39332InD abstractC39332InD = this.A00;
        Preconditions.checkElementIndex(index, abstractC39332InD.size());
        return new C39329In7(abstractC39332InD, index);
    }
}
