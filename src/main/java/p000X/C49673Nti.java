package p000X;

import com.facebook.pando.IPandoGraphQLService;

/* renamed from: X.Nti, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49673Nti implements IPandoGraphQLService.Token {
    public IPandoGraphQLService.Token A00;
    public InterfaceC50510OWb strongCallbacks;

    @Override // p000X.InterfaceC44248KtU
    public void cancel() {
        IPandoGraphQLService.Token token = this.A00;
        if (token != null) {
            token.cancel();
        }
    }
}
