package com.facebook.browser.lite.extensions.promoautofill.facebook;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.browser.lite.ipc.AutofillScriptCallback;
import com.facebook.common.stringformat.StringFormatUtil;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.LVK;

/* loaded from: classes9.dex */
public final class PromoAutofillController$injectPromoJS$1 extends Binder implements AutofillScriptCallback {
    public final /* synthetic */ LVK A00;
    public final /* synthetic */ String A01;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromoAutofillController$injectPromoJS$1(LVK lvk) {
        this();
        this.A00 = lvk;
        this.A01 = "https://connect.facebook.net/en_US/promo.v2.js";
        C0DX.A09(-1199401962, C0DX.A03(-74502111));
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-1605374822, C0DX.A03(1505159352));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-295573265);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.facebook.browser.lite.ipc.AutofillScriptCallback");
                if (i == 1) {
                    parcel.readString();
                    int iA032 = C0DX.A03(-1299562761);
                    LVK lvk = this.A00;
                    String str = this.A01;
                    C24750yX.A0G(str, 0);
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("(function(d, s, id){    var sdkURL = \"%s\";    var js, fjs = d.getElementsByTagName(s)[0];    if (d.getElementById(id)) {return;}    js = d.createElement(s); js.id = id;    js.src = sdkURL;    fjs.parentNode.insertBefore(js, fjs);}(document, 'script', 'promo-autofill-sdk'));", str);
                    C24750yX.A0F(strLocaleSafe);
                    C24750yX.A0G(strLocaleSafe, 0);
                    LVK.A02(null, lvk, strLocaleSafe);
                    C0DX.A09(1082281200, iA032);
                    i3 = -379189614;
                    C0DX.A09(i3, iA03);
                    return true;
                }
            } else if (i == 1598968902) {
                parcel2.writeString("com.facebook.browser.lite.ipc.AutofillScriptCallback");
                i3 = -1864008284;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(1012021015, iA03);
        return zOnTransact;
    }

    public PromoAutofillController$injectPromoJS$1() {
        int iA03 = C0DX.A03(-1631264194);
        attachInterface(this, "com.facebook.browser.lite.ipc.AutofillScriptCallback");
        C0DX.A09(-737463034, iA03);
    }
}
