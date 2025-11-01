package p000X;

import android.content.Context;
import com.facebook.common.stringformat.StringFormatUtil;

/* renamed from: X.K4y, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42370K4y implements InterfaceC44416KwK {
    public final /* synthetic */ JYO A00;

    public C42370K4y(JYO jyo) {
        this.A00 = jyo;
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbU() {
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbY() throws J06 {
        JYO jyo = this.A00;
        K4S k4s = jyo.A0B;
        C32650FTk c32650FTk = jyo.A06;
        Integer num = C0RG.A00;
        K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.INTRO, k4s, num, num, null);
        C41615JkV c41615JkV = jyo.A08;
        C58462jc c58462jcA0K = C18N.A0K(jyo.A03, -1354792126, 1675310908);
        Context context = c41615JkV.A01;
        String strA0t = c58462jcA0K == null ? null : c58462jcA0K.A0t(1257290528);
        KH2 kh2 = new KH2();
        if (AbstractC29281Ij.A0A(strA0t)) {
            strA0t = StringFormatUtil.formatStrLocaleSafe("%s. %s", context.getString(2132031375), context.getString(2132031373));
        }
        kh2.A00 = strA0t;
        jyo.A07 = kh2;
    }

    public String toString() {
        return "Intro Phase State";
    }
}
