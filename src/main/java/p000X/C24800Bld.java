package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bld, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24800Bld extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public InterfaceC22548AnS A05;
    public C4H5 A06;
    public Integer A07;
    public List A08;
    public Function1 A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) AbstractC22357AkI.A0k(c479229a, this, AnonymousClass001.A1Z(this.A02), 22);
        Object objA0k = AbstractC22357AkI.A0k(c479229a, this, new Object[]{this.A07}, 21);
        int i = this.A00;
        List list = this.A08;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) obj;
            boolean z = abstractC22426AlQ instanceof C25842CGk;
            String strA08 = z ? ((C25842CGk) abstractC22426AlQ).A00.A0C : AbstractC480029j.A08(c479229a, abstractC22426AlQ.A00);
            boolean zA1P = AnonymousClass001.A1P(i, i2);
            StringBuilder sbA0n = AnonymousClass001.A0n(strA08);
            if (zA1P) {
                sbA0n.append(", ");
                sbA0n.append(AbstractC480029j.A08(c479229a, 2132033506));
            }
            String strA03 = C24750yX.A03(sbA0n);
            arrayListA1R.add(new BS2(drawable, z ? ((C25842CGk) abstractC22426AlQ).A00.A05 : null, abstractC22426AlQ.A04, COR.A08, C0RG.A0N, strA03, "", i2));
            i2 = i3;
        }
        InterfaceC22548AnS interfaceC22548AnS = this.A05;
        Function1 function1 = this.A09;
        FbUserSession fbUserSession = this.A04;
        int i4 = this.A01;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0C);
        int i5 = this.A03;
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(AbstractC165637oT.A0V(num, c28u, 1), num, objA0k, 2), new C22405Al5(this, 16), 2);
        C24750yX.A0G(fbUserSession, 1);
        C24711BkC c24711BkC = new C24711BkC();
        c24711BkC.A04 = fbUserSession;
        c24711BkC.A03 = i5;
        c24711BkC.A01 = i4;
        c24711BkC.A00 = 100.0f;
        c24711BkC.A02 = iCsH;
        c24711BkC.A06 = interfaceC22548AnS;
        c24711BkC.A05 = c29xA0W;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0G(function1, 4);
        C25092BqL c25092BqL = new C25092BqL();
        c25092BqL.A06 = arrayListA1R;
        c25092BqL.A02 = i;
        c25092BqL.A04 = interfaceC22548AnS;
        c25092BqL.A07 = function1;
        c25092BqL.A08 = true;
        c25092BqL.A03 = c24711BkC;
        c25092BqL.A01 = 48.0f;
        c25092BqL.A00 = 10.0f;
        c25092BqL.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25092BqL;
    }
}
