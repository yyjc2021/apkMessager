package p000X;

import com.facebook.analytics.NewAnalyticsSamplingPolicyConfig;
import com.facebook.flexiblesampling.BaseSamplingPolicyConfig;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Objects;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.40H, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C40H {
    public final SamplingPolicyConfig A00;

    public C40H(SamplingPolicyConfig samplingPolicyConfig) {
        this.A00 = samplingPolicyConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C06T c06t) {
        String string;
        NewAnalyticsSamplingPolicyConfig newAnalyticsSamplingPolicyConfig = (NewAnalyticsSamplingPolicyConfig) ((BaseSamplingPolicyConfig) this.A00);
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) newAnalyticsSamplingPolicyConfig.A06.get())).Ac4(18309759115547947L)) {
            C1F1 c1f1 = ((C1F2) newAnalyticsSamplingPolicyConfig.A00.get()).A03;
            if (Objects.equal(c1f1.A00.getString(AbstractC56222fA.A0L.A01(), null), newAnalyticsSamplingPolicyConfig.A04.get())) {
                C1F2 c1f2 = (C1F2) newAnalyticsSamplingPolicyConfig.A00.get();
                if (c1f2.A08) {
                    String str = c1f2.A0B;
                    if (str == null || str.length() == 0) {
                        c1f2.A0B = c1f2.A03.A00.getString("__fs_policy_config_checksum__", "");
                    }
                    string = c1f2.A0B;
                    C24750yX.A0F(string);
                } else {
                    string = c1f2.A03.A00.getString("__fs_policy_config_checksum__", "");
                    C24750yX.A0C(string);
                }
            } else {
                string = "";
            }
        }
        C06T.A00(c06t, string, "config_checksum");
        C06T.A00(c06t, "v2", "config_version");
        Set set = newAnalyticsSamplingPolicyConfig.A03;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C06T.A00(c06t, ((C4LX) it.next()).CjZ(), "qpl_config_version");
            }
        }
    }
}
