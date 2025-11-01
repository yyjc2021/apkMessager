package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class N2S {
    public final C0M4 A05 = C271818c.A00(131215);
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C0M4 A03 = C271818c.A00(16641);
    public final C0M4 A04 = C271818c.A00(32872);
    public final C0M4 A01 = C271818c.A00(66323);
    public final C0M4 A00 = AbstractC93744aC.A0H();

    public void A00(Intent intent) {
        intent.getStringExtra("registration_error_id");
        L8W l8w = (L8W) this.A05.get();
        C32171Yi c32171Yi = l8w.A06;
        c32171Yi.A04();
        C5JF c5jfA05 = l8w.A02.A05(FbInjector.A00(), l8w.A04, EnumC32161Yh.ADM, c32171Yi);
        c32171Yi.A07();
        c5jfA05.A02.A04();
        AbstractC58892l4.A00();
        synchronized (l8w) {
            InterfaceC50450OTf interfaceC50450OTf = l8w.A00;
            if (interfaceC50450OTf != null) {
                interfaceC50450OTf.CAi(false);
            }
        }
        synchronized (l8w) {
            l8w.A00 = null;
        }
    }

    public void A01(FbUserSession fbUserSession, Intent intent) {
        String stringExtra = intent.getStringExtra("registration_id");
        L8W l8w = (L8W) this.A05.get();
        C32171Yi c32171Yi = l8w.A06;
        c32171Yi.A04();
        C61612qq c61612qq = l8w.A02;
        Context contextA00 = FbInjector.A00();
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.ADM;
        C5JF c5jfA05 = c61612qq.A05(contextA00, l8w.A04, enumC32161Yh, c32171Yi);
        c32171Yi.A0A(fbUserSession, stringExtra, c32171Yi.A00());
        c5jfA05.A08("SUCCESS", null);
        l8w.A07.A09(fbUserSession, l8w.A05, enumC32161Yh);
        AbstractC58892l4.A02();
        synchronized (l8w) {
            InterfaceC50450OTf interfaceC50450OTf = l8w.A00;
            if (interfaceC50450OTf != null) {
                interfaceC50450OTf.CAi(false);
            }
        }
        synchronized (l8w) {
            l8w.A00 = null;
        }
    }
}
