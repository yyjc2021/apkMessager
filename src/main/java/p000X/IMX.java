package p000X;

import com.meta.metaai.task.core.viewmodel.TaskViewModel;

/* loaded from: classes8.dex */
public final class IMX extends C1H4 {
    public C36894Hf4 A00;
    public C40945JZa A01;
    public TaskViewModel A02;
    public String A03;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA0r;
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132026755);
        String str = this.A03;
        String str2 = "";
        if (str != null) {
            strA0r = AbstractC93744aC.A0r(str);
            if (strA0r != null) {
                str2 = strA0r;
            }
        } else {
            C40945JZa c40945JZa = this.A01;
            if (c40945JZa != null) {
                str = c40945JZa.A04;
                strA0r = AbstractC93744aC.A0r(str);
                if (strA0r != null) {
                }
            }
        }
        if (str2.length() > 0) {
            this.A02.A0A(str2);
        }
        JZR jzr = this.A02.A04.A02.A03;
        C36894Hf4 c36894Hf4 = this.A00;
        EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0Q;
        EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1N;
        EnumC40033Iyx enumC40033Iyx = jzr.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, AbstractC42038JuL.A05(c479229a, enumC40029Iyt));
        long jA0B = AbstractC165627oS.A0B();
        long jA06 = AbstractC165617oR.A06();
        return new C38566IQh(null, AbstractC165637oT.A0L(AbstractC22362AkN.A0X(c29xA00, AbstractC22353AkE.A0n(0, jA06), 0, jA0B), AbstractC165607oQ.A0r(0, jA06), 0, AbstractC165617oR.A05()), c36894Hf4, null, EnumC40033Iyx.A04, enumC40033Iyx, jzr.A01, jzr.A02, enumC40024Iyo, enumC40029Iyt, C42760KKh.A0F, C42760KKh.A0G, null, null, strA08, str2, null, null, null, 2, !r6.A0I);
    }
}
