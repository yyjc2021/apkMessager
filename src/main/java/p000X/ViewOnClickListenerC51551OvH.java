package p000X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.rtc.incall.impl.effect.uicontrol.PickerList;

/* renamed from: X.OvH, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class ViewOnClickListenerC51551OvH extends C44C implements View.OnClickListener, CallerContextable {
    public static final String __redex_internal_original_name = "PickerViewHolder";
    public View A00;
    public ImageView A01;
    public PickerConfiguration.ItemConfiguration A02;
    public QF8 A03;
    public Integer A04;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer num;
        int iA05 = C0DX.A05(-566978405);
        QF8 qf8 = this.A03;
        if (qf8 != null && (num = this.A04) != null) {
            int iIntValue = num.intValue();
            if (view != null) {
                view.performHapticFeedback(3);
            }
            PickerList pickerList = qf8.A00;
            float f = RecyclerView.A1F;
            P1p p1p = (P1p) pickerList.A01.getValue();
            ((C200579f6) C273418w.A0D(p1p.A04)).A04.A00(iIntValue);
            C53476QJa c53476QJaA00 = P1p.A00(p1p);
            Integer numValueOf = Integer.valueOf(iIntValue);
            c53476QJaA00.A01 = numValueOf;
            p1p.A0a(new R5L(c53476QJaA00));
            C51537Ov1 c51537Ov1 = pickerList.A00;
            if (c51537Ov1 != null && iIntValue < c51537Ov1.A01.size()) {
                Integer num2 = c51537Ov1.A00;
                c51537Ov1.A00 = numValueOf;
                c51537Ov1.A08(iIntValue);
                if (num2 != null) {
                    c51537Ov1.A08(num2.intValue());
                }
            }
        }
        C0DX.A0B(564642126, iA05);
    }
}
