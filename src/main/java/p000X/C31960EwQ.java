package p000X;

import android.content.res.Resources;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.EwQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31960EwQ extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public GDY A02;
    public static final CallerContext A04 = CallerContext.A0B("MultipickerGalleryPluginComponent");
    public static final ViewOutlineProvider A03 = new HU7(8);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6A0N);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(num, 100.0f, 0));
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        int iA00 = C8t6.A00(C0RG.A0C);
        C29X c29xA0N = AbstractC22362AkN.A0N(c29xA00, iA00, 0);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A00.A00;
        EEP eep = new EEP(c41681s6, new EEQ());
        FbUserSession fbUserSession = this.A00;
        EEQ eeq = eep.A01;
        eeq.A05 = fbUserSession;
        BitSet bitSet = eep.A02;
        bitSet.set(1);
        eeq.A06 = A04;
        bitSet.set(0);
        eep.A19(resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f1900d8));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        eep.A1y(anonymousClass277, resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
        GDY gdy = this.A02;
        eeq.A04 = gdy.A00();
        bitSet.set(2);
        eep.A1J(resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f1900d8));
        eep.A2G(true);
        eep.A1T(A03);
        c2h4A00.A00(eep.A2N());
        C29X c29xA0M = AbstractC22361AkM.A0M(null, new C61672qw(num, 100.0f, 0), num2, 100.0f, 0);
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A002.A00;
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22358AkJ.A1Q(c2heA0o, gdy.A03);
        MigColorScheme migColorScheme = this.A01;
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A1z(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        c2heA0o.A20(AnonymousClass277.TOP, iA00);
        c2heA0o.A2g(2);
        c2heA0o.A2R();
        AbstractC93744aC.A1H(c2h4A002, c2heA0o);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s62, false);
        AbstractC22358AkJ.A1P(c2heA0o2, String.valueOf(gdy.A00));
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A1z(anonymousClass277, C01882._name_removed__res_0x7f19001b);
        c2heA0o2.A2g(1);
        c2heA0o2.A2R();
        AbstractC93744aC.A1H(c2h4A002, c2heA0o2);
        c2h4A00.A00(C2H5.A06(c41681s6, c2h4A002, c29xA0M));
        return C2H5.A06(c41681s6A0N, c2h4A00, c29xA0N);
    }
}
