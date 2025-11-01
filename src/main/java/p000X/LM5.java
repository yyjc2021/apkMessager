package p000X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LM5 extends C4K7 {
    public List A00;
    public List A01;
    public Function0 A02;
    public Function1 A03;
    public Function1 A04;
    public Function2 A05;
    public Function3 A06;
    public Function3 A07;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        C24750yX.A0G(c44c, 0);
        ORT ort = (ORT) this.A00.get(i);
        if (!(ort instanceof Lr8)) {
            if (!(ort instanceof Lr7)) {
                throw AnonymousClass001.A0L("Unknown item type");
            }
            Lr7 lr7 = (Lr7) ort;
            LithoView lithoView = ((LM8) c44c).A00;
            SY2 sy2 = lr7.A00;
            String str = lr7.A01;
            C18P.A1I(sy2, str);
            IKT ikt = new IKT();
            ikt.A00 = sy2;
            ikt.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(ikt);
            return;
        }
        LM9 lm9 = (LM9) c44c;
        Lr8 lr8 = (Lr8) ort;
        boolean z = AnonymousClass001.A1P(i, this.A00.size() - 1) && C24750yX.areEqual(lr8, AbstractC12100Xa.A0W(this.A00)) && AbstractC165627oS.A1Z(lr8.A05, this.A03);
        ImageView imageView = lm9.A01;
        imageView.setImageURI(Uri.fromFile(AnonymousClass001.A0G(lr8.A09)));
        LinearLayout linearLayout = lm9.A03;
        int i2 = C01903.fb_ic_tabs_card_edge;
        if (z) {
            i2 = C01903.fb_ic_tabs_selected_card_edge;
        }
        linearLayout.setBackgroundResource(i2);
        imageView.setClipToOutline(true);
        lm9.A00.setImageURI(Uri.fromFile(AnonymousClass001.A0G(lr8.A04)));
        lm9.A04.setText(lr8.A0A);
        ViewOnClickListenerC48816NbT.A00(lm9.A02, lr8, this, 4);
        GlyphButton glyphButton = lm9.A05;
        glyphButton.A02(-1);
        boolean zA1U = AnonymousClass001.A1U(this.A02.invoke());
        if (this.A00.size() == 1 && zA1U) {
            glyphButton.setVisibility(8);
        } else {
            ViewOnClickListenerC48816NbT.A00(glyphButton, lr8, this, 5);
        }
        String str2 = lr8.A06;
        if (str2 != null) {
            String str3 = lr8.A05;
            FKJ fkj = lr8.A01;
            LithoView lithoView2 = lm9.A06;
            lithoView2.setVisibility(0);
            Function3 function3 = this.A07;
            C24750yX.A0G(str3, 1);
            C24750yX.A0G(function3, 4);
            IMC imc = new IMC();
            imc.A02 = str3;
            imc.A01 = str2;
            imc.A00 = fkj;
            imc.A03 = function3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A10(imc);
            this.A06.invoke(str3, str2, fkj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        LM9 lm9;
        C24750yX.A0G(viewGroup, 0);
        if (i == 1) {
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e06c0, viewGroup, false);
            List list = C44C.A0J;
            C24750yX.A0F(viewInflate);
            C24750yX.A0G(viewInflate, 1);
            LM9 lm92 = new LM9(viewInflate);
            lm92.A01 = (ImageView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1636);
            lm92.A00 = (ImageView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1635);
            lm92.A05 = (GlyphButton) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b0480);
            lm92.A02 = (LinearLayout) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1634);
            lm92.A04 = (TextView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1638);
            lm92.A03 = (LinearLayout) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b1637);
            lm92.A06 = (LithoView) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b0e56);
            lm9 = lm92;
        } else {
            if (i != 2) {
                throw AnonymousClass001.A0L("Unknown item type");
            }
            View viewInflate2 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e06be, viewGroup, false);
            List list2 = C44C.A0J;
            C24750yX.A0F(viewInflate2);
            C24750yX.A0G(viewInflate2, 1);
            LM8 lm8 = new LM8(viewInflate2);
            lm8.A00 = (LithoView) AbstractC22353AkE.A0G(viewInflate2, R.id._name_removed__res_0x7f0b1633);
            lm9 = lm8;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lm9;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Object obj = this.A00.get(i);
        if (obj instanceof Lr8) {
            return 1;
        }
        if (obj instanceof Lr7) {
            return 2;
        }
        throw AnonymousClass001.A0L("Unknown item type");
    }
}
