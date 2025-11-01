package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DNg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28131DNg implements E9W {
    public final /* synthetic */ C23338B4i A00;
    public final /* synthetic */ ArrayList A01;

    public C28131DNg(C23338B4i c23338B4i, ArrayList arrayList) {
        this.A00 = c23338B4i;
        this.A01 = arrayList;
    }

    @Override // p000X.E9W
    public void Bul(C28565Dct c28565Dct) {
        String str;
        if (c28565Dct != null) {
            C23338B4i c23338B4i = this.A00;
            if (!c23338B4i.A0L) {
                ArrayList arrayList = this.A01;
                int iIndexOf = arrayList.indexOf(c28565Dct);
                C0M4 c0m4 = c23338B4i.A0W.A00;
                C34441GSb c34441GSb = (C34441GSb) c0m4.get();
                String str2 = c28565Dct.A03.A17;
                C24750yX.A0C(str2);
                c34441GSb.A06(null, str2, "", iIndexOf, iIndexOf);
                if (iIndexOf >= c23338B4i.A00) {
                    C34441GSb c34441GSb2 = (C34441GSb) c0m4.get();
                    if (c23338B4i.A02 == null) {
                        str = "fbUserSession";
                    } else {
                        int i = iIndexOf + 1;
                        List listSubList = arrayList.subList(c23338B4i.A00, i);
                        C24750yX.A0C(listSubList);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listSubList);
                        Iterator it = listSubList.iterator();
                        while (it.hasNext()) {
                            AbstractC22364AkP.A1C(arrayListA1R, it);
                        }
                        c34441GSb2.A09(arrayListA1R, c23338B4i.A00);
                        c23338B4i.A00 = i;
                    }
                }
            }
            User user = c28565Dct.A03;
            C24750yX.A0B(user);
            c23338B4i.A1Y(c28565Dct.A02, user);
            return;
        }
        C27797D4s c27797D4s = new C27797D4s();
        C23338B4i c23338B4i2 = this.A00;
        CommunityExtraData communityExtraDataA1X = c23338B4i2.A1X();
        if (communityExtraDataA1X == null) {
            throw AnonymousClass001.A0O();
        }
        c27797D4s.A02(communityExtraDataA1X);
        CommunityMemberListSource communityMemberListSource = CommunityMemberListSource.A02;
        ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(communityMemberListSource, c27797D4s);
        InterfaceC875145m interfaceC875145m = c23338B4i2.A03;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            ThreadKey threadKey = c23338B4i2.A0C;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                EnumC28011By enumC28011By = c23338B4i2.A0B;
                if (enumC28011By != null) {
                    C23338B4i c23338B4iA00 = C27775D3n.A00(enumC28011By, threadKey, parcelableSecondaryDataA00, true);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append('_');
                    interfaceC875145m.DA5(c23338B4iA00, AbstractC10760Rg.A0Z(C23338B4i.__redex_internal_original_name, AnonymousClass001.A0b(communityMemberListSource, sbA0k)));
                    return;
                }
                str = "folderName";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.E9W
    public void CDV(C28565Dct c28565Dct) {
    }
}
