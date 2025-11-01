package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;

/* renamed from: X.K2x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC42318K2x implements InterfaceC88834Ce {
    @Override // p000X.InterfaceC88834Ce
    public void CPg(boolean z) {
    }

    @Override // p000X.InterfaceC88834Ce
    public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
        int iA04;
        ExternalMediaGraphQLResult externalMediaGraphQLResult;
        if (this instanceof C37561Hsu) {
            C37561Hsu c37561Hsu = (C37561Hsu) this;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                ContentSearchResultsView contentSearchResultsView = c37561Hsu.A00;
                ((C42018Jtu) contentSearchResultsView.A05.A00.A00).A0G.A03();
                contentSearchResultsView.A0C = false;
                return;
            }
            ContentSearchResultsView contentSearchResultsView2 = c37561Hsu.A00;
            if (x < 0.0f || x > AbstractC36435HSq.A04(contentSearchResultsView2.A0B) || y < 0.0f || y > AbstractC36435HSq.A05(contentSearchResultsView2.A0B) || (iA04 = RecyclerView.A04(contentSearchResultsView2.A0B.A0j(x, y))) == -1) {
                return;
            }
            C37529HsO c37529HsO = contentSearchResultsView2.A07;
            if (iA04 < 0 || iA04 >= c37529HsO.A0F.size() || (externalMediaGraphQLResult = (ExternalMediaGraphQLResult) c37529HsO.A0F.get(iA04)) == null) {
                return;
            }
            C41595JkB.A00(externalMediaGraphQLResult.A01, contentSearchResultsView2.A05);
        }
    }
}
