package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Set;

/* renamed from: X.Bau, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24135Bau extends C1H4 {
    public MigColorScheme A00;
    public Set A01;

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A00;
        Set set = this.A01;
        c2h4A0V.A00(new C4A4(ImageView.ScaleType.CENTER_INSIDE, (set.size() == 1 && set.contains(CJ6.A02)) ? EnumC34131dQ.A5e : (set.size() == 1 && set.contains(CJ6.A03)) ? EnumC34131dQ.A1U : EnumC34131dQ.A5h, EnumC45771zl.SIZE_32, null, EnumC45781zm.A0K, migColorScheme, num));
        if (set.size() == 1 && set.contains(CJ6.A02)) {
            i = 2132022094;
        } else if (set.size() == 1) {
            boolean zContains = set.contains(CJ6.A03);
            i = 2132022095;
            if (!zContains) {
                i = 2132022093;
            }
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V, i);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, zA1b, true, zA1b, zA1b, zA1b, zA1b));
        return AbstractC165607oQ.A0a(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, AbstractC480029j.A08(c2h4A0V, 2132022092), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s6, c2h4A0V, c29xA0d);
    }
}
