package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24723BkO extends C1H4 {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC88804Cb A03;
    public EnumC35341fo A04;
    public MigColorScheme A05;
    public List A06;
    public Function0 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A01, 0);
        int i = 0;
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        List list = this.A06;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C31737Erc c31737Erc = (C31737Erc) obj;
            long j = c31737Erc.A05;
            FbUserSession fbUserSession = this.A02;
            MigColorScheme migColorScheme = this.A05;
            list.size();
            C22500Ame c22500Ame = new C22500Ame(i, 3, c31737Erc, this);
            C18P.A1I(fbUserSession, migColorScheme);
            C24346BeJ c24346BeJ = new C24346BeJ();
            c24346BeJ.A00 = fbUserSession;
            c24346BeJ.A02 = migColorScheme;
            c24346BeJ.A01 = c31737Erc;
            c24346BeJ.A03 = c22500Ame;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c120905mt.A02(c24346BeJ, Long.valueOf(j));
            AbstractC22352AkD.A1X(arrayListA1R);
            i = i2;
        }
        return AbstractC165617oR.A0H(new C120995n2(c4fk, null, null, null, null, c29xA0P, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), c120905mt, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6A0N, c2h4A0V);
    }
}
