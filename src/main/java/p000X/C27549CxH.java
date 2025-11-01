package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CxH */
/* loaded from: classes6.dex */
public final class C27549CxH {
    public BTM A00;
    public BTM A01;
    public EAX A02;
    public MigColorScheme A03;
    public String A04;
    public String A06 = "";
    public String A05 = "";
    public InterfaceC60216UDy A07 = U5H.A01;

    public final AnonymousClass575 A00() {
        String str = this.A06;
        String str2 = this.A05;
        InterfaceC60216UDy interfaceC60216UDy = this.A07;
        String str3 = this.A04;
        BTM btm = this.A00;
        if (btm == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        BTM btm2 = this.A01;
        if (btm2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EAX eax = this.A02;
        if (eax == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C5AW c5aw = new C5AW();
        c5aw.A06 = str;
        c5aw.A05 = str2;
        c5aw.A07 = interfaceC60216UDy;
        c5aw.A04 = str3;
        c5aw.A00 = btm;
        c5aw.A01 = btm2;
        c5aw.A02 = eax;
        c5aw.A03 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new AnonymousClass575(c5aw, C57A.A09.A00(DRS.A00(this, 136), null));
    }
}
