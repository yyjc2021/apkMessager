package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Arl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22793Arl {
    public final C22792Ark A00;

    @NeverInline
    public C22793Arl(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        this.A00 = new C22792Ark(context, fbUserSession, interfaceC875145m, threadKey, parcelableSecondaryData);
    }
}
