package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TZt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58620TZt implements U7V {
    public long A00;
    public long A01;
    public AbstractC57330SlU A02;
    public boolean A03;
    public final InterfaceC60042U5c A04;
    public final MutableState A05;

    public C58620TZt(AbstractC57330SlU abstractC57330SlU, InterfaceC60042U5c interfaceC60042U5c, Object obj, long j, long j2, boolean z) {
        AbstractC57330SlU abstractC57330SlUA00;
        this.A04 = interfaceC60042U5c;
        this.A05 = AbstractC58634Ta7.A03(obj);
        if (abstractC57330SlU != null) {
            abstractC57330SlUA00 = THY.A00(abstractC57330SlU);
        } else {
            abstractC57330SlUA00 = (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(obj);
            abstractC57330SlUA00.A03();
        }
        this.A02 = abstractC57330SlUA00;
        this.A01 = j;
        this.A00 = j2;
        this.A03 = z;
    }

    public static float A00(C58620TZt c58620TZt) {
        return ((Number) c58620TZt.A05.getValue()).floatValue();
    }

    @Override // p000X.U7V
    public Object getValue() {
        return this.A05.getValue();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationState(value=");
        sbA0k.append(this.A05.getValue());
        sbA0k.append(", velocity=");
        sbA0k.append(((TYT) this.A04).A00.invoke(this.A02));
        sbA0k.append(", isRunning=");
        sbA0k.append(this.A03);
        sbA0k.append(", lastFrameTimeNanos=");
        sbA0k.append(this.A01);
        sbA0k.append(", finishedTimeNanos=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
