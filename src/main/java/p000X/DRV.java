package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DRV implements InterfaceC22004Ae1 {

    /* renamed from: $t */
    public final int f1294$t;
    public final Object A00;

    public DRV(Object obj, int i) {
        this.f1294$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22004Ae1
    public void CDU(View view) {
        if (2 - this.f1294$t != 0) {
            C25219BsW c25219BsW = (C25219BsW) this.A00;
            c25219BsW.A01.CAY(c25219BsW.A02, c25219BsW.A05);
            return;
        }
        C31967EwX c31967EwX = (C31967EwX) this.A00;
        C26911Cla c26911Cla = c31967EwX.A03;
        C5qI c5qI = c31967EwX.A01;
        EnumC25962CLi enumC25962CLi = c31967EwX.A02;
        int i = c31967EwX.A00;
        C18O.A1K(c5qI, 0, enumC25962CLi);
        B4V b4v = c26911Cla.A00;
        Context contextRequireContext = b4v.requireContext();
        C0X0 c0x0A09 = AbstractC22352AkD.A09(b4v);
        CTN ctn = new CTN();
        ctn.A00 = contextRequireContext;
        ctn.A01 = c0x0A09;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C27232Cr5 c27232Cr5 = new C27232Cr5(enumC25962CLi, b4v, i);
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(contextRequireContext, 66203);
        C28209DQh c28209DQh = new C28209DQh(ctn, c5qI, c27232Cr5);
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(ctn.A01);
        C24750yX.A0G(migColorScheme, 0);
        c32799FcAA00.A04 = migColorScheme;
        boolean zA02 = c5qI.A02();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (zA02) {
            arrayListA0t.add(new C28202DQa(EnumC34131dQ.A2v, C18N.A0t(ctn.A00, 2132024511), 8));
        }
        arrayListA0t.add(new C28202DQa(EnumC34131dQ.A7h, C18N.A0t(ctn.A00, 2132024504), 74));
        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28209DQh, C18N.A0d(arrayListA0t));
        ctn.A02 = d5qA00;
        String str = "simpleUserControlBottomSheet";
        d5qA00.A03();
        ctn.A01.A0s();
        D5Q d5q = ctn.A02;
        if (d5q != null) {
            d5q.A02();
            if (b4v.A01 == null) {
                str = "fbUserSession";
            } else {
                JewelDataProvider jewelDataProvider = b4v.A05;
                if (jewelDataProvider != null) {
                    Long lValueOf = Long.valueOf(jewelDataProvider.A07());
                    String str2 = c5qI.A0A;
                    String str3 = c5qI.A0B;
                    String str4 = c5qI.A04;
                    boolean z = !c5qI.A02();
                    String str5 = enumC25962CLi.logTag;
                    String strA00 = c5qI.A00();
                    Long lA0l = C18N.A0l(i);
                    if (AbstractC122415pY.A00 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC122415pY.A01), "messenger_jewel_notification_event");
                        if (c62112rgA0A.isSampled()) {
                            C122425pZ c122425pZ = new C122425pZ();
                            AbstractC22360AkL.A14(C2KN.A0F, c122425pZ);
                            C122435pa c122435paA0A = AbstractC22362AkN.A0A(c122425pZ, lValueOf);
                            S9W s9wA00 = S9W.A00(str2, str3);
                            s9wA00.A07("type", str4);
                            B2K b2kA00 = B2K.A00(s9wA00, lA0l, str5, strA00, z);
                            C122455pc c122455pc = new C122455pc();
                            c122455pc.A01(C2KS.A0N, "type");
                            c122455pc.A02(c122435paA0A, "badging");
                            c122455pc.A02(s9wA00, "jewel_notification");
                            c122455pc.A02(b2kA00, "ranking");
                            c62112rgA0A.A5q(C2KL.LONG_PRESS, "event_type");
                            C62112rg.A01(c122425pZ, c122455pc, c62112rgA0A);
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    return;
                }
                str = "jewelDataProvider";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
