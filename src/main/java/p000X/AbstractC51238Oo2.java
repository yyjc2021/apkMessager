package p000X;

import com.facebook.wearable.common.comms.rtc.hera.proto.ImmutableDeviceInfoMessage;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Oo2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51238Oo2 implements InterfaceC55762Ro6, Cloneable {
    public static ImmutableDeviceInfoMessage A01(AbstractC51198OmT abstractC51198OmT, Object obj) {
        abstractC51198OmT.A02();
        ImmutableDeviceInfoMessage immutableDeviceInfoMessage = (ImmutableDeviceInfoMessage) abstractC51198OmT.A00;
        obj.getClass();
        return immutableDeviceInfoMessage;
    }

    public static C51193OmM A02(AbstractC51198OmT abstractC51198OmT, byte[] bArr, int i) {
        C51193OmM c51193OmMA01 = AbstractC51192OmL.A01(bArr, 0, i);
        abstractC51198OmT.A02();
        return c51193OmMA01;
    }

    public static void A03(final Iterable values, final List list) {
        Charset charset = AbstractC53355QDl.A04;
        if (values instanceof InterfaceC56205Ry6) {
            List listBLn = ((InterfaceC56205Ry6) values).BLn();
            InterfaceC56205Ry6 interfaceC56205Ry6 = (InterfaceC56205Ry6) list;
            int size = list.size();
            for (Object obj : listBLn) {
                if (obj == null) {
                    String strA0i = AbstractC10760Rg.A0i("Element at index ", " is null.", AbstractC22353AkE.A05(interfaceC56205Ry6, size));
                    int size2 = interfaceC56205Ry6.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw AnonymousClass001.A0R(strA0i);
                        }
                        interfaceC56205Ry6.remove(size2);
                    }
                } else if (obj instanceof AbstractC51192OmL) {
                    interfaceC56205Ry6.A4z((AbstractC51192OmL) obj);
                } else {
                    interfaceC56205Ry6.add(obj);
                }
            }
            return;
        }
        if (values instanceof InterfaceC55590Rkx) {
            list.addAll((Collection) values);
            return;
        }
        if ((list instanceof ArrayList) && (values instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) values).size());
        }
        int size3 = list.size();
        for (Object obj2 : values) {
            if (obj2 == null) {
                String strA0i2 = AbstractC10760Rg.A0i("Element at index ", " is null.", AbstractC22353AkE.A05(list, size3));
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw AnonymousClass001.A0R(strA0i2);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    public /* bridge */ /* synthetic */ Object clone() {
        throw C0RU.createAndThrow();
    }
}
