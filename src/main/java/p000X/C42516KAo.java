package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.android.maps.model.LatLng;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.facebook.user.model.UserKey;
import java.util.Iterator;

/* renamed from: X.KAo */
/* loaded from: classes8.dex */
public final class C42516KAo implements InterfaceC55673Rma {

    /* renamed from: $t */
    public final int f2382$t;
    public final Object A00;

    public C42516KAo(Object obj, int i) {
        this.f2382$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55673Rma
    public boolean CDl(L0G l0g) {
        RecyclerView recyclerView;
        if (this.f2382$t == 0) {
            Object objBHm = l0g.BHm();
            if (!(objBHm instanceof UserKey)) {
                return false;
            }
            AnonymousClass001.A09().post(new KUV(this, ((UserKey) objBHm).f3830id));
            return true;
        }
        C24750yX.A0G(l0g, 0);
        LatLng latLngB6e = l0g.B6e();
        C24750yX.A0C(latLngB6e);
        LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = (LocationMultiLocationMapCardDialogFragment) this.A00;
        LocationMultiLocationMapCardDialogFragment.A06(latLngB6e, locationMultiLocationMapCardDialogFragment);
        Iterator it = locationMultiLocationMapCardDialogFragment.A04.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (C24750yX.areEqual(((MultiLocationDirectionViewModel) it.next()).A05, l0g.BEa())) {
                if (i == -1 || (recyclerView = locationMultiLocationMapCardDialogFragment.A00) == null) {
                    return true;
                }
                recyclerView.A0z(i);
                return true;
            }
            i++;
        }
        return true;
    }
}
