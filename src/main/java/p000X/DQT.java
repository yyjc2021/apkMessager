package p000X;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.facebook.messaging.storagemanagement.mediamanager.fragment.FullScreenMediaViewFragment;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class DQT implements E8B {
    public final /* synthetic */ C23324B3t A00;

    public DQT(C23324B3t c23324B3t) {
        this.A00 = c23324B3t;
    }

    @Override // p000X.E8B
    public void CEF(MediaItem mediaItem) {
        C24750yX.A0G(mediaItem, 0);
        C23324B3t c23324B3t = this.A00;
        D9E d9e = c23324B3t.A02;
        String str = "viewData";
        if (d9e != null) {
            CKC ckc = (CKC) d9e.A05.getValue();
            if (ckc == null) {
                return;
            }
            int iOrdinal = ckc.ordinal();
            if (iOrdinal == 3) {
                C27606CyT c27606CyT = c23324B3t.A01;
                if (c27606CyT == null) {
                    str = "mediaManagerLogger";
                } else {
                    if (c23324B3t.A00 != null) {
                        c27606CyT.A00("MEDIA_MANAGER_OPEN_SINGLE_MEDIA_VIEWER");
                        FullScreenMediaViewFragment fullScreenMediaViewFragment = new FullScreenMediaViewFragment();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("media_item_key", mediaItem);
                        fullScreenMediaViewFragment.setArguments(bundleA0G);
                        fullScreenMediaViewFragment.A00 = c23324B3t.requireActivity();
                        fullScreenMediaViewFragment.A0x(c23324B3t.mFragmentManager, C23324B3t.__redex_internal_original_name);
                        return;
                    }
                    str = "fbUserSession";
                }
            } else {
                if (iOrdinal != 4) {
                    return;
                }
                D9E d9e2 = c23324B3t.A02;
                if (d9e2 != null) {
                    if (d9e2.A05.getValue() == CKC.A06) {
                        MutableLiveData mutableLiveData = d9e2.A04;
                        List listA0t = (List) mutableLiveData.getValue();
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        if (listA0t.indexOf(mediaItem) >= 0) {
                            for (Object obj : listA0t) {
                                AbstractC22358AkJ.A1V(((MediaItem) obj).A0D, mediaItem.A0D, obj, arrayListA0t);
                            }
                        } else {
                            arrayListA0t.addAll(listA0t);
                            arrayListA0t.add(mediaItem);
                        }
                        AbstractC22357AkI.A0G(d9e2.A07).A00(mutableLiveData, arrayListA0t);
                        return;
                    }
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
