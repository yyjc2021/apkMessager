package p000X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NND {
    public MQP A00;
    public C46756MOk A01;
    public InterfaceC50570OZf A02;

    public static InterfaceC50814Oei A00(InterfaceC50818Oem interfaceC50818Oem, InterfaceC50814Oei interfaceC50814Oei, String str, String str2) {
        if (interfaceC50814Oei == null) {
            return null;
        }
        C4GG it = interfaceC50814Oei.BGa().iterator();
        while (it.hasNext()) {
            InterfaceC50804OeY interfaceC50804OeY = (InterfaceC50804OeY) it.next();
            if (interfaceC50804OeY.BGZ() != null && interfaceC50804OeY.BGZ().name().equals(str)) {
                C4GG it2 = interfaceC50818Oem.AXL().iterator();
                while (it2.hasNext()) {
                    InterfaceC50790OeK interfaceC50790OeKA9j = ((InterfaceC50704Ocw) it2.next()).A9j();
                    if (interfaceC50790OeKA9j.AXJ() != null && interfaceC50804OeY.AXJ() != null && interfaceC50790OeKA9j.AXJ().name().equals(interfaceC50804OeY.AXJ().name())) {
                        return A01(interfaceC50790OeKA9j, str2);
                    }
                }
            }
        }
        return null;
    }

    public static InterfaceC50814Oei A01(InterfaceC50790OeK interfaceC50790OeK, String str) {
        C4GG it = interfaceC50790OeK.BFe().iterator();
        while (it.hasNext()) {
            InterfaceC50814Oei interfaceC50814Oei = (InterfaceC50814Oei) it.next();
            if (interfaceC50814Oei.BFd() != null && interfaceC50814Oei.BFd().name().equals(str)) {
                return interfaceC50814Oei;
            }
        }
        return null;
    }

    public static MX3 A02(InterfaceC50791OeL interfaceC50791OeL) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = interfaceC50791OeL.B8R().iterator();
        while (it.hasNext()) {
            InterfaceC50805OeZ interfaceC50805OeZ = (InterfaceC50805OeZ) it.next();
            int length = interfaceC50805OeZ.getLength();
            int iB34 = interfaceC50805OeZ.B34();
            String strB44 = interfaceC50805OeZ.B44();
            MT8 mt8 = new MT8();
            mt8.A00 = length;
            mt8.A01 = iB34;
            mt8.A02 = strB44;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(mt8);
        }
        String strBIU = interfaceC50791OeL.BIU();
        C06D.A02(strBIU);
        return AbstractC47410Mhf.A00(strBIU, Collections.unmodifiableList(arrayListA0t));
    }

    public static String A03(InterfaceC50814Oei interfaceC50814Oei) {
        C4GG it = interfaceC50814Oei.BGa().iterator();
        while (it.hasNext()) {
            InterfaceC50804OeY interfaceC50804OeY = (InterfaceC50804OeY) it.next();
            if (interfaceC50804OeY.BIS() != null && !TextUtils.isEmpty(interfaceC50804OeY.BIS().BIU())) {
                return interfaceC50804OeY.BIS().BIU();
            }
        }
        return null;
    }

    public LiveData A04(C46754MOi c46754MOi, FBPayLoggerData fBPayLoggerData) {
        MQP mqp = this.A00;
        String string = c46754MOi.A00.getString("BUNDLE_KEY_PRIMARY_FLOW_TYPE");
        String string2 = c46754MOi.A00.getString("BUNDLE_KEY_PAYMENT_TYPE");
        C46961MYg c46961MYg = new C46961MYg();
        c46961MYg.A00 = string;
        c46961MYg.A01 = string2;
        Map map = mqp.A01;
        C45037LLf c45037LLf = (C45037LLf) map.get(c46961MYg);
        if (c45037LLf == null) {
            c45037LLf = new C45037LLf(mqp, string, string2);
            map.put(c46961MYg, c45037LLf);
        }
        MXW mxw = c45037LLf.A03.A00;
        String str = c45037LLf.A02;
        boolean zA0V = C24750yX.A0V(str, fBPayLoggerData);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(mxw.A01);
        Map map2 = mxw.A03;
        C48330MzP c48330MzP = (C48330MzP) map2.get(str);
        if (c48330MzP == null) {
            Context context = mxw.A00;
            InterfaceC50570OZf interfaceC50570OZf = mxw.A02;
            C24750yX.A0H(context, zA0V ? 1 : 0, interfaceC50570OZf);
            c48330MzP = new C48330MzP();
            c48330MzP.A00 = context;
            c48330MzP.A01 = interfaceC50570OZf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map2.put(str, c48330MzP);
        }
        c48330MzP.A00(null, fbUserSessionA04, fBPayLoggerData, str, zA0V).A6q(c45037LLf.A00);
        return Transformations.map(c45037LLf, new OI7(this, c46754MOi, fBPayLoggerData));
    }
}
