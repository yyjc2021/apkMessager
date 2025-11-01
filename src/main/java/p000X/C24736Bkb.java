package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bkb */
/* loaded from: classes6.dex */
public final class C24736Bkb extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public CharSequence A04;
    public CharSequence A05;
    public List A06;
    public Function0 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CAV cav = new CAV(this.A01, "disappearing_message_nux", "DisappearingMessageNuxComponent error");
        CharSequence charSequence = this.A05;
        List<C0MK> list = this.A06;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C0MK c0mk : list) {
            arrayListA1R.add(new BSR((EnumC34131dQ) c0mk.third, C29V.A09, C29T.A0D, (CharSequence) c0mk.first, (CharSequence) c0mk.second, null));
        }
        FbUserSession fbUserSession = this.A02;
        String strA08 = AbstractC480029j.A08(c479229a, this.A00);
        return new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFH.A01(this, 42), DFI.A01(fbUserSession, c479229a, 43), strA08, this.A04), null, cav, charSequence, null, null, null, null, arrayListA1R, true, true), this.A03, false);
    }
}
