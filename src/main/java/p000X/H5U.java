package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class H5U implements InterfaceC44343Kv4 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C32707FZm A03;

    public H5U(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C32707FZm c32707FZm) {
        this.A03 = c32707FZm;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
    }

    @Override // p000X.InterfaceC44343Kv4
    public final void BzY(Calendar calendar) {
        C24750yX.A0G(calendar, 0);
        long timeInMillis = calendar.getTimeInMillis();
        C32707FZm c32707FZm = this.A03;
        long jA07 = AbstractC93734aB.A07(timeInMillis - C273418w.A00(c32707FZm.A01));
        if (jA07 > 0) {
            ((C32864Fdc) C273418w.A0D(c32707FZm.A02)).A00(this.A01, this.A02, (int) jA07);
            return;
        }
        Context context = this.A00;
        C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12(context, 49309);
        GD1 gd1A00 = GRP.A00(context);
        gd1A00.A01(2132025858);
        gd1A00.A00(2132025857);
        gd1A00.A02 = GUF.A00;
        GRP.A01(gd1A00, c125865w9);
    }
}
