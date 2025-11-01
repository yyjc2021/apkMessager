package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.D3c, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27767D3c {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public B42 A08;
    public C27023CnZ A09;
    public C4GU A0A;

    public static final void A00(Context context, C27767D3c c27767D3c, boolean z) {
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c27767D3c.A04)).A04(context);
        c23061AwOA04.A0M(2132020695);
        c23061AwOA04.A05(2132020692);
        c23061AwOA04.A0D(new DBU(5, c27767D3c, z), 2132020694);
        c23061AwOA04.A0B(DD9.A00, 2132020693);
        c23061AwOA04.A03();
    }

    public static final void A01(EnumC122555pn enumC122555pn, C27767D3c c27767D3c, boolean z) {
        if (z) {
            C122545pm c122545pm = (C122545pm) C273418w.A0D(c27767D3c.A07);
            C24750yX.A0G(enumC122555pn, 0);
            C48c c48cEdit = C122545pm.A01(c122545pm).edit();
            c48cEdit.Ck8(C122545pm.A02(c122545pm, C1DM.A7b), enumC122555pn.value);
            c48cEdit.commit();
        }
        ((C122545pm) C273418w.A0D(c27767D3c.A07)).A04(enumC122555pn);
    }
}
