package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bjx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24696Bjx extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public InterfaceC30150EAk A03;
    public MigColorScheme A04;
    public List A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0S;
        C1GB c1gbA0P;
        C24750yX.A0G(c479229a, 0);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, new C22446Alm(this, 27));
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(AbstractC165637oT.A0P(c29xA0d, num2, 0), C0RG.A01, false, 2), num2, C22540AnK.A01(this, 38));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C113425Ts c113425TsA05 = C113415Tr.A05(c41681s62);
        c113425TsA05.A2R(this.A04);
        c113425TsA05.A2S(AbstractC480029j.A08(c2h4A0V, 2132022421));
        if (this.A00 > 3) {
            c113425TsA05.A01.A08 = true;
            c113425TsA05.A2P(2132032740);
            c113425TsA05.A01.A01 = DFH.A01(this, 124);
        }
        C113415Tr c113415TrA2N = c113425TsA05.A2N();
        C24750yX.A0C(c113415TrA2N);
        c2h4A0V.A00(c113415TrA2N);
        if (this.A02.A15()) {
            c2h4A0V.A00(new C24915BnU(this.A04, C22605AoO.A01(this, 20), true));
        }
        int i = this.A00;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (i > 0) {
            C2H4 c2h4 = new C2H4(c41681s62, arrayListA0t);
            int i2 = 0;
            for (Object obj : AbstractC12100Xa.A0p(this.A05, 3)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                MigColorScheme migColorScheme = this.A04;
                c2h4.A00(new C25070Bpz(fbUserSession, null, C61692qy.A01(null, C0RG.A0D, "view-album-button", 2), (SharedAlbumViewState) obj, migColorScheme, function2A02, i2, true));
                i2 = i3;
            }
            c26tA0S = C2H5.A0F(c41681s62, c2h4, c29xA0O);
        } else {
            C2H4 c2h42 = new C2H4(c41681s62, arrayListA0t);
            MigColorScheme migColorScheme2 = this.A04;
            C29X c29xA01 = C61692qy.A01(null, C0RG.A0D, "empty-row-button", 2);
            C22605AoO c22605AoOA01 = C22605AoO.A01(this, 19);
            C24750yX.A0G(fbUserSession, 1);
            C24750yX.A0G(migColorScheme2, 2);
            C24549Bha c24549Bha = new C24549Bha();
            c24549Bha.A00 = fbUserSession;
            c24549Bha.A02 = migColorScheme2;
            c24549Bha.A01 = c29xA01;
            c24549Bha.A03 = c22605AoOA01;
            c24549Bha.A04 = true;
            c26tA0S = AbstractC22358AkJ.A0S(c24549Bha, c41681s62, c2h42, c29xA0O);
        }
        c2h4A0V.A00(c26tA0S);
        if (this.A06) {
            C113425Ts c113425TsA052 = C113415Tr.A05(c41681s62);
            c113425TsA052.A2R(this.A04);
            c113425TsA052.A2S(AbstractC480029j.A08(c2h4A0V, 2132034154));
            c1gbA0P = c113425TsA052.A2N();
            C24750yX.A0C(c1gbA0P);
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        return AbstractC165607oQ.A0Y(c1gbA0P, c41681s6, c2h4A0V, c29xA0Y);
    }
}
