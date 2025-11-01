package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Joiner;

/* renamed from: X.A0q */
/* loaded from: classes5.dex */
public final class C21062A0q {
    public static final Joiner A03 = new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
    public final FbSharedPreferences A00;
    public final C40691qE A01;
    public final C0K4 A02;

    public C21062A0q() {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C40691qE c40691qE = (C40691qE) C272118f.A01(16691);
        C18P.A1I(fbSharedPreferencesA0W, c40691qE);
        this.A00 = fbSharedPreferencesA0W;
        this.A01 = c40691qE;
        this.A02 = AnonymousClass016.A01(new C55321RfK(this, 40));
    }
}
