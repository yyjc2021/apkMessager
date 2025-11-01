package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37541jh extends C0RQ implements Function0 {
    public final /* synthetic */ int $configId;
    public final /* synthetic */ AbstractC684339z $listener = null;
    public final /* synthetic */ C36771iL $overrides;
    public final /* synthetic */ ImmutableList $schemaParts;
    public final /* synthetic */ C36651i7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37541jh(C36771iL c36771iL, C36651i7 c36651i7, ImmutableList immutableList, int i) {
        super(0);
        this.this$0 = c36651i7;
        this.$configId = i;
        this.$schemaParts = immutableList;
        this.$overrides = c36771iL;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C36651i7 c36651i7 = this.this$0;
        int i = this.$configId;
        return c36651i7.A03(this.$overrides, this.$schemaParts, i);
    }
}
