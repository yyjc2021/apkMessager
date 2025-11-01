package p000X;

/* renamed from: X.0uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23370uy implements InterfaceC23460v8 {
    public Object A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC23460v8
    public Object BMe(C0K8 c0k8) {
        C24750yX.A0G(c0k8, 1);
        Object obj = this.A00;
        if (obj != null) {
            return obj;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0k("Property ", ((C0MS) c0k8).name, " should be initialized before get."));
    }

    @Override // p000X.InterfaceC23460v8
    public void D61(Object obj, C0K8 c0k8) {
        C24750yX.A0G(obj, 2);
        this.A00 = obj;
    }

    public String toString() {
        Object obj = this.A00;
        return AbstractC10760Rg.A0a("NotNullProperty(", obj != null ? AnonymousClass001.A0Z(obj, "value=", AnonymousClass001.A0k()) : "value not initialized yet", ')');
    }
}
