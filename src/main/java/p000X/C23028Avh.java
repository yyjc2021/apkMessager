package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.threadsettings.picker.customtheme.fragment.GeneratedThemeCreationFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Avh */
/* loaded from: classes6.dex */
public final class C23028Avh extends ClickableSpan {

    /* renamed from: $t */
    public final int f1038$t;
    public final Object A00;

    public C23028Avh(Object obj, int i) {
        this.f1038$t = i;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        String str;
        switch (this.f1038$t) {
            case 0:
                C24750yX.A0G(view, 0);
                C40295J8q c40295J8q = ((C6I) this.A00).A01;
                if (c40295J8q != null) {
                    Context contextA0B = AbstractC93734aB.A0B(view);
                    FbUserSession fbUserSession = c40295J8q.A01;
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    String strBGV = mobileConfigUnsafeContext.BGV(C1DO.A0A, C18M.A00(1386), 36881137573889079L);
                    C24750yX.A0C(strBGV);
                    ((GTB) C273418w.A0D(c40295J8q.A07)).A0B(contextA0B, C0C4.A04(strBGV), fbUserSession);
                    return;
                }
                str = "flmEffectConsentController";
                break;
            case 1:
                return;
            case 2:
                C24750yX.A0G(view, 0);
                ((C24832Bm9) this.A00).A01.BoQ(view);
                return;
            case 3:
                C25157BrO.A05((C25157BrO) this.A00);
                return;
            case 4:
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                C272118f.A01(132785);
                C06I c06iA0q = AbstractC22359AkK.A0q();
                C1BN.A09();
                c06iA0q.A02().A0B(contextA03, AbstractC93734aB.A0D(AbstractC93734aB.A0G(C18O.A0k(C1CO.A08(), 36884818360927804L))));
                return;
            case 5:
                C24750yX.A0G(view, 0);
                ((CVV) this.A00).A01.onClick(view);
                return;
            case 6:
                C24746Bkl c24746Bkl = (C24746Bkl) this.A00;
                c24746Bkl.A06.Btz();
                C81443qI c81443qI = c24746Bkl.A04;
                C2KO c2ko = C2KO.A0k;
                BSc bSc = c24746Bkl.A05;
                C81443qI.A04(EnumC81693qi.A0P, bSc.A00, bSc.A01, c2ko, c81443qI, null, null, null, null);
                return;
            default:
                C26821Ck6 c26821Ck6 = ((C24449Bfy) this.A00).A00;
                GTB gtbA0W = AbstractC22359AkK.A0W();
                GeneratedThemeCreationFragment generatedThemeCreationFragment = c26821Ck6.A00;
                FbUserSession fbUserSession2 = generatedThemeCreationFragment.A03;
                if (fbUserSession2 != null) {
                    gtbA0W.A0D(generatedThemeCreationFragment.requireContext(), C0C4.A04("https://www.facebook.com/policies/other-policies/ais-terms"), fbUserSession2, EnumC93794aH.A0B);
                    return;
                } else {
                    str = "fbUserSession";
                    break;
                }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        boolean z;
        Typeface typefaceCreate;
        switch (this.f1038$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(((C41681s6) this.A00).A0C.getColor(C01872._name_removed__res_0x7f1801ba));
                z = true;
                textPaint.setFakeBoldText(z);
                break;
            case 2:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                break;
            case 3:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setColor(((C25157BrO) this.A00).A02.BCT());
                textPaint.setUnderlineText(false);
                typefaceCreate = Typeface.create(Typeface.DEFAULT, 1);
                textPaint.setTypeface(typefaceCreate);
                break;
            case 4:
                z = false;
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(AbstractC22353AkE.A03(((C41681s6) this.A00).A0C, EnumC41571rt.A0B));
                textPaint.setFakeBoldText(z);
                break;
            case 5:
                C24750yX.A0G(textPaint, 0);
                CVV cvv = (CVV) this.A00;
                textPaint.linkColor = cvv.A02.AwF();
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                typefaceCreate = C2I4.A02.A00(cvv.A00);
                textPaint.setTypeface(typefaceCreate);
                break;
        }
    }
}
