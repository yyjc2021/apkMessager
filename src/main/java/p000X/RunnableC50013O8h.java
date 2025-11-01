package p000X;

import java.util.Iterator;

/* renamed from: X.O8h, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50013O8h implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverSDKController$1$2";
    public final /* synthetic */ C47839MpA A00;

    public RunnableC50013O8h(C47839MpA c47839MpA) {
        this.A00 = c47839MpA;
    }

    @Override // java.lang.Runnable
    public void run() {
        NQ6 nq6 = this.A00.A00;
        NQ6.A00(nq6).A0A(EnumC46668MKu.A0p);
        nq6.A0J = C0RG.A0N;
        Iterator it = nq6.A0Q.iterator();
        while (it.hasNext()) {
            NQ6.A06(nq6, AnonymousClass001.A0h(it), "Failed to fetch required information for sdk initialization.", "NETWORK_FAILURE");
        }
        nq6.A0Q.clear();
        InterfaceC50526OWx interfaceC50526OWx = nq6.A0E;
        if (interfaceC50526OWx != null) {
            interfaceC50526OWx.CRH();
        }
    }
}
