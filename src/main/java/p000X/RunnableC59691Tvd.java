package p000X;

import java.util.Map;

/* renamed from: X.Tvd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59691Tvd implements Runnable {
    public static final String __redex_internal_original_name = "MqttConnectionManager$4";
    public final /* synthetic */ SLN A00;
    public final /* synthetic */ C59153TjH A01;
    public final /* synthetic */ C259213c A02;

    public RunnableC59691Tvd(SLN sln, C59153TjH c59153TjH, C259213c c259213c) {
        this.A00 = sln;
        this.A01 = c59153TjH;
        this.A02 = c259213c;
    }

    @Override // java.lang.Runnable
    public void run() {
        SLN sln = this.A00;
        Map map = SLN.A05;
        if (sln.A13 == null) {
            int i = ((C13R) this.A02).A01;
            sln.A13 = sln.A08();
            ((C13J) sln).A00 = i;
        }
    }
}
