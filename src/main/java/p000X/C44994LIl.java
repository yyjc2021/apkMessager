package p000X;

import android.content.Context;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.preference.PreferenceManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.LIl */
/* loaded from: classes9.dex */
public final class C44994LIl extends PreferenceCategory {
    public final C273418w A00;

    public C44994LIl() {
        super(FbInjector.A00());
        this.A00 = C273518x.A00(49291);
    }

    @Override // android.preference.Preference
    public void onAttachedToHierarchy(PreferenceManager preferenceManager) {
        super.onAttachedToHierarchy(preferenceManager);
        Context context = getContext();
        setTitle("Video Cache");
        Preference preference = new Preference(context);
        preference.setTitle("Clear Video Cache");
        preference.setSummary("Clears video cache, prefetch, metadata and general cache used by ExoPlayer service");
        C48772Nah.A01(preference, this, 14);
        addPreference(preference);
    }
}
