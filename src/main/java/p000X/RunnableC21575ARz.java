package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutionException;

/* renamed from: X.ARz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21575ARz implements Runnable {
    public static final String __redex_internal_original_name = "RsysConferenceCall$join$1";
    public final /* synthetic */ C8LA A00;
    public final /* synthetic */ ListenableFuture A01;

    @NeverInline
    public RunnableC21575ARz(C8LA c8la, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = c8la;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C176028Jp c176028Jp;
        Object objA0B;
        try {
            objA0B = C1E6.A0B(this.A01);
        } catch (ExecutionException e) {
            c176028Jp = new C176028Jp(AbstractC10760Rg.A1C("Unexpected error: ", e));
        }
        if (objA0B == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c176028Jp = (C176028Jp) objA0B;
        String str = c176028Jp.A01;
        if (str != null) {
            C78343kV.A03.A06("RsysConferenceCall", str, C18N.A1Z());
            return;
        }
        C8LA c8la = this.A00;
        InterfaceC22301AjO interfaceC22301AjO = c176028Jp.A00;
        if (interfaceC22301AjO == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC22301AjO interfaceC22301AjO2 = c8la.A00;
        if (interfaceC22301AjO != interfaceC22301AjO2) {
            interfaceC22301AjO2.A93(interfaceC22301AjO);
            c8la.A00 = interfaceC22301AjO;
        }
    }
}
