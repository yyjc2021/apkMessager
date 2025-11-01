package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.LBn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44908LBn {
    public final OY2 A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C44908LBn(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, String str) {
        OY2 c44905LBj;
        switch (str.hashCode()) {
            case -1808614382:
                if (str.equals("Status")) {
                    c44905LBj = new C44903LBh(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC165037nE);
                    break;
                }
                throw C18P.A0h(str);
            case -808188776:
                if (str.equals("ActivityBanners")) {
                    c44905LBj = new C44904LBi(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC165037nE);
                    break;
                }
                throw C18P.A0h(str);
            case 216502683:
                if (str.equals("ContextBanner")) {
                    c44905LBj = new C22799Arr(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC165037nE);
                    break;
                }
                throw C18P.A0h(str);
            case 1675988445:
                if (str.equals("QuickPromotions")) {
                    c44905LBj = new C44905LBj(context, fbUserSession, abstractC90674Kz, threadKey, interfaceC165037nE);
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = c44905LBj;
    }
}
