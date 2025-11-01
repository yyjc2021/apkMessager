package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.7vO */
/* loaded from: classes5.dex */
public final class C169117vO extends C0RQ implements Function1 {
    public final /* synthetic */ int $index;
    public final /* synthetic */ boolean $isCollapsed;
    public final /* synthetic */ C7v1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C169117vO(C7v1 c7v1, int i, boolean z) {
        super(1);
        this.$isCollapsed = z;
        this.this$0 = c7v1;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z = false;
        if (this.$isCollapsed) {
            C7v1 c7v1 = this.this$0;
            if (c7v1.A01 == null && this.$index < c7v1.A00.size() - 1) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
