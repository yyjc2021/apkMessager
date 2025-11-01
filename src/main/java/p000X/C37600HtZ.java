package p000X;

import android.view.View;
import androidx.cardview.widget.CardView;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextAdItemView;
import com.facebook.orca.R;

/* renamed from: X.HtZ */
/* loaded from: classes8.dex */
public final class C37600HtZ extends C44C {
    public CardView A00;
    public MessengerAdContextAdItemView A01;
    public final /* synthetic */ C37498Hrt A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37600HtZ(View view, C37498Hrt c37498Hrt) {
        super(view);
        this.A02 = c37498Hrt;
        this.A01 = (MessengerAdContextAdItemView) view.findViewById(R.id._name_removed__res_0x7f0b00cb);
        this.A00 = (CardView) view.findViewById(R.id._name_removed__res_0x7f0b00cc);
    }
}
