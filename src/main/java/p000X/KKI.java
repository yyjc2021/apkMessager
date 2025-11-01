package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KKI implements InterfaceC50495OVi {
    public final /* synthetic */ C41969Jsg A00;

    public KKI(C41969Jsg c41969Jsg) {
        this.A00 = c41969Jsg;
    }

    @Override // p000X.InterfaceC50495OVi
    public void C0y(int i) {
        EnumC39836Ivh enumC39836Ivh;
        Function1 function1 = this.A00.A06;
        switch (i) {
            case 1:
                enumC39836Ivh = EnumC39836Ivh.A05;
                break;
            case 2:
                enumC39836Ivh = EnumC39836Ivh.A03;
                break;
            case 3:
                enumC39836Ivh = EnumC39836Ivh.A06;
                break;
            case 4:
                enumC39836Ivh = EnumC39836Ivh.A07;
                break;
            case 5:
                enumC39836Ivh = EnumC39836Ivh.A02;
                break;
            case 6:
                enumC39836Ivh = EnumC39836Ivh.A04;
                break;
            default:
                enumC39836Ivh = EnumC39836Ivh.A08;
                break;
        }
        function1.invoke(enumC39836Ivh);
    }
}
