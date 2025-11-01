package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Qk7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53970Qk7 {
    public static final CallerContext A01 = CallerContext.A0B("[MP] FrescoMediaManager");
    public final C2F5 A00;

    @NeverInline
    public C53970Qk7(C2F5 c2f5) {
        C24750yX.A0G(c2f5, 1);
        this.A00 = c2f5;
    }

    public static final C2L1 A00(Uri uri, C1290466e c1290466e) {
        C2F8 c2f8A01 = C2F8.A01(uri);
        C1292166w c1292166wA00 = AbstractC1292066v.A00(c1290466e);
        C24750yX.A0F(c2f8A01);
        C1291766s c1291766s = c1290466e.A03;
        Uri uri2 = c1290466e.A00;
        if (uri2 == null) {
            throw AnonymousClass001.A0O();
        }
        return new C2L1(uri2, c1290466e.A02, c1290466e.A01, EnumC49252Fb.DYNAMIC, c2f8A01, c1291766s, c1292166wA00, C0RG.A00);
    }

    public static final boolean A01(C1290466e c1290466e, String str) {
        if (str != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("fetch metadata failed, metaData: ");
            sbA0k.append(c1290466e);
            C18960nH.A0E("[MP] FrescoMediaManager", C18P.A0n(", errorMsg: ", str, sbA0k));
        } else if (!c1290466e.A07) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append(AbstractC93724aA.A00(832));
            sbA0k2.append(c1290466e.A03);
            sbA0k2.append(AbstractC93724aA.A00(533));
            sbA0k2.append(c1290466e.A02);
            sbA0k2.append(", persistent file path is ");
            sbA0k2.append(c1290466e.A01);
            sbA0k2.append(AbstractC93724aA.A00(521));
            C18960nH.A0E("[MP] FrescoMediaManager", AnonymousClass001.A0b(c1290466e.A00, sbA0k2));
            return true;
        }
        return false;
    }
}
