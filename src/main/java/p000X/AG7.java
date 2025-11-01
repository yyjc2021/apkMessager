package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AG7 implements InterfaceC22123Ag7 {
    public final /* synthetic */ InterfaceC186928qq A00;
    public final /* synthetic */ Function1 A01;

    public AG7(InterfaceC186928qq interfaceC186928qq, Function1 function1) {
        this.A01 = function1;
        this.A00 = interfaceC186928qq;
    }

    @Override // p000X.InterfaceC22123Ag7
    public void Bsd() {
        InterfaceC186928qq interfaceC186928qq = this.A00;
        interfaceC186928qq.AZD().end(10, "ConnectionServiceNotPermitted", true);
        interfaceC186928qq.AZD().removeWhenEnded();
        this.A01.invoke(C18N.A0g());
    }

    @Override // p000X.InterfaceC22123Ag7
    public void ByH() {
        this.A01.invoke(AnonymousClass001.A0K());
    }
}
