package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;

/* renamed from: X.MXr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46950MXr {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public C6WE A02;
    public NjN A03;
    public String A04;

    public void A00(Context context, Bundle bundle, FbUserSession fbUserSession, User user) {
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("p2p_payment_data");
            Parcelable parcelable2 = bundle.getParcelable("p2p_payment_config");
            if (parcelable != null && parcelable2 != null) {
                NjN njN = this.A03;
                C2AH c2ahA00 = L7T.A00(njN.A07(fbUserSession, null), njN, 46);
                C1E6.A0C(this.A00, new C49937O4w(8, context, parcelable, fbUserSession, parcelable2, this, user), c2ahA00);
                return;
            }
        }
        AbstractC48732NOf.A03(fbUserSession, context);
    }
}
