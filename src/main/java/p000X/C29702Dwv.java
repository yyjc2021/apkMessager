package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29702Dwv extends C0RQ implements Function1 {
    public final /* synthetic */ int $endCallReason = 1;
    public final /* synthetic */ boolean $shouldInformPeer = true;
    public final /* synthetic */ String $subReason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29702Dwv(String str) {
        super(1);
        this.$subReason = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
        C24750yX.A0G(interfaceC186928qq, 0);
        interfaceC186928qq.AZD().end(this.$endCallReason, this.$subReason, this.$shouldInformPeer);
        return C0Es.A00;
    }
}
