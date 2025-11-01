package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.facebook.messaging.locationpermission.launcher.LocationPermissionHeadlessActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01892;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Arrays;

/* renamed from: X.KAr */
/* loaded from: classes8.dex */
public final class C42519KAr implements InterfaceC55675Rmc {
    public final /* synthetic */ LocationMapCardDialogFragment A00;

    public C42519KAr(LocationMapCardDialogFragment locationMapCardDialogFragment) {
        this.A00 = locationMapCardDialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x00df  */
    @Override // p000X.InterfaceC55675Rmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        JKG jkgA01;
        C41619JkZ c41619JkZA00;
        C9YT c9yt;
        double d;
        LatLng latLng;
        C24750yX.A0G(interfaceC44620Kze, 0);
        LocationMapCardDialogFragment locationMapCardDialogFragment = this.A00;
        if (locationMapCardDialogFragment.A08.isEmpty()) {
            return;
        }
        interfaceC44620Kze.D28(new C42517KAp(locationMapCardDialogFragment));
        if (locationMapCardDialogFragment.A09.isEmpty() || (c9yt = locationMapCardDialogFragment.A01) == null || c9yt != C9YT.A04) {
            Integer num = C0RG.A00;
            C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
            LocationPermissionRequest locationPermissionRequest = new LocationPermissionRequest(num, "static_map_view", false);
            if (locationMapCardDialogFragment.getActivity() != null) {
                C273418w.A0G(locationMapCardDialogFragment.A0C);
                if (locationMapCardDialogFragment.A00 != null) {
                    AbstractC38772IYj abstractC38772IYjA01 = C41816Jo9.A01(locationMapCardDialogFragment);
                    locationMapCardDialogFragment.A02 = abstractC38772IYjA01;
                    abstractC38772IYjA01.A02(new C42545KBr(interfaceC44620Kze, 0), locationPermissionRequest);
                    Object obj = locationMapCardDialogFragment.A08.get(0);
                    C24750yX.A0C(obj);
                    LatLng latLng2 = (LatLng) obj;
                    jkgA01 = AbstractC41948JsI.A01(C01892.lls_drop_pin);
                    if (jkgA01 != null) {
                        QXI qxi = new QXI();
                        qxi.A01 = latLng2;
                        qxi.A02 = jkgA01;
                        AbstractC36436HSr.A1X(qxi.A07, 0.5f, 1.0f);
                        interfaceC44620Kze.A6b(qxi);
                    }
                    c41619JkZA00 = C41619JkZ.A00(latLng2, 14.0f);
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            Context context = locationMapCardDialogFragment.getContext();
            ThreadKey threadKey = locationMapCardDialogFragment.A03;
            if (context != null && threadKey != null) {
                if (locationMapCardDialogFragment.A00 != null) {
                    Intent intentA0E = C18N.A0E(context, LocationPermissionHeadlessActivity.class);
                    intentA0E.putExtra("location_permission_request", locationPermissionRequest);
                    FiV.A00(context, intentA0E, threadKey, AnonymousClass000.A00(7), "permissions_flow");
                    AbstractC10200Or.A09(context, intentA0E);
                }
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            Object obj2 = locationMapCardDialogFragment.A08.get(0);
            C24750yX.A0C(obj2);
            LatLng latLng22 = (LatLng) obj2;
            jkgA01 = AbstractC41948JsI.A01(C01892.lls_drop_pin);
            if (jkgA01 != null) {
            }
            c41619JkZA00 = C41619JkZ.A00(latLng22, 14.0f);
        } else {
            double d2 = 90.0d;
            double d3 = -90.0d;
            int i = 0;
            double[] dArr = new double[4];
            int size = locationMapCardDialogFragment.A08.size();
            for (int i2 = 0; i2 < size; i2++) {
                JKG jkgA012 = AbstractC41948JsI.A01(C01892.lls_drop_pin);
                Object obj3 = locationMapCardDialogFragment.A08.get(i2);
                C24750yX.A0C(obj3);
                LatLng latLng3 = (LatLng) obj3;
                double d4 = latLng3.A00;
                if (d4 > d3) {
                    d3 = d4;
                }
                if (d4 < d2) {
                    d2 = d4;
                }
                int i3 = i + 1;
                double[] dArr2 = dArr;
                int length = dArr.length;
                if (i3 == length) {
                    dArr = new double[length + (length >> 1)];
                    System.arraycopy(dArr2, 0, dArr, 0, i);
                }
                int i4 = i;
                i++;
                dArr[i4] = latLng3.A01;
                if (jkgA012 != null) {
                    QXI qxi2 = new QXI();
                    qxi2.A01 = latLng3;
                    qxi2.A02 = jkgA012;
                    qxi2.A03 = (String) locationMapCardDialogFragment.A09.get(i2);
                    float[] fArr = qxi2.A07;
                    fArr[0] = 0.5f;
                    fArr[1] = 1.0f;
                    interfaceC44620Kze.A6b(qxi2);
                }
            }
            int i5 = 1;
            if (i <= 1) {
                d = i == 0 ? 0.0d : dArr[0];
                latLng = new LatLng(d2, d);
            } else {
                Arrays.sort(dArr, 0, i);
                d = dArr[i - 1];
                double d5 = dArr[0];
                double d6 = (d5 - d) + 360.0d;
                do {
                    double d7 = dArr[i5 - 1];
                    double d8 = dArr[i5];
                    double d9 = d8 - d7;
                    if (d9 > d6) {
                        d6 = d9;
                        d = d7;
                        d5 = d8;
                    }
                    i5++;
                } while (i5 < i);
                latLng = new LatLng(d2, d5);
            }
            c41619JkZA00 = C41619JkZ.A01(new LatLngBounds(latLng, new LatLng(d3, d)), 100);
        }
        interfaceC44620Kze.Bke(c41619JkZA00);
    }
}
