package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.KbZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C43247KbZ implements InterfaceC23460v8 {
    public Object A00;
    public Function1 A01;

    @Override // p000X.InterfaceC23460v8
    public Object BMe(C0K8 c0k8) {
        return this.A00;
    }

    @Override // p000X.InterfaceC23460v8
    public void D61(Object obj, C0K8 c0k8) {
        Object obj2 = this.A00;
        if (obj2 != null && obj2 != obj) {
            this.A01.invoke(obj2);
        }
        this.A00 = obj;
    }
}
