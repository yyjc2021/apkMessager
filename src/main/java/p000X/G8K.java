package p000X;

import android.R;
import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class G8K {
    public final C0M4 A00 = C271918d.A00(68401);

    public void A00(Context context, MigColorScheme migColorScheme, User user) {
        String str = user.A1S;
        if (str == null || str.isEmpty()) {
            str = user.A0a.displayName;
        }
        this.A00.get();
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132029504);
        c23061AwO.A0J(C18O.A0f(context, str, 2132029503));
        c23061AwO.A0C(GUS.A00(this, 76), R.string.ok);
        c23061AwO.A03();
    }
}
