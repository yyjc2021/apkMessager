package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.concurrent.Executor;

/* renamed from: X.4dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95394dR implements InterfaceC164767mj {
    public long A00;
    public HandlerThread A01;
    public C98874jg A02;
    public C98994js A03;
    public File A04;
    public File A05;
    public File A06;
    public String A07;
    public Executor A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B = false;
    public boolean A0C;
    public boolean A0D;
    public final Context A0E;
    public final AnonymousClass405 A0F;
    public final Class A0G;
    public final boolean A0H;
    public final long A0I;
    public final InterfaceC88444Ad A0J;

    @NeverInline
    public C95394dR(Context context, InterfaceC88444Ad interfaceC88444Ad, AnonymousClass405 anonymousClass405, Class cls, Executor executor, long j, boolean z, boolean z2) {
        this.A0E = context;
        this.A0F = anonymousClass405;
        this.A0G = cls;
        A03(this);
        this.A0H = z;
        this.A0I = j;
        this.A0C = true;
        this.A0J = interfaceC88444Ad;
        this.A0D = z2;
        this.A08 = executor;
    }

    private synchronized void A00(C98874jg c98874jg) {
        if (!this.A0A) {
            Context context = this.A0E;
            C4GN c4gnA04 = C30081Mc.A00(context).A04(this.A0G.getName());
            int i = this.A0F.A03 == C0RG.A01 ? 18 : 19;
            this.A03 = new C98994js(this);
            HandlerThread handlerThreadAJW = c4gnA04.AJW("JobRanReceiver", i);
            this.A01 = handlerThreadAJW;
            AbstractC99044jx.A00(this.A03, context, new Handler(handlerThreadAJW.getLooper()));
            this.A0A = true;
        }
        if (this.A07 == null) {
            if (!this.A09) {
                this.A09 = true;
                this.A00 = AbstractC99064jz.A00(this.A0E).A01(R.id.jobscheduler_analytics2_micro_batch);
            }
            long j = this.A00;
            long j2 = c98874jg.A01;
            if (j > j2) {
                long j3 = c98874jg.A00;
                if (j2 == 0 && j3 == 0) {
                    A04();
                } else {
                    AbstractC99064jz.A00(this.A0E).A02(this.A0F, null, R.id.jobscheduler_analytics2_micro_batch, j2, j3);
                    this.A00 = j2;
                }
            }
        }
    }

    private synchronized void A01(C98874jg c98874jg) {
        this.A06 = this.A04;
        A02(c98874jg);
    }

    private synchronized void A02(C98874jg c98874jg) {
        C98874jg c98874jg2 = this.A02;
        if (c98874jg2 == null || c98874jg.A01 < c98874jg2.A01) {
            this.A02 = c98874jg;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.4dR) */
    public static synchronized void A03(C95394dR c95394dR) {
        synchronized (c95394dR) {
            c95394dR.A00 = Long.MAX_VALUE;
        }
    }

    public synchronized void A04() {
        Context context = this.A0E;
        ((C99074k0) AbstractC99064jz.A00(context)).A01.cancel(R.id.jobscheduler_analytics2_micro_batch);
        A03(this);
        try {
            this.A07 = "com.facebook.analytics2.logger.UPLOAD_NOW";
            if (C95094ck.A00(context).A01()) {
                try {
                    C99174kE c99174kEA01 = C99174kE.A01();
                    AnonymousClass405 anonymousClass405 = this.A0F;
                    c99174kEA01.A03(context, anonymousClass405, "com.facebook.analytics2.logger.UPLOAD_NOW", R.id.jobscheduler_analytics2_micro_batch, this.A0I, this.A0H);
                    this.A0B = true;
                    C80383oE.A00(context).A06(new C99194kG(context, null, null, anonymousClass405, new C99184kF(0L, 0L, "com.facebook.analytics2.logger.UPLOAD_NOW"), "com.facebook.analytics2.logger.UPLOAD_NOW", R.id.jobscheduler_analytics2_micro_batch), "com.facebook.analytics2.logger.UPLOAD_NOW");
                } catch (IllegalArgumentException e) {
                    throw AnonymousClass001.A0U(e);
                }
            } else {
                C99174kE.A01().A02(context, null, this.A0F, new C99184kF(0L, 0L, "com.facebook.analytics2.logger.UPLOAD_NOW"), "com.facebook.analytics2.logger.UPLOAD_NOW", R.id.jobscheduler_analytics2_micro_batch);
            }
        } catch (Throwable th) {
        }
    }

    @Override // p000X.InterfaceC164767mj
    public void Blh() {
        C98874jg c98874jg = this.A02;
        synchronized (this) {
            this.A05 = this.A04;
            A02(c98874jg);
        }
        A00(this.A02);
    }

    @Override // p000X.InterfaceC164767mj
    @NeverInline
    public void Blm() {
        A01(this.A02);
        A00(this.A02);
    }

    @Override // p000X.InterfaceC164767mj
    public void Bln(C1UH c1uh) {
        C98874jg c98874jg = new C98874jg(c1uh.A02, c1uh.A01);
        A01(c98874jg);
        A00(c98874jg);
    }

    @Override // p000X.InterfaceC164767mj
    public void Blo(C1UH[] c1uhArr, int i, int i2) {
        C1UH c1uh = c1uhArr[0];
        long jMin = c1uh.A02;
        long jMin2 = c1uh.A01;
        while (i < i2) {
            C1UH c1uh2 = c1uhArr[i];
            jMin = Math.min(jMin, c1uh2.A02);
            jMin2 = Math.min(jMin2, c1uh2.A01);
            i++;
        }
        C98874jg c98874jg = new C98874jg(jMin, jMin2);
        A01(c98874jg);
        A00(c98874jg);
    }

    @Override // p000X.InterfaceC164767mj
    public synchronized void Bmo(String str) {
        try {
            this.A05 = null;
            this.A06 = null;
            this.A02 = null;
            Context context = this.A0E;
            ((C99074k0) AbstractC99064jz.A00(context)).A01.cancel(R.id.jobscheduler_analytics2_micro_batch);
            A03(this);
            this.A07 = "com.facebook.analytics2.logger.USER_LOGOUT";
            if (C95094ck.A00(context).A01()) {
                try {
                    C80383oE c80383oEA00 = C80383oE.A00(context);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("user_id", str);
                    c80383oEA00.A06(new C99194kG(context, bundleA0G, null, this.A0F, null, "com.facebook.analytics2.logger.USER_LOGOUT", R.id.jobscheduler_analytics2_micro_batch), "com.facebook.analytics2.logger.USER_LOGOUT");
                } catch (IllegalArgumentException e) {
                    throw AnonymousClass001.A0U(e);
                }
            } else {
                C99174kE c99174kEA01 = C99174kE.A01();
                AnonymousClass405 anonymousClass405 = this.A0F;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("user_id", str);
                c99174kEA01.A02(context, bundleA0G2, anonymousClass405, null, "com.facebook.analytics2.logger.USER_LOGOUT", R.id.jobscheduler_analytics2_micro_batch);
            }
        } catch (Throwable th) {
        }
    }

    @Override // p000X.InterfaceC164767mj
    public /* bridge */ /* synthetic */ void D0W(Object obj) {
        File file = (File) obj;
        synchronized (this) {
            this.A04 = file;
        }
    }

    @Override // p000X.InterfaceC164767mj
    public synchronized void DFy() {
        A04();
    }
}
