package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24776BlF extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public C2JG A02;
    public C2JG A03;
    public MigColorScheme A04;
    public BSc A05;
    public EBA A06;
    public List A07;
    public Function0 A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float fA01 = C0CS.A01(contextA00, C18O.A08(contextA00).heightPixels) * 0.33f;
        C209289xI c209289xI = (C209289xI) AbstractC272018e.A05(69522);
        FbUserSession fbUserSession = this.A00;
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555963946L);
        C81443qI c81443qI = (C81443qI) AbstractC29061Hl.A06(fbUserSession, 83213);
        if (zA1X) {
            C2JG c2jg = this.A03;
            if (AbstractC22358AkJ.A02(c2jg) > 0.0f && AbstractC165627oS.A1Y(this.A02)) {
                fA01 = AbstractC22358AkJ.A02(c2jg);
            }
        }
        C24066BZn c24066BZnA05 = C25481BxJ.A05(c41681s6);
        c24066BZnA05.A2O(fbUserSession);
        c24066BZnA05.A2Q(this.A04);
        c24066BZnA05.A0a(fA01);
        c24066BZnA05.A0E();
        C25481BxJ c25481BxJ = c24066BZnA05.A01;
        c25481BxJ.A0H = true;
        c25481BxJ.A02 = AbstractC165627oS.A0U(this.A01);
        boolean zA1Y = AbstractC165627oS.A1Y(this.A02);
        C25481BxJ c25481BxJ2 = c24066BZnA05.A01;
        c25481BxJ2.A0G = zA1Y;
        c25481BxJ2.A0F = zA1X;
        String strA08 = AbstractC480029j.A08(c479229a, 2132026161);
        C25481BxJ c25481BxJ3 = c24066BZnA05.A01;
        c25481BxJ3.A0B = strA08;
        c25481BxJ3.A07 = new DQ9(c81443qI, this);
        c24066BZnA05.A2R(c209289xI.A00(fbUserSession, C18N.A0c()));
        c24066BZnA05.A2P(new DMA(this, 4));
        c24066BZnA05.A01.A0E = true;
        C25481BxJ c25481BxJA06 = C24066BZn.A06(c24066BZnA05);
        C24750yX.A0C(c25481BxJA06);
        return c25481BxJA06;
    }
}
