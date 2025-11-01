package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bgy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24511Bgy extends C1H4 {
    public FbUserSession A00;
    public EnumC28201Db A01;
    public C207659tM A02;
    public MigColorScheme A03;
    public List A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        for (CY8 cy8 : this.A04) {
            MigColorScheme migColorScheme = this.A03;
            EnumC28201Db enumC28201Db = this.A01;
            AEK aek = new AEK(cy8, this, 0);
            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
            boolean zEquals = cy8.A00.equals(enumC28201Db);
            c1083656wA0W.A03 = Cf0.A00(migColorScheme, zEquals);
            String str = cy8.A01;
            c1083656wA0W.A08(str);
            c1083656wA0W.A02(C5Z0.A00(aek, null, migColorScheme, str, null, "android.widget.RadioButton", true, zEquals));
            AbstractC22358AkJ.A1N(c1083656wA0W, builder);
        }
        C22957AuU c22957AuUA05 = C22945AuI.A05(c479229a.A06);
        c22957AuUA05.A2O(builder.build());
        c22957AuUA05.A01.A02 = AbstractC22364AkP.A0Q();
        return C22957AuU.A06(c22957AuUA05);
    }
}
