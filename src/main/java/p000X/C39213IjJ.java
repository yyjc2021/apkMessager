package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomLinearLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.IjJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39213IjJ extends CustomLinearLayout {
    public final TextView A00;
    public final GlyphView A01;
    public final C273418w A02;
    public final C273418w A03;
    public final MigColorScheme A04;

    public C39213IjJ(Context context, MigColorScheme migColorScheme, UserKey userKey, boolean z) {
        TextView textView;
        Resources resources;
        int i;
        Drawable drawableA0A;
        super(context);
        this.A04 = migColorScheme;
        this.A02 = C273518x.A00(65608);
        this.A03 = C273318u.A00(114858);
        A0E(C01932._name_removed__res_0x7f1e0635);
        this.A01 = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0395);
        TextView textViewA08 = ECG.A08(this, R.id._name_removed__res_0x7f0b03a6);
        this.A00 = textViewA08;
        AbstractC22355AkG.A16(textViewA08, migColorScheme);
        AbstractC36435HSq.A1S(this);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC76803hP.A0G(context);
        FbUserSession fbUserSession = C19p.A07;
        if (z) {
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            boolean zBcN = ((C46M) C273418w.A0D(this.A02)).BcN(userKey);
            GlyphView glyphView = this.A01;
            JOT jot = (JOT) C273418w.A0D(this.A03);
            MigColorScheme migColorScheme2 = this.A04;
            if (zBcN) {
                C24750yX.A0I(fbUserSessionA06, migColorScheme2);
                Drawable drawableA0A2 = AbstractC165617oR.A0D(jot.A00).A0A(EnumC34131dQ.A1U, migColorScheme2.AWt());
                int intrinsicWidth = drawableA0A2.getIntrinsicWidth() / 4;
                int intrinsicWidth2 = drawableA0A2.getIntrinsicWidth();
                int intrinsicHeight = drawableA0A2.getIntrinsicHeight();
                int iAqZ = migColorScheme2.AqZ();
                C37054Hhn c37054Hhn = new C37054Hhn();
                c37054Hhn.A03 = intrinsicWidth2;
                c37054Hhn.A02 = intrinsicHeight;
                c37054Hhn.A01 = intrinsicWidth;
                c37054Hhn.A00 = iAqZ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                drawableA0A = AbstractC22358AkJ.A0F(drawableA0A2, new C39002Iea(c37054Hhn));
            } else {
                C24750yX.A0G(migColorScheme2, 1);
                drawableA0A = AbstractC165617oR.A0D(jot.A00).A0A(EnumC34131dQ.A1U, migColorScheme2.AWt());
            }
            glyphView.setImageDrawable(drawableA0A);
            textView = this.A00;
            resources = getResources();
            i = 2132030428;
        } else {
            C1BN.A06(interfaceC90234Iy);
            GlyphView glyphView2 = this.A01;
            JOT jot2 = (JOT) C273418w.A0D(this.A03);
            MigColorScheme migColorScheme3 = this.A04;
            C24750yX.A0G(migColorScheme3, 1);
            AbstractC36436HSr.A1H(glyphView2, EnumC34131dQ.A5X, AbstractC165617oR.A0D(jot2.A00), migColorScheme3.AWt());
            textView = this.A00;
            resources = getResources();
            i = 2132030429;
        }
        AbstractC36436HSr.A14(resources, textView, i);
    }
}
