package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EMY {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public G11 A05;
    public HQD A06;
    public String A07;
    public String A08;

    public void A00(G65 g65, ImmutableList immutableList) {
        ECH.A1I(this.A03);
        EM9 em9 = (EM9) C1C7.A02(this.A00, this.A02, 100458);
        if (em9.A02()) {
            em9.A01(this.A08, "%s#performRenderModels render models: %d", AnonymousClass001.A1a(this.A07, immutableList.size()));
        }
        this.A06.Cq4(g65, immutableList);
    }
}
