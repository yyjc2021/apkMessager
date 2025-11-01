package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bgf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24492Bgf extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public List A02;
    public Function1 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29290DqF.A00);
        List<BR7> list = this.A02;
        if (list.isEmpty()) {
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022086);
            C29T c29t = C29T.A08;
            C29V c29v = C29V.A09;
            MigColorScheme migColorScheme = this.A01;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
            return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A04, migColorScheme, null, AbstractC480029j.A08(c2h4A0V, 2132022085), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false), c41681s6, c2h4A0V, c29xA0d);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = D9Y.A01;
        LightColorScheme.A00();
        MigColorScheme migColorScheme2 = this.A01;
        C24750yX.A0G(migColorScheme2, 0);
        String strA082 = AbstractC480029j.A08(c479229a, this.A04 ? 2132023416 : 2132032772);
        int iA01 = AbstractC22353AkE.A01();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        arrayListA0t.add(D9Y.A02(migColorScheme2, strA082, enumC45451zD.A00(), iA01, enumC45451zD.A00()));
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (BR7 br7 : list) {
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            String str = br7.A02;
            c1083656wA0c.A08(str);
            c1083656wA0c.A00 = br7.A00;
            c1083656wA0c.A05(migColorScheme2);
            DRR.A00(c1083656wA0c, br7, this, 11);
            c1083656wA0c.A0A = str;
            c1083656wA0c.A03 = AbstractC157497a8.A01(C0C4.A04(br7.A01), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, migColorScheme2, "", 4);
            arrayListA1R.add(AbstractC22353AkE.A0W(c1083656wA0c));
        }
        arrayListA0t.addAll(arrayListA1R);
        C41681s6 c41681s62 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        C29Y c29y2 = C29X.A02;
        AbstractC22360AkL.A1D(c2SdA05, null, C0RG.A00, new C29706Dwz(29, c2jgA00, c479229a));
        c2SdA05.A2a(true);
        AbstractC22352AkD.A1I(c41681s62);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = this.A00;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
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
        c2SdA05.A27("AppsPickerComponent_View_Tag");
        return c2SdA05.A2N();
    }
}
