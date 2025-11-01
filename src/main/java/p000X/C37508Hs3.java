package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37508Hs3 extends C4K7 {
    public FbUserSession A00;
    public C02S A01;
    public JLZ A02;
    public MigColorScheme A03;
    public List A04;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        C24750yX.A0G(c44c, 0);
        if (!(c44c instanceof C37606Htf)) {
            throw AnonymousClass001.A0L("Unknown ViewHolder");
        }
        C42527KAz c42527KAz = (C42527KAz) this.A04.get(i);
        C37606Htf c37606Htf = (C37606Htf) c44c;
        MigColorScheme migColorScheme = this.A03;
        boolean zA0Q = C24750yX.A0Q(0, c42527KAz, migColorScheme);
        c37606Htf.A05 = c42527KAz;
        C180058dK c180058dK = c42527KAz.A00;
        String str = c180058dK.A05;
        if (str != null && str.length() != 0) {
            int i2 = c37606Htf.A00;
            BetterTextView betterTextView = c37606Htf.A06;
            if (i2 == zA0Q) {
                betterTextView.setEllipsize(null);
                betterTextView.setMaxLines(Integer.MAX_VALUE);
            } else {
                betterTextView.setLines(2);
                betterTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
            betterTextView.setText(str);
        }
        BetterTextView betterTextView2 = c37606Htf.A06;
        AbstractC22355AkG.A16(betterTextView2, migColorScheme);
        U9Q u9q = c180058dK.A02;
        int iCsG = u9q != null ? migColorScheme.CsG(u9q) : 0;
        ImageView imageView = c37606Htf.A01;
        Context contextA0B = AbstractC93734aB.A0B(imageView);
        EnumC34131dQ enumC34131dQ = c180058dK.A01;
        C24750yX.A0C(enumC34131dQ);
        Drawable drawableA09 = AbstractC165617oR.A0D(c37606Htf.A03).A09(enumC34131dQ);
        int dimensionPixelSize = contextA0B.getResources().getDimensionPixelSize(2132344848);
        int iA06 = AbstractC36440HSv.A06(contextA0B);
        C37083HiG c37083HiG = new C37083HiG();
        c37083HiG.A03 = drawableA09;
        c37083HiG.A01 = dimensionPixelSize;
        c37083HiG.A00 = iA06;
        Paint paintA0V = AbstractC36435HSq.A0V(zA0Q ? 1 : 0);
        c37083HiG.A02 = paintA0V;
        paintA0V.setColor(iCsG);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        imageView.setImageDrawable(c37083HiG);
        AbstractC22355AkG.A16(betterTextView2, migColorScheme);
        View view = c37606Htf.A0I;
        view.setContentDescription(c180058dK.A05);
        view.setLongClickable(c180058dK.A03 != null);
        AbstractC36435HSq.A1S(view);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        if (i != 1) {
            throw AnonymousClass001.A0L("Unknown ViewType");
        }
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e00e1, viewGroup, false);
        int i2 = C02P.A0Q != this.A01.A02 ? 0 : 1;
        C4MP c4mp = (C4MP) AbstractC272018e.A05(489);
        FbUserSession fbUserSession = this.A00;
        AbstractC272018e.A0F(c4mp);
        try {
            List list = C44C.A0J;
            C18P.A1I(fbUserSession, viewInflate);
            C37606Htf c37606Htf = new C37606Htf(viewInflate);
            c37606Htf.A02 = fbUserSession;
            c37606Htf.A00 = i2;
            c37606Htf.A03 = AbstractC165607oQ.A0M();
            c37606Htf.A01 = (ImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0336);
            c37606Htf.A06 = (BetterTextView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0339);
            K09.A01(viewInflate, c37606Htf, 49);
            viewInflate.setOnLongClickListener(new K0Q(c37606Htf, 0));
            ViewOnTouchListenerC42255K0m.A00(viewInflate, c37606Htf, 3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c37606Htf.A04 = new C40609JLa(this);
            return c37606Htf;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return 1;
    }
}
