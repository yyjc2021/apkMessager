package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQT extends C1H4 {
    public int A00;
    public C29X A01;
    public C39509IqC A02;
    public ImageAspectRatio A03;
    public Integer A04;
    public Integer A05;
    public Function0 A06;
    public Function1 A07;
    public C08Q A08;
    public C08S A09;
    public boolean A0A;
    public boolean A0B;

    public static final void A05(C41754Jmz c41754Jmz, IQT iqt, C41744Jmp c41744Jmp, Integer num, Function0 function0, int i, int i2) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (c41754Jmz == null || (imagineGeneratedMedia = c41754Jmz.A01) == null) {
            return;
        }
        Function1 function1 = iqt.A07;
        function1.invoke(KMX.A00);
        int iIntValue = iqt.A05.intValue();
        if (iIntValue == 0) {
            KM6 km6 = new KM6();
            km6.A00 = imagineGeneratedMedia;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(km6);
            return;
        }
        if (iIntValue == 1) {
            iqt.A08.invoke(imagineGeneratedMedia, c41744Jmp, Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            C08S c08s = iqt.A09;
            if (num != null) {
                c08s.invoke(imagineGeneratedMedia, c41744Jmp, num, Integer.valueOf(i), Integer.valueOf(i2), function0);
            }
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object obj;
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C39509IqC c39509IqC = this.A02;
        JZE jze = c39509IqC.A00;
        if (jze != null) {
            obj = jze.A02;
            z = jze.A03;
        } else {
            obj = C17700kr.A00;
            z = false;
        }
        List list = (List) C2J4.A00(c479229a, C43753Kkb.A00(this, obj, 26), new Object[]{obj, Boolean.valueOf(z)});
        Boolean boolValueOf = Boolean.valueOf(this.A0B);
        Function1 function1 = this.A07;
        Function1 function12 = (Function1) C2J4.A00(c479229a, C43743KkR.A00(this, 21), new Object[]{boolValueOf, function1, obj});
        C08Q c08q = (C08Q) C2J4.A00(c479229a, C43753Kkb.A00(this, obj, 27), new Object[]{boolValueOf, function1, obj});
        Function1 function13 = (Function1) C2J4.A00(c479229a, C43743KkR.A00(this, 22), new Object[]{function1, obj});
        Function2 function2 = (Function2) C2J4.A00(c479229a, C43743KkR.A00(this, 20), new Object[]{function1, obj});
        ImageAspectRatio imageAspectRatio = this.A03;
        Integer num = C0RG.A00;
        boolean z2 = c39509IqC.A02;
        C43743KkR c43743KkRA00 = C43743KkR.A00(this, 19);
        boolean zA1X = AbstractC93744aC.A1X(this.A04, C0RG.A01);
        int i = this.A00;
        C29X c29x = this.A01;
        C44050Kpm c44050Kpm = C44050Kpm.A00;
        return new IRN(c29x, null, imageAspectRatio, num, null, list, c43743KkRA00, null, C43590Khv.A00, C43591Khw.A00, null, C43592Khx.A00, function12, function13, function2, C44036KpY.A00, c44050Kpm, c08q, i, true, z2, zA1X);
    }
}
