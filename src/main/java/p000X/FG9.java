package p000X;

import android.text.Editable;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class FG9 extends AbstractC48779Nar {

    /* renamed from: $t */
    public final int f1745$t;
    public final Object A00;

    public FG9(Object obj, int i) {
        this.f1745$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC48779Nar, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f1745$t != 0) {
            EWC ewc = (EWC) this.A00;
            ImmutableList immutableList = EWC.A04;
            C30415EMd c30415EMd = ewc.A00;
            if (c30415EMd != null) {
                c30415EMd.A0E(editable.toString());
                return;
            }
            return;
        }
        C30607EVz c30607EVz = (C30607EVz) this.A00;
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        if (c30607EVz.A0d) {
            c30607EVz.A0d = false;
            TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView = c30607EVz.A0K.A0N;
            if (tokenizedAutoCompleteTextView != null) {
                tokenizedAutoCompleteTextView.setText("");
            }
            C30607EVz.A0D(c30607EVz);
            C34229GDq c34229GDq = c30607EVz.A0K;
            String str = c30607EVz.A0W;
            TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView2 = c34229GDq.A0N;
            if (tokenizedAutoCompleteTextView2 != null) {
                tokenizedAutoCompleteTextView2.A0F(str);
            }
            c30607EVz.A0W = "";
            return;
        }
        boolean zA09 = AbstractC29281Ij.A09(c30607EVz.A0V);
        boolean zA092 = AbstractC29281Ij.A09(c30607EVz.A0K.A02());
        if (!AbstractC29281Ij.A09(c30607EVz.A0K.A02())) {
            c30607EVz.A0B.get();
            c30607EVz.A0K.A02();
        } else if (!zA09 && zA092) {
            ((GQG) c30607EVz.A0B.get()).A03(c30607EVz.A0S);
        }
        if (c30607EVz.A0f) {
            c30607EVz.A0f = false;
        } else {
            if (zA09 != zA092) {
                c30607EVz.A0M.A03(false);
                C30607EVz.A0L(c30607EVz, c30607EVz.A0V);
            }
            if (!zA09 || !zA092) {
                c30607EVz.A0G.A0F(c30607EVz.A0K.A02());
            }
        }
        if (AbstractC29281Ij.A0B(c30607EVz.A0V, c30607EVz.A0K.A02())) {
            return;
        }
        C30607EVz.A0E(c30607EVz);
    }
}
