package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.ApO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22662ApO extends C1H4 {
    public final FbUserSession A00;
    public final List A01;
    public final boolean A02;

    public C22662ApO(FbUserSession fbUserSession, List list, boolean z) {
        C24750yX.A0G(list, 2);
        this.A00 = fbUserSession;
        this.A01 = list;
        this.A02 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22665ApR.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C22666ApS.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0V, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(C61672qw.A00(c29xA00, num2, 100.0f, 0), num, new C22667ApT(48, c1075453gA00, this, c2jgA00)), num2, C22663ApP.A01(c1075453gA00, 25));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A01;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Number) c2jgA00.A00()).intValue() >= i) {
                c2h4A0V.A00(new C22673ApZ(this.A00, this.A02, (String) list.get(i)));
            }
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
