package com.facebook.messaging.encryptedbackups.appjob;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C186448q1;
import p000X.C18P;
import p000X.C22A;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C5L3;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class InfiniteRetroactiveBackupsStartupJob {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;

    public InfiniteRetroactiveBackupsStartupJob() {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        this.A04 = fbUserSessionA0K;
        this.A03 = C273518x.A00(16431);
        this.A01 = AbstractC29061Hl.A02(fbUserSessionA0K, 66213);
        this.A00 = AbstractC29061Hl.A02(fbUserSessionA0K, 67910);
        this.A02 = C273518x.A00(67219);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C186448q1 c186448q1;
        InfiniteRetroactiveBackupsStartupJob infiniteRetroactiveBackupsStartupJob;
        if (C186448q1.A00(4, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            EbIrbBackupProgressApi ebIrbBackupProgressApi = (EbIrbBackupProgressApi) this.A00.A00.get();
            c186448q1.A01 = this;
            c186448q1.A00 = 1;
            if (ebIrbBackupProgressApi.A02(c186448q1) == c0ay) {
                return c0ay;
            }
            infiniteRetroactiveBackupsStartupJob = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            infiniteRetroactiveBackupsStartupJob = (InfiniteRetroactiveBackupsStartupJob) c186448q1.A01;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
        }
        ((C22A) infiniteRetroactiveBackupsStartupJob.A01.A00.get()).A0H(3, ((C5L3) ((EbIrbBackupProgressApi) infiniteRetroactiveBackupsStartupJob.A00.A00.get()).A01.getValue()).A03);
        return C0Es.A00;
    }
}
