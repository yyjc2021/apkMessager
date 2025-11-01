package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* renamed from: X.2HZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HZ extends AbstractC63582uJ {
    public final IBinder A00;
    public final /* synthetic */ C4LL A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2HZ(Bundle bundle, IBinder iBinder, C4LL c4ll, int i) {
        super(bundle, c4ll, i);
        this.A01 = c4ll;
        this.A00 = iBinder;
    }

    @Override // p000X.AbstractC63582uJ
    public final boolean A00() throws RemoteException {
        try {
            IBinder iBinder = this.A00;
            C1ZW.A02(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            C4LL c4ll = this.A01;
            String strA07 = c4ll.A07();
            if (strA07.equals(interfaceDescriptor)) {
                IInterface iInterfaceA06 = c4ll.A06(iBinder);
                if (iInterfaceA06 != null && (C4LL.A01(iInterfaceA06, c4ll, 2, 4) || C4LL.A01(iInterfaceA06, c4ll, 3, 4))) {
                    c4ll.A07 = null;
                    InterfaceC875445p interfaceC875445p = c4ll.A0H;
                    if (interfaceC875445p == null) {
                        return true;
                    }
                    ((C35031fD) interfaceC875445p).A00.BxP(null);
                    return true;
                }
            } else {
                Log.w("GmsClient", AbstractC10760Rg.A0x("service descriptor mismatch: ", strA07, " vs. ", interfaceDescriptor));
            }
            return false;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
