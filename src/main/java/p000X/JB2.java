package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.bindings.LocationSharingNuxFragment;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.facebook.messaging.locationpermission.launcher.LocationPermissionHeadlessActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Locale;

/* loaded from: classes8.dex */
public abstract class JB2 {
    public void A00(C37744Hvw c37744Hvw) {
        if (this instanceof C38760IXx) {
            C38760IXx c38760IXx = (C38760IXx) this;
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c38760IXx.A00);
            LocationSharingNuxFragment locationSharingNuxFragment = new LocationSharingNuxFragment();
            locationSharingNuxFragment.A00 = new C40725JPu(c37744Hvw, c38760IXx);
            c0a7A0L.A0R(locationSharingNuxFragment, "LocationSharingNuxFragment");
            c0a7A0L.A07();
        }
    }

    public void A01(C37744Hvw c37744Hvw, Integer num, String str, boolean z) {
        String str2;
        if (this instanceof C38760IXx) {
            C38760IXx c38760IXx = (C38760IXx) this;
            Integer num2 = C0RG.A00;
            C2N6.A07(num2, Property.SYMBOL_Z_ORDER_SOURCE);
            switch (num.intValue()) {
                case 0:
                    str2 = "NUX";
                    break;
                case 1:
                    str2 = "MAP_VIEW";
                    break;
                case 2:
                    str2 = "LIVE_LOCATION_BUTTON";
                    break;
                case 3:
                    str2 = "CURRENT_LOCATION_BUTTON";
                    break;
                default:
                    str2 = "SEARCH";
                    break;
            }
            LocationPermissionRequest locationPermissionRequest = new LocationPermissionRequest(num2, str2.toLowerCase(Locale.US), z);
            Fragment fragment = c38760IXx.A00;
            if (fragment.getActivity() != null) {
                AbstractC272018e.A05(115410);
                AbstractC38772IYj abstractC38772IYjA01 = C41816Jo9.A01(fragment);
                c38760IXx.A04 = abstractC38772IYjA01;
                abstractC38772IYjA01.A02(new C42544KBq(c38760IXx, Boolean.valueOf("m_armadillo_thread".equalsIgnoreCase(c37744Hvw.A0N))), locationPermissionRequest);
                return;
            }
            if (num == C0RG.A0C) {
                FbUserSession fbUserSession = c38760IXx.A02;
                Context contextRequireContext = fragment.requireContext();
                ThreadKey threadKeyA01 = C8A2.A01(str);
                C24750yX.A0G(fbUserSession, 0);
                Intent intentA0E = C18N.A0E(contextRequireContext, LocationPermissionHeadlessActivity.class);
                intentA0E.putExtra("location_permission_request", locationPermissionRequest);
                FiV.A00(contextRequireContext, intentA0E, threadKeyA01, AnonymousClass000.A00(7), "permissions_flow");
                AbstractC10200Or.A09(contextRequireContext, intentA0E);
            }
        }
    }

    public void A02(Integer num) {
        InterfaceC44599KzJ interfaceC44599KzJ;
        if (!(this instanceof C38760IXx) || (interfaceC44599KzJ = ((C38760IXx) this).A03) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 2 || iIntValue == 3 || iIntValue == 4 || iIntValue == 5) {
            interfaceC44599KzJ.AOh(null, C0RG.A0j);
        }
    }

    public void A03(String str, double d, double d2) {
        if (this instanceof C38760IXx) {
            GPg.A01(((C38760IXx) this).A00.requireContext(), (GPg) C272118f.A01(101253), str, null, d, d2);
        }
    }
}
