package p000X;

import android.content.Context;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TCW {
    public Context A00;
    public FbSharedPreferences A01;
    public boolean A02;

    @NeverInline
    public static final TCW A00() {
        TCW tcw = new TCW();
        Context context = (Context) AbstractC272018e.A06(66026);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        tcw.A00 = context;
        tcw.A01 = fbSharedPreferences;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tcw;
    }
}
