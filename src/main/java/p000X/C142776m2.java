package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6m2 */
/* loaded from: classes4.dex */
public final class C142776m2 {
    public InterfaceC76673fl A00;
    public final C142846m9 A01;
    public final C142786m3 A02;

    public C142776m2(C45U c45u) {
        AbstractC272018e.A0E(66026);
        this.A02 = (C142786m3) C272118f.A01(49534);
        this.A00 = c45u.BBz();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = (C142846m9) C1C7.A03(null, C1BN.A06(interfaceC90234Iy), 66705);
    }

    public FetchRecentStickersResult A00(FbUserSession fbUserSession) {
        boolean zA1S;
        ImmutableList immutableListA08;
        Object objA03 = C1C7.A03(this.A00, fbUserSession, 66663);
        C139266fc c139266fc = (C139266fc) objA03;
        synchronized (objA03) {
            zA1S = AnonymousClass001.A1S(c139266fc.A02);
        }
        if (zA1S) {
            synchronized (objA03) {
                immutableListA08 = c139266fc.A06(false, false);
            }
            AnonymousClass066.A00(immutableListA08);
        } else {
            immutableListA08 = this.A01.A08();
            c139266fc.A0D(immutableListA08);
        }
        return new FetchRecentStickersResult(immutableListA08);
    }
}
