package p000X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;

/* renamed from: X.1g3 */
/* loaded from: classes2.dex */
public abstract class AbstractC35491g3 {
    public static final FbUserSession A00(Fragment fragment, InterfaceC90234Iy interfaceC90234Iy) {
        Intent intent;
        C24750yX.A0G(interfaceC90234Iy, 1);
        FragmentActivity activity = fragment.getActivity();
        return C1g4.A00((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras(), (C19p) C272118f.A01(66011), interfaceC90234Iy);
    }

    public static final FbUserSession A01(InterfaceC90234Iy interfaceC90234Iy) {
        C24750yX.A0G(interfaceC90234Iy, 0);
        C19p c19p = (C19p) C272118f.A01(66011);
        ViewerContext viewerContextBO7 = interfaceC90234Iy.BO7();
        if ((viewerContextBO7 != null && viewerContextBO7.mUserId != null) || (((viewerContextBO7 = interfaceC90234Iy.B3g()) != null && viewerContextBO7.mUserId != null) || (viewerContextBO7 = ViewerContext.A01) != null)) {
            return c19p.A06(viewerContextBO7);
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
