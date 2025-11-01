package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.fbui.widget.layout.SegmentedLinearLayout;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes8.dex */
public final class K0O implements View.OnLongClickListener {
    public final /* synthetic */ MessageSuggestedReply A00;
    public final /* synthetic */ C40862JVo A01;
    public final /* synthetic */ C7CC A02;

    public K0O(MessageSuggestedReply messageSuggestedReply, C40862JVo c40862JVo, C7CC c7cc) {
        this.A02 = c7cc;
        this.A01 = c40862JVo;
        this.A00 = messageSuggestedReply;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        C40862JVo c40862JVo = this.A01;
        MessageSuggestedReply messageSuggestedReply = this.A00;
        C135106Vg c135106Vg = c40862JVo.A00;
        if (c135106Vg.A05 != null) {
            C157737aX c157737aX = (C157737aX) C273418w.A0D(c135106Vg.A0F);
            String strA00 = messageSuggestedReply.A00();
            C24750yX.A0C(strA00);
            ThreadKey threadKey = c135106Vg.A05;
            C24750yX.A0F(threadKey);
            long j = threadKey.A05;
            ThreadKey threadKey2 = c135106Vg.A05;
            C24750yX.A0F(threadKey2);
            long j2 = threadKey2.A02;
            String str = messageSuggestedReply.A02;
            C24750yX.A0C(str);
            C157737aX.A00(c157737aX, strA00, C18M.A00(472), str, null, j, j2);
        }
        Context context = c135106Vg.A0D;
        MigColorScheme migColorScheme = c135106Vg.A07;
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e040f, (ViewGroup) null, false);
        dialogC39082Ift.setContentView(viewInflate);
        TextView textViewA0l = AbstractC36435HSq.A0l(viewInflate, R.id._name_removed__res_0x7f0b0e18);
        SegmentedLinearLayout segmentedLinearLayout = (SegmentedLinearLayout) viewInflate;
        TextView textViewA0l2 = AbstractC36435HSq.A0l(viewInflate, R.id._name_removed__res_0x7f0b0e19);
        textViewA0l.setText(messageSuggestedReply.A01);
        if (migColorScheme != null) {
            AbstractC22355AkG.A16(textViewA0l, migColorScheme);
            segmentedLinearLayout.A0I(AbstractC22352AkD.A06(migColorScheme.Aw9()));
            textViewA0l2.setTextColor(migColorScheme.B7L());
            viewInflate.setBackgroundColor(migColorScheme.AeB());
        }
        K08.A00(textViewA0l2, dialogC39082Ift, c40862JVo, messageSuggestedReply, 14);
        AbstractC36435HSq.A1S(textViewA0l2);
        dialogC39082Ift.show();
        return true;
    }
}
