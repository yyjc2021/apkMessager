package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.INq */
/* loaded from: classes8.dex */
public final class C38497INq extends C1H4 {
    public C29X A00;
    public ImageAspectRatio A01;
    public String A02;
    public String A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function2 A07;
    public Function2 A08;
    public C08S A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, C43743KkR.A00(this, 46), new Object[]{this.A04, this.A03, this.A02});
        ImageAspectRatio imageAspectRatio = this.A01;
        Function0 function0 = this.A05;
        Integer num = C0RG.A01;
        C29X c29x = this.A00;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(C0RG.A00, C28u.CENTER, 1);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61692qyA0t);
        String strA08 = AbstractC480029j.A08(c479229a, 2132026534);
        String str = null;
        if (this.A0A) {
            str = strA08;
        }
        Function0 function02 = this.A06;
        C43990Kol c43990KolA01 = C43990Kol.A01(this, 21);
        E53 e53 = new E53(4, list, this);
        return new IRN(c29xA0d, null, imageAspectRatio, num, str, list, function0, null, function02, C43591Khw.A00, null, C43592Khx.A00, c43990KolA01, C43990Kol.A01(this, 22), null, C44036KpY.A00, C44050Kpm.A00, e53, 0, true, true, true);
    }
}
