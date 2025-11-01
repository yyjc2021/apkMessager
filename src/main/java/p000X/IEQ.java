package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEQ extends AbstractC878046y {
    public static final ViewOnTouchListenerC37114Hil A00(C45U c45u) throws Resources.NotFoundException {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil = new ViewOnTouchListenerC37114Hil();
        viewOnTouchListenerC37114Hil.A0C = c1Ae;
        viewOnTouchListenerC37114Hil.A00 = 1.0f;
        Context contextA04 = ECJ.A04(c1Ae);
        ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = (ViewOnTouchListenerC37115Him) C273318u.A05(contextA04, 114932);
        Resources resources = contextA04.getResources();
        viewOnTouchListenerC37114Hil.A09 = contextA04;
        viewOnTouchListenerC37114Hil.A05 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190164);
        viewOnTouchListenerC37114Hil.A06 = resources.getDimensionPixelSize(2132344938);
        viewOnTouchListenerC37114Hil.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009a);
        viewOnTouchListenerC37114Hil.A03 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190072);
        viewOnTouchListenerC37114Hil.A04 = resources.getDimensionPixelSize(2132344901);
        viewOnTouchListenerC37114Hil.A07 = AbstractC36436HSr.A0A(resources);
        viewOnTouchListenerC37114Hil.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
        Drawable drawable = resources.getDrawable(C01903.slider_sticker_background);
        if (drawable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        viewOnTouchListenerC37114Hil.A0A = drawable;
        drawable.setCallback(viewOnTouchListenerC37114Hil);
        Drawable drawable2 = resources.getDrawable(C01892.question_background_shadow);
        if (drawable2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        viewOnTouchListenerC37114Hil.A0B = drawable2;
        drawable2.setCallback(viewOnTouchListenerC37114Hil);
        C37109Hig c37109Hig = new C37109Hig();
        C273418w c273418wA0f = AbstractC36436HSr.A0f(contextA04);
        c37109Hig.A00 = c273418wA0f;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA0f);
        Resources resources2 = contextA04.getResources();
        int dimensionPixelSize = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190062);
        C37097HiU c37097HiU = new C37097HiU(contextA04, resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19002e));
        c37109Hig.A01 = c37097HiU;
        c37097HiU.A04(Layout.Alignment.ALIGN_CENTER);
        c37097HiU.setCallback(c37109Hig);
        c37097HiU.A03(-16777216);
        c37097HiU.A02(dimensionPixelSize);
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        TextPaint textPaint = c37097HiU.A09;
        textPaint.setTypeface(typefaceCreate);
        C24750yX.A0G(C273418w.A04(c37097HiU.A0A), 0);
        C37097HiU.A00(c37097HiU);
        c37097HiU.invalidateSelf();
        C24750yX.A0G(fbUserSessionA04, 0);
        textPaint.setLetterSpacing(-0.03f);
        C37097HiU.A00(c37097HiU);
        c37097HiU.invalidateSelf();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        viewOnTouchListenerC37114Hil.A0G = c37109Hig;
        c37109Hig.setCallback(viewOnTouchListenerC37114Hil);
        c37109Hig.A01.A03(-16777216);
        c37109Hig.invalidateSelf();
        viewOnTouchListenerC37114Hil.A0F = viewOnTouchListenerC37115Him;
        viewOnTouchListenerC37115Him.setCallback(viewOnTouchListenerC37114Hil);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190165);
        C37123Hiu c37123Hiu = viewOnTouchListenerC37115Him.A0F;
        float f = dimensionPixelSize2;
        c37123Hiu.A00 = f;
        c37123Hiu.A03.A02(f);
        C37084HiH c37084HiH = c37123Hiu.A04;
        c37084HiH.A00 = c37123Hiu.A00 / 2.0f;
        c37084HiH.invalidateSelf();
        C37116Hin c37116Hin = c37123Hiu.A05;
        c37116Hin.A00 = c37123Hiu.A00;
        c37116Hin.invalidateSelf();
        c37123Hiu.invalidateSelf();
        viewOnTouchListenerC37115Him.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190166);
        viewOnTouchListenerC37115Him.invalidateSelf();
        float dimensionPixelSize3 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190058);
        viewOnTouchListenerC37115Him.A01 = dimensionPixelSize3 / 2.0f;
        viewOnTouchListenerC37115Him.A02 = dimensionPixelSize3;
        viewOnTouchListenerC37115Him.invalidateSelf();
        int dimensionPixelSize4 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        C37084HiH c37084HiH2 = viewOnTouchListenerC37115Him.A0G;
        c37084HiH2.A00 = dimensionPixelSize4 / 2.0f;
        c37084HiH2.invalidateSelf();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return viewOnTouchListenerC37114Hil;
    }
}
