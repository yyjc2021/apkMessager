package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.checkpoint.CheckpointMetadata;
import com.facebook.inject.FbInjector;

/* renamed from: X.GAx */
/* loaded from: classes7.dex */
public final class C34176GAx {
    public Context A00;
    public String A01;
    public boolean A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C34176GAx() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A04 = ECF.A0U(contextA00, 65619);
        this.A03 = C271818c.A00(131141);
        this.A05 = C271918d.A00(101318);
    }

    public void A00(CheckpointMetadata checkpointMetadata) {
        String str = checkpointMetadata.A00;
        String str2 = (!checkpointMetadata.A01 || str == null || this.A03.get() == C02P.A0Q) ? "com.facebook.checkpoint.USER_IN_CHECKPOINT" : "com.facebook.checkpoint.USER_IN_CHECKPOINT_NATIVE";
        String str3 = this.A01;
        if (AbstractC29281Ij.A0A(str3) || (str3.equals(str) && !this.A02)) {
            this.A01 = str;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("arg_is_checkpoint", true);
            ((C49Y) this.A04.get()).Cur(AbstractC76803hP.A03().setAction(str2).putExtras(bundleA0G).putExtra("arg_checkpoint_metadata", checkpointMetadata));
            C1BN.A0B();
            C34187GBo c34187GBo = (C34187GBo) this.A05.get();
            boolean zEquals = str2.equals("com.facebook.checkpoint.USER_IN_CHECKPOINT_NATIVE");
            C24750yX.A0G(str, 1);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34187GBo.A00), C18M.A00(1081));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("flow_id", str);
                c62112rgA0A.A0D("is_blocking_flow");
                c62112rgA0A.A0D("is_logged_in_flow");
                c62112rgA0A.A5N("is_native_flow", Boolean.valueOf(zEquals));
                c62112rgA0A.Beo();
            }
        }
    }
}
