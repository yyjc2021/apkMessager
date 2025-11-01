package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GAV {
    public Context A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;
    public static final int[] A05 = {R.attr.state_selected};
    public static final int[] A03 = {R.attr.state_enabled};
    public static final int[] A04 = StateSet.WILD_CARD;

    public S16 A00(EnumC34141dR enumC34141dR) throws Resources.NotFoundException {
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A09(this.A02, 66203);
        Drawable drawableA07 = ((C45761zk) this.A01.get()).A07(enumC34141dR, enumC34141dR == EnumC34141dR.A0A ? C2JK.SIZE_36 : C2JK.SIZE_62);
        int iB7P = migColorScheme.B7P();
        int iBCP = migColorScheme.BCP();
        C133596Pk c133596Pk = new C133596Pk();
        c133596Pk.A01(drawableA07, Integer.valueOf(iB7P), A05);
        int[] iArr = A03;
        Integer numValueOf = Integer.valueOf(iBCP);
        c133596Pk.A01(drawableA07, numValueOf, iArr);
        c133596Pk.A01(drawableA07, numValueOf, A04);
        Resources resources = this.A00.getResources();
        int iBHB = migColorScheme.BHB();
        S16 s16 = new S16();
        Paint paint = new Paint(1);
        s16.A01 = paint;
        s16.A00 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19008c);
        s16.A02 = c133596Pk;
        paint.setColor(iBHB);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return s16;
    }
}
