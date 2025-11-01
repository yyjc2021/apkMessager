package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class H8E implements C4LW {

    /* renamed from: $t */
    public final int f2032$t;
    public final String A00;

    @NeverInline
    public H8E(String str, int i) {
        this.f2032$t = i;
        this.A00 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f2032$t != 0) {
            C24750yX.A0G(th, 0);
            C78343kV.A03.A05("CallingDemotionExposureService", AbstractC10760Rg.A0Z("Failed to execute calling demotion exposure query for callee_id: ", this.A00), th);
        } else {
            C24750yX.A0G(th, 0);
            C18960nH.A0H("MarketplaceCallingService", AbstractC10760Rg.A0Z("Error calling MarketplaceSendCallingRequestXMAMutation for thread_id=", this.A00), th);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C78353kW c78353kW;
        StringBuilder sbA0k;
        if (this.f2032$t != 0) {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            TreeJNI treeJNI = abstractC1519679d != null ? (TreeJNI) abstractC1519679d.A03 : null;
            if (treeJNI == null || !treeJNI.hasFieldValue(1278297211)) {
                c78353kW = C78343kV.A03;
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("GraphQL query executed successfully but no data returned for callee_id: ");
                sbA0k.append(this.A00);
            } else {
                boolean booleanValue = treeJNI.getBooleanValue(1278297211);
                c78353kW = C78343kV.A03;
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Successfully logged calling demotion exposure for callee_id: ");
                sbA0k.append(this.A00);
                sbA0k.append(", requires_confirmation: ");
                sbA0k.append(booleanValue);
            }
            c78353kW.A05("CallingDemotionExposureService", sbA0k.toString(), new Object[0]);
        }
    }
}
