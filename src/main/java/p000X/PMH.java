package p000X;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class PMH extends LFu {
    @Override // p000X.LFu
    public final Object A03(Object obj) throws Throwable {
        if (obj instanceof String) {
            try {
                byte[] bArrDecode = Base64.decode((String) obj, 3);
                PMJ pmj = PMJ.zzb;
                int length = bArrDecode.length;
                QYT qyt = QYT.A02;
                if (length == 0) {
                    return pmj;
                }
                PMJ pmj2 = new PMJ();
                try {
                    InterfaceC55961RtH interfaceC55961RtHA00 = QYT.A02.A00(pmj2.getClass());
                    interfaceC55961RtHA00.DOM(new C53485QJo(), pmj2, bArrDecode, 0, length);
                    interfaceC55961RtHA00.DOB(pmj2);
                    return pmj2;
                } catch (C52142Pcq e) {
                    throw e;
                } catch (AbstractC55169Rbi e2) {
                    throw C52142Pcq.A00(e2.getMessage());
                } catch (IOException e3) {
                    if (e3.getCause() instanceof C52142Pcq) {
                        throw e3.getCause();
                    }
                    throw new C52142Pcq(e3.getMessage(), e3);
                } catch (IndexOutOfBoundsException unused) {
                    throw C52142Pcq.A00("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            } catch (IOException | IllegalArgumentException unused2) {
            }
        }
        Log.e(AbstractC44809L6o.A00(258), AbstractC10760Rg.A0x("Invalid byte[] value for ", this.A02, ": ", String.valueOf(obj)));
        return null;
    }
}
