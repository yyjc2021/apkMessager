package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.TimeUnit;

/* renamed from: X.9Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196779Ow extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public KE9 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AET A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C183038jQ A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A06;

    public C196779Ow() {
        super("LiveLocationComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws Exception {
        I8V i8vBHs;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A04;
        C183038jQ c183038jQ = this.A05;
        InterfaceC163777l0 interfaceC163777l0 = this.A02;
        AET aet = this.A03;
        InterfaceC187018r0 interfaceC187018r0 = this.A06;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, c181488gO, c183038jQ);
        C24750yX.A0G(interfaceC163777l0, 4);
        AbstractC272018e.A05(66765);
        InterfaceC22304AjR interfaceC22304AjR = c181488gO.A03.A09;
        if (interfaceC22304AjR == null) {
            throw AnonymousClass001.A0O();
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            interfaceC163777l0 = aet;
        } else {
            long timeValue = i8vBHs.getTimeValue(767170141);
            long millis = TimeUnit.SECONDS.toMillis(timeValue);
            if ((timeValue != -1 && millis - C21052A0d.A01 <= System.currentTimeMillis()) || i8vBHs.A0L(198931832, C58462jc.class, 1387029381) == null) {
            }
        }
        C178278Zr c178278ZrA01 = c183038jQ.A01(fbUserSession, c41681s6, interfaceC187048r6, c118265hNBG0, c181488gO, null, interfaceC163777l0, interfaceC187018r0);
        if (c178278ZrA01 != null) {
            return c178278ZrA01.A00;
        }
        return null;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, this.A04, this.A01, this.A05, this.A06};
    }
}
