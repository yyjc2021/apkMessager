package p000X;

import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class OCV implements Runnable {
    public static final String __redex_internal_original_name = "PttRequestImpl$2$1";
    public final /* synthetic */ C48893Ncp A00;
    public final /* synthetic */ NPO A01;

    public OCV(C48893Ncp c48893Ncp, NPO npo) {
        this.A00 = c48893Ncp;
        this.A01 = npo;
    }

    @Override // java.lang.Runnable
    public void run() {
        C48893Ncp c48893Ncp = this.A00;
        NLX nlx = (NLX) c48893Ncp.A00;
        C82663sU c82663sU = (C82663sU) c48893Ncp.A03;
        Object obj = this.A01.A01;
        C06D.A02(obj);
        String str = c48893Ncp.A06;
        Set set = (Set) c48893Ncp.A05;
        NLX.A00(c82663sU, (OVC) c48893Ncp.A04, nlx, (String) obj, str, set, (Executor) c48893Ncp.A01);
    }
}
