package p000X;

/* renamed from: X.0HF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HF {
    public InterfaceC16630ik A00;
    public InterfaceC16630ik A01;
    public C0HB A02;
    public C0HC A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public String toString() {
        StringBuilder sb = new StringBuilder("OptimizationConfig{");
        sb.append("op=");
        sb.append(this.A02);
        sb.append(", matcherType=");
        sb.append(this.A03);
        sb.append(", matcher='");
        sb.append(this.A04);
        sb.append('\'');
        sb.append(", packageName='");
        sb.append(this.A05);
        sb.append('\'');
        sb.append(", matchPackageName=");
        sb.append(this.A09);
        sb.append(", start=");
        sb.append(this.A01);
        sb.append(", size=");
        sb.append(this.A00);
        sb.append(", executableOnly=");
        sb.append(this.A07);
        sb.append(", forceReadOnly=");
        sb.append(this.A08);
        sb.append(", nonExecutableOnly=");
        sb.append(this.A0B);
        sb.append(", bgUndo=");
        sb.append(this.A06);
        sb.append(", memoryPressureUndo=");
        sb.append(this.A0A);
        sb.append(", redoBg=");
        sb.append(this.A0C);
        sb.append(", redoLm=");
        sb.append(this.A0D);
        sb.append('}');
        return sb.toString();
    }
}
