package p000X;

import com.facebook.messaging.communitymessaging.memberlist.extradata.CommunityTabInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DNc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28127DNc implements InterfaceC30070E7h {
    public final /* synthetic */ C23338B4i A00;

    public C28127DNc(C23338B4i c23338B4i) {
        this.A00 = c23338B4i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    @Override // p000X.InterfaceC30070E7h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZ9(int i) throws NumberFormatException {
        String str;
        C26188CXe c26188CXe;
        C23338B4i c23338B4i = this.A00;
        if (c23338B4i.A01 != i) {
            c23338B4i.A0N = true;
            c23338B4i.A01 = i;
            if (C23338B4i.A0A(c23338B4i)) {
                str = "communityThreadListViewData";
                if (c23338B4i.A01 == 1) {
                    c23338B4i.A08 = CommunityMemberListSource.A0L;
                    c23338B4i.A0P = true;
                    ParcelableSecondaryData parcelableSecondaryData = c23338B4i.A0F;
                    if (parcelableSecondaryData != null) {
                        c23338B4i.A0F = C27797D4s.A00(new RequestToJoinChatInfo(RequestToJoinVersion.A02), ParcelableSecondaryData.A02(parcelableSecondaryData));
                    }
                    C26188CXe c26188CXe2 = c23338B4i.A06;
                    if (c26188CXe2 != null) {
                        C18P.A13(c26188CXe2.A06.A00, C273418w.A0A(c26188CXe2.A08), C18O.A0K(C1DM.A0x, AbstractC22353AkE.A0x(c26188CXe2.A09)));
                        DAX daxA0b = AbstractC22358AkJ.A0b(c23338B4i.A0Z);
                        if (c23338B4i.A02 != null) {
                            CommunityExtraData communityExtraDataA1X = c23338B4i.A1X();
                            String strA0r = communityExtraDataA1X != null ? AbstractC165617oR.A0r(communityExtraDataA1X.A00) : null;
                            CommunityExtraData communityExtraDataA1X2 = c23338B4i.A1X();
                            daxA0b.A09(strA0r, communityExtraDataA1X2 != null ? communityExtraDataA1X2.A07 : null, "community_settings");
                            c26188CXe = c23338B4i.A06;
                            if (c26188CXe != null) {
                                c26188CXe.A00();
                                c23338B4i.A0A = C23338B4i.A01(c23338B4i);
                                C23338B4i.A05(c23338B4i);
                                return;
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                    C24750yX.A0O(str);
                } else {
                    c23338B4i.A08 = CommunityMemberListSource.A0K;
                    c23338B4i.A0P = false;
                    C23338B4i.A03(c23338B4i);
                    DAX daxA0b2 = AbstractC22358AkJ.A0b(c23338B4i.A0Z);
                    if (c23338B4i.A02 != null) {
                        CommunityExtraData communityExtraDataA1X3 = c23338B4i.A1X();
                        String strA0r2 = communityExtraDataA1X3 != null ? AbstractC165617oR.A0r(communityExtraDataA1X3.A00) : null;
                        CommunityExtraData communityExtraDataA1X4 = c23338B4i.A1X();
                        daxA0b2.A08(strA0r2, communityExtraDataA1X4 != null ? communityExtraDataA1X4.A07 : null);
                        c26188CXe = c23338B4i.A06;
                        if (c26188CXe != null) {
                        }
                        C24750yX.A0O(str);
                    }
                    C24750yX.A0O("fbUserSession");
                }
            } else {
                List listA02 = C23338B4i.A02(c23338B4i);
                CommunityTabInfo communityTabInfo = new CommunityTabInfo();
                communityTabInfo.A00 = i;
                communityTabInfo.A01 = listA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ParcelableSecondaryData parcelableSecondaryData2 = c23338B4i.A0F;
                C27797D4s c27797D4sA02 = parcelableSecondaryData2 != null ? ParcelableSecondaryData.A02(parcelableSecondaryData2) : new C27797D4s();
                C18N.A1M(communityTabInfo, c27797D4sA02.A00, 1904306014);
                c23338B4i.A0F = c27797D4sA02.A01();
                C23338B4i.A03(c23338B4i);
                C23338B4i.A05(c23338B4i);
                C27745D2g c27745D2g = (C27745D2g) C273418w.A0D(c23338B4i.A0T);
                if (c23338B4i.A02 != null) {
                    Integer num = C0RG.A0C;
                    ThreadKey threadKey = c23338B4i.A0C;
                    if (threadKey == null) {
                        str = "threadKey";
                    } else {
                        Long lA0j = AbstractC165617oR.A0j(threadKey);
                        CommunityExtraData communityExtraDataA1X5 = c23338B4i.A1X();
                        String str2 = c23338B4i.A0H;
                        int i2 = c23338B4i.A01;
                        EnumC28011By enumC28011By = c23338B4i.A0B;
                        if (enumC28011By != null) {
                            C27745D2g.A00(c27745D2g, communityExtraDataA1X5, enumC28011By, num, lA0j, str2, i2);
                            return;
                        }
                        str = "folderName";
                    }
                    C24750yX.A0O(str);
                }
                C24750yX.A0O("fbUserSession");
            }
            throw C0RU.createAndThrow();
        }
    }
}
