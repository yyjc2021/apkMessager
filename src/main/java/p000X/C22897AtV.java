package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.AtV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22897AtV extends ClickableSpan {

    /* renamed from: $t */
    public final int f1023$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C22897AtV(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1023$t = i;
        this.A03 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj4;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        C140926iV c140926iV;
        FbUserSession fbUserSession;
        Context contextA03;
        String str;
        switch (this.f1023$t) {
            case 0:
                HTZ htz = (HTZ) this.A03;
                AbstractC22360AkL.A1M(htz, AbstractC22355AkG.A0k(htz), (InterfaceC44543KyP) this.A02, this.A00);
                return;
            case 1:
                GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A03;
                Context contextA00 = AbstractC480329m.A00((InterfaceC881248q) this.A02);
                C23416B7l c23416B7lA0w = ((C45907LmD) this.A01).A0w();
                GamingLoginNativeToSComponent.A0A(contextA00, gamingLoginNativeToSComponent, c23416B7lA0w != null ? c23416B7lA0w.A0t(-1891164985) : null);
                return;
            case 2:
                c140926iV = (C140926iV) this.A03;
                fbUserSession = (FbUserSession) this.A02;
                contextA03 = AbstractC22354AkF.A03(this.A01);
                str = "https://www.messenger.com/help/863157058843539";
                break;
            case 3:
                c140926iV = (C140926iV) this.A03;
                fbUserSession = (FbUserSession) this.A02;
                contextA03 = AbstractC22354AkF.A03(this.A01);
                str = "https://www.messenger.com/help/899115185262737";
                break;
            case 4:
                ((C140926iV) this.A02).A0M(AbstractC480329m.A00((InterfaceC881248q) this.A03), AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more"), (FbUserSession) this.A01, "SecurityAlertsLayout.ResourcesScope.getSummaryTextWithLink");
                return;
            default:
                C9Q5.A07((C41681s6) this.A00, (C142566lf) this.A01, ((InterfaceC1519178w) this.A02).AX7().actionName);
                return;
        }
        c140926iV.A0L(contextA03, AbstractC93734aB.A0G(str), fbUserSession, EnumC93794aH.A01);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        String strA0E;
        U9Q u9qA01;
        int iCsG;
        MigColorScheme migColorScheme;
        C29V c29v;
        Context context;
        Integer num;
        switch (this.f1023$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                HTZ htzB0l = ((HTZ) this.A03).B0l(38);
                if (htzB0l == null || (strA0E = htzB0l.A0E()) == null || strA0E.length() == 0 || (u9qA01 = AbstractC22879AtB.A01(strA0E)) == null) {
                    return;
                }
                iCsG = ((MigColorScheme) this.A01).CsG(u9qA01);
                textPaint.setColor(iCsG);
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(((C41681s6) this.A00).A0C.getColor(C01872._name_removed__res_0x7f1801ba));
                textPaint.setFakeBoldText(true);
                return;
            case 2:
            case 3:
            default:
                C24750yX.A0G(textPaint, 0);
                migColorScheme = (MigColorScheme) this.A00;
                c29v = C29V.A07;
                break;
            case 4:
                C24750yX.A0G(textPaint, 0);
                textPaint.setFakeBoldText(true);
                migColorScheme = (MigColorScheme) this.A00;
                c29v = C29V.A09;
                break;
            case 5:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                int i = ((C142566lf) this.A01).A01;
                if (i == 4 || i == 10012 || i == 10024) {
                    textPaint.setUnderlineText(false);
                    context = c41681s6.A0C;
                    num = C0RG.A0C;
                } else {
                    if (i != 21) {
                        return;
                    }
                    textPaint.setUnderlineText(false);
                    context = c41681s6.A0C;
                    num = C0RG.A0N;
                }
                textPaint.setTypeface(C43911wQ.A01(context, num));
                return;
        }
        iCsG = migColorScheme.CsG(c29v);
        textPaint.setColor(iCsG);
    }
}
