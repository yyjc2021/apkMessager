package com.facebook.browser.lite.extensions.autofill.base;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.browser.lite.extensions.autofill.base.AutofillOptOutCallbackHandler;
import com.facebook.browser.lite.ipc.AutofillOptOutCallback;
import java.util.Map;
import java.util.function.BiConsumer;
import p000X.C0DX;
import p000X.C18960nH;
import p000X.C18P;
import p000X.LVK;
import p000X.N7R;
import p000X.OAL;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AutofillOptOutCallbackHandler extends Binder implements AutofillOptOutCallback {
    public Context A00;
    public LVK A01;
    public Map A02;
    public BiConsumer A03;
    public boolean A04;

    public AutofillOptOutCallbackHandler() {
        int iA03 = C0DX.A03(-1742465275);
        attachInterface(this, "com.facebook.browser.lite.ipc.AutofillOptOutCallback");
        C0DX.A09(602685671, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-387477542, C0DX.A03(-617270258));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-454439569);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.browser.lite.ipc.AutofillOptOutCallback");
                if (i == 1) {
                    final String string = parcel.readString();
                    boolean zA1S = C18P.A1S(parcel);
                    int iA032 = C0DX.A03(-1846704132);
                    Boolean boolValueOf = Boolean.valueOf(zA1S);
                    C18960nH.A0N("XXX", "Opt out? Domain: %s, isAutofillOptOut: %s", string, boolValueOf);
                    this.A02.put(string, boolValueOf);
                    if (this.A04) {
                        N7R.A00(new OAL(this, zA1S));
                    }
                    if (!zA1S) {
                        N7R.A00(new Runnable() { // from class: X.OAK
                            public static final String __redex_internal_original_name = "AutofillOptOutCallbackHandler$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                AutofillOptOutCallbackHandler autofillOptOutCallbackHandler = this.A00;
                                String str = string;
                                int iA033 = C0DX.A03(1935493220);
                                LVK lvk = autofillOptOutCallbackHandler.A01;
                                if (TextUtils.equals(str, NQ1.A03(lvk.A0H()))) {
                                    autofillOptOutCallbackHandler.A03.accept(lvk, Boolean.valueOf(autofillOptOutCallbackHandler.A04));
                                }
                                C0DX.A09(1436903408, iA033);
                            }
                        });
                    }
                    C0DX.A09(1830761037, iA032);
                    i3 = -2058053722;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.browser.lite.ipc.AutofillOptOutCallback");
                i3 = -918341382;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(1617105194, iA03);
        return zOnTransact;
    }
}
