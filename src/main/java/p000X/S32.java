package p000X;

import android.content.Context;
import android.preference.Preference;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S32 extends Preference {
    public C49Y A00;

    public static final S32 A00() {
        S32 s32 = new S32((Context) AbstractC272018e.A06(66026));
        s32.A00 = (C49Y) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 65622);
        s32.setOnPreferenceClickListener(new TXh(s32, 2));
        s32.setTitle(2132030906);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s32;
    }
}
