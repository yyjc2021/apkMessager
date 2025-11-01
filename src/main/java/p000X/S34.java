package p000X;

import android.content.Context;
import android.os.Handler;
import android.preference.Preference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S34 extends Preference {
    public Handler A00;
    public InterfaceC76673fl A01;
    public C59282m8 A02;
    public C48D A03;

    public static final S34 A00(C45U c45u) {
        S34 s34 = new S34((Context) AbstractC272018e.A09(null, 66026));
        s34.A03 = null;
        s34.A00 = (Handler) AbstractC272018e.A09(s34.A01, 16396);
        s34.A01 = c45u.BBz();
        s34.A02 = (C59282m8) C272118f.A01(16860);
        s34.setOnPreferenceClickListener(new TXh(s34, 0));
        s34.setTitle(2132030904);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s34;
    }
}
