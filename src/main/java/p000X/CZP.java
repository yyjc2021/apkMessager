package p000X;

import android.content.res.Resources;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class CZP {
    public String A00;

    public void A00(boolean z) throws JSONException, Resources.NotFoundException, IOException {
        C25859CHf c25859CHf = ((C25871CHr) this).A00;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHf).A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A04(z);
        }
        ((C1v0) c25859CHf.A09.getValue()).A02(c25859CHf.mView, C0RG.A00);
        Function1 function1A01 = C28545DcZ.A01(c25859CHf);
        CI5 ci5 = new CI5();
        ci5.A00 = !z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C25875CHv.A00(ci5, function1A01);
    }

    public void A01(boolean z) throws JSONException, Resources.NotFoundException, IOException {
        C25859CHf c25859CHf = ((C25871CHr) this).A00;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = AbstractC22355AkG.A0l(c25859CHf).A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A05(z);
        }
        ((C1v0) c25859CHf.A09.getValue()).A02(c25859CHf.mView, C0RG.A00);
        Function1 function1A01 = C28545DcZ.A01(c25859CHf);
        CI7 ci7 = new CI7();
        ci7.A00 = !z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C25875CHv.A00(ci7, function1A01);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CZP) {
            return C24750yX.areEqual(this.A00, ((CZP) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
