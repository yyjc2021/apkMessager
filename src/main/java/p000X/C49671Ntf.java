package p000X;

import com.facebook.pando.PandoError;
import com.facebook.pando.Summary;
import java.lang.ref.WeakReference;

/* renamed from: X.Ntf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49671Ntf implements InterfaceC50510OWb {
    public WeakReference A00;

    @Override // p000X.InterfaceC50510OWb
    public void onError(PandoError pandoError) {
        InterfaceC50510OWb interfaceC50510OWb = (InterfaceC50510OWb) this.A00.get();
        if (interfaceC50510OWb != null) {
            interfaceC50510OWb.onError(pandoError);
        }
    }

    @Override // p000X.InterfaceC50510OWb
    public void onUpdate(Object obj, Summary summary) {
        InterfaceC50510OWb interfaceC50510OWb = (InterfaceC50510OWb) this.A00.get();
        if (interfaceC50510OWb != null) {
            interfaceC50510OWb.onUpdate(obj, summary);
        }
    }
}
