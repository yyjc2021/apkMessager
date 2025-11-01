package p000X;

import android.content.Context;
import android.location.Location;
import android.widget.TextView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import com.facebook.messaging.livelocation.static_map.LocationMapCardView;
import java.util.ArrayList;

/* renamed from: X.KAp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42517KAp implements InterfaceC55674Rmb {
    public final /* synthetic */ LocationMapCardDialogFragment A00;

    public C42517KAp(LocationMapCardDialogFragment locationMapCardDialogFragment) {
        this.A00 = locationMapCardDialogFragment;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005e, code lost:
    
        if (r6.length() == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0099, code lost:
    
        if (r6.length() == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        r0 = new java.lang.Object[]{r6, r2};
     */
    @Override // p000X.InterfaceC55674Rmb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CGg(Location location) {
        String strA01;
        int i;
        Object[] objArr;
        C24750yX.A0G(location, 0);
        LocationMapCardDialogFragment locationMapCardDialogFragment = this.A00;
        ArrayList arrayList = locationMapCardDialogFragment.A08;
        if (arrayList.isEmpty() || arrayList.get(0) == null || locationMapCardDialogFragment.A04 == null) {
            return;
        }
        Location location2 = new Location("");
        location2.setLatitude(((LatLng) locationMapCardDialogFragment.A08.get(0)).A00);
        location2.setLongitude(((LatLng) locationMapCardDialogFragment.A08.get(0)).A01);
        String str = locationMapCardDialogFragment.A05;
        Context contextRequireContext = locationMapCardDialogFragment.requireContext();
        int iIntValue = AbstractC18400mB.A00.A00().intValue();
        float fDistanceTo = location.distanceTo(location2);
        if (iIntValue != 1) {
            strA01 = AbstractC41088Jbx.A00(fDistanceTo);
            i = str != null ? 2132022977 : 2132022978;
            i = 2132021775;
            objArr = new Object[]{strA01};
        } else {
            strA01 = AbstractC41088Jbx.A01(fDistanceTo);
            if (str != null) {
            }
            i = 2132021776;
            objArr = new Object[]{strA01};
        }
        String string = contextRequireContext.getString(i, objArr);
        C24750yX.A0C(string);
        LocationMapCardView locationMapCardView = (LocationMapCardView) locationMapCardDialogFragment.A04;
        if (locationMapCardView == null || string.length() == 0) {
            return;
        }
        TextView textView = locationMapCardView.A01;
        if (textView != null) {
            textView.setText(string);
            TextView textView2 = locationMapCardView.A01;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
        }
        C24750yX.A0O("subtitle");
        throw C0RU.createAndThrow();
    }
}
