package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GuU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35567GuU implements HO5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ HRZ A04;

    public C35567GuU(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, HRZ hrz) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A03 = threadKey;
        this.A04 = hrz;
    }

    @Override // p000X.HO5
    public final void onClick(View view) {
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        ThreadKey threadKey = this.A03;
        HRZ hrz = this.A04;
        C182558iW.A00(C2BG.A00, (C182558iW) C273318u.A05(context, 66985), threadKey).A01(new C35077GkB(context, view, c0x0, fbUserSession, fbUserSession, threadKey, hrz, 3));
    }
}
