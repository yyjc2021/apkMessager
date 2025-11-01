package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class EOJ extends ClickableSpan {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ EnumC32520FNw A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ C34447GSv A06;
    public final /* synthetic */ C32822Fcp A07;
    public final /* synthetic */ List A08;
    public final /* synthetic */ Function0 A09;

    public EOJ(Context context, C0X0 c0x0, EnumC32520FNw enumC32520FNw, FbUserSession fbUserSession, ThreadSummary threadSummary, C34447GSv c34447GSv, C32822Fcp c32822Fcp, List list, Function0 function0, long j) {
        this.A08 = list;
        this.A07 = c32822Fcp;
        this.A04 = fbUserSession;
        this.A05 = threadSummary;
        this.A02 = c0x0;
        this.A09 = function0;
        this.A06 = c34447GSv;
        this.A00 = j;
        this.A03 = enumC32520FNw;
        this.A01 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    @Override // android.text.style.ClickableSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws NumberFormatException {
        List list = this.A08;
        if (list.size() == 1) {
            C32822Fcp c32822Fcp = this.A07;
            if (((GLG) C273418w.A0D(c32822Fcp.A06)).A03()) {
                AbstractC33421FpM.A00(AbstractC22352AkD.A0b(this.A05), FNA.A0H).A0x(this.A02, "BlockMemberFragment");
            } else {
                User user = (User) AbstractC12100Xa.A0U(list);
                ((C34424GQq) C273418w.A0D(c32822Fcp.A02)).A07(this.A02, this.A04, this.A05, FNA.A0d, user);
            }
        }
        this.A09.invoke();
        C34447GSv c34447GSv = this.A06;
        String strValueOf = String.valueOf(this.A00);
        c34447GSv.A0H(this.A03, FNA.A0H, strValueOf);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.linkColor = AbstractC165627oS.A0o(this.A07.A04).AwF();
        textPaint.setUnderlineText(false);
        textPaint.setTypeface(C2I4.A02.A00(this.A01));
    }
}
