package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.AuD */
/* loaded from: classes6.dex */
public final class C22941AuD {
    public QuickPromotionFolderInterstitialImplementation A00;
    public Object A01;
    public final Context A02;
    public final C0X0 A03;
    public final LifecycleOwner A04;
    public final FbUserSession A05;
    public final C4H2 A06 = C1Y9.A02;
    public final C1YE A07 = C1YE.A01;
    public final C3GX A08;
    public final ParcelableSecondaryData A09;

    public C22941AuD(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C3GX c3gx, ParcelableSecondaryData parcelableSecondaryData) {
        this.A02 = context;
        this.A03 = c0x0;
        this.A05 = fbUserSession;
        this.A04 = lifecycleOwner;
        this.A08 = c3gx;
        this.A09 = parcelableSecondaryData;
    }
}
