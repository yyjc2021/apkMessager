package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Avq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23037Avq extends ClickableSpan {

    /* renamed from: $t */
    public final int f1042$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final Object A09;

    public C23037Avq(MJ1 mj1, FbUserSession fbUserSession, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, C41681s6 c41681s6, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, int i) {
        this.f1042$t = i;
        this.A09 = gamingLoginNativeToSComponent;
        this.A02 = fbUserSession;
        this.A00 = c41681s6;
        this.A06 = c45907LmD;
        this.A07 = c2jg;
        this.A08 = c2jg2;
        this.A03 = c27614Cyd;
        this.A01 = mj1;
        this.A05 = c2jg3;
        this.A04 = c2jg4;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A09;
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        C41681s6 c41681s6 = (C41681s6) this.A00;
        Context contextA00 = C41681s6.A00(c41681s6);
        C45907LmD c45907LmD = (C45907LmD) this.A06;
        C2JG c2jg = (C2JG) this.A07;
        C2JG c2jg2 = (C2JG) this.A08;
        C27614Cyd c27614Cyd = (C27614Cyd) this.A03;
        MJ1 mj1 = (MJ1) this.A01;
        C2JG c2jg3 = (C2JG) this.A05;
        C2JG c2jg4 = (C2JG) this.A04;
        gamingLoginNativeToSComponent.A06.A00();
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        AbstractC42681u7.A02(null, null, new C29045Dm7(contextA00, mj1, fbUserSession, c27614Cyd, c45907LmD, gamingLoginNativeToSComponent, c41681s6, c2jg, c2jg2, c2jg3, c2jg4, null), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (this.f1042$t == 0) {
            C24750yX.A0G(textPaint, 0);
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
            textPaint.setColor(((C41681s6) this.A00).A0C.getColor(C01872._name_removed__res_0x7f180003));
            return;
        }
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
        textPaint.setColor(((C41681s6) this.A00).A0C.getColor(C01872._name_removed__res_0x7f180234));
        textPaint.setFakeBoldText(false);
    }
}
