package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.HsA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37515HsA extends C4K7 {
    public int A01;
    public String A02;
    public final C273418w A04 = AbstractC22354AkF.A0D();
    public List A03 = ImmutableList.m410of();
    public int A00 = 200;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws NumberFormatException {
        BetterTextView betterTextView;
        CharSequence charSequenceBjE;
        String str;
        C37604Htd c37604Htd = (C37604Htd) c44c;
        C24750yX.A0G(c37604Htd, 0);
        if (this.A03.size() > i) {
            C40212J5a c40212J5a = (C40212J5a) this.A03.get(i);
            C24750yX.A0G(c40212J5a, 0);
            UserTileView userTileView = c37604Htd.A00;
            Drawable background = userTileView.getBackground();
            C24750yX.A0K(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            String str2 = c40212J5a.A01;
            C37515HsA c37515HsA = c37604Htd.A06;
            if (C24750yX.areEqual(str2, c37515HsA.A02)) {
                gradientDrawable.setColor(c37515HsA.A01);
            } else {
                gradientDrawable.setColor(0);
            }
            userTileView.A03(C53512a1.A02(C18N.A0a(str2)));
            c37604Htd.A03.setText(c40212J5a.A04);
            c37604Htd.A02.setText(c40212J5a.A02);
            String str3 = c40212J5a.A00;
            if (!Platform.stringIsNullOrEmpty(str3)) {
                C0M4 c0m4 = c37515HsA.A04.A00;
                if (((InterfaceC77103i2) c0m4.get()).BcV(str3)) {
                    betterTextView = c37604Htd.A01;
                    charSequenceBjE = ((InterfaceC77103i2) c0m4.get()).BjE(str3, betterTextView.getTextSize());
                } else {
                    betterTextView = c37604Htd.A01;
                    charSequenceBjE = null;
                }
            }
            betterTextView.setText(charSequenceBjE);
            BetterTextView betterTextView2 = c37604Htd.A04;
            String str4 = c40212J5a.A03;
            if (str4 == null) {
                throw AnonymousClass001.A0O();
            }
            int i2 = Integer.parseInt(str4);
            if (i2 < 1 || i2 > 99) {
                str = "";
            } else {
                str = "TH";
                if (i2 < 11 || i2 > 13) {
                    int i3 = i2 % 10;
                    if (i3 == 1) {
                        str = "ST";
                    } else if (i3 == 2) {
                        str = "ND";
                    } else if (i3 == 3) {
                        str = "RD";
                    }
                }
            }
            String strA0D = AbstractC10760Rg.A0D(i2, str);
            C24750yX.A0C(strA0D);
            betterTextView2.setText(strA0D);
            this.A00 = c37604Htd.A0I.getWidth();
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        List list = C44C.A0J;
        return new C37604Htd(AbstractC22353AkE.A0F(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0052, false), this);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size();
    }
}
