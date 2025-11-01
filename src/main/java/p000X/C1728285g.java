package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.85g */
/* loaded from: classes5.dex */
public final class C1728285g extends C0RQ implements Function2 {
    public final /* synthetic */ InterfaceC21908AcS $renderableMessage;
    public final /* synthetic */ C1728185f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1728285g(InterfaceC21908AcS interfaceC21908AcS, C1728185f c1728185f) {
        super(2);
        this.this$0 = c1728185f;
        this.$renderableMessage = interfaceC21908AcS;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean zA00;
        C112665Pu c112665Pu = (C112665Pu) obj2;
        C24750yX.A0G(c112665Pu, 1);
        C7t9 c7t9 = this.this$0.A07;
        if (c7t9 != null) {
            zA00 = c7t9.A00(c112665Pu.A00(), c112665Pu.A01(), this.$renderableMessage);
        } else {
            zA00 = false;
        }
        return Boolean.valueOf(zA00);
    }
}
