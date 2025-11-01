package p000X;

/* renamed from: X.0pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20310pc implements InterfaceC12750aj {
    public Object A00;

    public abstract Object A00();

    @Override // p000X.InterfaceC12750aj
    public synchronized Object get() {
        Object objA00;
        objA00 = this.A00;
        if (objA00 == null) {
            objA00 = A00();
            this.A00 = objA00;
        }
        return objA00;
    }
}
