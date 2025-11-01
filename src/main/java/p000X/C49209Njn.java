package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.messagingadsitem.MessagingAdsToolsTabItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Njn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49209Njn implements InterfaceC36329HOe {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public GDF A04;
    public HNJ A05;
    public C1YE A06;
    public MigColorScheme A07;
    public MessagingAdsToolsTabItem A08;
    public Object A09;

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #1 {Exception -> 0x0081, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x0054, B:23:0x005a, B:24:0x007e, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:36:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.messagingadsitem.MessagingAdsToolsTabItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC34591eI.A00 != i || (bool = AbstractC34591eI.A01) == null) ? AbstractC34591eI.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 1);
                        C1tP c1tP = (C1tP) AbstractC272018e.A05(68082);
                        if (c1tP.A00(fbUserSession) || c1tP.A02(fbUserSession, true)) {
                            HNJ hnj = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            GDF gdf = this.A04;
                            AbstractC93764aE.A0k(2, context, hnj, migColorScheme);
                            C24750yX.A0G(gdf, 5);
                            MessagingAdsToolsTabItem messagingAdsToolsTabItem = new MessagingAdsToolsTabItem();
                            messagingAdsToolsTabItem.A01 = fbUserSession;
                            messagingAdsToolsTabItem.A00 = context;
                            messagingAdsToolsTabItem.A03 = hnj;
                            messagingAdsToolsTabItem.A04 = migColorScheme;
                            messagingAdsToolsTabItem.A02 = gdf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = messagingAdsToolsTabItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A09 = obj;
                    }
                } catch (Exception e) {
                    this.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A09 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKe() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createItemKey");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.messagingadsitem.MessagingAdsToolsTabItem", "createItemKey");
                try {
                    try {
                        arrayListA0u.add(EnumC46595MHd.A05);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = this.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                    this.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKp() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createListItem");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.messagingadsitem.MessagingAdsToolsTabItem", "createListItem");
                try {
                    try {
                        MessagingAdsToolsTabItem messagingAdsToolsTabItem = this.A08;
                        C34390GLn c34390GLn = (C34390GLn) AbstractC272018e.A05(101357);
                        GDF gdf = messagingAdsToolsTabItem.A02;
                        FbUserSession fbUserSession = messagingAdsToolsTabItem.A01;
                        EnumC46595MHd enumC46595MHd = EnumC46595MHd.A05;
                        String str = enumC46595MHd.keyName;
                        MigColorScheme migColorScheme = messagingAdsToolsTabItem.A04;
                        C109295Ay c109295AyA00 = gdf.A00(fbUserSession, migColorScheme, str);
                        boolean zA02 = gdf.A02(fbUserSession, enumC46595MHd.keyName);
                        C34390GLn.A01(fbUserSession, zA02, "ads_creation");
                        Context context = messagingAdsToolsTabItem.A00;
                        String strA0t = C18N.A0t(context, 2132025989);
                        String strA0t2 = C18N.A0t(context, 2132025990);
                        EnumC34141dR enumC34141dR = EnumC34141dR.A2E;
                        C24750yX.A0G(migColorScheme, 0);
                        arrayListA0u.add(C7UL.A00(null, enumC34141dR, C49621Nrc.A00(messagingAdsToolsTabItem, c34390GLn, 2, zA02), c109295AyA00 != null ? c109295AyA00 : null, migColorScheme, strA0t2, strA0t));
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            while (true) {
                int size = arrayListA0u.size();
                int i3 = this.A00;
                int i4 = i3;
                if (i3 == -1) {
                    ?? A1N2 = AnonymousClass001.A1N(A00() ? 1 : 0);
                    this.A00 = A1N2;
                    i4 = A1N2;
                }
                if (size >= i4) {
                    return arrayListA0u;
                }
                arrayListA0u.add(null);
            }
        } finally {
            c1ye.A00();
        }
    }
}
