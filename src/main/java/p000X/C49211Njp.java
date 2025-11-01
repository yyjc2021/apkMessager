package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.plugins.suggestedreply.settings.mesettings.SuggestedReplySettingsActivity;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.responsiveguideitem.ResponsiveGuideToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.savedreplyitem.SavedReplyToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.suggestedreplyitem.SuggestedReplyToolsTabItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Njp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49211Njp implements InterfaceC36329HOe {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public GDF A04;
    public HNJ A05;
    public C1YE A06;
    public MigColorScheme A07;
    public ResponsiveGuideToolsTabItem A08;
    public SavedReplyToolsTabItem A09;
    public SuggestedReplyToolsTabItem A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;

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
            int i4 = i3;
            if (A03()) {
                i4 = i3 + 1;
            }
            this.A00 = i4;
            i2 = i4;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0082, all -> 0x0088, TryCatch #1 {Exception -> 0x0082, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x004a, B:23:0x0059, B:24:0x007f, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:36:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.responsiveguideitem.ResponsiveGuideToolsTabItem");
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
                        if (C18P.A1O() && C18N.A1X(C1CO.A08(), 36317487540744796L)) {
                            Context context = this.A01;
                            HNJ hnj = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            GDF gdf = this.A04;
                            AbstractC93764aE.A0k(2, context, hnj, migColorScheme);
                            C24750yX.A0G(gdf, 5);
                            ResponsiveGuideToolsTabItem responsiveGuideToolsTabItem = new ResponsiveGuideToolsTabItem();
                            responsiveGuideToolsTabItem.A01 = fbUserSession;
                            responsiveGuideToolsTabItem.A00 = context;
                            responsiveGuideToolsTabItem.A03 = hnj;
                            responsiveGuideToolsTabItem.A04 = migColorScheme;
                            responsiveGuideToolsTabItem.A02 = gdf;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = responsiveGuideToolsTabItem;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0091, all -> 0x0097, TryCatch #1 {Exception -> 0x0091, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:19:0x003e, B:21:0x0050, B:23:0x005f, B:24:0x008e, B:18:0x003b, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:36:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.savedreplyitem.SavedReplyToolsTabItem");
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
                        C272118f.A01(100696);
                        if (C18P.A1O() && C18N.A1X(C1CO.A08(), 36315245568861785L)) {
                            Context context = this.A01;
                            HNJ hnj = this.A05;
                            MigColorScheme migColorScheme = this.A07;
                            GDF gdf = this.A04;
                            AbstractC93764aE.A0k(2, context, hnj, migColorScheme);
                            C24750yX.A0G(gdf, 5);
                            SavedReplyToolsTabItem savedReplyToolsTabItem = new SavedReplyToolsTabItem();
                            savedReplyToolsTabItem.A01 = fbUserSession;
                            savedReplyToolsTabItem.A00 = context;
                            savedReplyToolsTabItem.A04 = hnj;
                            savedReplyToolsTabItem.A05 = migColorScheme;
                            savedReplyToolsTabItem.A03 = gdf;
                            savedReplyToolsTabItem.A02 = C273318u.A00(100695);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A09 = savedReplyToolsTabItem;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0C = obj;
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            String strA00 = C18M.A00(20);
            c1ye.A02("messaging.nativepagereply.toolstab.toolstabitem.suggestedreplyitem.SuggestedReplyToolsTabItem");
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
                        Context context = this.A01;
                        HNJ hnj = this.A05;
                        MigColorScheme migColorScheme = this.A07;
                        GDF gdf = this.A04;
                        C18Q.A0J(1, fbUserSession, context, hnj, migColorScheme);
                        C24750yX.A0G(gdf, 5);
                        SuggestedReplyToolsTabItem suggestedReplyToolsTabItem = new SuggestedReplyToolsTabItem();
                        suggestedReplyToolsTabItem.A01 = fbUserSession;
                        suggestedReplyToolsTabItem.A00 = context;
                        suggestedReplyToolsTabItem.A03 = hnj;
                        suggestedReplyToolsTabItem.A04 = migColorScheme;
                        suggestedReplyToolsTabItem.A02 = gdf;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0A = suggestedReplyToolsTabItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A0D = obj;
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    @Override // p000X.InterfaceC36329HOe
    public ArrayList AKe() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.nativepagereply.toolstabiteminterface.ToolsTabItemInterfaceSpec", "createItemKey");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.savedreplyitem.SavedReplyToolsTabItem", "createItemKey");
                    try {
                        arrayListA0u.add(EnumC46595MHd.A07);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.responsiveguideitem.ResponsiveGuideToolsTabItem", "createItemKey");
                    arrayListA0u.add(EnumC46595MHd.A06);
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.suggestedreplyitem.SuggestedReplyToolsTabItem", "createItemKey");
                    arrayListA0u.add(EnumC46595MHd.A08);
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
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
            try {
                if (A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.savedreplyitem.SavedReplyToolsTabItem", "createListItem");
                    try {
                        SavedReplyToolsTabItem savedReplyToolsTabItem = this.A09;
                        C34390GLn c34390GLn = (C34390GLn) AbstractC272018e.A05(101357);
                        GDF gdf = savedReplyToolsTabItem.A03;
                        FbUserSession fbUserSession = savedReplyToolsTabItem.A01;
                        EnumC46595MHd enumC46595MHd = EnumC46595MHd.A07;
                        String str = enumC46595MHd.keyName;
                        MigColorScheme migColorScheme = savedReplyToolsTabItem.A05;
                        C109295Ay c109295AyA00 = gdf.A00(fbUserSession, migColorScheme, str);
                        boolean zA02 = gdf.A02(fbUserSession, enumC46595MHd.keyName);
                        C34390GLn.A01(fbUserSession, zA02, "saved_reply");
                        Context context = savedReplyToolsTabItem.A00;
                        String strA0t = C18N.A0t(context, 2132032588);
                        String strA0t2 = C18N.A0t(context, 2132032587);
                        EnumC34141dR enumC34141dR = EnumC34141dR.A2J;
                        C24750yX.A0G(migColorScheme, 0);
                        arrayListA0u.add(C7UL.A00(null, enumC34141dR, C49621Nrc.A00(savedReplyToolsTabItem, c34390GLn, 4, zA02), c109295AyA00 != null ? c109295AyA00 : null, migColorScheme, strA0t2, strA0t));
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.responsiveguideitem.ResponsiveGuideToolsTabItem", "createListItem");
                    ResponsiveGuideToolsTabItem responsiveGuideToolsTabItem = this.A08;
                    C34390GLn c34390GLn2 = (C34390GLn) AbstractC272018e.A05(101357);
                    GDF gdf2 = responsiveGuideToolsTabItem.A02;
                    FbUserSession fbUserSession2 = responsiveGuideToolsTabItem.A01;
                    EnumC46595MHd enumC46595MHd2 = EnumC46595MHd.A06;
                    String str2 = enumC46595MHd2.keyName;
                    MigColorScheme migColorScheme2 = responsiveGuideToolsTabItem.A04;
                    C109295Ay c109295AyA002 = gdf2.A00(fbUserSession2, migColorScheme2, str2);
                    boolean zA022 = gdf2.A02(fbUserSession2, enumC46595MHd2.keyName);
                    C34390GLn.A01(fbUserSession2, zA022, "responsive_tracker");
                    Context context2 = responsiveGuideToolsTabItem.A00;
                    String strA0t3 = C18N.A0t(context2, 2132031737);
                    String strA0t4 = C18N.A0t(context2, 2132031738);
                    EnumC34141dR enumC34141dR2 = EnumC34141dR.A3H;
                    C24750yX.A0G(migColorScheme2, 0);
                    DRS drsA00 = C49621Nrc.A00(responsiveGuideToolsTabItem, c34390GLn2, 3, zA022);
                    C109295Ay c109295Ay = c109295AyA002 != null ? c109295AyA002 : null;
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(AbstractC10760Rg.A0k(AbstractC93724aA.A00(341), ECE.A00(666), ((FbUserSessionImpl) responsiveGuideToolsTabItem.A01).A00));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    arrayListA0u.add(C7UL.A00(AbstractC93734aB.A0D(uriA04), enumC34141dR2, drsA00, c109295Ay, migColorScheme2, strA0t4, strA0t3));
                    C18P.A18(c1ye);
                }
                if (A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.toolstab.toolstabitem.suggestedreplyitem.SuggestedReplyToolsTabItem", "createListItem");
                    SuggestedReplyToolsTabItem suggestedReplyToolsTabItem = this.A0A;
                    C34390GLn c34390GLn3 = (C34390GLn) AbstractC272018e.A05(101357);
                    GDF gdf3 = suggestedReplyToolsTabItem.A02;
                    FbUserSession fbUserSession3 = suggestedReplyToolsTabItem.A01;
                    EnumC46595MHd enumC46595MHd3 = EnumC46595MHd.A08;
                    String str3 = enumC46595MHd3.keyName;
                    MigColorScheme migColorScheme3 = suggestedReplyToolsTabItem.A04;
                    C109295Ay c109295AyA003 = gdf3.A00(fbUserSession3, migColorScheme3, str3);
                    boolean zA023 = gdf3.A02(fbUserSession3, enumC46595MHd3.keyName);
                    C34390GLn.A01(fbUserSession3, zA023, "suggested_reply");
                    Context context3 = suggestedReplyToolsTabItem.A00;
                    String strA0t5 = C18N.A0t(context3, 2132033718);
                    String strA0t6 = C18N.A0t(context3, 2132033726);
                    EnumC34141dR enumC34141dR3 = EnumC34141dR.A31;
                    C24750yX.A0G(migColorScheme3, 0);
                    C109295Ay c109295Ay2 = c109295AyA003 != null ? c109295AyA003 : null;
                    Intent intentA0E = C18N.A0E(context3, SuggestedReplySettingsActivity.class);
                    intentA0E.putExtra(AbstractC36434HSp.A00(56), EnumC40056IzW.PREFERENCES);
                    arrayListA0u.add(C7UL.A00(intentA0E, enumC34141dR3, C49621Nrc.A00(suggestedReplyToolsTabItem, c34390GLn3, 5, zA023), c109295Ay2, migColorScheme3, strA0t6, strA0t5));
                }
                while (arrayListA0u.size() < A00()) {
                    arrayListA0u.add(null);
                }
                return arrayListA0u;
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
