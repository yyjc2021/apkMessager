package p000X;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.UnspecifiedConstraintsElement;
import androidx.compose.foundation.layout.WrapContentElement;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TUN {
    public static final FillElement A00;
    public static final FillElement A01;
    public static final FillElement A02;
    public static final WrapContentElement A03;
    public static final WrapContentElement A04;
    public static final WrapContentElement A05;
    public static final WrapContentElement A06;
    public static final WrapContentElement A07;
    public static final WrapContentElement A08;

    static {
        Integer num = C0RG.A01;
        FillElement fillElement = new FillElement();
        fillElement.A01 = num;
        fillElement.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = fillElement;
        Integer num2 = C0RG.A00;
        FillElement fillElement2 = new FillElement();
        fillElement2.A01 = num2;
        fillElement2.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = fillElement2;
        Integer num3 = C0RG.A0C;
        FillElement fillElement3 = new FillElement();
        fillElement3.A01 = num3;
        fillElement3.A00 = 1.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = fillElement3;
        A07 = AbstractC58639TaC.A00(num, C58514TKj.A00, 1);
        A08 = AbstractC58639TaC.A00(num, C58514TKj.A01, 1);
        A03 = AbstractC58639TaC.A00(num2, C58514TKj.A02, 2);
        A04 = AbstractC58639TaC.A00(num2, C58514TKj.A03, 2);
        A05 = AbstractC58639TaC.A00(num3, C58514TKj.A07, 3);
        A06 = AbstractC58639TaC.A00(num3, C58514TKj.A0C, 3);
    }

    public static final UCC A00(UCC ucc, float f) {
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = new UnspecifiedConstraintsElement();
        unspecifiedConstraintsElement.A01 = Float.NaN;
        unspecifiedConstraintsElement.A00 = f;
        return AbstractC56225RyY.A0X(ucc, unspecifiedConstraintsElement);
    }

    public static final UCC A01(UCC ucc, float f) {
        Function1 function1 = AbstractC57772Suu.A00;
        SizeElement sizeElement = new SizeElement();
        sizeElement.A03 = Float.NaN;
        sizeElement.A02 = f;
        sizeElement.A01 = Float.NaN;
        sizeElement.A00 = f;
        sizeElement.A05 = true;
        sizeElement.A04 = function1;
        return AbstractC56225RyY.A0X(ucc, sizeElement);
    }

    public static final UCC A02(UCC ucc, float f) {
        Function1 function1 = AbstractC57772Suu.A00;
        SizeElement sizeElement = new SizeElement();
        sizeElement.A03 = f;
        sizeElement.A02 = f;
        sizeElement.A01 = f;
        sizeElement.A00 = f;
        sizeElement.A05 = true;
        sizeElement.A04 = function1;
        return AbstractC56225RyY.A0X(ucc, sizeElement);
    }

    public static final UCC A03(UCC ucc, float f) {
        Function1 function1 = AbstractC57772Suu.A00;
        SizeElement sizeElement = new SizeElement();
        sizeElement.A03 = f;
        sizeElement.A02 = Float.NaN;
        sizeElement.A01 = f;
        sizeElement.A00 = Float.NaN;
        sizeElement.A05 = true;
        sizeElement.A04 = function1;
        return AbstractC56225RyY.A0X(ucc, sizeElement);
    }
}
