package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestAction;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestBackgroundMedia;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestFacepileItem;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.BlJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24780BlJ extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public MetaAiDigestItem A02;
    public MigColorScheme A03;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;
    public Function1 A07;
    public Function1 A08;
    public Function2 A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24880Bmv c24880Bmv;
        C1GB c1gbA0b;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), C0RG.A04, C29962E3d.A00(this, 27), 2);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia = this.A02.A01;
        if (metaAiDigestBackgroundMedia != null) {
            c24880Bmv = new C24880Bmv();
            c24880Bmv.A00 = metaAiDigestBackgroundMedia;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24880Bmv = null;
        }
        c2h4A0V.A00(c24880Bmv);
        MigColorScheme migColorScheme = this.A03;
        C45761zk c45761zk = this.A01;
        Function0 function0 = this.A04;
        Function1 function1 = this.A06;
        Function1 function12 = this.A07;
        long j = C25033BpO.A06;
        C24750yX.A0G(migColorScheme, 1);
        AbstractC22363AkO.A0u(2, c45761zk, function0, function1, function12);
        C25033BpO c25033BpO = new C25033BpO();
        c25033BpO.A01 = migColorScheme;
        c25033BpO.A00 = c45761zk;
        c25033BpO.A05 = true;
        c25033BpO.A02 = function0;
        c25033BpO.A03 = function1;
        c25033BpO.A04 = function12;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c25033BpO, c2h4A0V);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia2 = this.A02.A01;
        if (metaAiDigestBackgroundMedia2 != null) {
            C24876Bmr c24876Bmr = new C24876Bmr();
            c24876Bmr.A00 = metaAiDigestBackgroundMedia2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24876Bmr);
        }
        Integer num2 = C0RG.A0C;
        C29X c29xA0J = AbstractC22362AkN.A0J(C61672qw.A00(null, num2, 0.0f, 1), 30.0d, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        List list = this.A02.A07;
        if (list.isEmpty()) {
            c1gbA0b = AbstractC22352AkD.A0P();
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(C18N.A0a(((MetaAiDigestFacepileItem) it.next()).A01));
            }
            C56812gb c56812gb = new C56812gb(null, arrayListA1R);
            float f = list.size() > 1 ? 24.0f : 40.0f;
            long jA06 = AbstractC165617oR.A06();
            C29X c29xA0Y = AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(zA1b ? 1 : 0, jA06), zA1b ? 1 : 0, jA06);
            C41681s6 c41681s63 = c2h4A0V3.A00;
            c1gbA0b = AbstractC22354AkF.A0b(new C56822gc(this.A00, null, this.A03, c56812gb, Float.valueOf(f), null, null, null, 3, zA1b ? 1 : 0, zA1b, zA1b), c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA0Y);
        }
        c2h4A0V3.A00(c1gbA0b);
        MetaAiDigestItem metaAiDigestItem = this.A02;
        String str = metaAiDigestItem.A05;
        MigColorScheme migColorScheme2 = this.A03;
        C24750yX.A0G(str, 1);
        C24750yX.A0G(migColorScheme2, 2);
        long jA062 = AbstractC165617oR.A06();
        Integer num3 = C0RG.A0G;
        C29X c29xA00 = C61682qx.A00(null, num3, zA1b ? 1 : 0, jA062);
        Integer num4 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA00, num4, zA1b ? 1 : 0, jA062);
        C29W c29w = C29W.A02;
        C29T c29t = C29T.A07;
        C29V c29v = C29V.A0A;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, str, null, null, 1.0f, Float.MAX_VALUE, 2, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        String str2 = metaAiDigestItem.A04;
        C24750yX.A0G(str2, 1);
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(AbstractC165637oT.A0O(null, num3, 24.0d, zA1b ? 1 : 0), num4, zA1b ? 1 : 0, jA062), c29w, enumC49722Gy, C29V.A0D, null, C29T.A02, migColorScheme2, null, str2, null, null, 1.0f, Float.MAX_VALUE, 4, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(null, num3, zA1b ? 1 : 0, jA062), num4, zA1b ? 1 : 0, Double.doubleToRawLongBits(28.0d));
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        MetaAiDigestItem metaAiDigestItem2 = this.A02;
        Integer num5 = metaAiDigestItem2.A02;
        MetaAiDigestAction metaAiDigestAction = metaAiDigestItem2.A00;
        MigColorScheme migColorScheme3 = this.A03;
        C24750yX.A0G(num5, 1);
        int iA0A = AbstractC165627oS.A0A(metaAiDigestAction, migColorScheme3, 2);
        C24174BbX c24174BbX = new C24174BbX();
        c24174BbX.A02 = num5;
        c24174BbX.A00 = metaAiDigestAction;
        c24174BbX.A01 = migColorScheme3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1B(c24174BbX, c41681s64, c2h4A0V4, c2h4A0V3, c29xA003);
        C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, num3, zA1b ? 1 : 0, jA062), AbstractC165607oQ.A0s(num4, zA1b ? 1 : 0, jA062), num, 100.0f, zA1b ? 1 : 0);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        MigColorScheme migColorScheme4 = this.A03;
        MetaAiDigestItem metaAiDigestItem3 = this.A02;
        List list2 = metaAiDigestItem3.A09;
        String str3 = metaAiDigestItem3.A03;
        Function2 function2 = this.A09;
        String str4 = metaAiDigestItem3.A05;
        String str5 = metaAiDigestItem3.A04;
        Integer num6 = metaAiDigestItem3.A02;
        Integer num7 = C0RG.A0N;
        boolean zA1W = C18O.A1W(num6, num7);
        MetaAiDigestBackgroundMedia metaAiDigestBackgroundMedia3 = metaAiDigestItem3.A01;
        String str6 = metaAiDigestBackgroundMedia3 != null ? metaAiDigestBackgroundMedia3.A00 : null;
        Function1 function13 = this.A05;
        long j2 = C25089BqI.A09;
        C24750yX.A0G(migColorScheme4, 1);
        C24750yX.A0G(list2, 2);
        C24750yX.A0G(str3, iA0A);
        C18O.A1N(str4, 4, str5);
        AbstractC165637oT.A1O(function2, function13);
        C25089BqI c25089BqI = new C25089BqI();
        c25089BqI.A00 = migColorScheme4;
        c25089BqI.A05 = list2;
        c25089BqI.A02 = str3;
        c25089BqI.A04 = str4;
        c25089BqI.A03 = str5;
        c25089BqI.A01 = str6;
        c25089BqI.A08 = zA1W;
        c25089BqI.A07 = function2;
        c25089BqI.A06 = function13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22358AkJ.A1C(c25089BqI, c41681s64, c2h4A0V5, c2h4A0V3, c29xA0M);
        c2h4A0V2.A00(C2H5.A0B(c41681s62, c2h4A0V3, c29xA0J));
        c2h4A0V.A00(C2H5.A0U(c41681s6A0M, c2h4A0V2));
        if (this.A02.A02 != num7) {
            AbstractC22355AkG.A1K(c41681s6A0M, c2h4A0V, AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, Double.doubleToRawLongBits(68.0d)), num2, 0.0f, 1));
        }
        return C2H5.A0O(c41681s6, c2h4A0V, c29xA01, enumC49622Gn);
    }
}
