package p000X;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ao4 */
/* loaded from: classes6.dex */
public final class C22585Ao4 extends C0RQ implements Function2 {
    public final /* synthetic */ List $cachedComponents;
    public final /* synthetic */ Function1 $callBack;
    public final /* synthetic */ C120825ml this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22585Ao4(C120825ml c120825ml, List list, Function1 function1) {
        super(2);
        this.this$0 = c120825ml;
        this.$cachedComponents = list;
        this.$callBack = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C120955my c120955my = (C120955my) obj;
        C0BU c0bu = (C0BU) obj2;
        C24750yX.A0I(c120955my, c0bu);
        C120825ml c120825ml = this.this$0;
        int i = c0bu.A00;
        List list = this.$cachedComponents;
        Object obj3 = c0bu.A01;
        C24750yX.A0C(obj3);
        return C120825ml.A05(c120955my, c120825ml, (C120865mp) obj3, list, this.$callBack, i);
    }
}
