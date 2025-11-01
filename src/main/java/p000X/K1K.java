package p000X;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListPopupWindow;
import java.util.List;

/* loaded from: classes8.dex */
public final class K1K implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ListPopupWindow A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C89744Gn A02;
    public final /* synthetic */ C39070Ifg A03;
    public final /* synthetic */ List A04;

    public K1K(ListPopupWindow listPopupWindow, C41681s6 c41681s6, C89744Gn c89744Gn, C39070Ifg c39070Ifg, List list) {
        this.A03 = c39070Ifg;
        this.A04 = list;
        this.A01 = c41681s6;
        this.A02 = c89744Gn;
        this.A00 = listPopupWindow;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C39070Ifg c39070Ifg = this.A03;
        List list = this.A04;
        c39070Ifg.A04(AbstractC93754aD.A06(list, i));
        C41681s6 c41681s6 = this.A01;
        Object obj = list.get(i);
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22360AkL.A0S(obj), "updateState:SurveyDropdownQuestionComponent.updateAnswerState");
        }
        C41115JcO.A00(this.A02);
        this.A00.dismiss();
    }
}
