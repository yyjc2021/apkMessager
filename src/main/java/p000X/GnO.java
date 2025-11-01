package p000X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes7.dex */
public final class GnO implements HNH {
    public final /* synthetic */ F01 A00;

    public GnO(F01 f01) {
        this.A00 = f01;
    }

    @Override // p000X.HNH
    public final void BQu(ThreadKey threadKey, ThreadKey threadKey2) {
        C24750yX.A0G(threadKey2, 1);
        F01 f01 = this.A00;
        Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(418));
        intentA08.putExtra("optimistic_thread_key", threadKey);
        intentA08.putExtra("server_thread_key", threadKey2);
        C28291Dn.A00(f01.getContext()).A02(intentA08);
        Fragment fragmentA0D = ECI.A0D(f01);
        if (!(fragmentA0D instanceof C34251de) || C24750yX.areEqual(((C34251de) fragmentA0D).threadKey, F01.A00(f01))) {
            C141006ie c141006ieA0c = ECG.A0c(threadKey2);
            c141006ieA0c.A02(EnumC28021Bz.A0Y);
            f01.A08 = new ThreadViewParams(c141006ieA0c);
            F01.A03(f01);
        }
    }
}
