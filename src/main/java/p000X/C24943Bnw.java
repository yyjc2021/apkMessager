package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Bnw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24943Bnw extends C1H4 {
    public FbUserSession A00;
    public E9X A01;
    public MigColorScheme A02;
    public Boolean A03;

    private final C58G A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, E9X e9x, MigColorScheme migColorScheme, int i) {
        C58H c58hA05 = C58G.A05(interfaceC881248q.AgU());
        DAl dAlA01 = DAl.A01();
        dAlA01.A07 = migColorScheme;
        DAl.A03(dAlA01, interfaceC881248q, i);
        dAlA01.A08 = AbstractC480029j.A08(interfaceC881248q, i);
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        int iA06 = c45761zk.A06(enumC34131dQ, EnumC45771zl.SIZE_32);
        int iB7P = migColorScheme.B7P();
        String strA08 = AbstractC480029j.A08(interfaceC881248q, i);
        Drawable drawable = contextA00.getDrawable(iA06);
        C24750yX.A0F(drawable);
        dAlA01.A03 = C158027b5.A00(drawable, strA08, iB7P, iA06);
        dAlA01.A05 = AbstractC22601AoK.A00(EnumC34131dQ.A1u, EnumC45771zl.SIZE_24, EnumC45781zm.A0J, migColorScheme, AbstractC480029j.A08(interfaceC881248q, i));
        dAlA01.A04 = new DRH(i, 4, interfaceC881248q, e9x, this);
        return DAl.A00(c58hA05, dAlA01);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!AbstractC22359AkK.A1Y(this.A03)) {
            arrayListA0t.add(A05(EnumC34131dQ.A1h, c45761zkA0K, c479229a, this.A01, this.A02, 2132035054));
        }
        arrayListA0t.add(A05(EnumC34131dQ.A7h, c45761zkA0K, c479229a, this.A01, this.A02, 2132035055));
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0E);
    }
}
