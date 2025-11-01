package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import kotlin.Deprecated;

@Deprecated(message = "")
/* loaded from: classes7.dex */
public final class GIB {
    public final C273418w A01 = ECG.A0G();
    public final C273418w A00 = C273318u.A00(147601);

    public static final void A00(G91 g91, FbUserSession fbUserSession, FXF fxf, GIB gib) {
        Object stringArrayList;
        C24750yX.A0G(fbUserSession, 0);
        String strA01 = ((GCA) C1C7.A05(fbUserSession, 101145)).A01();
        C35291fi c35291fiA08 = ECH.A08(gib.A01);
        if (C30477EPf.A00 == null) {
            synchronized (C30477EPf.class) {
                if (C30477EPf.A00 == null) {
                    C30477EPf.A00 = new C30477EPf(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30477EPf.A00, fxf.A01);
        if (abstractC62122riA0G.A0C()) {
            InterfaceC36297HMy interfaceC36297HMy = fxf.A00;
            Bundle bundle = g91.A00;
            interfaceC36297HMy.DKD(bundle);
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", fxf.A02);
            abstractC62122riA0G.A09(C18M.A00(15), strA01);
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                C0SJ c0sj = g91.A01;
                C24750yX.A0F(strA0h);
                Number number = (Number) c0sj.get(strA0h);
                if (number == null) {
                    stringArrayList = bundle.get(strA0h);
                } else {
                    int iIntValue = number.intValue();
                    if (iIntValue == 0) {
                        abstractC62122riA0G.A07(strA0h, bundle.getInt(strA0h));
                    } else if (iIntValue == 1) {
                        abstractC62122riA0G.A08(strA0h, bundle.getLong(strA0h));
                    } else if (iIntValue == 4) {
                        abstractC62122riA0G.A06(strA0h, bundle.getDouble(strA0h));
                    } else if (iIntValue == 3) {
                        abstractC62122riA0G.A09(strA0h, bundle.getString(strA0h));
                    } else if (iIntValue == 2) {
                        abstractC62122riA0G.A0A(strA0h, bundle.getBoolean(strA0h));
                    } else if (iIntValue == 5) {
                        stringArrayList = bundle.getSerializable(strA0h);
                    } else {
                        if (iIntValue != 6) {
                            throw AnonymousClass001.A0P("Unhandled case");
                        }
                        stringArrayList = bundle.getStringArrayList(strA0h);
                    }
                }
                abstractC62122riA0G.A05(stringArrayList, strA0h);
            }
            abstractC62122riA0G.A03();
        }
        C273418w.A0G(gib.A00);
    }
}
