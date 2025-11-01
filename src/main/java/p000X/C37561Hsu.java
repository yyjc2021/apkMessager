package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;

/* renamed from: X.Hsu */
/* loaded from: classes8.dex */
public final class C37561Hsu extends AbstractC42318K2x {
    public final /* synthetic */ ContentSearchResultsView A00;

    public C37561Hsu(ContentSearchResultsView contentSearchResultsView) {
        this.A00 = contentSearchResultsView;
    }

    @Override // p000X.InterfaceC88834Ce
    public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
        ContentSearchResultsView contentSearchResultsView = this.A00;
        return contentSearchResultsView.A0C && contentSearchResultsView.A05 != null;
    }
}
