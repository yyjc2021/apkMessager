package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.autoreply.AutoReplyToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.faqitem.FAQToolsTabItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Njo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49210Njo implements InterfaceC36329HOe {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public GDF A04;
    public HNJ A05;
    public C1YE A06;
    public MigColorScheme A07;
    public AutoReplyToolsTabItem A08;
    public FAQToolsTabItem A09;
    public Object A0A;
    public Object A0B;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A02() ? 1 : 0);
            int i3 = A1N;
            if (A01()) {
                i3 = A1N + 1;
            }
            this.A00 = i3;
            i2 = i3;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: Exception -> 0x00bd, all -> 0x00c3, TryCatch #1 {Exception -> 0x00bd, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:23:0x0075, B:25:0x0084, B:26:0x00ba, B:22:0x0072, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:38:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.autoreply.AutoReplyToolsTabItem");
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
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(fbUserSession, 0);
                        C271818c c271818cA0F = AbstractC93744aC.A0F();
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c271818cA0F.get();
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                        String str = fbUserSessionImpl.A00;
                        String str2 = fbUserSessionImpl.A01;
                        boolean zAc7 = fbSharedPreferences.Ac7(C23A.A05(str, str2), false);
                        boolean zAc72 = ((FbSharedPreferences) c271818cA0F.get()).Ac7(C23A.A04(str, str2), false);
                        if (C18P.A1O() && (zAc7 || zAc72 || C18N.A1X(C1CO.A08(), 36326412482796636L))) {
                            C18N.A1I(((FbSharedPreferences) c271818cA0F.get()).edit(), C23A.A04(str, str2), true);
                            Context context = this.A01;
                            HNJ hnj = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            GDF gdf = this.A04;
                            AbstractC93764aE.A0k(2, context, hnj, migColorScheme);
                            C24750yX.A0G(gdf, 5);
                            AutoReplyToolsTabItem autoReplyToolsTabItem = new AutoReplyToolsTabItem();
                            autoReplyToolsTabItem.A01 = fbUserSession;
                            autoReplyToolsTabItem.A00 = context;
                            autoReplyToolsTabItem.A03 = hnj;
                            autoReplyToolsTabItem.A04 = migColorScheme;
                            autoReplyToolsTabItem.A02 = gdf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = autoReplyToolsTabItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0A = obj;
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0072 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #0 {Exception -> 0x0077, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004d, B:21:0x0074, B:20:0x0072, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:33:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.faqitem.FAQToolsTabItem");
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
                        AbstractC272018e.A05(68091);
                        if (AnonymousClass237.A00()) {
                            HNJ hnj = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            GDF gdf = this.A04;
                            AbstractC93764aE.A0k(2, context, hnj, migColorScheme);
                            C24750yX.A0G(gdf, 5);
                            FAQToolsTabItem fAQToolsTabItem = new FAQToolsTabItem();
                            fAQToolsTabItem.A01 = fbUserSession;
                            fAQToolsTabItem.A00 = context;
                            fAQToolsTabItem.A03 = hnj;
                            fAQToolsTabItem.A04 = migColorScheme;
                            fAQToolsTabItem.A02 = gdf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A09 = fAQToolsTabItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0B = obj;
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKe() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createItemKey");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.faqitem.FAQToolsTabItem", "createItemKey");
                try {
                    try {
                        arrayListA0u.add(EnumC46595MHd.A04);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.autoreply.AutoReplyToolsTabItem", "createItemKey");
                arrayListA0u.add(EnumC46595MHd.A02);
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKp() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createListItem");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.faqitem.FAQToolsTabItem", "createListItem");
                try {
                    try {
                        FAQToolsTabItem fAQToolsTabItem = this.A09;
                        C34390GLn c34390GLn = (C34390GLn) AbstractC272018e.A05(101357);
                        GDF gdf = fAQToolsTabItem.A02;
                        FbUserSession fbUserSession = fAQToolsTabItem.A01;
                        EnumC46595MHd enumC46595MHd = EnumC46595MHd.A04;
                        String str = enumC46595MHd.keyName;
                        MigColorScheme migColorScheme = fAQToolsTabItem.A04;
                        C109295Ay c109295AyA00 = gdf.A00(fbUserSession, migColorScheme, str);
                        boolean zA02 = gdf.A02(fbUserSession, enumC46595MHd.keyName);
                        C34390GLn.A01(fbUserSession, zA02, "faq");
                        Context context = fAQToolsTabItem.A00;
                        String strA0t = C18N.A0t(context, 2132022538);
                        String strA0t2 = C18N.A0t(context, 2132022539);
                        EnumC34141dR enumC34141dR = EnumC34141dR.A10;
                        C24750yX.A0G(migColorScheme, 0);
                        DRS drsA00 = C49621Nrc.A00(fAQToolsTabItem, c34390GLn, 1, zA02);
                        C109295Ay c109295Ay = c109295AyA00 != null ? c109295AyA00 : null;
                        Intent intentPutExtra = C18N.A0E(fAQToolsTabItem.A00, BusinessInboxFAQSettingActivity.class).putExtra(ECE.A00(12), "tools_tab");
                        C24750yX.A0C(intentPutExtra);
                        arrayListA0u.add(C7UL.A00(intentPutExtra, enumC34141dR, drsA00, c109295Ay, migColorScheme, strA0t2, strA0t));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.autoreply.AutoReplyToolsTabItem", "createListItem");
                AutoReplyToolsTabItem autoReplyToolsTabItem = this.A08;
                C34390GLn c34390GLn2 = (C34390GLn) AbstractC272018e.A05(101357);
                GDF gdf2 = autoReplyToolsTabItem.A02;
                FbUserSession fbUserSession2 = autoReplyToolsTabItem.A01;
                EnumC46595MHd enumC46595MHd2 = EnumC46595MHd.A02;
                String str2 = enumC46595MHd2.keyName;
                MigColorScheme migColorScheme2 = autoReplyToolsTabItem.A04;
                C109295Ay c109295AyA002 = gdf2.A00(fbUserSession2, migColorScheme2, str2);
                boolean zA022 = gdf2.A02(fbUserSession2, enumC46595MHd2.keyName);
                C34390GLn.A01(fbUserSession2, zA022, "instant_reply");
                Context context2 = autoReplyToolsTabItem.A00;
                String strA0t3 = C18N.A0t(context2, 2132018911);
                String strA0t4 = C18N.A0t(context2, 2132018910);
                EnumC34141dR enumC34141dR2 = EnumC34141dR.A0O;
                C24750yX.A0G(migColorScheme2, 0);
                arrayListA0u.add(C7UL.A00(null, enumC34141dR2, C49621Nrc.A00(autoReplyToolsTabItem, c34390GLn2, 0, zA022), c109295AyA002 != null ? c109295AyA002 : null, migColorScheme2, strA0t4, strA0t3));
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }
}
