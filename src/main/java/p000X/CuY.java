package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CuY {
    public final InterfaceC163557ke A00(Context context, FbUserSession fbUserSession, BusinessInboxPlacedOrder businessInboxPlacedOrder, MigColorScheme migColorScheme, Function0 function0, Function0 function02, long j) {
        E7D e7dA01;
        E7D e7d;
        boolean zA1a = AbstractC22357AkI.A1a(migColorScheme);
        C56862gg c56862gg = (C56862gg) C272118f.A01(65554);
        String str = businessInboxPlacedOrder.A01;
        String string = str;
        C24750yX.A0C(str);
        String str2 = businessInboxPlacedOrder.A02;
        if (str2 != null && !str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            string = TextUtils.concat(str, " \u00b7 ", str2).toString();
        }
        String str3 = c56862gg.A05().format(AbstractC22360AkL.A0n(businessInboxPlacedOrder.A00));
        String str4 = businessInboxPlacedOrder.A06;
        CharSequence charSequenceConcat = TextUtils.concat(str4, " \u00b7 ", str3);
        String str5 = businessInboxPlacedOrder.A05;
        String str6 = businessInboxPlacedOrder.A04;
        C24750yX.A0C(str6);
        String strA0f = C18O.A0f(context, str3, C24750yX.areEqual(str4, "CANCELLED") ? 2132034323 : 2132034442);
        C24750yX.A0F(strA0f);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36318535513094073L);
        C27650CzL c27650CzL = new C27650CzL();
        c27650CzL.A00 = j;
        if (zA1X) {
            c27650CzL.A06(string);
            c27650CzL.A05(charSequenceConcat);
            String str7 = businessInboxPlacedOrder.A07;
            if (str7 != null) {
                e7dA01 = AbstractC157497a8.A01(C0C4.A04(str7), AbstractC53282Ze.A09, EnumC53302Zg.ROUND_RECT, migColorScheme, "", 0);
            } else {
                int iA04 = AbstractC22355AkG.A0F().A04(EnumC34131dQ.A6r);
                int iBCJ = migColorScheme.BCJ();
                int iB7P = migColorScheme.B7P();
                C5DC c5dc = new C5DC();
                c5dc.A02 = iA04;
                c5dc.A01 = iB7P;
                c5dc.A00 = iBCJ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                e7dA01 = c5dc;
            }
            e7d = e7dA01;
        } else {
            c27650CzL.A06(AbstractC10760Rg.A0N(businessInboxPlacedOrder.A03, '#'));
            c27650CzL.A05(str);
            c27650CzL.A02 = AnonymousClass570.A00(strA0f);
            int iA042 = AbstractC22355AkG.A0F().A04(EnumC34131dQ.A2k);
            int iBCJ2 = migColorScheme.BCJ();
            int iB7P2 = migColorScheme.B7P();
            C5DC c5dc2 = new C5DC();
            c5dc2.A02 = iA042;
            c5dc2.A01 = iB7P2;
            c5dc2.A00 = iBCJ2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            e7d = c5dc2;
        }
        c27650CzL.A01(e7d);
        c27650CzL.A03(migColorScheme);
        c27650CzL.A0B.add(new C5E8(new DRX(function0, zA1a ? 1 : 0)));
        c27650CzL.A05 = new DRN(context, fbUserSession, businessInboxPlacedOrder, this, interfaceC90164IoA08, str6, str5, function02);
        InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
        C24750yX.A0C(interfaceC163557keA00);
        return interfaceC163557keA00;
    }
}
