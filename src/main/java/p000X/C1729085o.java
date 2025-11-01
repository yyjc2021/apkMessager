package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.85o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1729085o implements InterfaceC22189AhI {
    public final C273418w A00;
    public final Integer A01;

    @NeverInline
    public C1729085o(FbUserSession fbUserSession, Integer num) {
        C18P.A1I(fbUserSession, num);
        this.A01 = num;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 66092);
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g B3z(Context context, Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g B59(Context context, Photo photo) {
        C24750yX.A0G(photo, 1);
        return ((AbstractC188088tg) this.A00.A00.get()).A00(context, this.A01, photo);
    }

    @Override // p000X.InterfaceC22189AhI
    public C1282862g BAz(Context context, Integer num, Integer num2) {
        return null;
    }
}
