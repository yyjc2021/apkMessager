package p000X;

import android.content.Context;
import java.io.File;

/* loaded from: classes10.dex */
public final class RSE implements Runnable {
    public static final String __redex_internal_original_name = "BackupManager$performCleanupAsync$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ QK8 A01;

    public RSE(Context context, QK8 qk8) {
        this.A00 = context;
        this.A01 = qk8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (QK8.A06) {
            return;
        }
        QK8.A06 = true;
        File fileBOp = AbstractC28831Gk.A00(this.A00).BOp(null, 2089923266);
        InterfaceC55739Rne[] interfaceC55739RneArr = this.A01.A04;
        int length = interfaceC55739RneArr.length;
        for (int i = 0; i < length && !interfaceC55739RneArr[i].AF8(fileBOp); i++) {
        }
    }
}
