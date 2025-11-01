package com.facebook.browser.lite.ipc;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.C18O;
import p000X.C48337MzX;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class BrowserLiteJSBridgeCall implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(63);
    public Context A00 = null;
    public Bundle A01;
    public Bundle A02;
    public C48337MzX A03;
    public String A04;
    public String A05;
    public String A06;

    public BrowserLiteJSBridgeCall(Parcel parcel) {
        this.A04 = parcel.readString();
        this.A01 = parcel.readBundle();
        this.A05 = parcel.readString();
        this.A06 = parcel.readString();
        this.A02 = parcel.readBundle(C18O.A0Q(this));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Object A03(String str) {
        Bundle bundle = this.A01;
        if (bundle.containsKey(str)) {
            return bundle.get(str);
        }
        return null;
    }

    public Object A04(String str) {
        Bundle bundle = this.A02;
        if (bundle.containsKey(str)) {
            return bundle.get(str);
        }
        return null;
    }

    public void A05(int i, String str) {
        if (this.A03 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("errorCode", i);
            if (str != null) {
                bundleA0G.putString("errorMessage", str);
            }
            this.A03.A00(bundleA0G, this, i);
        }
    }

    public void AH7(Bundle bundle) {
        C48337MzX c48337MzX = this.A03;
        if (c48337MzX != null) {
            c48337MzX.A00(bundle, this, 0);
        }
    }

    public String AdQ() {
        return (String) A04("callbackID");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A04);
        parcel.writeBundle(this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeBundle(this.A02);
    }
}
