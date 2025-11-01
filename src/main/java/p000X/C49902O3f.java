package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.google.android.gms.common.api.Status;

/* renamed from: X.O3f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49902O3f implements OVU {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ FbUserSession A03;

    public C49902O3f(Activity activity, Context context, Fragment fragment, FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        this.A01 = context;
        this.A02 = fragment;
        this.A00 = activity;
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        C24750yX.A0G(exc, 0);
        try {
            Status status = ((M7y) exc).mStatus;
            int i = status.A00;
            if (i != 6) {
                if (i != 8502) {
                    AbstractC48522N8p.A00(this.A01);
                    return;
                } else {
                    AbstractC48522N8p.A00(this.A01);
                    return;
                }
            }
            PendingIntent pendingIntent = status.A01;
            if (pendingIntent == null) {
                AbstractC48522N8p.A00(this.A01);
                return;
            }
            Fragment fragment = this.A02;
            if (fragment != null && fragment.isAdded()) {
                fragment.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0, null);
                return;
            }
            Activity activity = this.A00;
            if (activity != null) {
                status.A00(activity, 1);
            }
        } catch (IntentSender.SendIntentException | ClassCastException unused) {
            AbstractC48522N8p.A00(this.A01);
        }
    }
}
