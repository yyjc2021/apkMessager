package com.facebook.delayedworker;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import p000X.AbstractC10760Rg;
import p000X.AbstractC13400bm;
import p000X.AbstractC33001b8;
import p000X.AbstractServiceC44822L7e;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C271818c;
import p000X.C28051Cd;
import p000X.C48c;

/* loaded from: classes4.dex */
public class DelayedWorkerService extends AbstractServiceC44822L7e {
    public static final String A02 = AbstractC10760Rg.A0Z(DelayedWorkerService.class.getName(), ".facebook.com");
    public C0NH A00;
    public C0M4 A01;

    public DelayedWorkerService() {
        super("DelayedWorkerService");
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
        this.A01 = C271818c.A00(49599);
        this.A00 = C18O.A0D();
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) throws IllegalAccessException, InstantiationException {
        Uri data;
        AbstractC13400bm.A00(10, 199810470);
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        data.toString();
        String queryParameter = !A02.equals(data.getAuthority()) ? null : data.getQueryParameter("class");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        try {
            try {
                Object objNewInstance = Class.forName(queryParameter).newInstance();
                if (!(objNewInstance instanceof AbstractDelayedWorker)) {
                    this.A00.DBR("DelayedWorkerService", AbstractC10760Rg.A0Z("It's not a DelayedWorker instance - DelayedWorkerClassName: ", queryParameter));
                    return;
                }
                AbstractDelayedWorker abstractDelayedWorker = (AbstractDelayedWorker) objNewInstance;
                if (abstractDelayedWorker != null) {
                    Class<?> cls = abstractDelayedWorker.getClass();
                    C02M.A05(AbstractC10760Rg.A0Z("DelayedWorker/", cls.getSimpleName()), -782069055);
                    try {
                        AbstractC33001b8.A00(this);
                        abstractDelayedWorker.A00 = getApplicationContext();
                        abstractDelayedWorker.A00();
                        abstractDelayedWorker.A01();
                        if (Boolean.valueOf(data.getQueryParameter("last")).booleanValue()) {
                            DelayedWorkerExecutionTimeManager delayedWorkerExecutionTimeManager = (DelayedWorkerExecutionTimeManager) this.A01.get();
                            C28051Cd c28051CdA0S = C18N.A0S(DelayedWorkerExecutionTimeManager.A02, cls.getName());
                            C48c c48cA0V = C18P.A0V(delayedWorkerExecutionTimeManager.A00);
                            c48cA0V.Co4(c28051CdA0S);
                            c48cA0V.commit();
                        }
                        C02M.A00(1358128709);
                    } catch (Throwable th) {
                        C02M.A00(450441534);
                        throw th;
                    }
                }
            } catch (IllegalAccessException | InstantiationException e) {
                this.A00.DBS("DelayedWorkerService", AbstractC10760Rg.A0Z("DelayedWorkerClassName: ", queryParameter), e);
            }
        } catch (ClassNotFoundException unused) {
        }
    }
}
