package p000X;

import android.view.View;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageemptystate.managechannelemptystate.ManageChannelEmptyStateImplementation;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.3N6 */
/* loaded from: classes2.dex */
public final class C3N6 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f298$t;
    public final Object A00;

    public C3N6(Object obj, int i) {
        this.f298$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        IllegalStateException illegalStateExceptionA0P;
        int i2;
        String str;
        switch (this.f298$t) {
            case 0:
                iA05 = C0DX.A05(1492776198);
                AbstractC44921yC.A00((View) this.A00).Coh(C2C0.__redex_internal_original_name);
                i = 141918696;
                break;
            case 1:
                iA05 = C0DX.A05(1667529556);
                AbstractC44921yC.A00((View) this.A00).Coh(C48562By.__redex_internal_original_name);
                i = 1843176142;
                break;
            case 2:
                iA05 = C0DX.A05(-472517207);
                ManageChannelEmptyStateImplementation manageChannelEmptyStateImplementation = (ManageChannelEmptyStateImplementation) this.A00;
                ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) manageChannelEmptyStateImplementation.A03.A00;
                if (parcelableSecondaryData != null) {
                    CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                    if (communityExtraData == null || (str = communityExtraData.A07) == null) {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("communityId shouldn't be null");
                        i2 = 1190646613;
                    } else {
                        CommunityExtraData communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                        if (communityExtraData2 != null) {
                            long j = communityExtraData2.A00;
                            if (Long.valueOf(j) != null) {
                                AbstractC272018e.A05(82555);
                                C27553CxM.A00(manageChannelEmptyStateImplementation.A01, D03.A00(manageChannelEmptyStateImplementation.A00, manageChannelEmptyStateImplementation.A02, null, manageChannelEmptyStateImplementation.A04, AbstractC22351AkC.A00(139), null, "messenger_community_messaging:category_organize_screen", str, null, j), false);
                                i = -2125951537;
                                break;
                            }
                        }
                        illegalStateExceptionA0P = AnonymousClass001.A0P("groupId shouldn't be null");
                        i2 = 140366375;
                    }
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("extradata shouldn't be null");
                    i2 = 451700988;
                }
                C0DX.A0B(i2, iA05);
                throw illegalStateExceptionA0P;
            case 3:
                iA05 = C0DX.A05(-1617518744);
                ((C4DF) this.A00).CF3();
                i = -1926446497;
                break;
            case 4:
                iA05 = C0DX.A05(1828041069);
                ((C4DF) this.A00).CJa();
                i = -1302490429;
                break;
            case 5:
                iA05 = C0DX.A05(-1368520910);
                ((C4DF) this.A00).CXE();
                i = -1842047605;
                break;
            default:
                iA05 = C0DX.A05(1302509864);
                ((Runnable) this.A00).run();
                i = 1614359660;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
