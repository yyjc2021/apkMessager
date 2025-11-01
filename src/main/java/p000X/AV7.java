package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class AV7 implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPhotoMessageItem$checkSharedByBlockedUser$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C40881JWk A03;
    public final /* synthetic */ DefaultPhotoMessageItem A04;

    public AV7(Context context, FbUserSession fbUserSession, C273418w c273418w, C40881JWk c40881JWk, DefaultPhotoMessageItem defaultPhotoMessageItem) {
        this.A04 = defaultPhotoMessageItem;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = c273418w;
        this.A03 = c40881JWk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2BR c2brA0L = AbstractC165617oR.A0L(this.A02);
        UserKey userKeyBDY = this.A04.BDY();
        c2brA0L.A00(this.A00, this.A01, userKeyBDY).A02(new C21195ABz(this.A03, 2));
    }
}
