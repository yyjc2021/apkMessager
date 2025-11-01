package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;

/* renamed from: X.CxM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27553CxM {
    public long A00;
    public Context A01;
    public InterfaceC875145m A02;
    public CommunityChannelPrivacyType A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    /* JADX WARN: Removed duplicated region for block: B:9:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C27553CxM c27553CxM, boolean z) {
        boolean z2;
        C24750yX.A0G(fbUserSession, 0);
        C27618Cyj c27618Cyj = (C27618Cyj) C272118f.A01(83061);
        String str = c27553CxM.A07;
        boolean zA02 = c27618Cyj.A02(fbUserSession, Long.parseLong(str));
        boolean zA03 = C1289065j.A00.A03(Long.parseLong(str));
        String str2 = c27553CxM.A06;
        if (C24750yX.areEqual(str2, "CREATION_TEMPLATE") || !zA03) {
            int i = C23337B4h.A0i;
            InterfaceC875145m interfaceC875145m = c27553CxM.A02;
            Context context = c27553CxM.A01;
            if (str2 == null) {
                str2 = "CREATION_CLASSIC";
            }
            EnumC25891CIl enumC25891CIl = EnumC25891CIl.A02;
            String str3 = c27553CxM.A09;
            long j = c27553CxM.A00;
            AbstractC22407Al7.A00(context, interfaceC875145m, enumC25891CIl, null, Long.valueOf(j), c27553CxM.A04, str2, str, c27553CxM.A08, null, c27553CxM.A05, null, str3, true, false, AnonymousClass001.A1N(((C22937Au9) C272118f.A01(82551)).A04(C18O.A0c(str)) ? 1 : 0), false, AnonymousClass001.A1N(zA02 ? 1 : 0), AnonymousClass001.A1N(z ? 1 : 0));
            return;
        }
        C124505tc c124505tc = (C124505tc) C272118f.A01(82554);
        long j2 = Long.parseLong(str);
        if (Long.valueOf(j2) != null) {
            z2 = AbstractC22360AkL.A0g(c124505tc.A00.A00, j2).Ac4(108367878918897674L);
        }
        int i2 = C23336B4g.A0E;
        String str4 = c27553CxM.A08;
        String str5 = c27553CxM.A09;
        String str6 = c27553CxM.A05;
        Long lValueOf = Long.valueOf(c27553CxM.A00);
        Long l = c27553CxM.A04;
        CommunityChannelPrivacyType communityChannelPrivacyType = c27553CxM.A03;
        Bundle bundleA0C = AbstractC22356AkH.A0C(str4, 0);
        bundleA0C.putString("ARG_PARENT_SURFACE", str4);
        bundleA0C.putString("ARG_SOURCE", str5);
        bundleA0C.putString("ARG_CHANNEL_CREATION_ENTRY_POINT", str6);
        if (str != null) {
            bundleA0C.putString("ARG_GROUP_ID", str);
        }
        if (lValueOf != null) {
            AbstractC22353AkE.A19(bundleA0C, lValueOf, "ARG_COMMUNITY_ID");
        }
        if (l != null) {
            AbstractC22353AkE.A19(bundleA0C, l, "ARG_CATEGORY_ID");
        }
        if (communityChannelPrivacyType != null) {
            bundleA0C.putSerializable("INITIAL_CHAT_TYPE", communityChannelPrivacyType);
        }
        bundleA0C.putBoolean("REQUEST_TO_JOIN_CHAT_ENABLED", zA02);
        bundleA0C.putBoolean("REQUEST_TO_JOIN_CHAT_SELECTED", z);
        bundleA0C.putBoolean("AUTO_INVITE_MEMBERS_FROM_POLL_OPTION_ENABLED", false);
        bundleA0C.putBoolean("CREATION_IMAGE_ENABLED", z2);
        C23336B4g c23336B4g = new C23336B4g();
        c23336B4g.setArguments(bundleA0C);
        c27553CxM.A02.DA5(c23336B4g, C23336B4g.__redex_internal_original_name);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession) {
        boolean zA04;
        C24750yX.A0G(fbUserSession, 0);
        C27618Cyj c27618Cyj = (C27618Cyj) C272118f.A01(83061);
        String str = this.A07;
        long j = Long.parseLong(str);
        Long lValueOf = Long.valueOf(this.A00);
        boolean zA01 = C1289065j.A01(lValueOf, j);
        int i = C23337B4h.A0i;
        InterfaceC875145m interfaceC875145m = this.A02;
        Context context = this.A01;
        EnumC25891CIl enumC25891CIl = EnumC25891CIl.A02;
        String str2 = this.A08;
        if (zA01) {
            C124505tc c124505tc = (C124505tc) C272118f.A01(82554);
            long j2 = Long.parseLong(str);
            if (Long.valueOf(j2) != null) {
                zA04 = true;
                if (!AbstractC22360AkL.A0g(c124505tc.A00.A00, j2).Ac4(108367878918897674L)) {
                    zA04 = false;
                }
            }
        }
        zA04 = ((C22937Au9) C272118f.A01(82551)).A04(C18O.A0c(str));
        AbstractC22407Al7.A01(context, interfaceC875145m, enumC25891CIl, null, lValueOf, "CHAT_SUGGESTION", str, str2, null, "messenger_community_messaging:channel_list_plus_button", null, zA04, c27618Cyj.A02(fbUserSession, Long.parseLong(str)));
    }
}
