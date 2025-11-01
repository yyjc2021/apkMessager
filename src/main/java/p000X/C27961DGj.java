package p000X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27961DGj implements ViewModelProvider.Factory {
    public Context A00;
    public CommunityChannelPrivacyType A01;
    public Long A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        String str = this.A06;
        String str2 = this.A04;
        String str3 = this.A05;
        Long l = this.A03;
        Long l2 = this.A02;
        CommunityChannelPrivacyType communityChannelPrivacyType = this.A01;
        boolean z = this.A07;
        C18O.A1P(str, 2, communityChannelPrivacyType);
        C23128Axf c23128Axf = new C23128Axf();
        c23128Axf.A0C = str;
        c23128Axf.A09 = str2;
        c23128Axf.A0A = str3;
        c23128Axf.A08 = l;
        c23128Axf.A07 = l2;
        c23128Axf.A06 = AbstractC22354AkF.A0F();
        c23128Axf.A0B = c23128Axf.toString();
        c23128Axf.A05 = AbstractC22352AkD.A0B("");
        c23128Axf.A01 = AbstractC22352AkD.A0B(null);
        c23128Axf.A02 = AbstractC22352AkD.A0B(C17700kr.A00);
        c23128Axf.A03 = AbstractC22352AkD.A0B(AnonymousClass001.A0K());
        c23128Axf.A04 = AbstractC22352AkD.A0B(MessengerApprovalMode.A04);
        c23128Axf.A00 = AbstractC22352AkD.A0B(communityChannelPrivacyType);
        c23128Axf.A0D = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23128Axf;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}
