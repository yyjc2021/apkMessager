package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.ApB */
/* loaded from: classes6.dex */
public final class C22649ApB extends C1H4 {
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final AbstractC89334Eq A04;
    public final FbUserSession A05;
    public final C52082Sn A06;
    public final InterfaceC44603KzN A07;
    public final C44811xz A08;
    public final C22648ApA A09;
    public final EDW A0A;
    public final C22487AmR A0B;
    public final EAE A0C;
    public final MigColorScheme A0D;
    public final Map A0E;

    public C22649ApB(AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, C52082Sn c52082Sn, InterfaceC44603KzN interfaceC44603KzN, C44811xz c44811xz, C22648ApA c22648ApA, EDW edw, C22487AmR c22487AmR, EAE eae, MigColorScheme migColorScheme, Map map, int i, int i2, int i3) {
        AbstractC22363AkO.A1U(migColorScheme, edw, c22487AmR, c44811xz);
        AbstractC165617oR.A1W(map, 11, eae);
        AbstractC22360AkL.A1R(c22648ApA, fbUserSession);
        this.A0D = migColorScheme;
        this.A0A = edw;
        this.A0B = c22487AmR;
        this.A08 = c44811xz;
        this.A06 = c52082Sn;
        this.A07 = interfaceC44603KzN;
        this.A04 = abstractC89334Eq;
        this.A03 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A0E = map;
        this.A0C = eae;
        this.A09 = c22648ApA;
        this.A05 = fbUserSession;
        this.A00 = 65.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strValueOf;
        Integer num;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0N);
        c2SdA05.A2Y(this.A07);
        AbstractC22352AkD.A1I(c41681s6A0N);
        C22650ApC c22650ApC = new C22650ApC();
        MigColorScheme migColorScheme = this.A0D;
        c22650ApC.A09 = migColorScheme;
        EDW edw = this.A0A;
        c22650ApC.A06 = edw;
        C22487AmR c22487AmR = this.A0B;
        c22650ApC.A07 = c22487AmR;
        c22650ApC.A04 = this.A08;
        c22650ApC.A02 = this.A02;
        c22650ApC.A01 = this.A01;
        c22650ApC.A0A = this.A0E;
        c22650ApC.A08 = this.A0C;
        c22650ApC.A05 = this.A09;
        c22650ApC.A03 = this.A05;
        c22650ApC.A00 = this.A00;
        c2SdA05.A2W(c22650ApC);
        int iAWt = migColorScheme.AWt();
        C2SV c2sv = c2SdA05.A01;
        c2sv.A05 = iAWt;
        c2sv.A0P = Integer.valueOf(migColorScheme.AeB());
        c2SdA05.A2X(this.A06);
        c2SdA05.A2R(this.A04);
        EDW edw2 = EDW.A02;
        boolean zA1W = C18O.A1W(edw, edw2);
        int i = 16 - this.A03;
        c2SdA05.A2a(edw != edw2);
        int i2 = zA1W ? i : 0;
        C41731sB c41731sB = ((AbstractC88894Cm) c2SdA05).A02;
        c2sv.A02 = c41731sB.A01(i2);
        c2sv.A06 = c41731sB.A01(zA1W ? i : 0);
        int iOrdinal = edw.ordinal();
        if (iOrdinal != 1) {
            num = iOrdinal != 2 ? C0RG.A00 : C0RG.A01;
        } else {
            ImmutableList immutableList = c22487AmR.A02;
            if (immutableList.size() != 1 || !((MontageBucketPreview) immutableList.get(0)).A0D) {
                strValueOf = String.valueOf(immutableList.size());
                c2SdA05.A29(strValueOf);
                return c2SdA05.A2N();
            }
            num = C0RG.A0C;
        }
        switch (num.intValue()) {
            case 0:
                strValueOf = "FEED_LOADING";
                break;
            case 1:
                strValueOf = "FEED_LOADED_NO_INVENTORY";
                break;
            default:
                strValueOf = "FEED_LOADED_WITH_SELF_STORY";
                break;
        }
        c2SdA05.A29(strValueOf);
        return c2SdA05.A2N();
    }
}
