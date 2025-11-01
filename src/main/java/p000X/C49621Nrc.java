package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.nativepagereply.plugins.autoreply.nux.AutoReplyNuxFragment;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.autoreply.AutoReplyToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.faqitem.FAQToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.messagingadsitem.MessagingAdsToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.responsiveguideitem.ResponsiveGuideToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.savedreplyitem.SavedReplyToolsTabItem;
import com.facebook.messaging.nativepagereply.plugins.toolstab.toolstabitem.suggestedreplyitem.SuggestedReplyToolsTabItem;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Nrc */
/* loaded from: classes9.dex */
public final class C49621Nrc implements UBW {

    /* renamed from: $t */
    public final int f2903$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C49621Nrc(int i, Object obj, Object obj2, boolean z) {
        this.f2903$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = z;
    }

    public static DRS A00(Object obj, Object obj2, int i, boolean z) {
        return new DRS(new C49621Nrc(i, obj, obj2, z), 132);
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C0X0 c0x0BH4;
        FbUserSession fbUserSession;
        String str;
        switch (this.f2903$t) {
            case 0:
                AutoReplyToolsTabItem autoReplyToolsTabItem = (AutoReplyToolsTabItem) this.A01;
                GDF gdf = autoReplyToolsTabItem.A02;
                FbUserSession fbUserSession2 = autoReplyToolsTabItem.A01;
                gdf.A01(fbUserSession2, autoReplyToolsTabItem.A03, EnumC46595MHd.A02.keyName);
                C34390GLn.A00(fbUserSession2, this.A02, "instant_reply");
                C271818c c271818cA0F = AbstractC93744aC.A0F();
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession2;
                C28061Ce c28061CeA05 = C23A.A05(fbUserSessionImpl.A00, fbUserSessionImpl.A01);
                if (!((FbSharedPreferences) c271818cA0F.get()).Ac7(c28061CeA05, false)) {
                    AbstractC22359AkK.A1Q(((FbSharedPreferences) c271818cA0F.get()).edit(), c28061CeA05);
                    InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(autoReplyToolsTabItem.A00, InterfaceC879547v.class);
                    if (interfaceC879547v == null || (c0x0BH4 = interfaceC879547v.BH4()) == null) {
                        return;
                    }
                    AutoReplyNuxFragment autoReplyNuxFragment = new AutoReplyNuxFragment();
                    autoReplyNuxFragment.A01 = null;
                    autoReplyNuxFragment.A0x(c0x0BH4, AbstractC22351AkC.A00(263));
                    return;
                }
                Context context = autoReplyToolsTabItem.A00;
                HXU.A00(context);
                Map mapA0D = C05A.A0D(C18N.A17("entry_point", "tool"), C18N.A17("page_id", ((FbUserSessionImpl) autoReplyToolsTabItem.A01).A00));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
                    throw AnonymousClass001.A0P("Missing required params");
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHG.A00);
                }
                C48944Ndo c48944Ndo = new C48944Ndo(true, AbstractC22351AkC.A00(475), null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
                HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
                LFO lfo = new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), null, null, null, null, false);
                C24750yX.A0G(context, 0);
                c48944Ndo.A01(context, lfo, hyaA00);
                return;
            case 1:
                FAQToolsTabItem fAQToolsTabItem = (FAQToolsTabItem) this.A01;
                GDF gdf2 = fAQToolsTabItem.A02;
                fbUserSession = fAQToolsTabItem.A01;
                gdf2.A01(fbUserSession, fAQToolsTabItem.A03, EnumC46595MHd.A04.keyName);
                str = "faq";
                break;
            case 2:
                MessagingAdsToolsTabItem messagingAdsToolsTabItem = (MessagingAdsToolsTabItem) this.A01;
                fbUserSession = messagingAdsToolsTabItem.A01;
                C48707NLu c48707NLu = (C48707NLu) AbstractC29061Hl.A06(fbUserSession, 132479);
                C1tP c1tP = (C1tP) AbstractC272018e.A05(68082);
                Context context2 = messagingAdsToolsTabItem.A00;
                CLQ clq = CLQ.A0C;
                c48707NLu.A04(context2, clq);
                if (c1tP.A00(fbUserSession)) {
                    c48707NLu.A03(context2, clq);
                } else {
                    C48707NLu.A02(context2, c48707NLu, clq, C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320055931387846L) ? EnumC25889CIj.A03 : EnumC25889CIj.A02, null, false);
                }
                messagingAdsToolsTabItem.A02.A01(fbUserSession, messagingAdsToolsTabItem.A03, EnumC46595MHd.A05.keyName);
                str = "ads_creation";
                break;
            case 3:
                ResponsiveGuideToolsTabItem responsiveGuideToolsTabItem = (ResponsiveGuideToolsTabItem) this.A01;
                GDF gdf3 = responsiveGuideToolsTabItem.A02;
                fbUserSession = responsiveGuideToolsTabItem.A01;
                gdf3.A01(fbUserSession, responsiveGuideToolsTabItem.A03, EnumC46595MHd.A06.keyName);
                str = "responsive_tracker";
                break;
            case 4:
                SavedReplyToolsTabItem savedReplyToolsTabItem = (SavedReplyToolsTabItem) this.A01;
                GDF gdf4 = savedReplyToolsTabItem.A03;
                FbUserSession fbUserSession3 = savedReplyToolsTabItem.A01;
                gdf4.A01(fbUserSession3, savedReplyToolsTabItem.A04, EnumC46595MHd.A07.keyName);
                C34390GLn.A00(fbUserSession3, this.A02, "saved_reply");
                C273418w.A0G(savedReplyToolsTabItem.A02);
                C34389GLm.A00(savedReplyToolsTabItem.A00, fbUserSession3, "tools_tab");
                return;
            default:
                SuggestedReplyToolsTabItem suggestedReplyToolsTabItem = (SuggestedReplyToolsTabItem) this.A01;
                GDF gdf5 = suggestedReplyToolsTabItem.A02;
                fbUserSession = suggestedReplyToolsTabItem.A01;
                gdf5.A01(fbUserSession, suggestedReplyToolsTabItem.A03, EnumC46595MHd.A08.keyName);
                str = "suggested_reply";
                break;
        }
        C34390GLn.A00(fbUserSession, this.A02, str);
    }
}
