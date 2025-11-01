package p000X;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AJc implements InterfaceC164507mI {
    public static final String[] A02 = {"application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.mspowerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"};
    public Fragment A00;
    public FbUserSession A01;

    private final void A00() {
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(197));
        intentA08.setType("*/*");
        intentA08.addCategory("android.intent.category.OPENABLE");
        intentA08.putExtra("android.intent.extra.LOCAL_ONLY", true);
        intentA08.putExtra(AnonymousClass000.A00(57), A02);
        try {
            AbstractC10200Or.A05(Intent.createChooser(intentA08, null), this.A00, 18575);
        } catch (ActivityNotFoundException unused) {
        }
    }

    @Override // p000X.InterfaceC164507mI
    public int BAI() {
        return 18575;
    }

    @Override // p000X.InterfaceC164507mI
    public void BdM(C137236bs c137236bs) {
        C24750yX.A0G(c137236bs, 0);
        A00();
    }

    @Override // p000X.InterfaceC164507mI
    public void BdN(Bundle bundle, C137236bs c137236bs) {
        A00();
    }

    @Override // p000X.InterfaceC164507mI
    public void C6l(Fragment fragment, C137236bs c137236bs) {
    }
}
