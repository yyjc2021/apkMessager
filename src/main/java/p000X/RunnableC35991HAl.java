package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.HAl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35991HAl implements Runnable {
    public static final String __redex_internal_original_name = "M4SearchHostFragment$12";
    public final /* synthetic */ C34271dg A00;

    public RunnableC35991HAl(C34271dg c34271dg) {
        this.A00 = c34271dg;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C34271dg c34271dg = this.A00;
        Context context = c34271dg.getContext();
        if (context != null) {
            AbstractC272018e.A05(99436);
            FbUserSession fbUserSession = c34271dg.A02;
            C24750yX.A0G(fbUserSession, 1);
            C273418w c273418wA00 = C273518x.A00(49390);
            AbstractC33327Fnh.A00(context, fbUserSession, C273318u.A01(context, 99294), C273318u.A01(context, 66044), C273318u.A01(context, 99426), c273418wA00, C2B8.A0S);
        }
    }
}
