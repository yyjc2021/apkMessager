package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.profilo.logger.api.ProfiloLogger;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K5E implements U83 {
    public double A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Context A05;
    public FbUserSession A06;
    public C40379JBw A07;
    public C36474HUq A08;
    public C58443TFz A09;
    public C51832Rj A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public Runnable A0D;
    public List A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    public void A00() {
        if (!this.A0G) {
            int i = this.A02;
            if (!AbstractC055801y.A01(i)) {
                Iterator it = this.A0E.iterator();
                while (it.hasNext()) {
                    if (AbstractC055801y.A01(C18P.A08(it))) {
                    }
                }
                return;
            }
            if (AbstractC055801y.A02("frames")) {
                C18N.A0U(this.A0B).markerEnd(i, (short) 2);
                return;
            }
            return;
        }
        this.A0G = false;
        if (this.A0H) {
            C0M4 c0m4 = this.A0B;
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA0U = C18N.A0U(c0m4);
            int i2 = this.A02;
            C36474HUq c36474HUq = this.A08;
            C36474HUq.A00(c36474HUq);
            lightweightQuickPerformanceLoggerA0U.markerAnnotate(i2, "vsync_time", String.valueOf(c36474HUq.A02));
            C18N.A0U(c0m4).markerAnnotate(i2, "total_skipped_frames_uncapped", String.valueOf(this.A01));
            C18N.A0U(c0m4).markerAnnotate(i2, "total_time_spent_uncapped", String.valueOf(this.A03));
            C18N.A0U(c0m4).markerAnnotate(i2, "time_since_startup", String.valueOf(((C113605Un) this.A0C.get()).A00()));
            C18N.A0U(c0m4).markerAnnotate(i2, "4_frame_drop_uncapped", String.valueOf(this.A00));
            this.A09.A01();
            this.A0H = false;
        }
        if (this.A0F) {
            C18N.A0U(this.A0B).markerAnnotate(this.A02, C18M.A00(2180), String.valueOf(this.A04));
            this.A0F = false;
        }
        if (this.A0I && ((int) this.A00) == 0) {
            C18N.A0U(this.A0B).markerDrop(this.A02);
        } else {
            C18N.A0U(this.A0B).markerEnd(this.A02, (short) 2);
        }
    }

    @Override // p000X.U83
    public void C6y(int i) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!this.A0G || i == 0) {
            return;
        }
        C19030nO c19030nO = C19030nO.A04;
        if (c19030nO == null) {
            c19030nO = new C19030nO();
            C19030nO.A04 = c19030nO;
        }
        c19030nO.A01(this.A0D);
        int iMax = Math.max(1, i);
        C36474HUq c36474HUq = this.A08;
        C36474HUq.A00(c36474HUq);
        int i2 = c36474HUq.A02;
        int iMax2 = Math.max(Math.round(iMax / i2) - 1, 0);
        this.A01 += iMax2;
        this.A00 += C36477HUt.A00(iMax2);
        this.A03 += (iMax2 + 1) * i2;
        if (iMax2 >= 1) {
            long j = iMax2;
            if (ProfiloLogger.A00) {
                ExternalProviders.A08.A00().A01(6, 44, 8126498, 0, j);
            }
            C02M.A05("ScrollPerf.FrameDropped", 1909412155);
            C02M.A00(-199444953);
            if (iMax2 >= 4) {
                C02M.A05("ScrollPerf.LargeFrameDropped", 316289903);
                C02M.A00(1880980996);
            }
        }
        C02M.A05("ScrollPerf.FrameStarted", -934153486);
        C02M.A00(-1594023276);
    }
}
