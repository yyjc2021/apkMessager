package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.82J */
/* loaded from: classes5.dex */
public final class C82J {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public static final void A00(Activity activity, Context context, DialogInterface.OnClickListener onClickListener, int i, int i2) {
        C1CI c1ciA0N = AbstractC165627oS.A0N();
        C273418w c273418wA00 = C27791Ba.A00(context, 49309);
        GD1 gd1A00 = GRP.A00(context);
        gd1A00.A01(i);
        gd1A00.A00(i2);
        if (activity != null) {
            gd1A00.A01 = activity;
        }
        if (onClickListener != null) {
            gd1A00.A02 = onClickListener;
        }
        c1ciA0N.A06(new AU1(context, c273418wA00, new GRP(gd1A00)));
    }

    public static final void A01(Activity activity, Context context, C82J c82j, long j, boolean z) {
        ((F89) C273418w.A0D(c82j.A05)).A00(AFE.A00, new C35683Gyg(activity, context, c82j, 0, j, z), j);
    }

    public static final void A02(C82J c82j) {
        C273418w.A0G(c82j.A01);
    }

    public static final boolean A03(C82J c82j) {
        return C273418w.A0K(c82j.A04);
    }

    public final void A04(Activity activity, Context context, long j, boolean z) {
        ((C140346hS) C273418w.A0D(this.A06)).A00().addResultCallback(new C35683Gyg(activity, context, this, 1, j, z));
    }
}
