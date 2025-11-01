package p000X;

import android.R;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* renamed from: X.5EL */
/* loaded from: classes4.dex */
public final class C5EL extends C1H4 {
    public final C57A A00;
    public final FbUserSession A01;
    public final C1GB A02;

    public C5EL(FbUserSession fbUserSession, C1GB c1gb, C57A c57a) {
        this.A01 = fbUserSession;
        this.A02 = c1gb;
        this.A00 = c57a;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0016  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C5EM.A00);
        C57A c57a = this.A00;
        UBW ubw = c57a.A02;
        if (ubw == null) {
            z = c57a.A03 != null;
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29x = new C29X(new C29X(new C29X(null, new C61672qw(num, 1.0f, 1)), new C61692qy(C0RG.A0u, Boolean.valueOf(z), 2)), new C61692qy(C0RG.A0j, Integer.valueOf((z ? EnumC49692Gu.A06 : EnumC49692Gu.A03).asInt), 0));
        boolean z2 = ubw != null;
        C186618qK c186618qK = new C186618qK(this, 43);
        Integer num2 = C0RG.A1G;
        if (!z2) {
            c186618qK = null;
        }
        C29X c29x2 = new C29X(c29x, new C61692qy(num2, c186618qK, 2));
        boolean z3 = c57a.A03 != null;
        C186618qK c186618qK2 = new C186618qK(this, 44);
        Integer num3 = C0RG.A03;
        if (!z3) {
            c186618qK2 = null;
        }
        C29X c29x3 = new C29X(c29x2, new C61692qy(num3, c186618qK2, 2));
        String str = c57a.A06;
        if (str != null) {
            c29x3 = new C29X(c29x3, new C61692qy(num, str, 0));
        }
        CharSequence charSequence = c57a.A04;
        if (charSequence != null) {
            c29x3 = new C29X(c29x3, new C61692qy(C0RG.A0N, charSequence, 0));
        }
        CharSequence charSequence2 = c57a.A05;
        C29X c29x4 = new C29X(new C29X(c29x3, new C61692qy(C0RG.A0I, charSequence2 != null ? charSequence2.toString() : null, 2)), new C61692qy(C0RG.A15, new C186668qQ(36, c1075453gA00, this), 0));
        Drawable drawableA06 = c57a.A01;
        if (drawableA06 == null) {
            drawableA06 = AbstractC480029j.A06(c479229a, R.attr.selectableItemBackground);
        }
        C29X c29x5 = new C29X(c29x4, new C61692qy(C0RG.A00, drawableA06, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(this.A02);
        return C2H5.A0g(c41681s6, c2h4, c29x5, null, null, null, null, null, false);
    }
}
