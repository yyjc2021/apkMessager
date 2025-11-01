package p000X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Cxd */
/* loaded from: classes6.dex */
public final class C27563Cxd {
    public final LiveData A00(CommunityMessagingCommunityType communityMessagingCommunityType) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        DGL.A01(Transformations.distinctUntilChanged((LiveData) AbstractC272018e.A05(82926)), mediatorLiveData, new C29706Dwz(33, communityMessagingCommunityType, mediatorLiveData), 51);
        return Transformations.distinctUntilChanged(mediatorLiveData);
    }

    public final LiveData A01(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        DGL.A01(Transformations.distinctUntilChanged((LiveData) AbstractC272018e.A05(82926)), mediatorLiveData, new C22395Akv(mediatorLiveData, 18), 51);
        return Transformations.distinctUntilChanged(mediatorLiveData);
    }
}
