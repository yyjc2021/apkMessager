package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.orca.R;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38456IMb extends C1H4 {
    public ContactEntryModel A00;
    public NG9 A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String string;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA0P = c41681s6A0N.A0P(R.string._name_removed__res_0x7f1400fa);
        NG9 ng9 = this.A01;
        JV7 jv7 = ng9.A0G;
        int iA02 = C41601rw.A02.A02(jv7.A00);
        Context context = jv7.A00;
        C41966Jsb c41966Jsb = C41922Jrn.A05;
        Typeface typefaceA01 = C41966Jsb.A01(context, c41966Jsb, c41681s6A0N);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s6A0N, strA0P, 0, iA02);
        C41731sB c41731sB = c41681s6A0N.A0E;
        C24750yX.A0C(c41731sB);
        AbstractC165627oS.A1M(c2imA0Y, c41731sB, 0, Float.floatToRawIntBits(15.0f) | 9221683186994511872L);
        AbstractC165647oU.A0t(typefaceA01, c2imA0Y, c41731sB, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC36436HSr.A0C(c2imA0Y, c41731sB, jA04), true, false);
        arrayListA0t.add(AbstractC165607oQ.A0i(null, c2imA0Y));
        if (this.A04) {
            ContactEntryModel contactEntryModel = this.A00;
            C24750yX.A0G(contactEntryModel, 1);
            string = "";
            if (C100314mH.A07(contactEntryModel)) {
                ContactValuesModel contactValuesModel = contactEntryModel.A00;
                String str = contactValuesModel.A07;
                if (str == null) {
                    str = "";
                }
                String str2 = contactValuesModel.A08;
                string = ng9.A00.getString(R.string._name_removed__res_0x7f1400fe, AbstractC93744aC.A0r(AbstractC10760Rg.A0b(str, str2 != null ? str2 : "", ' ')), contactValuesModel.A04, contactValuesModel.A03, contactValuesModel.A0D);
                C24750yX.A0C(string);
            }
            int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
            long jA042 = AbstractC22363AkO.A04(13.0f);
            Typeface typefaceA00 = C41966Jsb.A00(jv7.A00, c41966Jsb, c41681s6A0N);
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s6A0N, string, 0, iA00);
            AbstractC165627oS.A1M(c2imA0Y2, c41731sB, 0, jA042);
            AbstractC165647oU.A0t(typefaceA00, c2imA0Y2, c41731sB, jA04);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A16(c2imA0Y2, 1, false);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC36436HSr.A0C(c2imA0Y2, c41731sB, jA04), true, false);
            arrayListA0t.add(AbstractC165607oQ.A0i(null, c2imA0Y2));
        }
        C26T c26t = new C26T(null, null, null, null, null, arrayListA0t, false);
        boolean z = this.A03;
        Function0 function0 = this.A02;
        C50367OOd c50367OOd = new C50367OOd(c26t, 42);
        C24750yX.A0G(function0, 3);
        IMA ima = new IMA();
        ima.A00 = ng9;
        ima.A03 = z;
        ima.A02 = function0;
        ima.A01 = c50367OOd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ima;
    }
}
