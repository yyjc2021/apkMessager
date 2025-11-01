package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes8.dex */
public final class K0M implements View.OnLongClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C37879HzV A01;

    public K0M(C37879HzV c37879HzV, int i) {
        this.A01 = c37879HzV;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        boolean z;
        C40208J4w c40208J4w;
        C37879HzV c37879HzV = this.A01;
        CallerContext callerContext = C37879HzV.A07;
        JS2 js2 = c37879HzV.A05;
        C22641Ap3 c22641Ap3 = c37879HzV.A02;
        int i = this.A00;
        C24750yX.A0G(c22641Ap3, 0);
        C38992Ie8 c38992Ie8 = js2.A02;
        JRL jrl = (JRL) C273418w.A0D(c38992Ie8.A0C);
        FbUserSession fbUserSession = (FbUserSession) c38992Ie8.A0O.getValue();
        Context context = js2.A00;
        Sticker sticker = c22641Ap3.A06;
        C24750yX.A0H(fbUserSession, 0, sticker);
        C6Hx c6Hx = jrl.A00;
        if (c6Hx != null) {
            c6Hx.A03();
        }
        C6Hx c6HxA1R = ((HTL) C273418w.A0D(jrl.A01)).A1R(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c));
        C41714JmK c41714JmKA04 = ((C143076mW) C273418w.A0D(jrl.A02)).A04(fbUserSession, sticker, new C82W(null, null, null, 255, 0, false, false, false, false, false));
        C6Hx.A00(context, c41714JmKA04.A00, c41714JmKA04.A01, c6HxA1R);
        jrl.A00 = c6HxA1R;
        C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(c38992Ie8.A07);
        boolean zA1T = js2.A01.A1T();
        EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
        if (C18P.A1Z(c38992Ie8.A0N)) {
            z = c22641Ap3.A01 != null;
        }
        if (!zA1T || (c40208J4w = c22641Ap3.A04.A00) == null) {
            return true;
        }
        C40973Ja3 c40973Ja3 = (C40973Ja3) C273418w.A0D(c40988JaI.A03);
        FbUserSession fbUserSession2 = c40988JaI.A00;
        Integer num = C0RG.A00;
        String strA01 = c40988JaI.A01();
        Integer num2 = z ? num : C0RG.A01;
        int i2 = c40208J4w.A00;
        int i3 = c40208J4w.A01;
        int i4 = c40208J4w.A02;
        C46118Lqn c46118Lqn = c22641Ap3.A05;
        Long lA0g = AbstractC18180ln.A0g(c46118Lqn.A02);
        if (lA0g == null) {
            return true;
        }
        c40973Ja3.A01(fbUserSession2, enumC39761IuU, EnumC39821IvS.A04, num, num2, C0RG.A01, strA01, c46118Lqn.A03, i2, i, i3, c40208J4w.A03, i4, lA0g.longValue());
        return true;
    }
}
