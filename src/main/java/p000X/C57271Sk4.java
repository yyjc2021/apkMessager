package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;

/* renamed from: X.Sk4 */
/* loaded from: classes11.dex */
public final class C57271Sk4 {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public OWC A03;
    public C0M4 A04;
    public Integer A05;
    public String A06;
    public List A07;

    @Deprecated
    public TeX A00() {
        TeX teX = (TeX) this.A04.get();
        FbUserSession fbUserSession = this.A02;
        synchronized (teX.A0M) {
            if (!teX.A0R && !teX.A06.A00()) {
                teX.A0R = true;
                QuickPerformanceLogger quickPerformanceLogger = teX.A0G;
                int i = teX.A00;
                quickPerformanceLogger.markerStart(8716323, i);
                quickPerformanceLogger.markerTag(8716323, i, this.A06);
                TeX.A03(teX, new RunnableC59682TvT(fbUserSession, this, teX));
            }
        }
        return teX;
    }
}
