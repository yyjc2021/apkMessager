package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;

/* renamed from: X.NmR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49341NmR implements InterfaceC55930Rsg {
    public final /* synthetic */ SettableFuture A00;
    public final /* synthetic */ String A01;

    public C49341NmR(SettableFuture settableFuture, String str) {
        this.A01 = str;
        this.A00 = settableFuture;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        this.A00.setException(new C52312PkR(null, null, AbstractC10760Rg.A0k("Upload of file ", this.A01, " Cancelled."), Collections.emptyMap(), 0, 0L, true, false));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        this.A00.set(c53928Qj7);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        this.A00.setException(c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public /* synthetic */ void CMr(float f) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public /* synthetic */ void onStart() {
    }
}
