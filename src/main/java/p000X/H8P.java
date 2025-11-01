package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes7.dex */
public final class H8P implements C4LW {

    /* renamed from: $t */
    public final int f2037$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public H8P(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f2037$t = i;
        this.A00 = obj3;
        this.A03 = z;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2037$t) {
            case 0:
                C24750yX.A0G(th, 0);
                CallerContext callerContext = C39242IkF.A0L;
                C18960nH.A0K(C39242IkF.__redex_internal_original_name, "Failed to get ImageSource. Image=%s", th, ((MediaMessageItem) this.A01).AsZ());
                QuickPerformanceLogger quickPerformanceLogger = ((C39242IkF) this.A02).A0E;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerEnd(872953662, (short) 3);
                    break;
                }
                break;
            case 1:
                C40311pR c40311pR = (C40311pR) this.A00;
                C40311pR.A0A(c40311pR.A0f(), c40311pR, C1DM.A3K, this.A03);
                break;
            default:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MessengerBlockHandlerGraphQLImpl", "Error while blocking/unblocking", th);
                ((InterfaceC36350HPb) this.A01).onFailure(th);
                ((GDP) C273418w.A0D(((C32232F6l) this.A02).A03)).A02("Error while blocking/unblocking");
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        switch (this.f2037$t) {
            case 0:
                InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) obj;
                if (interfaceC162197iL != null) {
                    C39242IkF c39242IkF = (C39242IkF) this.A02;
                    CallerContext callerContext = C39242IkF.A0L;
                    ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39242IkF.A0C;
                    if (zoomablePhotoMessageVitoView != null) {
                        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
                        C24750yX.A0D(interfaceC84623wX);
                        C111895Mg c111895Mg = zoomablePhotoMessageVitoView.A01;
                        c111895Mg.A02 = interfaceC84623wX;
                        AbstractC1286864n.A02(zoomablePhotoMessageVitoView);
                        C1076553s c1076553sA03 = C1075053c.A03();
                        Resources resourcesA08 = AbstractC165607oQ.A08(c39242IkF);
                        C53G c53g = c39242IkF.A02;
                        ((HTF) c53g).A01 = c111895Mg;
                        zoomablePhotoMessageVitoView.A00((CallerContext) this.A00, c1076553sA03.A03(resourcesA08, null, null, null, new C53F(c53g), interfaceC162197iL, null, this.A03), new AnonymousClass547(new HzD(null, 1)));
                        zoomablePhotoMessageVitoView.setContentDescription(((MediaMessageItem) this.A01).Ayd().A0i);
                        zoomablePhotoMessageVitoView.setFocusable(true);
                    }
                }
                C39242IkF c39242IkF2 = (C39242IkF) this.A02;
                CallerContext callerContext2 = C39242IkF.A0L;
                QuickPerformanceLogger quickPerformanceLogger = c39242IkF2.A0E;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerEnd(872953662, (short) 2);
                    break;
                }
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null) {
                    TreeJNI treeJNI = (TreeJNI) abstractC1519679d.A03;
                    C40311pR c40311pR = (C40311pR) this.A00;
                    if (treeJNI != null) {
                        C40311pR.A0A(c40311pR.A0f(), c40311pR, C1DM.A3K, treeJNI.getBooleanValue(1359208095));
                        C273418w.A0G(((C32928FfJ) this.A02).A04);
                        C82653sT.A05((FbUserSession) this.A01, treeJNI.getBooleanValue(1359208095));
                        break;
                    } else {
                        C40311pR.A0A(c40311pR.A0f(), c40311pR, C1DM.A3K, this.A03);
                        break;
                    }
                }
                break;
            default:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                if (graphQLResult == null || !this.A03) {
                    try {
                        AbstractC33422FpN.A00(graphQLResult, ((C31762EsC) this.A00).A08);
                        ((InterfaceC36350HPb) this.A01).onSuccess();
                    } catch (FQA e) {
                        onFailure(e);
                        ((GDP) C273418w.A0D(((C32232F6l) this.A02).A03)).A02("Error while validating blocking/unblocking results");
                        return;
                    }
                }
                ((GDP) C273418w.A0D(((C32232F6l) this.A02).A03)).A01();
                break;
        }
    }
}
