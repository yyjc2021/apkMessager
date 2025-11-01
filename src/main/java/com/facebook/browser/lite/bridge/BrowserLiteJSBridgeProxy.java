package com.facebook.browser.lite.bridge;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.L85;
import p000X.LVK;

/* loaded from: classes9.dex */
public class BrowserLiteJSBridgeProxy implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(58);
    public Bundle A00;
    public LVK A01;
    public String A02;
    public String A03;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy) */
    public static final synchronized LVK A0D(BrowserLiteJSBridgeProxy browserLiteJSBridgeProxy) {
        LVK lvk;
        synchronized (browserLiteJSBridgeProxy) {
            lvk = browserLiteJSBridgeProxy.A01;
        }
        return lvk;
    }

    public final synchronized Bundle A0E() {
        return this.A00;
    }

    public final synchronized String A0F() {
        return this.A02;
    }

    public final synchronized void A0G(String str) {
        C24750yX.A0G(str, 0);
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        String str = this.A03;
        if (str == null) {
            C24750yX.A0O("name");
            throw C0RU.createAndThrow();
        }
        parcel.writeString(str);
        parcel.writeBundle(this.A00);
    }
}
