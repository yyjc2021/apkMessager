package p000X;

/* renamed from: X.0cH */
/* loaded from: classes.dex */
public final class C13700cH implements InterfaceC13520by {
    public C13060bE A00;
    public C13090bH A01;

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        if (abstractC13570c4 instanceof C13620c9) {
            C13620c9 c13620c9 = (C13620c9) abstractC13570c4;
            C13060bE c13060bE = this.A00;
            if (c13060bE != null) {
                c13620c9.A09 = c13060bE.A03();
            }
            if (stackTraceElementArr.length != 0) {
                StackTraceElement stackTraceElement = stackTraceElementArr[0];
                if (this.A01 != null) {
                    if ("android.graphics.HardwareRenderer".equals(stackTraceElement.getClassName()) || "android.view.ThreadedRenderer".equals(stackTraceElement.getClassName())) {
                        c13620c9.A0B = this.A01.A03();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
        int iA00;
        if (this.A01 == null && (iA00 = AbstractC103494sh.A00()) >= 0) {
            this.A01 = new C13090bH(iA00);
            this.A00 = new C13060bE(iA00);
        }
        C13090bH c13090bH = this.A01;
        if (c13090bH != null) {
            c13090bH.A04();
        }
        C13060bE c13060bE = this.A00;
        if (c13060bE != null) {
            c13060bE.A04();
        }
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "render_thread";
    }
}
