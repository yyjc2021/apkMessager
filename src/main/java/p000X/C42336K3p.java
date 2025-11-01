package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import java.util.AbstractCollection;

/* renamed from: X.K3p, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42336K3p implements InterfaceC36417HRx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C126195wk A01;
    public final /* synthetic */ String A02;

    public C42336K3p(FbUserSession fbUserSession, C126195wk c126195wk, String str) {
        this.A01 = c126195wk;
        this.A02 = str;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        C18960nH.A0Q("LocationSharingSilentPushDataHandler", th, AbstractC93724aA.A00(1176));
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        if (abstractCollection == null || abstractCollection.isEmpty()) {
            return;
        }
        C126195wk c126195wk = this.A01;
        Context context = c126195wk.A01;
        Intent intentA0E = C18N.A0E(context, LiveLocationForegroundService.class);
        intentA0E.putExtra("SILENT_PUSH_ID_EXTRA_KEY", this.A02);
        intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_ON_DEMAND_LOCATION_REQUEST");
        ((C4UV) c126195wk.A02.get()).A00(context, intentA0E, this.A00);
    }
}
