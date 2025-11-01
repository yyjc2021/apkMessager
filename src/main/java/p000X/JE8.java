package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JE8 {
    public static void A00(ViewGroup viewGroup, int i, boolean z) {
        if (viewGroup.getChildCount() == i) {
            return;
        }
        while (viewGroup.getChildCount() > i) {
            viewGroup.removeViewAt(0);
        }
        while (viewGroup.getChildCount() < i) {
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0123, viewGroup, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            Map map = C41696Jly.A07;
            C24750yX.A0G(viewInflate, 1);
            C41696Jly c41696Jly = new C41696Jly();
            c41696Jly.A04 = new C42566KCm(c41696Jly);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b049c);
            String strA00 = ECE.A00(0);
            C24750yX.A0K(viewFindViewById, strA00);
            c41696Jly.A02 = (ImageView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1034);
            C24750yX.A0K(viewFindViewById2, strA00);
            c41696Jly.A03 = (ImageView) viewFindViewById2;
            c41696Jly.A00 = AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b04aa);
            c41696Jly.A01 = viewInflate;
            c41696Jly.A06 = true;
            viewInflate.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC42191JzA(c41696Jly));
            viewInflate.setOnClickListener(new ViewOnClickListenerC42212JzV(c41696Jly));
            viewInflate.setOnTouchListener(new K0V(c41696Jly));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!z) {
                c41696Jly.A06 = false;
            }
            viewInflate.setTag(c41696Jly);
            viewGroup.addView(viewInflate);
        }
    }
}
