package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Grn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35423Grn implements InterfaceC36306HNh {
    public Context A00;
    public FbUserSession A01;
    public G8U A02;
    public C41321rL A03;

    @Override // p000X.InterfaceC36306HNh
    public void CSO(int i) throws Resources.NotFoundException {
        ImmutableList.Builder builder = ImmutableList.builder();
        C41321rL c41321rL = this.A03;
        FbUserSession fbUserSession = this.A01;
        boolean zA0D = c41321rL.A0D(fbUserSession);
        C34421dv c34421dv = C34323GIe.A03;
        Context context = this.A00;
        builder.addAll(zA0D ? AbstractC34392GLp.A02(context, C18N.A08(C1CO.A05(fbUserSession), 72625079476881145L)) : AbstractC34392GLp.A01(context));
        G8U g8u = this.A02;
        C31770EsN c31770EsN = g8u.A00.A0P;
        if (c31770EsN != null) {
            c31770EsN.A01();
            c31770EsN.A00 = 0;
            c31770EsN.A01 = "";
        }
        g8u.A00(C1C4.A01(builder), -1);
    }
}
