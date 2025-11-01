package p000X;

import android.preference.Preference;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.LId, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44992LId extends Preference {
    public FbUserSession A00;
    public C49722Nvg A01;
    public Object A02;

    @Override // android.preference.Preference
    public View getView(View view, ViewGroup viewGroup) {
        return (View) this.A01.BNu(view, viewGroup, this.A02);
    }
}
