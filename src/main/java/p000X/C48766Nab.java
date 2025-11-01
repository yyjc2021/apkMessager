package p000X;

import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nab, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48766Nab implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LIW A01;
    public final /* synthetic */ String A02;

    public C48766Nab(FbUserSession fbUserSession, LIW liw, String str) {
        this.A01 = liw;
        this.A00 = fbUserSession;
        this.A02 = str;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        LIW liw = this.A01;
        C49434NoB c49434NoB = (C49434NoB) liw.A02.get();
        FbUserSession fbUserSession = this.A00;
        c49434NoB.A00(liw.A00, EnumC46640MIw.BOTTOM_SHEET, fbUserSession, "PROFILE_SOMEONE_ELSE", "REPORT_BUTTON_CLICKED", this.A02, AbstractC36434HSp.A00(236));
        return true;
    }
}
