package p000X;

import android.content.Context;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class LIh extends Preference {
    public C0M4 A00;
    public C0M4 A01;
    public final Context A02;
    public final FbUserSession A03;

    public LIh(FbUserSession fbUserSession, Context context) {
        super(context);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A00 = AbstractC36439HSu.A0Q();
        this.A01 = C271818c.A00(101306);
        C48772Nah.A00(this, 2);
        setTitle(2132030899);
    }
}
