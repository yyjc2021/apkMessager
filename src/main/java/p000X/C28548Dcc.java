package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Dcc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28548Dcc implements InterfaceC44563Kyj {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C2ON A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC875145m A03;
    public final /* synthetic */ C22367AkT A04;
    public final /* synthetic */ boolean A05;

    public C28548Dcc(Context context, C2ON c2on, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C22367AkT c22367AkT, boolean z) {
        this.A02 = fbUserSession;
        this.A04 = c22367AkT;
        this.A00 = context;
        this.A03 = interfaceC875145m;
        this.A01 = c2on;
        this.A05 = z;
    }

    @Override // p000X.InterfaceC44563Kyj
    public boolean AGF() {
        Activity activity;
        this.A03.Che(null, false);
        if (!this.A05 || (activity = (Activity) AnonymousClass039.A00(this.A00, Activity.class)) == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    @Override // p000X.InterfaceC44563Kyj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPh(C40355JAy c40355JAy, boolean z) throws NumberFormatException {
        String str;
        boolean z2;
        J9J j9j = c40355JAy.A01;
        if (j9j == null || (str = j9j.A00) == null) {
            return;
        }
        long j = Long.parseLong(str);
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKeyA0K = ThreadKey.A0K(j, AbstractC22355AkG.A06(fbUserSession));
        C22367AkT c22367AkT = this.A04;
        Context context = this.A00;
        C2ON c2on = C2ON.A03;
        if (c40355JAy.A0G) {
            C22367AkT.A00(c22367AkT);
            if (C18N.A1X(C1CO.A03(), 72340211485839903L)) {
                C22367AkT.A00(c22367AkT);
                z2 = C18N.A1X(C1CO.A03(), 72340211487609394L);
            }
        }
        c22367AkT.A0I(context, c2on, fbUserSession, threadKeyA0K, null, null, z2);
    }

    @Override // p000X.InterfaceC44563Kyj
    public void BPj() {
        this.A04.A0H(this.A00, this.A01);
    }

    @Override // p000X.InterfaceC44563Kyj
    public void BPk() {
        this.A04.A0J(this.A00, this.A01, this.A03);
    }
}
