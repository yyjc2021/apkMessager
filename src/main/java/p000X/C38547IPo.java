package p000X;

import android.os.Handler;
import android.text.SpannableString;
import android.text.SpannedString;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPo */
/* loaded from: classes8.dex */
public final class C38547IPo extends C1H4 {
    public final int A00;
    public final long A01;
    public final Handler A02;
    public final SpannedString A03;
    public final AnonymousClass473 A04;
    public final Function1 A05;

    @NeverInline
    public /* synthetic */ C38547IPo(SpannedString spannedString, AnonymousClass473 anonymousClass473, Function1 function1, int i, int i2, long j) {
        j = (i2 & 8) != 0 ? 1000L : j;
        Handler handlerA09 = AnonymousClass001.A09();
        C24750yX.A0G(anonymousClass473, 1);
        this.A04 = anonymousClass473;
        this.A03 = spannedString;
        this.A00 = i;
        this.A01 = j;
        this.A02 = handlerA09;
        this.A05 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List listA0m;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43691KjZ.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43693Kjb.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43765Kkn.A03(this, 11));
        C2JG c2jgA004 = C2JB.A00(c479229a, C43690KjY.A00);
        int iA08 = C18N.A08(AbstractC93734aB.A0o(this.A04, 0), 72622579806110811L);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341104829340173L);
        List list = (List) C2J4.A00(c479229a, new C43373KeL(this, iA08, 2, zA1X), new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(zA1X), Integer.valueOf(iA08)});
        C2JI.A00(c479229a, new C22534AnD(48, c2jgA004, c2jgA003, C5EN.A00(c479229a, C43694Kjc.A00), this, c2jgA002), new Object[]{c2jgA003.A00(), c2jgA004.A00()});
        C2JG c2jgA005 = C2JB.A00(c479229a, C43692Kja.A00);
        SpannedString spannedString = this.A03;
        if (!AbstractC18140lj.A0a(spannedString, (CharSequence) c2jgA00.A00())) {
            int length = spannedString.length();
            CharSequence charSequence = (CharSequence) c2jgA00.A00();
            if (length >= (charSequence != null ? charSequence.length() : 0)) {
                int iA082 = AbstractC165627oS.A08(c2jgA003);
                if (spannedString.length() == 0) {
                    listA0m = C17700kr.A00;
                } else {
                    if (iA082 > spannedString.length()) {
                        iA082 = -1;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    int i = 0;
                    int i2 = 0;
                    while (i < spannedString.length()) {
                        char cCharAt = spannedString.charAt(i);
                        int i3 = i2 + 1;
                        if (i2 > iA082 && cCharAt == ' ') {
                            AnonymousClass001.A1J(arrayListA0t, i2);
                        }
                        i++;
                        i2 = i3;
                    }
                    AnonymousClass001.A1J(arrayListA0t, spannedString.length());
                    listA0m = AbstractC12100Xa.A0m(arrayListA0t);
                }
                if (!listA0m.isEmpty()) {
                    c2jgA004.A03(Long.valueOf(this.A01 / listA0m.size()));
                    c2jgA003.A03(listA0m.get(0));
                }
                c2jgA002.A03(listA0m);
            }
            c2jgA00.A03(spannedString);
        }
        if (AbstractC165627oS.A08(c2jgA003) >= spannedString.length()) {
            AbstractC22353AkE.A1N(c2jgA003, spannedString.length());
        }
        int iA083 = AbstractC165627oS.A08(c2jgA003);
        Number number = (Number) AbstractC12100Xa.A0X((List) c2jgA002.A00());
        AbstractC22355AkG.A1P(c2jgA005, AbstractC22357AkI.A1W(iA083, number != null ? number.intValue() : -1));
        int iA084 = AbstractC165627oS.A08(c2jgA003);
        int length2 = spannedString.length();
        CharSequence charSequence2 = spannedString;
        if (iA084 <= length2) {
            CharSequence charSequenceSubSequence = spannedString.subSequence(0, AbstractC165627oS.A08(c2jgA003));
            C24750yX.A0K(charSequenceSubSequence, "null cannot be cast to non-null type android.text.SpannedString");
            charSequence2 = charSequenceSubSequence;
        }
        C2GO c2goA00 = C2GL.A00(c479229a.A06);
        Function1 function1 = this.A05;
        List list2 = (List) c2jgA002.A00();
        int iA085 = AbstractC165627oS.A08(c2jgA003);
        CharSequence spannedString2 = charSequence2;
        if (zA1X) {
            SpannableString spannableStringA0d = AbstractC36435HSq.A0d(charSequence2);
            int iIndexOf = list2.indexOf(Integer.valueOf(iA085));
            if (1 <= iA08) {
                for (int i4 = 1; iIndexOf - i4 >= 0; i4++) {
                    if (AbstractC93754aD.A06(list2, (iIndexOf - i4) + 1) <= spannableStringA0d.length() && AbstractC93754aD.A06(list2, iIndexOf - i4) >= 0) {
                        int i5 = iIndexOf - i4;
                        spannableStringA0d.setSpan(list.get(i4 - 1), AbstractC93754aD.A06(list2, i5), AbstractC93754aD.A06(list2, i5 + 1), 17);
                    }
                    if (i4 == iA08) {
                        break;
                    }
                }
            }
            spannedString2 = new SpannedString(spannableStringA0d);
        }
        c2goA00.A2P((C1GB) function1.invoke(spannedString2));
        return c2goA00.A2N();
    }
}
