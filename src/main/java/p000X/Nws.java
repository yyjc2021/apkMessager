package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

@Deprecated
/* loaded from: classes9.dex */
public final class Nws implements OUR {
    public final Nwr A00 = (Nwr) AbstractC272018e.A05(132230);

    @Override // p000X.OUR
    public View BNs(View view, ViewGroup viewGroup, FbUserSession fbUserSession, OUU ouu, AbstractC48678NGv abstractC48678NGv) throws Resources.NotFoundException {
        M2J m2j;
        MJW mjwBBP = ouu.BBP();
        int iOrdinal = mjwBBP.ordinal();
        if (iOrdinal != 14) {
            if (iOrdinal == 3) {
                return this.A00.BNs(view, viewGroup, fbUserSession, ouu, abstractC48678NGv);
            }
            throw AnonymousClass002.A05(mjwBBP, "Illegal row type ", AnonymousClass001.A0k());
        }
        if (view == null) {
            C46374Lys c46374Lys = new C46374Lys(viewGroup.getContext());
            c46374Lys.A02 = AbstractC44814L6t.A0X();
            AbstractC44814L6t.A1K(c46374Lys, C01932._name_removed__res_0x7f1e0720);
            AbstractC165617oR.A11(c46374Lys, C41601rw.A02.A00(c46374Lys.getContext()));
            Resources resources = c46374Lys.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
            int iA0A = AbstractC36436HSr.A0A(resources);
            c46374Lys.setPadding(dimensionPixelSize, iA0A, dimensionPixelSize, iA0A);
            c46374Lys.A00 = ECG.A08(c46374Lys, R.id._name_removed__res_0x7f0b1485);
            c46374Lys.A01 = (GlyphView) AbstractC07540Bh.A02(c46374Lys, R.id._name_removed__res_0x7f0b0448);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            m2j = c46374Lys;
        } else {
            m2j = (M2J) view;
        }
        m2j.A0F(abstractC48678NGv);
        throw AnonymousClass001.A0R("selected");
    }
}
