package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2wz */
/* loaded from: classes2.dex */
public final class C65012wz extends C48U {
    public static final StaticUnitConfig A02 = C18O.A0H(C0RG.A0P, "947827448626337", null);
    public final C22614AoY A00;
    public final Integer A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C65012wz(C22614AoY c22614AoY, Integer num) {
        super(null, A02);
        C18P.A1I(c22614AoY, num);
        this.A00 = c22614AoY;
        this.A01 = num;
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public long A00() {
        C24750yX.A0C(((C48U) this).A00.A03);
        return C0CV.A00(r1, this.A00.A06);
    }

    @Override // p000X.C48U, p000X.AbstractC877946x
    public String A01() {
        String str = ((C48U) this).A00.A03;
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0b(str, this.A00.A06, ':');
    }

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A15;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "PEOPLE_YOU_MAY_KNOW_HSCROLL";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (!(interfaceC877646s instanceof C65012wz)) {
            return false;
        }
        C65012wz c65012wz = (C65012wz) interfaceC877646s;
        "PEOPLE_YOU_MAY_KNOW_HSCROLL".equals("PEOPLE_YOU_MAY_KNOW_HSCROLL");
        return this.A01 == c65012wz.A01 && this.A00.equals(c65012wz.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C65012wz) {
                C65012wz c65012wz = (C65012wz) obj;
                if (!this.A00.equals(c65012wz.A00) || this.A01 != c65012wz.A01) {
                }
            }
            return false;
        }
        return true;
    }
}
