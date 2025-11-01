package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.DOz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28175DOz implements EAW {
    public final String A00;
    public final String A01;
    public final /* synthetic */ BHE A02;

    public C28175DOz(BHE bhe) {
        this.A02 = bhe;
        this.A00 = String.valueOf(bhe.A0k());
        this.A01 = String.valueOf(bhe.A0h(CMN.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1800113246));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.EAW
    public Drawable As6(Context context, C45761zk c45761zk) {
        C24750yX.A0G(c45761zk, 1);
        Drawable drawableAK9 = C1075053c.A01().AK9(null);
        C1076553s c1076553sA03 = C1075053c.A03();
        Resources resourcesA0F = C18N.A0F(context);
        HT4 ht4A0J = C18N.A0J(this.A02, BHD.class, -163755499, 950006262);
        C24750yX.A0F(ht4A0J);
        C1075753k c1075753kA05 = c1076553sA03.A05(resourcesA0F, C5LL.A02(ht4A0J.A0n(), null));
        InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
        C24750yX.A0K(drawableAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
        interfaceC164557mNA01.ATM(null, null, null, (C7n7) drawableAK9, c1075753kA05, null, null, CallerContext.A0B("WriteWithAiService"));
        return drawableAK9;
    }

    @Override // p000X.EAW
    public String B7x(Context context) {
        return String.valueOf(this.A02.A0k());
    }

    @Override // p000X.EAW
    public String B7y() {
        return this.A00;
    }

    @Override // p000X.EAW
    public String BLV() {
        return this.A01;
    }
}
