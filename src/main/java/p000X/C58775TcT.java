package p000X;

import android.view.View;
import androidx.transition.FragmentTransitionSupport;
import java.util.ArrayList;

/* renamed from: X.TcT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58775TcT implements UAk {
    public final /* synthetic */ View A00;
    public final /* synthetic */ FragmentTransitionSupport A01;
    public final /* synthetic */ ArrayList A02;

    public C58775TcT(View view, FragmentTransitionSupport fragmentTransitionSupport, ArrayList arrayList) {
        this.A01 = fragmentTransitionSupport;
        this.A00 = view;
        this.A02 = arrayList;
    }

    @Override // p000X.UAk
    public void CbS(AbstractC59561TsQ abstractC59561TsQ) {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbT(AbstractC59561TsQ abstractC59561TsQ) {
        abstractC59561TsQ.A0d(this);
        this.A00.setVisibility(8);
        ArrayList arrayList = this.A02;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // p000X.UAk
    public void CbV() {
    }

    @Override // p000X.UAk
    public void CbW() {
    }

    @Override // p000X.UAk
    public /* synthetic */ void CbX(AbstractC59561TsQ abstractC59561TsQ) {
        abstractC59561TsQ.A0d(this);
        abstractC59561TsQ.A0c(this);
    }
}
