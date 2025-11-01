package com.facebook.smartcapture.resources;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import java.util.Map;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C37034HhT;
import p000X.C41788JnZ;
import p000X.C44839L7x;
import p000X.InterfaceC44338Kuz;
import p000X.InterfaceC44463Kx5;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class DefaultResourcesProvider implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(89);
    public Resources A00;
    public C41788JnZ A01;

    public C41788JnZ A00() {
        return (C41788JnZ) AbstractC272018e.A05(132491);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A01(Context context) {
        Resources resources;
        Resources resources2 = (Resources) C272118f.A01(65574);
        if (context instanceof InterfaceC44463Kx5) {
            InterfaceC44463Kx5 interfaceC44463Kx5 = (InterfaceC44463Kx5) context;
            InterfaceC44338Kuz interfaceC44338KuzBGR = interfaceC44463Kx5.BGR();
            AssetManager assets = resources2.getAssets();
            C24750yX.A0C(assets);
            DisplayMetrics displayMetrics = resources2.getDisplayMetrics();
            C24750yX.A0C(displayMetrics);
            Configuration configuration = resources2.getConfiguration();
            C24750yX.A0C(configuration);
            Map mapAsD = interfaceC44463Kx5.AsD();
            C18O.A1O(interfaceC44338KuzBGR, 2, mapAsD);
            C37034HhT c37034HhT = new C37034HhT(assets, displayMetrics, configuration);
            c37034HhT.A00 = resources2;
            c37034HhT.A01 = interfaceC44338KuzBGR;
            c37034HhT.A02 = mapAsD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            resources = c37034HhT;
        } else {
            resources = resources2;
        }
        this.A00 = resources;
        this.A01 = A00();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
