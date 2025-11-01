package p000X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

@Deprecated(message = "Allocate is redundant and will be removed in Arrow 2.x.x in favor of the DSL.\nIn case you think this method should stay, please provide feedback and your use-case on https://github.com/arrow-kt/arrow/issues", replaceWith = @ReplaceWith(expression = "resource(acquire, release)", imports = {"arrow.fx.coroutines.resource"}))
/* renamed from: X.AzG */
/* loaded from: classes6.dex */
public final class C23222AzG extends AbstractC27424Cur {
    public Function1 A00;
    public Function3 A01;
}
