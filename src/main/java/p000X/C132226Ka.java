package p000X;

/* renamed from: X.6Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132226Ka implements InterfaceC161137gd {
    public final C132236Kb A00;
    public final C132256Kd A01;
    public final C6KZ[] A02;

    public C132226Ka(C6KZ... c6kzArr) {
        C132236Kb c132236Kb = new C132236Kb();
        C132256Kd c132256Kd = new C132256Kd();
        int length = c6kzArr.length;
        C6KZ[] c6kzArr2 = new C6KZ[length + 2];
        this.A02 = c6kzArr2;
        System.arraycopy(c6kzArr, 0, c6kzArr2, 0, length);
        this.A00 = c132236Kb;
        this.A01 = c132256Kd;
        c6kzArr2[length] = c132236Kb;
        c6kzArr2[length + 1] = c132256Kd;
    }
}
