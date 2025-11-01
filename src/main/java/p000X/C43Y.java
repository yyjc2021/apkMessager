package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.43Y */
/* loaded from: classes3.dex */
public final class C43Y {
    public final Context A00;
    public final C4BJ A01;
    public final C43Z A02;
    public final C0NH A03;
    public final C1CI A04;
    public final C32051Xu A05;
    public final ScheduledExecutorService A06;

    public C43Y() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = (C43Z) AbstractC272018e.A05(32928);
        this.A01 = (C4BJ) C272118f.A01(66262);
        this.A03 = (C0NH) C272118f.A01(65727);
        this.A05 = (C32051Xu) C272118f.A01(98449);
        this.A04 = (C1CI) C272118f.A01(16424);
        this.A06 = (ScheduledExecutorService) C272118f.A01(16431);
    }

    public void A00(String str) {
        C0NH c0nh;
        String str2;
        if (AbstractC29281Ij.A0A(str)) {
            c0nh = this.A03;
            str2 = "sessionCookiesString was unexpectedly null or empty";
        } else {
            ImmutableList immutableListA00 = this.A02.A00(str);
            if (immutableListA00 == null) {
                Preconditions.checkNotNull(immutableListA00);
                throw C0RU.createAndThrow();
            }
            if (immutableListA00.isEmpty()) {
                c0nh = this.A03;
                str2 = "sessionCookies list was unexpectedly empty";
            } else {
                String string = this.A05.A01().AZK().build().toString();
                if (!AbstractC29281Ij.A0A(string)) {
                    AbstractC871243m.A00(this.A00, string, immutableListA00, this.A06, 0);
                    return;
                } else {
                    c0nh = this.A03;
                    str2 = "endpointUrl was unexpectedly empty";
                }
            }
        }
        c0nh.DBI(str2, "");
    }
}
