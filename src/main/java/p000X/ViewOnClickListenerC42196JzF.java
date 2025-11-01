package p000X;

import android.view.View;
import com.facebook.android.maps.model.LatLng;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import java.util.ArrayList;

/* renamed from: X.JzF */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42196JzF implements View.OnClickListener {
    public final /* synthetic */ LocationMapCardDialogFragment A00;

    public ViewOnClickListenerC42196JzF(LocationMapCardDialogFragment locationMapCardDialogFragment) {
        this.A00 = locationMapCardDialogFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1659655125);
        ReqContext reqContextA04 = C03H.A04("LocationMapCardDialogFragment", ReqContextTypeResolver.resolveName("ui_components"));
        LocationMapCardDialogFragment locationMapCardDialogFragment = this.A00;
        try {
            C9YT c9yt = locationMapCardDialogFragment.A01;
            ArrayList arrayList = locationMapCardDialogFragment.A08;
            if (!arrayList.isEmpty() && c9yt != null) {
                Object obj = arrayList.get(0);
                C24750yX.A0C(obj);
                LatLng latLng = (LatLng) obj;
                GPg gPg = (GPg) C273418w.A0D(locationMapCardDialogFragment.A0B);
                if (locationMapCardDialogFragment.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                GPg.A01(locationMapCardDialogFragment.getContext(), gPg, null, null, latLng.A00, latLng.A01);
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            C0DX.A0B(-1070441206, iA05);
        } catch (Throwable th) {
            try {
                C0DX.A0B(-1322303423, iA05);
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                C0DX.A0B(2080438374, iA05);
                throw th2;
            }
        }
    }
}
