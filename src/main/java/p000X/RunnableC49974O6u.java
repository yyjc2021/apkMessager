package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.concurrent.Executor;

/* renamed from: X.O6u */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49974O6u implements Runnable {
    public static final String __redex_internal_original_name = "DelayMetCommandHandler$$ExternalSyntheticLambda0";
    public final /* synthetic */ C48923NdP A00;

    public /* synthetic */ RunnableC49974O6u(C48923NdP c48923NdP) {
        this.A00 = c48923NdP;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48923NdP c48923NdP = this.A00;
        C103674t1 c103674t1 = c48923NdP.A07;
        String str = c103674t1.A01;
        if (c48923NdP.A00 >= 2) {
            C101804pE.A01();
            return;
        }
        c48923NdP.A00 = 2;
        C101804pE.A01();
        Context context = c48923NdP.A02;
        Intent intentA0E = C18N.A0E(context, SystemAlarmService.class);
        intentA0E.setAction("ACTION_STOP_WORK");
        C48921NdN.A02(intentA0E, c103674t1);
        Executor executor = c48923NdP.A09;
        C48920NdM c48920NdM = c48923NdP.A05;
        int i = c48923NdP.A01;
        OGF.A00(intentA0E, c48920NdM, executor, i);
        boolean zA04 = c48920NdM.A02.A04(str);
        C101804pE.A01();
        if (zA04) {
            Intent intentA0E2 = C18N.A0E(context, SystemAlarmService.class);
            intentA0E2.setAction("ACTION_SCHEDULE_WORK");
            C48921NdN.A02(intentA0E2, c103674t1);
            OGF.A00(intentA0E2, c48920NdM, executor, i);
        }
    }
}
