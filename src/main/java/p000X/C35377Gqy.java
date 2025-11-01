package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gqy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35377Gqy implements InterfaceC36299HNa {
    public Context A00;
    public FbUserSession A01;
    public F3U A02;
    public GKT A03;
    public ImmutableList A04;
    public volatile boolean A05;

    @Override // p000X.InterfaceC36299HNa
    public void CD9(G65 g65, ImmutableList immutableList, String str) {
        C24750yX.A0G(str, 0);
        this.A05 = true;
        this.A04 = immutableList;
        F3U f3u = this.A02;
        if (f3u != null) {
            f3u.A05(g65, immutableList, str);
        }
    }
}
