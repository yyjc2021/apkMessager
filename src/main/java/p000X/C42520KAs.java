package p000X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.facebook.android.maps.model.LatLng;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KAs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42520KAs implements InterfaceC55675Rmc {
    public final /* synthetic */ LocationMultiLocationMapCardDialogFragment A00;

    public C42520KAs(LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment) {
        this.A00 = locationMultiLocationMapCardDialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0189  */
    @Override // p000X.InterfaceC55675Rmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        C41619JkZ c41619JkZ;
        long jUptimeMillis;
        long j;
        Iterator itA10;
        long jUptimeMillis2;
        long j2;
        Iterator itA102;
        C24750yX.A0G(interfaceC44620Kze, 0);
        LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = this.A00;
        locationMultiLocationMapCardDialogFragment.A02 = interfaceC44620Kze;
        int size = locationMultiLocationMapCardDialogFragment.A04.size();
        List<MultiLocationDirectionViewModel> list = locationMultiLocationMapCardDialogFragment.A04;
        if (size == 1) {
            MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) AbstractC12100Xa.A0U(list);
            int iAYk = AbstractC165627oS.A0o(locationMultiLocationMapCardDialogFragment.A09).AYk();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("hue_");
            sbA0k.append(240.0f);
            sbA0k.append("_textColor_");
            String strA1A = AbstractC93734aB.A1A(sbA0k, iAYk);
            HashMap map = AbstractC41948JsI.A03;
            Reference reference = (Reference) map.get(strA1A);
            JKG jkg = null;
            if (reference == null || (jkgA00 = (JKG) reference.get()) == null) {
                Bitmap bitmapA00 = AbstractC41157Jd7.A00(null, iAYk);
                if (bitmapA00 != null) {
                    JKG jkgA00 = JKG.A00(bitmapA00, strA1A, map);
                    jUptimeMillis2 = SystemClock.uptimeMillis();
                    j2 = AbstractC41948JsI.A01;
                    if (j2 < 600000 || j2 == 0) {
                        AbstractC41948JsI.A01 = jUptimeMillis2;
                        itA102 = AnonymousClass001.A10(map);
                        while (itA102.hasNext()) {
                            if (((Reference) C18P.A0g(itA102)).get() == null) {
                                itA102.remove();
                            }
                        }
                    }
                    jkg = jkgA00;
                }
                LatLng latLng = new LatLng(multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01);
                if (jkg != null) {
                    QXI qxi = new QXI();
                    qxi.A01 = latLng;
                    qxi.A02 = jkg;
                    qxi.A03 = multiLocationDirectionViewModel.A05;
                    interfaceC44620Kze.A6b(qxi);
                }
                c41619JkZ = new C41619JkZ();
                c41619JkZ.A01 = 1;
                c41619JkZ.A03 = latLng;
            } else {
                jUptimeMillis2 = SystemClock.uptimeMillis();
                j2 = AbstractC41948JsI.A01;
                if (j2 < 600000) {
                    AbstractC41948JsI.A01 = jUptimeMillis2;
                    itA102 = AnonymousClass001.A10(map);
                    while (itA102.hasNext()) {
                    }
                    jkg = jkgA00;
                    LatLng latLng2 = new LatLng(multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01);
                    if (jkg != null) {
                    }
                    c41619JkZ = new C41619JkZ();
                    c41619JkZ.A01 = 1;
                    c41619JkZ.A03 = latLng2;
                }
            }
        } else {
            double d = 90.0d;
            double d2 = -90.0d;
            int i = 0;
            double[] dArr = new double[4];
            for (MultiLocationDirectionViewModel multiLocationDirectionViewModel2 : list) {
                int iAYk2 = AbstractC165627oS.A0o(locationMultiLocationMapCardDialogFragment.A09).AYk();
                int i2 = multiLocationDirectionViewModel2.A02;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("hue_");
                sbA0k2.append(240.0f);
                sbA0k2.append("_textColor_");
                sbA0k2.append(iAYk2);
                sbA0k2.append("_number_");
                String strA1A2 = AbstractC93734aB.A1A(sbA0k2, i2);
                HashMap map2 = AbstractC41948JsI.A03;
                Reference reference2 = (Reference) map2.get(strA1A2);
                JKG jkg2 = null;
                if (reference2 == null || (jkgA00 = (JKG) reference2.get()) == null) {
                    Bitmap bitmapA002 = AbstractC41157Jd7.A00(String.valueOf(i2), iAYk2);
                    if (bitmapA002 != null) {
                        JKG jkgA002 = JKG.A00(bitmapA002, strA1A2, map2);
                        jUptimeMillis = SystemClock.uptimeMillis();
                        j = AbstractC41948JsI.A01;
                        if (j < 600000 || j == 0) {
                            AbstractC41948JsI.A01 = jUptimeMillis;
                            itA10 = AnonymousClass001.A10(map2);
                            while (itA10.hasNext()) {
                                if (((Reference) C18P.A0g(itA10)).get() == null) {
                                    itA10.remove();
                                }
                            }
                        }
                        jkg2 = jkgA002;
                    }
                } else {
                    jUptimeMillis = SystemClock.uptimeMillis();
                    j = AbstractC41948JsI.A01;
                    if (j < 600000) {
                        AbstractC41948JsI.A01 = jUptimeMillis;
                        itA10 = AnonymousClass001.A10(map2);
                        while (itA10.hasNext()) {
                        }
                        jkg2 = jkgA002;
                    }
                }
                LatLng latLng3 = new LatLng(multiLocationDirectionViewModel2.A00, multiLocationDirectionViewModel2.A01);
                double d3 = latLng3.A00;
                if (d3 > d2) {
                    d2 = d3;
                }
                if (d3 < d) {
                    d = d3;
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
                if (jkg2 != null) {
                    QXI qxi2 = new QXI();
                    qxi2.A01 = latLng3;
                    qxi2.A02 = jkg2;
                    qxi2.A03 = multiLocationDirectionViewModel2.A05;
                    interfaceC44620Kze.A6b(qxi2);
                }
            }
            MultiLocationDirectionViewModel multiLocationDirectionViewModel3 = (MultiLocationDirectionViewModel) AbstractC12100Xa.A0U(list);
            LatLng latLng4 = new LatLng(multiLocationDirectionViewModel3.A00, multiLocationDirectionViewModel3.A01);
            c41619JkZ = new C41619JkZ();
            c41619JkZ.A01 = 1;
            c41619JkZ.A03 = latLng4;
        }
        interfaceC44620Kze.Bke(c41619JkZ);
        C41619JkZ c41619JkZ2 = new C41619JkZ();
        c41619JkZ2.A01 = 10;
        c41619JkZ2.A00 = 14.0f;
        interfaceC44620Kze.Bke(c41619JkZ2);
        interfaceC44620Kze.D26(new C42516KAo(locationMultiLocationMapCardDialogFragment, 1));
        FragmentActivity activity = locationMultiLocationMapCardDialogFragment.getActivity();
        if (activity != null) {
            Integer num = C0RG.A00;
            C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
            LocationPermissionRequest locationPermissionRequest = new LocationPermissionRequest(num, "LocationMultiLocationMapCardDialogFragment", false);
            C273418w.A0G(locationMultiLocationMapCardDialogFragment.A08);
            if (locationMultiLocationMapCardDialogFragment.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            AbstractC38772IYj abstractC38772IYjA00 = C41816Jo9.A00(activity);
            locationMultiLocationMapCardDialogFragment.A03 = abstractC38772IYjA00;
            abstractC38772IYjA00.A02(new C42545KBr(interfaceC44620Kze, 1), locationPermissionRequest);
        }
    }
}
