package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.74V, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C74V {
    public static final void A00(InterfaceC22133AgJ interfaceC22133AgJ, C140626hx c140626hx) {
        InterfaceC22349AkA interfaceC22349AkA = c140626hx.A00;
        final C4H5 c4h5Adn = interfaceC22349AkA.Adn();
        final C74W c74w = new C74W(interfaceC22133AgJ);
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        InterfaceC164847mr interfaceC164847mr = c149256xQ.A0V;
        final MigColorScheme migColorSchemeAf6 = interfaceC164847mr.Af6();
        final InterfaceC875945w interfaceC875945wAmx = interfaceC22349AkA.Amx();
        final InterfaceC22050Aem interfaceC22050Aem = (InterfaceC22050Aem) interfaceC164847mr.B8k().getValue();
        final InterfaceC22180Ah9 interfaceC22180Ah9 = (InterfaceC22180Ah9) c149256xQ.A03.A00.get();
        final C1513772l c1513772l = (C1513772l) c149256xQ.A02.A00.get();
        c140626hx.A08.add(new InterfaceC22149AgZ(c74w, migColorSchemeAf6, c4h5Adn, interfaceC875945wAmx, interfaceC22180Ah9, c1513772l, interfaceC22050Aem) { // from class: X.783
            public final C74W A00;
            public final MigColorScheme A01;
            public final C4H5 A02;
            public final InterfaceC875945w A03;
            public final InterfaceC22180Ah9 A04;
            public final InterfaceC22045Aeh A05;
            public final InterfaceC22050Aem A06;

            {
                AbstractC93764aE.A0k(1, c4h5Adn, migColorSchemeAf6, interfaceC875945wAmx);
                C24750yX.A0G(interfaceC22050Aem, 5);
                this.A02 = c4h5Adn;
                this.A00 = c74w;
                this.A01 = migColorSchemeAf6;
                this.A03 = interfaceC875945wAmx;
                this.A06 = interfaceC22050Aem;
                this.A04 = interfaceC22180Ah9;
                this.A05 = c1513772l;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
            @Override // p000X.InterfaceC22149AgZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C1GB AfM(FbUserSession fbUserSession, C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                boolean z;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(c44101wk, 1);
                C24750yX.A0G(c6ba, 2);
                C24750yX.A0G(c1gb, 3);
                C24750yX.A0G(interfaceC21908AcS, 4);
                C24750yX.A0G(list, 6);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                boolean zA00 = AbstractC169707wP.A00(interfaceC164647mX);
                C24750yX.A0G(interfaceC164647mX, 0);
                boolean z2 = interfaceC164647mX.B09(C169717wQ.A01) != null;
                if (!this.A00.A01(fbUserSession, interfaceC164647mX) || zA00) {
                    z = true;
                } else {
                    z = false;
                    if (z2) {
                    }
                }
                C4H5 c4h5 = this.A02;
                InterfaceC875945w interfaceC875945w = this.A03;
                MigColorScheme migColorScheme = this.A01;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = AbstractC120875mq.A00(new C29X(null, new C61692qy(C0RG.A01, Boolean.valueOf(!z), 2)), z ? 0.0f : 1.0f);
                InterfaceC22050Aem interfaceC22050Aem2 = this.A06;
                C24750yX.A0C(c44101wk.A0C.getResources());
                C29X c29x = new C29X(c29xA00, new C61682qx(C0RG.A0D, 0, interfaceC22050Aem2.CsF(r16, fbUserSession, interfaceC164647mX, null, list, i) | 9221401712017801216L));
                InterfaceC22180Ah9 interfaceC22180Ah92 = this.A04;
                InterfaceC22045Aeh interfaceC22045Aeh = this.A05;
                return new C1726284j(fbUserSession, c1gb, c29x, migColorScheme, c4h5, interfaceC875945w, interfaceC22180Ah92, interfaceC164647mX, interfaceC22045Aeh != null ? Long.valueOf(interfaceC22045Aeh.AZn(interfaceC21908AcS)) : null);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
            @Override // p000X.InterfaceC22149AgZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BVM(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                boolean z;
                C24750yX.A0G(fbUserSession, 0);
                C24750yX.A0G(interfaceC21908AcS, 1);
                C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                C131006Ej c131006Ej = c131016Ek.A01;
                Capabilities capabilities = c131006Ej.A00;
                InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (interfaceC164647mX instanceof C6BV) {
                    List list = ((C6BV) interfaceC164647mX).A00;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((Doc) it.next()).A00 == 3) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                    }
                }
                C142676lq c142676lq = (C142676lq) c131006Ej.A01.A00(C142676lq.A01);
                return capabilities.A00(103) && this.A00.A00(fbUserSession, interfaceC164647mX) && !(interfaceC164647mX instanceof C113935Wc) && !((interfaceC164647mX instanceof C6BT) && !((AbstractC187088rA) interfaceC164647mX).A0F && ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36318544103487429L)) && (!((interfaceC164647mX instanceof C5W2) && ((AbstractC187088rA) interfaceC164647mX).B09(C6SL.A00) == null) && ((c142676lq == null || c142676lq.A00 == EnumC142686lr.A04) && !z));
            }
        });
    }
}
