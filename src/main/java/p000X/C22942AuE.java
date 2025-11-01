package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.AuE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22942AuE {
    public final C22941AuD A00;

    public C22942AuE(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, C3GX c3gx, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        this.A00 = new C22941AuD(context, c0x0, lifecycleOwner, fbUserSession, c3gx, parcelableSecondaryData);
    }
}
