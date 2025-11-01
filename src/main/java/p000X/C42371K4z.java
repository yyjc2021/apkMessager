package p000X;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: X.K4z, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42371K4z implements InterfaceC44416KwK {
    public final /* synthetic */ JYO A00;

    public C42371K4z(JYO jyo) {
        this.A00 = jyo;
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbU() {
    }

    @Override // p000X.InterfaceC44416KwK
    public void CbY() throws J06 {
        JYO jyo = this.A00;
        K4S k4s = jyo.A0B;
        C58462jc c58462jc = jyo.A03;
        ArrayList arrayList = jyo.A0A.A06;
        C32650FTk c32650FTk = jyo.A06;
        k4s.A01(c58462jc, c32650FTk, arrayList);
        C41615JkV c41615JkV = jyo.A08;
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1354792126, 1675310908);
        Context context = c41615JkV.A01;
        String strA0t = c58462jcA0K == null ? null : c58462jcA0K.A0t(310930145);
        KH1 kh1 = new KH1();
        if (AbstractC29281Ij.A0A(strA0t)) {
            context.getString(2132031370);
            context.getString(2132031358);
        }
        jyo.A07 = kh1;
        K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.SURVEY_BODY, k4s, C0RG.A0Y, C0RG.A0N, null);
        K4S.A00(k4s.A03, c32650FTk, EnumC39871IwG.OUTRO, k4s, C0RG.A0C, C0RG.A00, null);
    }

    public String toString() {
        return "Outro Phase State";
    }
}
