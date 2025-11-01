package com.facebook.browser.lite.extensions.moreinfo;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.browser.lite.ipc.MoreInfoCallback;
import com.facebook.browser.lite.ipc.MoreInfoCallback$Stub$Proxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p000X.AbstractC47025Mas;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.MJR;
import p000X.N14;
import p000X.NQ3;
import p000X.O7S;
import p000X.RunnableC50037OAb;

/* loaded from: classes9.dex */
public final class MoreInfoStore$MoreInfoCallbackHandler extends Binder implements MoreInfoCallback {
    public final /* synthetic */ N14 A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreInfoStore$MoreInfoCallbackHandler(N14 n14) {
        this();
        this.A00 = n14;
        C0DX.A09(-1467566061, C0DX.A03(-789679333));
    }

    public static MoreInfoCallback A00(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.browser.lite.ipc.MoreInfoCallback");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof MoreInfoCallback)) {
            return (MoreInfoCallback) iInterfaceQueryLocalInterface;
        }
        MoreInfoCallback$Stub$Proxy moreInfoCallback$Stub$Proxy = new MoreInfoCallback$Stub$Proxy();
        int iA03 = C0DX.A03(-265240033);
        moreInfoCallback$Stub$Proxy.A00 = iBinder;
        C0DX.A09(796634712, iA03);
        return moreInfoCallback$Stub$Proxy;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-2113924942, C0DX.A03(-1491670072));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        String str;
        Handler handlerA09;
        Runnable o7s;
        int iA03 = C0DX.A03(-358545542);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.browser.lite.ipc.MoreInfoCallback");
                if (i == 1) {
                    Bundle bundle = (Bundle) AnonymousClass002.A07(parcel, Bundle.CREATOR);
                    int iA032 = C0DX.A03(2113179382);
                    C24750yX.A0G(bundle, 0);
                    NQ3.A02(bundle, "offer_item");
                    N14 n14 = this.A00;
                    if (n14.A03) {
                        String string = bundle.getString("page_id");
                        if (string != null && (str = n14.A01) != null && !str.equals(string)) {
                            n14.A04 = true;
                            handlerA09 = AnonymousClass001.A09();
                            o7s = new O7S(n14);
                        }
                        C0DX.A09(587702403, iA032);
                        i3 = 534194826;
                        C0DX.A09(i3, iA03);
                        return true;
                    }
                    n14.A03 = true;
                    n14.A00 = bundle;
                    n14.A01 = bundle.getString("page_id");
                    Bundle bundle2 = n14.A00;
                    ArrayList<String> stringArrayList = bundle2 != null ? bundle2.getStringArrayList("whitelisted_websites") : null;
                    n14.A02 = AnonymousClass001.A0x();
                    if (stringArrayList != null) {
                        Iterator itA0z = C18N.A0z(stringArrayList);
                        while (itA0z.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itA0z);
                            HashSet hashSet = n14.A02;
                            C24750yX.A0F(strA0h);
                            C24750yX.A0G(strA0h, 0);
                            hashSet.add(AbstractC47025Mas.A00(strA0h));
                        }
                    }
                    n14.A06.Bex(MJR.A1d, C0RG.A0C);
                    handlerA09 = AnonymousClass001.A09();
                    o7s = new RunnableC50037OAb(bundle, n14);
                    handlerA09.post(o7s);
                    C0DX.A09(587702403, iA032);
                    i3 = 534194826;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.browser.lite.ipc.MoreInfoCallback");
                i3 = 1760269134;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-225649368, iA03);
        return zOnTransact;
    }

    public MoreInfoStore$MoreInfoCallbackHandler() {
        int iA03 = C0DX.A03(39313559);
        attachInterface(this, "com.facebook.browser.lite.ipc.MoreInfoCallback");
        C0DX.A09(-53854731, iA03);
    }
}
