package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.D3n */
/* loaded from: classes6.dex */
public final class C27775D3n {
    /* JADX WARN: Removed duplicated region for block: B:23:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23338B4i A00(EnumC28011By enumC28011By, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, boolean z) {
        boolean z2;
        C24750yX.A0I(threadKey, parcelableSecondaryData);
        Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityMemberListSource.class, null);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putParcelable("extra_data", parcelableSecondaryData);
        bundleA0A.putSerializable("folder_name", enumC28011By);
        bundleA0A.putBoolean("should_add_title_bar", z);
        bundleA0A.putParcelable("member_list_source", parcelableA01);
        boolean zA0m = ThreadKey.A0m(threadKey);
        if (!zA0m) {
            z2 = ThreadKey.A0b(threadKey);
        }
        bundleA0A.putBoolean("is_discoverable_channel", z2);
        if (!zA0m && enumC28011By == EnumC28011By.A0M && !ThreadKey.A0b(threadKey)) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        C23338B4i c23338B4i = new C23338B4i();
        c23338B4i.setArguments(bundleA0A);
        return c23338B4i;
    }

    public final void A01(InterfaceC875145m interfaceC875145m, EnumC28011By enumC28011By, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData) {
        String strA0b;
        boolean zA0V = C24750yX.A0V(interfaceC875145m, threadKey);
        Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityMemberListSource.class, null);
        C23338B4i c23338B4iA00 = A00(enumC28011By, threadKey, parcelableSecondaryData, zA0V);
        if (parcelableA01 == null) {
            strA0b = "";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('_');
            strA0b = AnonymousClass001.A0b(parcelableA01, sbA0k);
        }
        interfaceC875145m.DA5(c23338B4iA00, AbstractC10760Rg.A0Z(C23338B4i.__redex_internal_original_name, strA0b));
    }
}
