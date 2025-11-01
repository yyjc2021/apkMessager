package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bgg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24493Bgg extends C1H4 {
    public FbUserSession A00;
    public BR7 A01;
    public MigColorScheme A02;
    public Function0 A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c479229a, 0);
        MigColorScheme migColorScheme = this.A02;
        C27789D4g c27789D4g = new C27789D4g();
        c27789D4g.A03 = migColorScheme;
        C27789D4g.A00(c27789D4g, c479229a, 2132017969);
        arrayListA0v.add(c27789D4g.A01());
        BR7 br7 = this.A01;
        if (br7 != null) {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            String str = br7.A02;
            c1083656wA0c.A08(str);
            c1083656wA0c.A00 = br7.A00;
            c1083656wA0c.A05(migColorScheme);
            DRR.A00(c1083656wA0c, br7, this, 12);
            c1083656wA0c.A0A = str;
            c1083656wA0c.A03 = AbstractC157497a8.A01(C0C4.A04(br7.A01), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, migColorScheme, str, 4);
            arrayListA0v.add(AbstractC22353AkE.A0W(c1083656wA0c));
        }
        C41681s6 c41681s6 = c479229a.A06;
        Context context = c41681s6.A0C;
        String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132026101);
        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
        c1083656wA0c2.A08(strA0k);
        c1083656wA0c2.A00 = strA0k.hashCode();
        c1083656wA0c2.A05(migColorScheme);
        DRS.A02(c1083656wA0c2, this, 53);
        c1083656wA0c2.A0A = strA0k;
        int iA04 = AbstractC93754aD.A0O().A04(EnumC34131dQ.A0T);
        Resources resourcesA0F = C18N.A0F(context);
        String strA03 = C24750yX.A03(AbstractC22363AkO.A0A(resourcesA0F, new Uri.Builder().scheme("android.resource"), iA04));
        c1083656wA0c2.A03 = AbstractC157497a8.A01(C0C4.A04(strA03), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, this.A02, resourcesA0F.getString(2132026101), 4);
        arrayListA0v.add(AbstractC22353AkE.A0W(c1083656wA0c2));
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        AbstractC22352AkD.A1I(c41681s6);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = this.A00;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
        if (immutableListCopyOf != null) {
            List listA0t = c22600AoJ.A01;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c22600AoJ.A01 = listA0t;
            }
            listA0t.add(immutableListCopyOf);
        }
        c2SdA05.A2W(c22600AoJ);
        c2SdA05.A0J();
        c2SdA05.A27("GroupAppsPickerComponent_View_Tag");
        return c2SdA05.A2N();
    }
}
