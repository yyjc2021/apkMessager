package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.DiA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28873DiA implements Runnable {
    public static final String __redex_internal_original_name = "CommunityProfileComponentSpec$onCreateInitialState$1";
    public final /* synthetic */ LifecycleOwner A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ User A03;
    public final /* synthetic */ ParcelableSecondaryData A04;

    public RunnableC28873DiA(LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C41681s6 c41681s6, User user, ParcelableSecondaryData parcelableSecondaryData) {
        this.A02 = c41681s6;
        this.A01 = fbUserSession;
        this.A03 = user;
        this.A04 = parcelableSecondaryData;
        this.A00 = lifecycleOwner;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        C41681s6 c41681s6 = this.A02;
        FbUserSession fbUserSession = this.A01;
        User user = this.A03;
        ParcelableSecondaryData parcelableSecondaryData = this.A04;
        LifecycleOwner lifecycleOwner = this.A00;
        Community community = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null);
        Long lA0c = (community == null || (str3 = community.A0T) == null) ? null : C18O.A0c(str3);
        D3p d3p = (D3p) AbstractC272018e.A05(82534);
        Context contextA00 = C41681s6.A00(c41681s6);
        String str4 = user.A17;
        DGL.A00(lifecycleOwner, d3p.A01(contextA00, fbUserSession, lA0c, C18O.A0Z(), AbstractC93734aB.A09(str4)), C29968E3j.A00(c41681s6, 8), 21);
        Community community2 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null);
        Long lA0c2 = null;
        Long lA0c3 = (community2 == null || (str2 = community2.A0T) == null) ? null : C18O.A0c(str2);
        Community community3 = (Community) ParcelableSecondaryData.A01(parcelableSecondaryData, Community.class, null);
        if (community3 != null && (str = community3.A0U) != null) {
            lA0c2 = C18O.A0c(str);
        }
        C177708Wo c177708WoA0Z = AbstractC22358AkJ.A0Z(fbUserSession);
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c177708WoA0Z.A01 = mutableLiveDataA0A;
        c177708WoA0Z.A05(contextA00, lA0c3, lA0c2, AbstractC93734aB.A09(str4), 0L);
        DGL.A00(lifecycleOwner, mutableLiveDataA0A, C29968E3j.A00(c41681s6, 7), 21);
    }
}
