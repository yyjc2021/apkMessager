package p000X;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RGw implements InterfaceC44400Kw3 {
    public final EnumC39776Iuj A00;
    public final C40526JHt A01;
    public final EnumC39827IvY A02;
    public final Integer A03;
    public final String A04;
    public final C0WF A05;

    public RGw(EnumC39776Iuj enumC39776Iuj, C40526JHt c40526JHt, EnumC39827IvY enumC39827IvY, Integer num, String str, C0WF c0wf) {
        C24750yX.A0G(str, 1);
        this.A04 = str;
        this.A02 = enumC39827IvY;
        this.A00 = enumC39776Iuj;
        this.A03 = num;
        this.A01 = c40526JHt;
        this.A05 = c0wf;
    }

    @Override // p000X.InterfaceC44400Kw3
    public Object ACg(UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C39705ItX c39705ItX = C39705ItX.A00;
        String str = this.A04;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        EnumC39827IvY enumC39827IvY = this.A02;
        sbA0k.append(enumC39827IvY);
        sbA0k.append(": [session=");
        sbA0k.append(uuid);
        sbA0k.append("] Creating TCP ");
        EnumC39776Iuj enumC39776Iuj = this.A00;
        sbA0k.append(enumC39776Iuj);
        c39705ItX.mo0d(str, AnonymousClass001.A0e(" socket", sbA0k));
        C03R c03r = (C03R) this.A05.getValue();
        if (c03r == null) {
            return AbstractC42006Jte.A01(new BT8(C0RG.A01, "Could not retrieve peer socket info like IP address and port number \nfrom MWA. This is mostly due to an IPC failure into MWA because MWA \nis killed.", 1026));
        }
        InetAddress inetAddress = (InetAddress) c03r.first;
        int iA04 = AbstractC22356AkH.A04(c03r);
        Socket socket = new Socket();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, iA04);
        Integer num = this.A03;
        AbstractC22360AkL.A1O(enumC39827IvY, enumC39776Iuj);
        RGv rGv = new RGv();
        rGv.A03 = socket;
        rGv.A04 = inetSocketAddress;
        rGv.A01 = enumC39827IvY;
        rGv.A00 = enumC39776Iuj;
        rGv.A02 = num;
        rGv.A05 = uuid;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC42006Jte.A02(rGv);
    }
}
