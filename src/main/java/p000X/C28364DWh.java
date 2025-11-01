package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DWh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28364DWh implements InterfaceC30100E8m {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ D3m A03;
    public final /* synthetic */ C9ZC A04;
    public final /* synthetic */ ThreadKey A05;

    public C28364DWh(Context context, C0X0 c0x0, FbUserSession fbUserSession, D3m d3m, C9ZC c9zc, ThreadKey threadKey) {
        this.A03 = d3m;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A04 = c9zc;
        this.A05 = threadKey;
    }

    @Override // p000X.InterfaceC30100E8m
    public final void Bqf(BWS bws, String str, boolean z) {
        if (bws != null) {
            D3m.A00(this.A01, this.A02, this.A04, this.A05, bws);
        }
    }
}
