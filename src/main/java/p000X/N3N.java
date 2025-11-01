package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.locks.Lock;

/* loaded from: classes9.dex */
public final class N3N {
    public Dialog A00;
    public Context A01;
    public FbUserSession A02;
    public Either A03;
    public DialogC37024HhJ A04;
    public C58462jc A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public AbstractC46711MMr A09;
    public NDE A0A;
    public MRB A0B;
    public ListenableFuture A0C;
    public String A0D;
    public boolean A0E;

    public static void A00(FbUserSession fbUserSession, N3N n3n) {
        C58462jc c58462jc = n3n.A05;
        if (c58462jc != null) {
            String strA0t = c58462jc.A0t(642643451);
            if (strA0t == null) {
                strA0t = "";
            }
            new C42607KEb(n3n.A05, ((C36705Hbs) n3n.A07.get()).A01(fbUserSession, strA0t).A00(n3n.A01)).A00();
        }
    }

    public AbstractC46711MMr A01() {
        NDE nde = this.A0A;
        String str = this.A0D;
        if (str == null) {
            return null;
        }
        Lock lock = NDE.A03;
        lock.lock();
        try {
            return (AbstractC46711MMr) nde.A00.get(str);
        } finally {
            lock.unlock();
        }
    }

    public void A02() {
        this.A0C = null;
        if (this.A00.isShowing()) {
            Dialog dialog = this.A00;
            dialog.hide();
            Context context = this.A01;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
            }
            dialog.dismiss();
        }
    }

    public void A03(FbUserSession fbUserSession) {
        C18N.A14(this.A08).execute(new RunnableC50085OBx(fbUserSession, this));
    }
}
