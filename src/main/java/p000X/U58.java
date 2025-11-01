package p000X;

import android.graphics.Rect;

/* loaded from: classes11.dex */
public final class U58 extends C0RQ implements C08Q {
    public final /* synthetic */ int $semanticsId;
    public final /* synthetic */ A8Q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U58(A8Q a8q, int i) {
        super(4);
        this.this$0 = a8q;
        this.$semanticsId = i;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int iA01 = AnonymousClass001.A01(obj);
        int iA012 = AnonymousClass001.A01(obj2);
        int iA013 = AnonymousClass001.A01(obj3);
        int iA014 = AnonymousClass001.A01(obj4);
        A8Q a8q = this.this$0;
        U65 u65 = a8q.A04;
        ((C58645TaI) u65).A00.notifyViewEntered(a8q.A01, this.$semanticsId, new Rect(iA01, iA012, iA013, iA014));
        return C0Es.A00;
    }
}
