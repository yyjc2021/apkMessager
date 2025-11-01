package p000X;

import android.os.IBinder;
import android.preference.PreferenceScreen;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity;
import com.facebook.messaging.location.addresspicker.AddressPickerLocationDialogFragment;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.picker.LocationPickerDialogFragment;
import com.google.common.base.Preconditions;

/* renamed from: X.GbE */
/* loaded from: classes7.dex */
public final class C34541GbE implements InterfaceC44411KwF {

    /* renamed from: $t */
    public final int f1807$t;
    public final Object A00;
    public final Object A01;

    public C34541GbE(InputMethodManager inputMethodManager, C30601EVp c30601EVp, int i) {
        this.f1807$t = i;
        if (2 - i != 0) {
            this.A00 = inputMethodManager;
            this.A01 = c30601EVp;
        } else {
            this.A01 = c30601EVp;
            this.A00 = inputMethodManager;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0071  */
    @Override // p000X.InterfaceC44411KwF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CNa(String str) {
        NearbyPlace nearbyPlace;
        C30601EVp c30601EVp;
        String str2 = str;
        switch (this.f1807$t) {
            case 0:
                MessengerInternalBasePreferenceActivity messengerInternalBasePreferenceActivity = (MessengerInternalBasePreferenceActivity) this.A01;
                PreferenceScreen preferenceScreen = (PreferenceScreen) this.A00;
                if (str == null) {
                    str2 = "";
                }
                MessengerInternalBasePreferenceActivity.A06(preferenceScreen, messengerInternalBasePreferenceActivity, str2);
                return;
            case 1:
                LocationPickerDialogFragment locationPickerDialogFragment = (LocationPickerDialogFragment) this.A00;
                AbstractC51642Owp abstractC51642Owp = locationPickerDialogFragment.A00;
                Preconditions.checkNotNull(abstractC51642Owp);
                abstractC51642Owp.A1a(str2);
                if (locationPickerDialogFragment.A02) {
                    AbstractC51642Owp abstractC51642Owp2 = locationPickerDialogFragment.A00;
                    if (locationPickerDialogFragment instanceof AddressPickerLocationDialogFragment) {
                        C24750yX.A0G(str2, 0);
                        nearbyPlace = str2.length() != 0 ? new NearbyPlace(null, null, null, null, null, null, AbstractC10760Rg.A0Z(str2, "_free_form_id"), str2, null, true, false, false) : null;
                    }
                    abstractC51642Owp2.A1Z(nearbyPlace);
                    return;
                }
                return;
            case 2:
                c30601EVp = (C30601EVp) this.A01;
                if (!c30601EVp.isAdded()) {
                    return;
                }
                break;
            case 3:
                c30601EVp = (C30601EVp) this.A01;
                break;
            default:
                C24750yX.A0G(str2, 0);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC165627oS.A0W(str2, 0), "updateState:MessengerSearchBar.updateQuery");
                }
                InterfaceC44610KzU interfaceC44610KzU = (InterfaceC44610KzU) this.A01;
                if (interfaceC44610KzU != null) {
                    interfaceC44610KzU.CZJ(str2);
                    return;
                }
                return;
        }
        c30601EVp.A1Y(str2);
    }

    @Override // p000X.InterfaceC44411KwF
    public boolean onQueryTextSubmit(String str) {
        boolean z;
        InputMethodManager inputMethodManager;
        IBinder windowToken;
        switch (this.f1807$t) {
            case 0:
                return false;
            case 1:
                ((View) this.A01).clearFocus();
                return true;
            case 2:
                Fragment fragment = (Fragment) this.A01;
                z = false;
                z = false;
                if (fragment.isAdded()) {
                    inputMethodManager = (InputMethodManager) this.A00;
                    View view = fragment.mView;
                    Preconditions.checkNotNull(view);
                    windowToken = view.getWindowToken();
                    inputMethodManager.hideSoftInputFromWindow(windowToken, z ? 1 : 0);
                }
                return z;
            case 3:
                inputMethodManager = (InputMethodManager) this.A00;
                View view2 = ((Fragment) this.A01).mView;
                Preconditions.checkNotNull(view2);
                windowToken = view2.getWindowToken();
                z = false;
                inputMethodManager.hideSoftInputFromWindow(windowToken, z ? 1 : 0);
                return z;
            default:
                z = false;
                C24750yX.A0G(str, 0);
                InterfaceC44610KzU interfaceC44610KzU = (InterfaceC44610KzU) this.A01;
                if (interfaceC44610KzU != null) {
                    return interfaceC44610KzU.CNc();
                }
                return z;
        }
    }

    public C34541GbE(Object obj, Object obj2, int i) {
        this.f1807$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
