package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DbH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28466DbH implements C2YB {
    public final FbUserSession A00;
    public final MigColorScheme A01;

    @NeverInline
    public C28466DbH(FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 2);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        InterfaceC78183kB interfaceC78183kB = ((C2YH) obj).A00;
        C18O.A1K(c41681s6, 0, interfaceC78183kB);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        C29Y c29y = C29X.A02;
        long jA06 = AbstractC22359AkK.A06();
        C29X c29xA0M = AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A0H, 0, jA06), 0, AbstractC22359AkK.A07());
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C53312Zh c53312Zh = new C53312Zh(fbUserSession, c29xA0M, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme, interfaceC78183kB, null, null, null);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c53312Zh);
        anonymousClass273A01.A2V();
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A2Q(c28u);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AbstractC22352AkD.A1K(anonymousClass273A01, anonymousClass273A012);
        anonymousClass273A012.A2Q(c28u);
        anonymousClass273A012.A2R(c28u);
        Context context = c41681s6.A0C;
        anonymousClass273A012.A1H(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190043));
        anonymousClass273A012.A1F(context.getResources().getDimensionPixelSize(2132344848));
        anonymousClass273A012.A0L();
        return anonymousClass273A012.A00;
    }
}
