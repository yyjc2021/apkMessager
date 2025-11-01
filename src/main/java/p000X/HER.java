package p000X;

import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes7.dex */
public final class HER implements Runnable {
    public static final String __redex_internal_original_name = "SyncConnectionHandler$1";
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C5RC A01;
    public final /* synthetic */ GE1 A02;

    public HER(CallerContext callerContext, C5RC c5rc, GE1 ge1) {
        this.A02 = ge1;
        this.A01 = c5rc;
        this.A00 = callerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            GE1 ge1 = this.A02;
            C5RC c5rc = this.A01;
            CallerContext callerContext = this.A00;
            synchronized (ge1) {
                ge1.A01(ge1.A09.A00(c5rc), callerContext).addListener(new HBX(ge1), C1E5.A01);
            }
        } catch (Exception unused) {
        }
    }
}
