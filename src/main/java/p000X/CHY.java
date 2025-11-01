package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;

/* loaded from: classes6.dex */
public final class CHY extends AbstractC22836AsU {
    public final /* synthetic */ FbUserSession A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CHY(FbUserSession fbUserSession, C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        FrameLayout frameLayoutA0D = AbstractC22364AkP.A0D(context);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
        frameLayoutA08.setLayoutParams(new FrameLayout.LayoutParams(-1, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS));
        frameLayoutA0D.addView(frameLayoutA08);
        return frameLayoutA0D;
    }
}
