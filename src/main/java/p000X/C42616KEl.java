package p000X;

/* renamed from: X.KEl */
/* loaded from: classes8.dex */
public final class C42616KEl implements InterfaceC44312KuX {
    public C36598Ha9 A00;
    public C42617KEm A01;
    public InterfaceC44312KuX A02;
    public final /* synthetic */ C42617KEm A03;

    public C42616KEl(C36598Ha9 c36598Ha9, C42617KEm c42617KEm, C42617KEm c42617KEm2, InterfaceC44312KuX interfaceC44312KuX) {
        this.A03 = c42617KEm;
        this.A02 = interfaceC44312KuX;
        this.A01 = c42617KEm2;
        this.A00 = c36598Ha9;
    }

    @Override // p000X.InterfaceC44312KuX
    public boolean Bmj(InterfaceC44590KzA interfaceC44590KzA) {
        if (interfaceC44590KzA.ASi(this.A00, JOA.A00(this.A03.A01))) {
            return this.A02.Bmj(this.A01);
        }
        return false;
    }
}
