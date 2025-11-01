package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.interstitial.configuration.InterstitialConfigurationComponent;
import com.facebook.quicklog.MarkerEditor;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.Npx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49524Npx implements C4ZB {
    public String A00;
    public final FbUserSession A01;
    public final FbUserSession A02;
    public final boolean A03;
    public final /* synthetic */ InterstitialConfigurationComponent A04;
    public final /* synthetic */ InterstitialConfigurationComponent A05;

    public C49524Npx(FbUserSession fbUserSession, InterstitialConfigurationComponent interstitialConfigurationComponent, boolean z) {
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = interstitialConfigurationComponent;
        this.A04 = interstitialConfigurationComponent;
        this.A01 = fbUserSession;
        this.A03 = z;
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00aa  */
    @Override // p000X.C4ZB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Iterable B3O() {
        InterstitialConfigurationComponent interstitialConfigurationComponent;
        LinkedList linkedList;
        if (this.A03) {
            interstitialConfigurationComponent = this.A04;
            if (interstitialConfigurationComponent.A0G) {
                linkedList = new LinkedList(((MZ8) C273418w.A0D(interstitialConfigurationComponent.A06)).A02());
            } else {
                interstitialConfigurationComponent = this.A04;
                linkedList = new LinkedList(((MZ8) C273418w.A0D(interstitialConfigurationComponent.A06)).A01());
                linkedList.remove("8148");
            }
        }
        ImmutableList immutableListA0d = C18N.A0d(linkedList);
        InterstitialConfigurationComponent interstitialConfigurationComponent2 = this.A05;
        C118915ip c118915ip = interstitialConfigurationComponent2.A0E;
        C118915ip.A01(c118915ip, immutableListA0d, c118915ip.A00);
        MarkerEditor markerEditorWithMarker = c118915ip.A02.withMarker(716778457, c118915ip.A00);
        C24750yX.A0F(markerEditorWithMarker);
        markerEditorWithMarker.point(C118925iq.A00(c118915ip.A03, "qp_graphql_batch_fetch_start", false, false));
        markerEditorWithMarker.markerEditingCompleted();
        NOi nOi = interstitialConfigurationComponent2.A0D;
        NOi.A03(nOi, "InterstitialConfigurationComponent_InterstitialUtils", nOi.A00);
        NOi.A01(nOi, immutableListA0d, "InterstitialConfigurationComponent_InterstitialUtils", nOi.A00);
        C84793wt c84793wtA01 = ((MZ4) C273418w.A0D(interstitialConfigurationComponent2.A08)).A01(immutableListA0d, false);
        C43S c43s = new C43S(TriState.NO, (LAF) C273418w.A0D(interstitialConfigurationComponent2.A05), c84793wtA01, null, "fetch_interstititals_graphql");
        this.A00 = C18O.A0e();
        N1k n1kA00 = ((C118995iy) C273418w.A0D(interstitialConfigurationComponent.A02)).A00(this.A01);
        if (n1kA00 != null) {
            n1kA00.A01("FETCH_START", this.A00, AbstractC93754aD.A0y("nux_ids", linkedList.toString(), C18N.A17(Property.SYMBOL_Z_ORDER_SOURCE, "interstitial_configuration_component")), null, 0L);
        }
        return AbstractC93734aB.A0y(c43s);
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        C24750yX.A0G(map, 0);
        C58462jc c58462jc = (C58462jc) map.get("fetch_interstititals_graphql");
        FbUserSession fbUserSession = this.A02;
        InterstitialConfigurationComponent interstitialConfigurationComponent = this.A05;
        ImmutableList immutableListA00 = AbstractC48451N5q.A00(fbUserSession, c58462jc, C273418w.A00(interstitialConfigurationComponent.A03));
        C118915ip c118915ip = interstitialConfigurationComponent.A0E;
        MarkerEditor markerEditorWithMarker = c118915ip.A02.withMarker(716778457, c118915ip.A00);
        C24750yX.A0F(markerEditorWithMarker);
        markerEditorWithMarker.point(C118925iq.A00(c118915ip.A03, "qp_graphql_batch_fetch_end", false, false));
        markerEditorWithMarker.markerEditingCompleted();
        C118915ip.A00(c118915ip, c118915ip.A00);
        NOi nOi = interstitialConfigurationComponent.A0D;
        NOi.A04(nOi, "InterstitialConfigurationComponent_InterstitialUtils", nOi.A00);
        NOi.A00(nOi, nOi.A00);
        if (immutableListA00 != null) {
            InterstitialConfigurationComponent interstitialConfigurationComponent2 = this.A04;
            C273418w.A0E(interstitialConfigurationComponent2.A01).execute(new ODO(this, interstitialConfigurationComponent2, immutableListA00));
        }
    }
}
