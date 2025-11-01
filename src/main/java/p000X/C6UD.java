package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6UD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UD extends C79Z {
    public C4EB A00;
    public final C49Y A01;
    public final InterfaceC165037nE A02;
    public final Context A03;
    public final Context A04;
    public final FbUserSession A05;

    public C6UD(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC165037nE interfaceC165037nE) {
        this.A05 = fbUserSession;
        this.A03 = context;
        this.A04 = context;
        this.A01 = (C49Y) C28231Dh.A01(context, 65619);
        interfaceC163697ks.Cm5(this);
        this.A02 = interfaceC165037nE;
    }
}
