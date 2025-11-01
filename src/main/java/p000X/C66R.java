package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.66R */
/* loaded from: classes4.dex */
public final class C66R {
    public static final CallerContext A00 = CallerContext.A0B("[MP] LegacyAttachmentFrescoDelegator");

    public C22I A00(Uri uri, C66S c66s, final InterfaceC55798Rps interfaceC55798Rps) {
        int iOrdinal = c66s.ordinal();
        EnumC49242Fa enumC49242Fa = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? EnumC49242Fa.BITMAP_MEMORY_CACHE : EnumC49242Fa.ENCODED_MEMORY_CACHE : EnumC49242Fa.DISK_CACHE : EnumC49242Fa.FULL_FETCH;
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A0B = enumC49242Fa;
        C2CD c2cdA04 = c2f8A01.A04();
        C24750yX.A0F(c2cdA04);
        final C22I c22i = new C22I();
        C2CI.A00().A0A().A09(c2cdA04, A00).DDv(new C4JS() { // from class: X.31E
            @Override // p000X.C4JS
            public void A03(C4AG c4ag) {
                C22I c22i2;
                boolean zA0K;
                C24750yX.A0G(c4ag, 0);
                C2D2 c2d2 = (C2D2) c4ag.BAr();
                if (c2d2 != null) {
                    interfaceC55798Rps.Bvk(c2d2);
                    c22i2 = c22i;
                    zA0K = AnonymousClass001.A0K();
                } else {
                    c22i2 = c22i;
                    zA0K = false;
                }
                c22i2.A05(zA0K);
                c4ag.AGF();
            }

            @Override // p000X.C4JS
            public void A04(C4AG c4ag) {
                c22i.A05(C18N.A0g());
            }
        }, C1E5.A01);
        return c22i;
    }
}
