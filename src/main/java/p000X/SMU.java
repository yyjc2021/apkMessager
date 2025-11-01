package p000X;

import android.text.Spanned;
import android.util.Pair;
import com.facebook.rendercore.text.RCTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SMU extends SMV {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(14);
    public final RCTextView A00;

    public SMU(RCTextView rCTextView, NMM nmm) {
        super(rCTextView, nmm);
        this.A00 = (RCTextView) ((NMM) this).A00;
        A06();
        A07(A0c().A0u().A00);
    }

    public Integer A02() {
        return this.A00.A0F instanceof Spanned ? null : 400;
    }

    public String A04() {
        if (this.A00.A0F instanceof Spanned) {
            return null;
        }
        return "Roboto";
    }

    private void A06() {
        Set set = this.A06;
        set.add(SUN.TEXT);
        set.add(SUN.TEXT_PARENT);
    }

    private void A07(TEF tef) {
        NFD nfd = this.A04;
        CallableC56303Rzv.A01(nfd, SX7.A0J, tef, this, 14);
        CallableC56303Rzv.A01(nfd, SX7.A0K, tef, this, 13);
        CallableC59793Txl.A02(nfd, SX7.A1J, this, 84);
        CallableC59793Txl.A02(nfd, SX7.A1K, this, 83);
        CallableC59793Txl.A02(nfd, SX7.A1P, this, 82);
        nfd.A01(SX7.A1O, new CallableC59789Txh(this));
        CallableC59793Txl.A02(nfd, SX7.A1I, this, 81);
    }

    @Override // p000X.SMV, p000X.NMM
    public List A0q() {
        RCTextView rCTextView = this.A00;
        CharSequence charSequence = rCTextView.A0F;
        if (!(charSequence instanceof Spanned)) {
            return Collections.emptyList();
        }
        Spanned spanned = (Spanned) charSequence;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iA09 = 0;
        S2H[] s2hArr = (S2H[]) spanned.getSpans(0, spanned.length(), S2H.class);
        int length = s2hArr.length;
        int iA092 = 0;
        while (iA092 < length) {
            S2H s2h = s2hArr[iA092];
            Pair pairA00 = TII.A00(spanned, s2h);
            C24750yX.A0G(s2h, 1);
            SMM smm = new SMM(s2h);
            smm.A00 = s2h;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Sfc sfc = new Sfc();
            sfc.A00 = pairA00;
            sfc.A01 = smm;
            iA092 = ECK.A09(sfc, arrayListA0t, iA092);
        }
        C37167Hjl[] c37167HjlArr = (C37167Hjl[]) spanned.getSpans(0, spanned.length(), C37167Hjl.class);
        int length2 = c37167HjlArr.length;
        while (iA09 < length2) {
            C37167Hjl c37167Hjl = c37167HjlArr[iA09];
            Pair pairA002 = TII.A00(spanned, c37167Hjl);
            C24750yX.A0G(c37167Hjl, 1);
            SML sml = new SML(c37167Hjl);
            sml.A00 = c37167Hjl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Sfc sfc2 = new Sfc();
            sfc2.A00 = pairA002;
            sfc2.A01 = sml;
            iA09 = ECK.A09(sfc2, arrayListA0t, iA09);
        }
        return TII.A01(rCTextView.A0B, this, rCTextView.A0F, arrayListA0t, 0, 0);
    }
}
