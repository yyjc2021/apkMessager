package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.5mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120965mz extends C0RQ implements Function1 {
    public final /* synthetic */ Function1 $callBack;
    public final /* synthetic */ int $index;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C120965mz(Function1 function1, int i) {
        super(1);
        this.$callBack = function1;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        this.$callBack.invoke(Integer.valueOf(this.$index));
        return C0Es.A00;
    }
}
