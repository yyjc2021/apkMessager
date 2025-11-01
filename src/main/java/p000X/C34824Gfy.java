package p000X;

import android.content.Context;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Gfy */
/* loaded from: classes7.dex */
public final class C34824Gfy implements C4G0 {
    public Context A00;
    public C5RA A01;
    public C34923Ghc A02;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if (!"csh_links_preview".equals(str)) {
            throw AbstractC10760Rg.A04(AbstractC44809L6o.A00(161), str);
        }
        return OperationResult.A05(this.A01.A00(this.A02, null, c1nl.A00.getParcelable("linksPreviewParams")));
    }
}
