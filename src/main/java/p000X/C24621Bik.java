package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bik, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24621Bik extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public CXs A02;
    public MigColorScheme A03;
    public String A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MigColorScheme migColorScheme = this.A03;
        InterfaceC22548AnS interfaceC22548AnS = (InterfaceC22548AnS) C2J4.A00(c479229a, new C187108rC(this, 16), new Object[]{migColorScheme});
        Object objA00 = C2J4.A00(c479229a, C29383Drk.A00, new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C29384Drl.A00, new Object[0]);
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C22398Aky.A04(c479229a, this, 27), new Object[0]);
        int iA00 = AbstractC22359AkK.A00(c479229a, new C187108rC(objA00, 15), new Object[0]);
        C1GB c1gb = (C1GB) C2J4.A00(c479229a, C22398Aky.A04(c479229a, this, 26), new Object[]{migColorScheme, this.A02, Boolean.valueOf(this.A05)});
        String str = this.A04;
        FbUserSession fbUserSession = this.A01;
        String str2 = (String) C2J4.A00(c479229a, C22472AmC.A09(objA002, this, c479229a, 0), new Object[]{str, objA002, fbUserSession});
        return new C25073Bq2(drawable, c1gb, interfaceC22548AnS, Integer.valueOf(this.A00), (String) C2J4.A00(c479229a, C22472AmC.A09(objA002, this, c479229a, 1), new Object[]{objA002, fbUserSession}), str2, AbstractC76923hg.A01(c479229a, C22660ApM.A00(c479229a, this, 48)), iA00);
    }
}
