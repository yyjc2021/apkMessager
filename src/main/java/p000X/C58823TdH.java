package p000X;

import android.content.Context;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.TdH */
/* loaded from: classes11.dex */
public final class C58823TdH implements C48Y {

    /* renamed from: $t */
    public final int f3358$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C58823TdH(Object obj, Object obj2, String str, int i) {
        this.f3358$t = i;
        this.A01 = obj2;
        this.A02 = str;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C22I c22iA00;
        C22I c22iA01;
        int i;
        Object obj2;
        int i2;
        THD thd;
        if (this.f3358$t != 0) {
            boolean z = obj instanceof C93844aN;
            C27382Cty c27382Cty = (C27382Cty) this.A01;
            if (!z) {
                C27382Cty.A00((Context) this.A00, AbstractC22351AkC.A00(293), 0);
                return;
            }
            c22iA00 = ((THD) C273418w.A0D(c27382Cty.A09)).A05(this.A02);
            obj2 = this.A00;
            i2 = 13;
            thd = c27382Cty;
        } else {
            CP8 cp8 = (CP8) obj;
            THD thd2 = (THD) this.A01;
            U9X u9x = thd2.A03;
            if (u9x != null) {
                u9x.AV3("FETCH_TPID_API_END");
            }
            boolean z2 = cp8 instanceof C93844aN;
            U9X u9x2 = thd2.A03;
            if (!z2) {
                if (u9x2 != null) {
                    u9x2.AV3("FETCH_TPID_API_ERROR");
                }
                THD.A00(cp8, (C22I) this.A00, "Store recovery code");
                return;
            }
            if (u9x2 != null) {
                u9x2.AV3("FETCH_TPID_API_SUCCESS");
            }
            String str = (String) ((C93844aN) cp8).A00;
            String str2 = this.A02;
            c22iA00 = C22I.A00();
            if (thd2.A06) {
                if (thd2.A04 != null) {
                    LockBoxStorageManager.logger = thd2.A05;
                    c22iA01 = LockBoxStorageManager.lockBoxSaveSecretAsync(str, AbstractC68933Dq.A00(C0RG.A00), str2, new AbstractC68443Aa() { // from class: X.343
                        {
                            this.A00 = "RecoveryCode";
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    });
                    i = 9;
                }
                obj2 = this.A00;
                i2 = 8;
                thd = thd2;
            } else {
                C33801cn c33801cn = thd2.A02;
                C39P c39p = C39P.A03;
                C59159TjN c59159TjN = new C59159TjN();
                c59159TjN.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(str, 0);
                c22iA01 = c33801cn.A00.A01(c59159TjN, c39p, str);
                i = 10;
            }
            C58828TdM.A00(c22iA01, c22iA00, thd2, i);
            obj2 = this.A00;
            i2 = 8;
            thd = thd2;
        }
        C58828TdM.A00(c22iA00, obj2, thd, i2);
    }
}
