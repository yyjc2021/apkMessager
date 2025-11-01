package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BdN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24288BdN extends C1H4 {
    public FbUserSession A00;
    public BQQ A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA09 = AbstractC22354AkF.A09();
        C273418w c273418wA00 = C273318u.A00(82316);
        C273418w c273418wA002 = C273518x.A00(82308);
        C36571hz c36571hzA0W = AbstractC22356AkH.A0W(fbUserSession);
        BQQ bqq = this.A01;
        ImmutableList immutableList = bqq.A04;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(UserKey.A00((Long) it.next()));
        }
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        int i = bqq.A02;
        int i2 = bqq.A01;
        String strA0r = AbstractC22360AkL.A0r(contextA00.getResources(), i2, R.plurals._name_removed__res_0x7f12010d);
        C24750yX.A0C(strA0r);
        String strA0r2 = AbstractC22360AkL.A0r(contextA00.getResources(), i, R.plurals._name_removed__res_0x7f12010e);
        C24750yX.A0C(strA0r2);
        if (i > 0) {
            if (i2 <= 0) {
                strA0r = strA0r2;
            } else {
                strA0r = AbstractC165617oR.A0t(contextA00.getResources(), strA0r2, strA0r, 2132034205);
                C24750yX.A0C(strA0r);
            }
        }
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A02;
        c1083656wA0c.A05(migColorScheme);
        String str = bqq.A05;
        Uri uriA04 = null;
        if (str != null) {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        c1083656wA0c.A08 = c36571hzA0W.A0F(uriA04, ImmutableList.copyOf((Collection) arrayListA1R));
        c1083656wA0c.A08(bqq.A07);
        c1083656wA0c.A02 = AbstractC22743Aqr.A01(strA0r, 2);
        String str2 = bqq.A06;
        C24750yX.A0G(str2, 1);
        C24750yX.A0G(migColorScheme, 2);
        C109565Bz c109565Bz = new C109565Bz();
        c109565Bz.A01 = str2;
        c109565Bz.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22355AkG.A1S(c1083656wA0c, c109565Bz);
        return AbstractC22360AkL.A0Y(c58hA05, new DRM(1, fbUserSession, c273418wA002, c273418wA00, c273418wA09, c479229a, this), c1083656wA0c);
    }
}
