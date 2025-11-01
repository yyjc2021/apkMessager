package p000X;

import com.facebook.pando.PandoError;
import com.facebook.pando.Summary;
import java.lang.ref.WeakReference;

/* renamed from: X.KEw */
/* loaded from: classes8.dex */
public final class C42627KEw implements InterfaceC50510OWb {
    public String A00;
    public WeakReference A01;

    @Override // p000X.InterfaceC50510OWb
    public void onError(PandoError pandoError) {
    }

    @Override // p000X.InterfaceC50510OWb
    public /* bridge */ /* synthetic */ void onUpdate(Object obj, Summary summary) {
        HYP hyp = (HYP) this.A01.get();
        if (hyp != null) {
            hyp.A0H(this.A00, obj);
        }
    }
}
