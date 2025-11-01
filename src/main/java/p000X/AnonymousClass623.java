package p000X;

import android.graphics.drawable.ColorDrawable;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.623, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass623 extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A06;
    public C273418w A00;
    public AO2 A01;
    public C146376sT A02;
    public AnonymousClass289 A03;
    public Object A04;
    public boolean A05;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(InterfaceC161587hM.class, "ZeroStatusDataSource");
    }

    public static final void A00(FbUserSession fbUserSession, AnonymousClass623 anonymousClass623, boolean z) {
        C7L3 c7l3;
        long j;
        int i;
        if (z) {
            MSK msk = (MSK) C273418w.A0D(anonymousClass623.A00);
            InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession, 0);
            if (((C40691qE) C273418w.A0D(msk.A02)).A05(C18M.A00(438))) {
                j = 1189807396709533320L;
                i = 2132032814;
            } else {
                j = 1189807396709598857L;
                i = 2132032815;
            }
            String strBGK = ((MobileConfigUnsafeContext) interfaceC90164IoA0B).BGK(AbstractC93744aC.A06(msk.A01), i, j);
            C24750yX.A0F(strBGK);
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC93744aC.A0f(msk.A00, 66203);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ColorDrawable colorDrawable = new ColorDrawable(migColorScheme.BHB());
            C2N6.A07(strBGK, "text");
            C174088Ay c174088Ay = new C174088Ay(colorDrawable, null, null, null, C29V.A09, C29T.A03, migColorScheme, null, null, null, null, null, null, null, null, null, null, "", "", "", "", "", strBGK, hashSetA0x, 10009, false);
            c7l3 = new C7L3();
            c7l3.A00 = c174088Ay;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c7l3 = null;
        }
        anonymousClass623.A09(c7l3);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A03;
    }
}
