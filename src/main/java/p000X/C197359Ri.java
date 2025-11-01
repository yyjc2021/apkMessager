package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Ri */
/* loaded from: classes5.dex */
public final class C197359Ri extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C8IE A07;
    public E7W A08;
    public C208719vt A09;
    public InterfaceC22214Ahr A0A;
    public AbstractC201719hh A0B;
    public InterfaceC21967AdQ A0C;
    public AtomicBoolean A0D;

    public static final void A00(FbUserSession fbUserSession, C197359Ri c197359Ri) {
        C208189uV c208189uV;
        ImmutableList immutableListBuild;
        Context context = c197359Ri.A00;
        C8QA c8qa = (C8QA) AbstractC29061Hl.A04(context, fbUserSession, 67469);
        C8II c8ii = (C8II) AbstractC29061Hl.A04(context, fbUserSession, 65974);
        C8IH c8ih = (C8IH) AbstractC29061Hl.A04(context, fbUserSession, 66482);
        if (C8r3.A0T(c197359Ri)) {
            C21225ADg c21225ADg = (C21225ADg) C8r3.A0O(c197359Ri);
            c208189uV = new C208189uV();
            C2N6.A06(c21225ADg);
            c208189uV.A03 = c21225ADg.A03;
            c208189uV.A05 = c21225ADg.A05;
            c208189uV.A02 = c21225ADg.A02;
            c208189uV.A07 = c21225ADg.A07;
            c208189uV.A08 = c21225ADg.A08;
            c208189uV.A09 = c21225ADg.A0A;
            c208189uV.A0A = c21225ADg.A0B;
            c208189uV.A0B = c21225ADg.A0C;
            c208189uV.A00 = c21225ADg.A00;
            c208189uV.A01 = c21225ADg.A01;
            c208189uV.A06 = c21225ADg.A06;
            c208189uV.A04 = c21225ADg.A04;
        } else {
            c208189uV = new C208189uV();
        }
        c208189uV.A0B = c8ii.A0A;
        c208189uV.A04 = c8ii.A01();
        c208189uV.A01 = c8ii.A01;
        c208189uV.A00 = c8ii.A00;
        c208189uV.A03 = c8ii.A03;
        List<C8MC> list = c8ii.A09;
        if (list == null) {
            immutableListBuild = null;
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (C8MC c8mc : list) {
                String str = c8mc.A03.A03;
                C24750yX.A0C(str);
                String str2 = c8mc.A07;
                if (str2 == null && (str2 = c8mc.A09) == null) {
                    str2 = c8mc.A08;
                }
                CSk cSk = new CSk();
                cSk.A00 = str;
                cSk.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) cSk);
            }
            immutableListBuild = builder.build();
        }
        c208189uV.A08 = immutableListBuild;
        c208189uV.A05 = (c8ii.A06.size() < c8ii.A01 || c8qa.A01 != null) ? C0RG.A0C : c8qa.A07 ? C0RG.A01 : C0RG.A00;
        c208189uV.A02 = c8ii.A02;
        c208189uV.A06 = c8ii.A07;
        c208189uV.A07 = c8ii.A08;
        c208189uV.A09 = c8ih.A02();
        c208189uV.A0A = c8ih.A01();
        boolean z = c8ii.A06.size() > 1;
        C21225ADg c21225ADg2 = new C21225ADg();
        c21225ADg2.A03 = c208189uV.A03;
        c21225ADg2.A05 = c208189uV.A05;
        c21225ADg2.A02 = c208189uV.A02;
        c21225ADg2.A07 = c208189uV.A07;
        c21225ADg2.A09 = z;
        c21225ADg2.A08 = c208189uV.A08;
        c21225ADg2.A0A = c208189uV.A09;
        c21225ADg2.A0B = c208189uV.A0A;
        c21225ADg2.A0C = c208189uV.A0B;
        c21225ADg2.A00 = c208189uV.A00;
        c21225ADg2.A01 = c208189uV.A01;
        c21225ADg2.A06 = c208189uV.A06;
        c21225ADg2.A04 = c208189uV.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c197359Ri.A0a(c21225ADg2);
    }

    public void A0d(boolean z) {
        ((C8IH) AbstractC29061Hl.A04(this.A00, this.A01, 66482)).A00(z);
    }
}
