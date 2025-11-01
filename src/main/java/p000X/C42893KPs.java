package p000X;

import com.facebook.wearable.datax.Connection;
import com.meta.common.monad.railway.Result;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KPs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42893KPs implements InterfaceC44399Kw2 {
    public static final long A0Z = TimeUnit.SECONDS.toMillis(10);
    public IFF A00;
    public C53999QlK A01;
    public C54049Qn5 A02;
    public Connection A03;
    public C41877Jqx A04;
    public J67 A05;
    public JY5 A06;
    public Object A07;
    public String A08;
    public AtomicBoolean A09;
    public AtomicReference A0A;
    public Function1 A0B;
    public Function1 A0C;
    public InterfaceC880948m A0D;
    public InterfaceC12030Wt A0E;
    public InterfaceC12030Wt A0F;
    public InterfaceC12030Wt A0G;
    public C0WC A0H;
    public C0WC A0I;
    public C0WC A0J;
    public C0WC A0K;
    public C0WC A0L;
    public C0WC A0M;
    public C0WC A0N;
    public C0WC A0O;
    public C0WC A0P;
    public C0WC A0Q;
    public C0WC A0R;
    public C0WC A0S;
    public C0WF A0T;
    public C0WF A0U;
    public C0WF A0V;
    public C48M A0W;
    public C48M A0X;
    public C48M A0Y;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Result A00(BTQ btq, BTQ btq2, EnumC39827IvY enumC39827IvY, EnumC39827IvY enumC39827IvY2, C42893KPs c42893KPs, InterfaceC12030Wt interfaceC12030Wt, InterfaceC12030Wt interfaceC12030Wt2, C0WC c0wc, C0WC c0wc2, C48M c48m) {
        Object c0ak;
        String string;
        Integer num;
        int i;
        int i2;
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = c42893KPs.A08;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Switching from ");
        sbA0k.append(enumC39827IvY);
        AbstractC42362K4q.A03(c39705ItX, enumC39827IvY2, " to ", str, sbA0k);
        UUID uuidRandomUUID = UUID.randomUUID();
        int iOrdinal = enumC39827IvY2.ordinal();
        int i3 = 0;
        if (iOrdinal != 3) {
            i3 = 1;
            if (iOrdinal != 4) {
                i3 = 2;
            }
        }
        AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) btq.A01;
        AbstractC52734PsS abstractC52734PsS2 = (AbstractC52734PsS) btq2.A01;
        C54049Qn5 c54049Qn5 = c42893KPs.A02;
        if (c54049Qn5 == null) {
            c54049Qn5 = new C54049Qn5(abstractC52734PsS, c42893KPs.A01, c42893KPs.A03);
            c54049Qn5.A02 = new C43768Kkq(c42893KPs, 33);
            c42893KPs.A02 = c54049Qn5;
        }
        C41877Jqx c41877Jqx = c42893KPs.A04;
        long jA0F = AbstractC36436HSr.A0F(uuidRandomUUID);
        IFF iff = c42893KPs.A00;
        UUID uuid = (UUID) iff.A02;
        int i4 = iff.A00;
        String strName = enumC39827IvY.name();
        String strName2 = enumC39827IvY2.name();
        String strA0x = AbstractC10760Rg.A0x("Switching links from ", strName, " to ", strName2);
        AbstractC22357AkI.A1T(uuidRandomUUID, uuid, 3);
        C41877Jqx.A01(EnumC40071Izl.LINK_SWITCH_START, c41877Jqx, null, strA0x, uuid, uuidRandomUUID, i4, i3, jA0F);
        try {
            c0ak = (C23955BSs) c54049Qn5.A06(abstractC52734PsS2, ((QR6) btq2.A00).A00, EnumC52261PjT.READY, C0RG.A00).get(A0Z, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(enumC39827IvY, "Failed to switch from ", " to ", sbA0k2);
            sbA0k2.append(enumC39827IvY2);
            AbstractC42362K4q.A07(c39705ItX, " link, tearing down both links and scheduling reconnections", str, sbA0k2, thA00);
            int iOrdinal2 = enumC39827IvY.ordinal();
            StringBuilder sbA0y = AbstractC36438HSt.A0y(enumC39827IvY, "Link switching from ");
            if (iOrdinal2 != 3) {
                sbA0y.append(" to ");
                if (iOrdinal2 != 4) {
                    sbA0y.append(enumC39827IvY2);
                    AbstractC36438HSt.A1W(" failed so the main connection is in an unrecoverable state. So tearing down the Wi-Fi Direct which is the main connection: ", sbA0y, thA00);
                    string = sbA0y.toString();
                    num = C0RG.A01;
                    i = 1060;
                } else {
                    sbA0y.append(enumC39827IvY2);
                    AbstractC36438HSt.A1W(" failed so the main connection is in an unrecoverable state. So tearing down the RFCOMM which is the main connection: ", sbA0y, thA00);
                    string = sbA0y.toString();
                    num = C0RG.A01;
                    i = 1059;
                }
            } else {
                sbA0y.append(" to ");
                sbA0y.append(enumC39827IvY2);
                AbstractC36438HSt.A1W(" failed so the main connection is in an unrecoverable state. So tearing down the L2CAP which is the main connection: ", sbA0y, thA00);
                string = sbA0y.toString();
                num = C0RG.A01;
                i = 1058;
            }
            BT8 bt8 = new BT8(num, string, i);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C41877Jqx.A01(EnumC40071Izl.LINK_SWITCH_FAILURE, c41877Jqx, Integer.valueOf(bt8.A00), bt8.A02, uuid, uuidRandomUUID, i4, i3, jCurrentTimeMillis);
            A01(btq2, c0wc2, c48m);
            ((InterfaceC44567Kyn) btq.A02).close();
            c42893KPs.A0C.invoke(bt8);
            EnumC39787Iuu enumC39787Iuu = EnumC39787Iuu.A04;
            interfaceC12030Wt2.DG3(enumC39787Iuu);
            interfaceC12030Wt.DG3(enumC39787Iuu);
            return AbstractC42006Jte.A01(thA00);
        }
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        AbstractC93744aC.A1N(enumC39827IvY, "Successfully switched from ", " to ", sbA0k3);
        sbA0k3.append(enumC39827IvY2);
        AbstractC42362K4q.A03(c39705ItX, c0ak, " link ", str, sbA0k3);
        C1GT.A00(c42893KPs.A0A, enumC39827IvY, enumC39827IvY2);
        EnumC39827IvY enumC39827IvY3 = EnumC39827IvY.A05;
        if (enumC39827IvY != enumC39827IvY3) {
            EnumC39827IvY enumC39827IvY4 = EnumC39827IvY.A06;
            if (enumC39827IvY != enumC39827IvY4) {
                if (enumC39827IvY == EnumC39827IvY.A04) {
                    if (enumC39827IvY2 == enumC39827IvY4) {
                        i2 = 1055;
                    } else if (enumC39827IvY2 == enumC39827IvY3) {
                        i2 = 1056;
                    }
                }
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("Unsupported link switch combination [start=");
                sbA0k4.append(enumC39827IvY);
                sbA0k4.append(", target=");
                sbA0k4.append(enumC39827IvY2);
                return AbstractC42006Jte.A01(AnonymousClass001.A0T(C18P.A0p(sbA0k4)));
            }
            if (enumC39827IvY2 == EnumC39827IvY.A04) {
                i2 = 1053;
            } else if (enumC39827IvY2 == enumC39827IvY3) {
                i2 = 1054;
            }
        } else if (enumC39827IvY2 == EnumC39827IvY.A06) {
            i2 = 1051;
        } else if (enumC39827IvY2 == EnumC39827IvY.A04) {
            i2 = 1052;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C41877Jqx.A01(EnumC40071Izl.LINK_SWITCH_SUCCESS, c41877Jqx, Integer.valueOf(i2), AbstractC10760Rg.A12("Successfully switched from ", strName, " to ", strName2, " link"), uuid, uuidRandomUUID, i4, i3, jCurrentTimeMillis2);
        Function1 function1 = c42893KPs.A0B;
        StringBuilder sbA0k5 = AnonymousClass001.A0k();
        sbA0k5.append("The device is connected over ");
        sbA0k5.append(enumC39827IvY2);
        sbA0k5.append(" after switching from ");
        sbA0k5.append(enumC39827IvY);
        String strA0g = AnonymousClass001.A0g(sbA0k5, '.');
        Integer num2 = C0RG.A00;
        function1.invoke(new BTI(new BT8(num2, strA0g, i2), enumC39827IvY2));
        BTQ btqA03 = AbstractC36441HSw.A03(btq2, abstractC52734PsS2, (QR6) btq2.A00, EnumC52261PjT.MAIN, c0wc2);
        BTQ btqA032 = AbstractC36441HSw.A03(btq, abstractC52734PsS, (QR6) btq.A00, EnumC52261PjT.READY, c0wc);
        JY5 jy5 = c42893KPs.A06;
        Integer num3 = C0RG.A0C;
        StringBuilder sbA0k6 = AnonymousClass001.A0k();
        AbstractC93744aC.A1N(enumC39827IvY, "Link switched from ", " to ", sbA0k6);
        jy5.A01(new BT8(num2, AnonymousClass001.A0b(enumC39827IvY2, sbA0k6), i2), enumC39827IvY, num3);
        Integer num4 = C0RG.A0N;
        StringBuilder sbA0k7 = AnonymousClass001.A0k();
        AbstractC93744aC.A1N(enumC39827IvY, "Link switched from ", " to ", sbA0k7);
        jy5.A01(new BT8(num2, AnonymousClass001.A0b(enumC39827IvY2, sbA0k7), i2), enumC39827IvY2, num4);
        return AbstractC42006Jte.A02(C18N.A17(btqA032, btqA03));
    }

    public static final void A01(BTQ btq, C0WC c0wc, C48M c48m) {
        c0wc.D60(null);
        ((InterfaceC44567Kyn) btq.A02).close();
        if (AbstractC36435HSq.A1G(btq) == EnumC52261PjT.READY) {
            AbstractC40531JHy.A00(c48m);
        }
    }

    @Override // p000X.InterfaceC44399Kw2
    public boolean AP5() {
        boolean zCompareAndSet = this.A09.compareAndSet(false, true);
        if (zCompareAndSet) {
            AbstractC22355AkG.A1W(this.A0Q, true);
        }
        return zCompareAndSet;
    }
}
