package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ov0 */
/* loaded from: classes10.dex */
public final class C51536Ov0 extends C4K7 {
    public QFL A00;
    public final HTL A02 = (HTL) AbstractC272018e.A05(681);
    public ImmutableList A01 = ImmutableList.m410of();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C51550OvG c51550OvG = (C51550OvG) c44c;
        C201569hP c201569hP = (C201569hP) this.A01.get(i);
        QFL qfl = this.A00;
        if (c201569hP != null) {
            c51550OvG.A02.setImageURI(c201569hP.A00);
            TextView textView = c51550OvG.A03;
            textView.setText(((InterfaceC77103i2) C273418w.A0D(c51550OvG.A07)).BjE(c201569hP.A03, textView.getTextSize()));
            TextView textView2 = c51550OvG.A04;
            textView2.setText(((InterfaceC77103i2) C273418w.A0D(c51550OvG.A07)).BjE(c201569hP.A04, textView2.getTextSize()));
            GlyphButton glyphButton = c51550OvG.A06;
            glyphButton.setVisibility(8);
            View view = c201569hP.A02;
            View view2 = c51550OvG.A01;
            if (view != null) {
                view2.setVisibility(0);
                AbstractC57642SsJ.A00(view, (ViewGroup) view2);
            } else {
                view2.setVisibility(8);
            }
            c51550OvG.A0I.setOnClickListener(new ViewOnClickListenerC54167QxX(c201569hP, qfl, 3));
            glyphButton.setOnClickListener(new ViewOnClickListenerC54167QxX(c201569hP, qfl, 4));
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0539, viewGroup, false);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        AbstractC272018e.A0F(this.A02);
        try {
            List list = C44C.A0J;
            C18Q.A0W(fbUserSessionA0N, context, viewInflate);
            C51550OvG c51550OvG = new C51550OvG(viewInflate);
            c51550OvG.A05 = fbUserSessionA0N;
            c51550OvG.A00 = context;
            View viewRequireViewById = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b11fa);
            C24750yX.A0K(viewRequireViewById, ECE.A00(0));
            c51550OvG.A02 = (ImageView) viewRequireViewById;
            View viewRequireViewById2 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b120c);
            String strA00 = AbstractC36434HSp.A00(0);
            C24750yX.A0K(viewRequireViewById2, strA00);
            TextView textView = (TextView) viewRequireViewById2;
            c51550OvG.A03 = textView;
            View viewRequireViewById3 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b13f4);
            C24750yX.A0K(viewRequireViewById3, strA00);
            TextView textView2 = (TextView) viewRequireViewById3;
            c51550OvG.A04 = textView2;
            View viewRequireViewById4 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b06df);
            C24750yX.A0K(viewRequireViewById4, "null cannot be cast to non-null type com.facebook.fbui.widget.glyph.GlyphButton");
            GlyphButton glyphButton = (GlyphButton) viewRequireViewById4;
            c51550OvG.A06 = glyphButton;
            View viewRequireViewById5 = viewInflate.requireViewById(R.id._name_removed__res_0x7f0b135a);
            C24750yX.A0C(viewRequireViewById5);
            c51550OvG.A01 = viewRequireViewById5;
            c51550OvG.A07 = C273518x.A00(66287);
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
            c51550OvG.A08 = migColorScheme;
            textView.setTextColor(migColorScheme.B7S());
            textView2.setTextColor(migColorScheme.BCT());
            glyphButton.A02(migColorScheme.BCP());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c51550OvG;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }
}
