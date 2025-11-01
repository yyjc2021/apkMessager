package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.28z */
/* loaded from: classes2.dex */
public final class C479128z extends C1H4 {
    public static final int A04 = EnumC45451zD.A05.A00();
    public FbUserSession A00;
    public C29X A01;
    public MigColorScheme A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C57162hE c57162hE;
        C26T c26tA0F;
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A03;
        MigColorScheme migColorScheme = this.A02;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            AnonymousClass203 anonymousClass203 = (AnonymousClass203) c4ggA0e.next();
            if (!anonymousClass203.A09) {
                C45901zy c45901zy = anonymousClass203.A02;
                if (c45901zy != null) {
                    Drawable drawableA00 = C2G7.A00(AbstractC480329m.A00(c2h4A00), c45901zy, anonymousClass203.A04, migColorScheme);
                    c57162hE = anonymousClass203.A01;
                    C29Y c29y = C29X.A02;
                    C29X c29xA01 = C61692qy.A01(null, C0RG.A0N, anonymousClass203.A07, 0);
                    Integer num = C0RG.A01;
                    C29X c29xA00 = AbstractC120875mq.A00(C1GB.A02(C1GB.A02(C61692qy.A01(C61692qy.A01(C61692qy.A01(C61692qy.A01(c29xA01, num, "android.widget.Button", 0), C0RG.A1G, new C22667ApT(5, c2h4A00, this, anonymousClass203), 2), C0RG.A03, new C22667ApT(6, c2h4A00, this, anonymousClass203), 2), C0RG.A08, AbstractC10760Rg.A0Z("navbutton_", anonymousClass203.A08), 2), C0RG.A00, new C22667ApT(7, c2h4A00, this, anonymousClass203)), num, new C22667ApT(8, c2h4A00, this, anonymousClass203)), 1.0f);
                    C41681s6 c41681s62 = c2h4A00.A00;
                    C2H4 c2h4A002 = C1GB.A00(c41681s62);
                    C41681s6 c41681s63 = c2h4A002.A00;
                    C2GB c2gb = new C2GB(c41681s63, new C2G9());
                    c2gb.A2R(fbUserSession);
                    c2gb.A2S(1019025348);
                    c2gb.A0p(32.0f);
                    c2gb.A0a(32.0f);
                    c2gb.A01.A00 = migColorScheme.B7P();
                    c2gb.A2P(0);
                    c2gb.A2Q(migColorScheme.BCk());
                    c2gb.A0R();
                    c2gb.A2I(false);
                    c2h4A002.A00(c2gb.A2N());
                    C2GG c2ggA05 = C2GF.A05(c41681s63);
                    c2ggA05.A2T(drawableA00);
                    U9Q u9q = anonymousClass203.A03;
                    c2ggA05.A2P(u9q != null ? migColorScheme.CsG(u9q) : migColorScheme.B7P());
                    c2ggA05.A2U(ImageView.ScaleType.CENTER_INSIDE);
                    c2ggA05.A0p(32.0f);
                    c2ggA05.A0a(32.0f);
                    c2ggA05.A0D();
                    c2h4A002.A00(c2ggA05.A00);
                    c26tA0F = C2H5.A0F(c41681s62, c2h4A002, c29xA00);
                } else {
                    C1GB c1gb = anonymousClass203.A00;
                    if (c1gb != null) {
                        c57162hE = anonymousClass203.A01;
                        C29Y c29y2 = C29X.A02;
                        C29X c29xA012 = C61692qy.A01(null, C0RG.A0N, anonymousClass203.A07, 0);
                        Integer num2 = C0RG.A01;
                        C29X c29xA002 = AbstractC120875mq.A00(C1GB.A02(C1GB.A02(C61692qy.A01(C61692qy.A01(C61692qy.A01(C61692qy.A01(c29xA012, num2, "android.widget.Button", 0), C0RG.A1G, new C22667ApT(1, c2h4A00, this, anonymousClass203), 2), C0RG.A03, new C22667ApT(2, c2h4A00, this, anonymousClass203), 2), C0RG.A08, AbstractC10760Rg.A0Z("navbutton_", anonymousClass203.A08), 2), C0RG.A00, new C22667ApT(3, c2h4A00, this, anonymousClass203)), num2, new C22667ApT(4, c2h4A00, this, anonymousClass203)), 1.0f);
                        C41681s6 c41681s64 = c2h4A00.A00;
                        C2H4 c2h4A003 = C1GB.A00(c41681s64);
                        c2h4A003.A00(c1gb);
                        c26tA0F = C2H5.A0F(c41681s64, c2h4A003, c29xA002);
                    }
                }
                if (c57162hE != null) {
                    AbstractC138016dJ.A00(c26tA0F, c57162hE);
                }
                builder.add((Object) c26tA0F);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C2GK c2gkA05 = C2GI.A05(c2h4A00.A00);
        c2gkA05.A0L();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        float f = A04;
        c2gkA05.A1t(anonymousClass277, f);
        c2gkA05.A2Q(immutableListA01);
        c2gkA05.A2O(f);
        c2gkA05.A0D();
        C2GI c2gi = c2gkA05.A01;
        C24750yX.A0C(c2gi);
        c2h4A00.A00(c2gi);
        return C2H5.A0F(c41681s6, c2h4A00, c29x);
    }
}
