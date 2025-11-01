package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D03 {
    public static C27553CxM A00(Context context, InterfaceC875145m interfaceC875145m, CommunityChannelPrivacyType communityChannelPrivacyType, Long l, String str, String str2, String str3, String str4, String str5, long j) {
        C18Q.A0W(interfaceC875145m, context, str);
        C24750yX.A0G(str4, 6);
        C27553CxM c27553CxM = new C27553CxM();
        c27553CxM.A02 = interfaceC875145m;
        c27553CxM.A01 = context;
        c27553CxM.A08 = str;
        c27553CxM.A09 = str2;
        c27553CxM.A05 = str3;
        c27553CxM.A07 = str4;
        c27553CxM.A00 = j;
        c27553CxM.A03 = communityChannelPrivacyType;
        c27553CxM.A06 = str5;
        c27553CxM.A04 = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27553CxM;
    }
}
