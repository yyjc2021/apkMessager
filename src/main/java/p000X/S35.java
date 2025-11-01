package p000X;

import android.content.Context;
import android.os.Handler;
import android.preference.Preference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S35 extends Preference {
    public Handler A00;
    public C49Y A01;
    public InterfaceC76673fl A02;
    public InterfaceC879347t A03;
    public C41791sH A04;

    public static final S35 A00(C45U c45u) {
        S35 s35 = new S35((Context) AbstractC272018e.A06(66026));
        s35.A04 = (C41791sH) C272118f.A01(16703);
        s35.A00 = (Handler) AbstractC272018e.A09(s35.A02, 16396);
        s35.A02 = c45u.BBz();
        s35.A01 = (C49Y) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 65622);
        s35.setOnPreferenceClickListener(new TXh(s35, 3));
        s35.setTitle(2132030907);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s35;
    }
}
