package p000X;

import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes9.dex */
public final class NQg implements DialogInterface.OnClickListener {
    public final /* synthetic */ DialogInterface.OnClickListener A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MVO A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public NQg(DialogInterface.OnClickListener onClickListener, FbUserSession fbUserSession, MVO mvo, String str, String str2) {
        this.A02 = mvo;
        this.A01 = fbUserSession;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = onClickListener;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MVO mvo = this.A02;
        C136166Zx.A01(mvo.A03, "dismiss_participants_dialog", this.A03, this.A04);
        FbSharedPreferences fbSharedPreferences = mvo.A04;
        C28051Cd c28051Cd = C1DM.A4C;
        int iA05 = C18N.A05(fbSharedPreferences, c28051Cd);
        int i2 = iA05 != 0 ? iA05 * 2 : 1;
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Ck8(c28051Cd, Math.min(i2, 32));
        c48cEdit.commit();
        this.A00.onClick(dialogInterface, i);
    }
}
