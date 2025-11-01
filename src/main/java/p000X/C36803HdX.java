package p000X;

import java.util.ArrayList;

/* renamed from: X.HdX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36803HdX implements InterfaceC50443OSw {
    public static final C36803HdX A00 = new C36803HdX();

    @Override // p000X.InterfaceC50443OSw
    public final void CRd(InterfaceC44569Kyp interfaceC44569Kyp) {
        J8M j8m;
        ArrayList arrayList = C36687Hba.A04;
        arrayList.remove(interfaceC44569Kyp);
        InterfaceC44569Kyp interfaceC44569Kyp2 = C36687Hba.A01;
        if (interfaceC44569Kyp2 == interfaceC44569Kyp) {
            interfaceC44569Kyp2 = (InterfaceC44569Kyp) AbstractC12100Xa.A0X(arrayList);
            C36687Hba.A01 = interfaceC44569Kyp2;
        }
        if (interfaceC44569Kyp2 == null || interfaceC44569Kyp2.Abs() != null || (j8m = C36687Hba.A00) == null) {
            return;
        }
        j8m.A01();
    }
}
