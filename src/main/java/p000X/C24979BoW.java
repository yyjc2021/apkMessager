package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.BoW */
/* loaded from: classes6.dex */
public final class C24979BoW extends C1H4 {
    public static final long A04 = AbstractC22356AkH.A06();
    public static final long A05 = AbstractC165617oR.A06();
    public static final long A06 = AbstractC165627oS.A0B();
    public static final long A07 = Double.doubleToRawLongBits(-4.0d);
    public int A00;
    public C27002CnE A01;
    public MigColorScheme A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableList immutableList = this.A03;
        int i = 0;
        float fA00 = AbstractC22358AkJ.A00(c479229a, C22605AoO.A01(this, 45), new Object[]{Integer.valueOf(immutableList.size())});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A02;
        AbstractC22356AkH.A1F(c2h4A0V, null, migColorScheme, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, A04);
        long j = A05;
        Integer num = C0RG.A0G;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, j);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C26157CUn c26157CUn = (C26157CUn) next;
            C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, C0RG.A00, fA00, 0), num, 0, A06);
            Integer num2 = C0RG.A01;
            C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(c29xA003, num2, true, 2), new C22691Apr(i, 17, this), 2);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            EnumC34131dQ enumC34131dQ = c26157CUn.A01;
            int i3 = this.A00;
            CharSequence text = AbstractC22352AkD.A0M(new C4A4(ImageView.ScaleType.CENTER_INSIDE, enumC34131dQ, EnumC45771zl.SIZE_32, null, i == i3 ? EnumC45781zm.A02 : EnumC45781zm.A0K, migColorScheme, num2), c2h4A0V3).A0C.getText(c26157CUn.A00);
            C29T c29t = C29T.A0A;
            AbstractC22358AkJ.A1C(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A0A, 0, A07), null, EnumC49722Gy.A04, i == i3 ? C29V.A07 : C29V.A0B, null, c29t, migColorScheme, null, text, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0W);
            i = i2;
        }
        AbstractC22355AkG.A1J(c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A01(c41681s6, c2h4A0V);
    }
}
