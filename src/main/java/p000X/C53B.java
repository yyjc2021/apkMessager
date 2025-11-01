package p000X;

import java.io.File;

/* renamed from: X.53B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C53B implements InterfaceC883849v {
    public final C2O5 A00;
    public final C32411Zu A01;

    public C53B() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        C24750yX.A0G(c32411Zu, 1);
        this.A01 = c32411Zu;
        this.A00 = c32411Zu.A01("tempfiles");
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(C1S5 c1s5, C4KT c4kt, File file) {
        O0R o0r = (O0R) c4kt;
        AbstractC93764aE.A13(c1s5, o0r, file);
        this.A01.A03(C0RG.A00).execute(new OF9(c1s5, this, o0r, file));
    }
}
