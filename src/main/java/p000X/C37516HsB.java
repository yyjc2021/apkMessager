package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsB */
/* loaded from: classes8.dex */
public final class C37516HsB extends C4K7 {
    public C36518HWv A00;
    public JN4 A01;
    public ImmutableList A02;
    public final C273418w A03 = C273318u.A00(114804);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        EmojiSet emojiSet;
        C24750yX.A0G(c44c, 0);
        ImmutableList immutableList = this.A02;
        if (immutableList != null) {
            int i2 = c44c.A01;
            J4L j4l = (J4L) immutableList.get(i);
            if (i2 == 0) {
                Emoji emoji = j4l != null ? j4l.A01 : null;
                AbstractC37596HtV abstractC37596HtV = (AbstractC37596HtV) c44c;
                if (emoji == null) {
                    throw AnonymousClass001.A0P("Emoji cannot be null on ITEM_TYPE_EMOJI");
                }
                abstractC37596HtV.A0A(emoji);
                return;
            }
            if (j4l == null || (emojiSet = j4l.A02) == null) {
                return;
            }
            BetterTextView betterTextView = ((C37579HtD) c44c).A00;
            betterTextView.setText(emojiSet.A02);
            AbstractC36436HSr.A13(betterTextView.getResources(), betterTextView, emojiSet.A00);
        }
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        if (i == 0) {
            AbstractC37596HtV abstractC37596HtVByo = ((C42528KBa) C273418w.A0D(this.A03)).Byo(viewGroup);
            C36518HWv c36518HWv = this.A00;
            int i2 = c36518HWv != null ? c36518HWv.A00 : 0;
            View view = abstractC37596HtVByo.A0I;
            AbstractC36440HSv.A0y(view, -1, i2);
            view.setOnClickListener(new ViewOnClickListenerC42223Jzg(this, AbstractC93734aB.A1C(abstractC37596HtVByo)));
            return abstractC37596HtVByo;
        }
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e00bd, viewGroup, false);
        List list = C44C.A0J;
        C24750yX.A0F(viewInflate);
        C24750yX.A0G(viewInflate, 1);
        C37579HtD c37579HtD = new C37579HtD(viewInflate);
        c37579HtD.A00 = (BetterTextView) viewInflate;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37579HtD;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        ImmutableList immutableList = this.A02;
        if (immutableList != null) {
            return immutableList.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        J4L j4l;
        ImmutableList immutableList = this.A02;
        if (immutableList == null || (j4l = (J4L) immutableList.get(i)) == null) {
            return 0;
        }
        return j4l.A00;
    }
}
