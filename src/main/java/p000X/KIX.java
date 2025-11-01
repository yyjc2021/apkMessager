package p000X;

import com.facebook.zero.settings.FlexSettingsActivity;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KIX implements InterfaceC44477KxJ {
    public final /* synthetic */ FlexSettingsActivity A00;

    public KIX(FlexSettingsActivity flexSettingsActivity) {
        this.A00 = flexSettingsActivity;
    }

    @Override // p000X.InterfaceC44477KxJ
    public void CCU() {
        this.A00.finish();
    }

    @Override // p000X.InterfaceC44477KxJ
    public void CCr(boolean z) throws JSONException {
        if (z) {
            FlexSettingsActivity flexSettingsActivity = this.A00;
            AnonymousClass539 anonymousClass539 = (AnonymousClass539) flexSettingsActivity.A01.get();
            AnonymousClass066.A00(flexSettingsActivity.A00);
            TG0 tg0A01 = anonymousClass539.A01();
            if (tg0A01 != null) {
                Map mapA04 = anonymousClass539.A04();
                AnonymousClass001.A1B(tg0A01.A02, System.currentTimeMillis(), mapA04);
                try {
                    String strA0T = C37991kY.A00().A0T(mapA04);
                    C48c c48cA0V = C18P.A0V(anonymousClass539.A00);
                    c48cA0V.CkF(C18N.A0T(C18O.A0N().A05), strA0T);
                    c48cA0V.commit();
                } catch (AbstractC79203mA e) {
                    C18960nH.A0H("BannerUtils", "Error serializing banner notifications content map", e);
                }
            }
        }
    }
}
