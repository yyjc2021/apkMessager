package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.channels.IllegalBlockingModeException;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class RGv implements InterfaceC44567Kyn {
    public EnumC39776Iuj A00;
    public EnumC39827IvY A01;
    public Integer A02;
    public Socket A03;
    public SocketAddress A04;
    public UUID A05;

    @Override // p000X.InterfaceC44567Kyn
    public AbstractC52734PsS ACe() {
        Socket socket = this.A03;
        EnumC39776Iuj enumC39776Iuj = this.A00;
        Integer num = this.A02;
        String string = this.A04.toString();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream(), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream(), Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        C24750yX.A0G(enumC39776Iuj, 0);
        return new P70(enumC39776Iuj, bufferedInputStream, bufferedOutputStream, num, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [com.meta.common.monad.railway.Result, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    @Override // p000X.InterfaceC44567Kyn
    public Object AHi(InterfaceC09350Kg interfaceC09350Kg) throws IOException {
        String strA0m;
        Integer num;
        int i;
        String strA00 = AbstractC36434HSp.A00(138);
        String strA002 = AbstractC36434HSp.A00(136);
        String strA003 = AbstractC36434HSp.A00(134);
        String strA004 = AbstractC36434HSp.A00(263);
        String strA02 = ": [session=";
        try {
            this.A03.connect(this.A04);
            strA02 = AbstractC42006Jte.A02(C0Es.A00);
            return strA02;
        } catch (IOException e) {
            C39705ItX c39705ItX = C39705ItX.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Object obj = this.A01;
            sbA0k.append(obj);
            sbA0k.append(strA02);
            sbA0k.append(this.A05);
            AbstractC42362K4q.A07(c39705ItX, strA004, "TcpSocketWrapper", sbA0k, e);
            StringBuilder sbA0y = AbstractC36438HSt.A0y(obj, strA003);
            sbA0y.append(AbstractC36434HSp.A00(137));
            sbA0y.append(obj);
            AbstractC36438HSt.A1W(strA002, sbA0y, e);
            strA0m = AbstractC18280lx.A0m(AnonymousClass001.A0e(strA00, sbA0y));
            num = C0RG.A0C;
            i = 1021;
            return AbstractC42006Jte.A01(new BT8(num, strA0m, i));
        } catch (IllegalArgumentException e2) {
            C39705ItX c39705ItX2 = C39705ItX.A00;
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            Object obj2 = this.A01;
            sbA0k2.append(obj2);
            sbA0k2.append(strA02);
            sbA0k2.append(this.A05);
            AbstractC42362K4q.A07(c39705ItX2, strA004, "TcpSocketWrapper", sbA0k2, e2);
            StringBuilder sbA0y2 = AbstractC36438HSt.A0y(obj2, strA003);
            sbA0y2.append(" socket failed due to an IllegalArgumentException upon initial connection.\n                This is usually normal. This means the connection is not available to the device\n                such as being too far away, offline, or this ");
            sbA0y2.append(obj2);
            AbstractC36438HSt.A1W(strA002, sbA0y2, e2);
            strA0m = AbstractC18280lx.A0m(AnonymousClass001.A0e(strA00, sbA0y2));
            num = C0RG.A0C;
            i = 1023;
            return AbstractC42006Jte.A01(new BT8(num, strA0m, i));
        } catch (IllegalBlockingModeException e3) {
            C39705ItX c39705ItX3 = C39705ItX.A00;
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            Object obj3 = this.A01;
            sbA0k3.append(obj3);
            sbA0k3.append(strA02);
            sbA0k3.append(this.A05);
            AbstractC42362K4q.A07(c39705ItX3, strA004, "TcpSocketWrapper", sbA0k3, e3);
            StringBuilder sbA0y3 = AbstractC36438HSt.A0y(obj3, strA003);
            sbA0y3.append(" socket failed due to an IllegalBlockingModeException upon initial connection.\n                This is usually normal. This means the connection is not available to the device\n                such as being too far away, offline, or this ");
            sbA0y3.append(obj3);
            AbstractC36438HSt.A1W(strA002, sbA0y3, e3);
            strA0m = AbstractC18280lx.A0m(AnonymousClass001.A0e(strA00, sbA0y3));
            num = C0RG.A0C;
            i = 1022;
            return AbstractC42006Jte.A01(new BT8(num, strA0m, i));
        }
    }

    @Override // p000X.InterfaceC44567Kyn
    public void close() {
        Socket socket = this.A03;
        C24750yX.A0G(socket, 0);
        try {
            socket.close();
        } catch (Throwable unused) {
        }
    }

    @Override // p000X.InterfaceC44567Kyn
    public void write(byte[] bArr) {
        throw new C25040zi(AbstractC10760Rg.A0Z(AbstractC165597oP.A00(StringTreeSet.OFFSET_BASE_ENCODING), AbstractC165597oP.A00(363)));
    }
}
