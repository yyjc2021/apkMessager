package p000X;

import android.text.Spanned;
import android.widget.TextView;
import java.util.List;
import java.util.Set;

/* loaded from: classes11.dex */
public final class SMT extends SMV {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(7);
    public final TextView A00;

    public SMT(TextView textView, NMM nmm) {
        super(textView, nmm);
        this.A00 = (TextView) ((NMM) this).A00;
        A03();
        A04(A0c().A0u().A00);
    }

    public String A01() {
        if (this.A00.getText() instanceof Spanned) {
            return null;
        }
        return "Roboto";
    }

    private void A03() {
        Set set = this.A06;
        set.add(SUN.TEXT);
        set.add(SUN.TEXT_PARENT);
    }

    private void A04(TEF tef) {
        NFD nfd = this.A04;
        CallableC56303Rzv.A01(nfd, SX7.A0J, tef, this, 9);
        CallableC56303Rzv.A01(nfd, SX7.A0K, tef, this, 8);
        CallableC59793Txl.A02(nfd, SX7.A1J, this, 27);
        CallableC59793Txl.A02(nfd, SX7.A1K, this, 26);
        CallableC59793Txl.A02(nfd, SX7.A1P, this, 25);
        CallableC59793Txl.A02(nfd, SX7.A1O, this, 24);
        CallableC59793Txl.A02(nfd, SX7.A1I, this, 23);
    }

    @Override // p000X.SMV, p000X.NMM
    public List A0q() {
        TextView textView = this.A00;
        return TII.A01(textView.getLayout(), this, textView.getText(), null, textView.getTotalPaddingLeft(), textView.getTotalPaddingTop());
    }
}
