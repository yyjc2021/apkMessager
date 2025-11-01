package p000X;

import android.content.Context;
import android.preference.Preference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S31 extends Preference {
    public C49Y A00;

    public static final S31 A00() {
        S31 s31 = new S31((Context) AbstractC272018e.A06(66026));
        s31.A00 = (C49Y) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 65622);
        s31.setOnPreferenceClickListener(new TXh(s31, 1));
        s31.setTitle(2132030905);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s31;
    }
}
