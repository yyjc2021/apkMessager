package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class RVI implements Runnable {
    public static final String __redex_internal_original_name = "PageMessageNotificationHandler$3";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ PageMessageNotification A02;
    public final /* synthetic */ C90774Ll A03;
    public final /* synthetic */ ArrayList A04;

    public RVI(Context context, FbUserSession fbUserSession, PageMessageNotification pageMessageNotification, C90774Ll c90774Ll, ArrayList arrayList) {
        this.A03 = c90774Ll;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = pageMessageNotification;
        this.A04 = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        C90774Ll c90774Ll = this.A03;
        CallerContext callerContext = C90774Ll.A0J;
        ((C876846i) c90774Ll.A0B.get()).A0B(new R5K(this), this.A04, false);
    }
}
