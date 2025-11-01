package p000X;

/* loaded from: classes7.dex */
public final class H06 implements InterfaceC36362HPn {
    public final /* synthetic */ C35544Gu7 A00;

    public H06(C35544Gu7 c35544Gu7) {
        this.A00 = c35544Gu7;
    }

    @Override // p000X.InterfaceC36362HPn
    public void Ca1(boolean z) {
        C35544Gu7.A00(this.A00, "thread_updated_for_ui", z);
    }

    @Override // p000X.InterfaceC36362HPn
    public void CdB() {
        C35544Gu7.A00(this.A00, "user_updated_for_ui", false);
    }
}
