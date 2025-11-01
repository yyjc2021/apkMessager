package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Avk */
/* loaded from: classes6.dex */
public final class C23031Avk extends ClickableSpan {

    /* renamed from: $t */
    public final int f1040$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C23031Avk(int i, Object obj, Object obj2, Object obj3) {
        this.f1040$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        GamingLoginNativeToSComponent gamingLoginNativeToSComponent;
        Context context;
        HT4 ht4A0w;
        int i;
        String strA0t;
        Intent intentA00;
        C0zP c0zPA05;
        C41681s6 c41681s6AgU;
        switch (this.f1040$t) {
            case 0:
                gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                context = (Context) this.A00;
                ht4A0w = ((C45907LmD) this.A01).A0w();
                if (ht4A0w != null) {
                    i = -1891164985;
                    strA0t = ht4A0w.A0t(i);
                    GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
                    break;
                }
                strA0t = null;
                GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
            case 1:
                gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                context = (Context) this.A00;
                ht4A0w = ((C45907LmD) this.A01).A0w();
                if (ht4A0w != null) {
                    i = -867963657;
                    strA0t = ht4A0w.A0t(i);
                    GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
                    break;
                }
                strA0t = null;
                GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
            case 2:
                gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                context = (Context) this.A00;
                ht4A0w = (HT4) this.A01;
                i = 1145934484;
                strA0t = ht4A0w.A0t(i);
                GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
                break;
            case 3:
                gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                context = (Context) this.A00;
                ht4A0w = (HT4) this.A01;
                i = 526820757;
                strA0t = ht4A0w.A0t(i);
                GamingLoginNativeToSComponent.A0A(context, gamingLoginNativeToSComponent, strA0t);
                break;
            case 4:
                AbstractC22359AkK.A0W().A0D(AbstractC22355AkG.A08(this.A01), AbstractC93734aB.A0H("https://www.facebook.com/privacy/policy/"), (FbUserSession) this.A00, EnumC93794aH.A1V);
                ((C24474BgN) this.A02).A04.invoke(CNY.PRIVACY_POLICY_LINK);
                break;
            case 5:
                intentA00 = AbstractC27654CzP.A00(AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782/?ref=learn_more"));
                c0zPA05 = ((C06I) this.A00).A05();
                c41681s6AgU = (C41681s6) this.A01;
                c0zPA05.A0B(c41681s6AgU.A0C, intentA00);
                break;
            case 6:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                C06I c06iA0q = AbstractC22359AkK.A0q();
                intentA00 = AbstractC93734aB.A0D(AbstractC93734aB.A0G("https://www.facebook.com/help/366763385900883?ref=ipl"));
                c0zPA05 = c06iA0q.A05();
                c41681s6AgU = interfaceC881248q.AgU();
                c0zPA05.A0B(c41681s6AgU.A0C, intentA00);
                break;
            case 7:
                AbstractC165627oS.A0c().A01(AbstractC22354AkF.A03(this.A01), AbstractC93734aB.A0G("https://facebook.com/help/messenger-app/147596532316790"), (FbUserSession) this.A02);
                break;
            case 8:
                C24750yX.A0G(view, 0);
                GTB gtb = (GTB) C273418w.A0D(((CU9) this.A02).A02);
                AbstractC22355AkG.A13(view.getContext(), (FbUserSession) this.A01, gtb, "https://www.facebook.com/help/messenger-app/448372435190713?ref=bugreporter");
                break;
            default:
                C24750yX.A0G(view, 0);
                Context context2 = ((C23154Ay6) this.A00).A00;
                C24750yX.A0G(context2, 0);
                Intent intentA08 = AnonymousClass001.A08(AbstractC44809L6o.A00(4));
                intentA08.setData(C0C4.A04(AbstractC10760Rg.A0Z("package:", context2.getPackageName())));
                AbstractC10200Or.A01(context2, intentA08);
                break;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C23416B7l c23416B7lA0w;
        int i;
        switch (this.f1040$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                c23416B7lA0w = ((C45907LmD) this.A01).A0w();
                if (c23416B7lA0w != null) {
                    i = -1891164985;
                    break;
                } else {
                    return;
                }
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                c23416B7lA0w = ((C45907LmD) this.A01).A0w();
                if (c23416B7lA0w != null) {
                    i = -867963657;
                    break;
                } else {
                    return;
                }
            case 2:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(C41601rw.A02.A01((Context) this.A00));
                textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            case 3:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(C41601rw.A02.A01((Context) this.A00));
                textPaint.setTypeface(Typeface.DEFAULT_BOLD);
                return;
            case 4:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 5:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(((MigColorScheme) this.A02).Ac0());
                textPaint.setTypeface(C2I4.A03.A00(AbstractC22354AkF.A03(this.A01)));
                return;
            case 6:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(AbstractC22353AkE.A03(AbstractC22355AkG.A08(this.A01), EnumC41571rt.A0B));
                textPaint.setFakeBoldText(false);
                return;
            case 7:
                C24750yX.A0G(textPaint, 0);
                textPaint.setFakeBoldText(true);
                textPaint.setColor(((MigColorScheme) this.A00).CsG(C29V.A09));
                return;
            case 8:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(((MigColorScheme) this.A00).AwF());
                return;
            default:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                long j = C23154Ay6.A0k;
                return;
        }
        String strA0t = c23416B7lA0w.A0t(i);
        if (strA0t == null || strA0t.length() <= 0) {
            return;
        }
        textPaint.setColor(AbstractC22353AkE.A03((Context) this.A00, EnumC41571rt.A01));
    }
}
