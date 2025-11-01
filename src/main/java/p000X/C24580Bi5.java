package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bi5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24580Bi5 extends C1H4 {
    public FbUserSession A00;
    public BQM A01;
    public MigColorScheme A02;
    public CQB A03;
    public List A04;
    public Function2 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29226DpD.A00, AbstractC22352AkD.A1b(c479229a));
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29227DpE.A00, new Object[0]);
        MigColorScheme migColorScheme = this.A02;
        int iB7P = migColorScheme.B7P();
        Drawable drawableA0A = c45761zk.A0A(EnumC34131dQ.A5m, iB7P);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvY.A00(c41681s6, migColorScheme);
        List list = this.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CMH cmh = ((BQM) it.next()).A00;
            if (cmh != null) {
                arrayListA0t.add(cmh);
            }
        }
        for (Object obj : AbstractC12100Xa.A0i(arrayListA0t)) {
            ArrayList<BQM> arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if (((BQM) obj2).A00 == obj) {
                    arrayListA0t2.add(obj2);
                }
            }
            boolean z = true;
            for (BQM bqm : arrayListA0t2) {
                BQM bqm2 = this.A01;
                boolean zAreEqual = C24750yX.areEqual(bqm2 != null ? bqm2.A02 : null, bqm.A02);
                String str = "";
                if (z) {
                    String str2 = bqm.A01;
                    if (str2 == null) {
                        str2 = "";
                    }
                    dbbA00.A0M(str2);
                    z = false;
                }
                CJ8 cj8 = CJ8.REGULAR;
                Integer num = C0RG.A00;
                String str3 = bqm.A03;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = bqm.A06;
                if (str4 != null) {
                    str = str4;
                }
                C24750yX.A0F(drawableA0A);
                dbbA00.A0F(new C27378Ctr(C158027b5.A00(drawableA0A, "", iB7P, 0), null, new C22959AuW(8, c479229a, bqm, this), AbstractC26530CfE.A00(migColorScheme, "", zAreEqual), cj8, str3, str, num, "android.widget.Button", null, 0L, true, false, false));
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22363AkO.A0Q(null, C0RG.A00, 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        CQB cqb = this.A03;
        long j = C25264BtK.A01;
        C24750yX.A0G(cqb, 1);
        C25264BtK c25264BtK = new C25264BtK();
        c25264BtK.A00 = cqb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25264BtK);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0Q, dbbA00);
    }
}
