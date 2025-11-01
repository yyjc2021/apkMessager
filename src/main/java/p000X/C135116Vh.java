package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Vh */
/* loaded from: classes4.dex */
public final class C135116Vh extends C4K7 {
    public MigColorScheme A00;
    public C40862JVo A01;
    public List A02;

    public void A0J(List list) {
        List list2 = this.A02;
        if (list2 != null && !list2.isEmpty()) {
            List list3 = this.A02;
            Preconditions.checkNotNull(list3);
            super.A01.A03(0, list3.size());
        }
        this.A02 = list;
        if (list.isEmpty()) {
            return;
        }
        List list4 = this.A02;
        Preconditions.checkNotNull(list4);
        super.A01.A02(0, list4.size());
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C7CC c7cc = (C7CC) c44c;
        List list = this.A02;
        if (list != null) {
            MessageSuggestedReply messageSuggestedReply = (MessageSuggestedReply) list.get(i);
            C40862JVo c40862JVo = this.A01;
            MigColorScheme migColorScheme = this.A00;
            if (null != messageSuggestedReply) {
                if (c40862JVo != null) {
                    View view = c7cc.A01;
                    view.setOnClickListener(new ViewOnClickListenerC42236Jzt(4, c40862JVo, messageSuggestedReply, c7cc));
                    view.setOnLongClickListener(new K0O(messageSuggestedReply, c40862JVo, c7cc));
                }
                C2KC.A01(c7cc.A01, C0RG.A01);
                BetterTextView betterTextView = c7cc.A02;
                betterTextView.setText(messageSuggestedReply.A01);
                betterTextView.setVisibility(0);
                c7cc.A02.setTextColor(migColorScheme == null ? c7cc.A00.getColor(C01872._name_removed__res_0x7f1802b3) : migColorScheme.B7S());
                if (migColorScheme == null) {
                    c7cc.A02.setBackgroundResource(C01903.message_suggestion_background_selector);
                    return;
                }
                Drawable drawable = c7cc.A00.getDrawable(C01903.message_suggestion_background_selector);
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(migColorScheme.AeB(), PorterDuff.Mode.SRC));
                    c7cc.A02.setBackground(drawable);
                }
            }
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        List list = C44C.A0J;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e079c, viewGroup, false);
        C7CC c7cc = new C7CC(viewInflate);
        c7cc.A01 = viewInflate;
        c7cc.A00 = viewInflate.getContext();
        c7cc.A02 = (BetterTextView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0e1b);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7cc;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        List list = this.A02;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
