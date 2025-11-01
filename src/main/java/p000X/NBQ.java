package p000X;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NBQ {
    public static final int A01 = Color.argb(230, 255, 255, 255);
    public static final int A00 = Color.argb(128, 27, 27, 27);

    public static /* synthetic */ void A00(ComponentActivity componentActivity) {
        OPJ opj = OPJ.A00;
        C24750yX.A0G(opj, 2);
        C46820MRk c46820MRk = new C46820MRk();
        c46820MRk.A01 = 0;
        c46820MRk.A00 = 0;
        c46820MRk.A02 = opj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i = A01;
        int i2 = A00;
        C46820MRk c46820MRk2 = new C46820MRk();
        c46820MRk2.A01 = i;
        c46820MRk2.A00 = i2;
        c46820MRk2.A02 = opj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        View viewA0B = AbstractC22355AkG.A0B(componentActivity);
        C24750yX.A0C(viewA0B);
        Function1 function1 = c46820MRk.A02;
        Resources resources = viewA0B.getResources();
        C24750yX.A0C(resources);
        boolean zA1Z = AbstractC165627oS.A1Z(resources, function1);
        boolean zA1Z2 = AbstractC165627oS.A1Z(resources, c46820MRk2.A02);
        int i3 = Build.VERSION.SDK_INT;
        C45012LJv c45010LJt = i3 >= 30 ? new C45010LJt() : i3 >= 29 ? new C45011LJu() : new C45012LJv();
        c45010LJt.D5s(viewA0B, AbstractC44810L6p.A07(componentActivity), c46820MRk, c46820MRk2, zA1Z, zA1Z2);
        c45010LJt.A00(AbstractC44810L6p.A07(componentActivity));
    }
}
