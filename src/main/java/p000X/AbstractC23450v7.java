package p000X;

/* renamed from: X.0v7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC23450v7 implements InterfaceC23460v8 {
    public Object A00;

    public abstract void A01(Object obj, Object obj2);

    @Override // p000X.InterfaceC23460v8
    public void D61(Object obj, C0K8 c0k8) {
        C24750yX.A0G(c0k8, 1);
        Object obj2 = this.A00;
        this.A00 = obj;
        A01(obj2, obj);
    }

    public AbstractC23450v7(Object obj) {
        this.A00 = obj;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ObservableProperty(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // p000X.InterfaceC23460v8
    public Object BMe(C0K8 c0k8) {
        return this.A00;
    }
}
