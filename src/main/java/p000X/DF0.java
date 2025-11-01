package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.customthreads.plugins.core.theme.adminmessagewithlink.ChangeThemeAdminMessageWithLink;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.Collection;
import java.util.List;

/* loaded from: classes6.dex */
public final class DF0 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1185$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public DF0(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f1185$t = i;
        this.A06 = obj4;
        this.A01 = obj2;
        this.A02 = obj;
        this.A03 = obj7;
        this.A00 = obj3;
        this.A04 = obj5;
        this.A05 = obj6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        ThreadSummary threadSummary;
        ThreadCustomization threadCustomizationAiP;
        List listA11;
        C2KN c2kn;
        C2KO c2ko;
        if (this.f1185$t != 0) {
            iA05 = C0DX.A05(-596072200);
            DB5 db5 = (DB5) this.A06;
            C0X0 c0x0 = (C0X0) this.A02;
            C24750yX.A0F(view);
            Collection collection = (Collection) this.A03;
            EnumC25897CIv enumC25897CIv = (EnumC25897CIv) this.A04;
            ThreadSummary threadSummary2 = (ThreadSummary) this.A05;
            if (c0x0 != null && (listA11 = AbstractC22353AkE.A11(c0x0)) != null && AbstractC12100Xa.A0X(listA11) != null) {
                C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(db5.A06);
                if (enumC25897CIv.ordinal() != 1) {
                    c2kn = C2KN.A0A;
                    c2ko = C2KO.A0D;
                } else {
                    c2kn = C2KN.A09;
                    c2ko = C2KO.A1L;
                }
                c22583Ao2.A04(EnumC81693qi.A1b, c2kn, c2ko, false);
                ThreadKey threadKey = threadSummary2 != null ? threadSummary2.A0i : null;
                Bundle bundleA0C = AbstractC22356AkH.A0C(collection, 0);
                bundleA0C.putParcelableArrayList("group_member_friends_list", AnonymousClass001.A0v(collection));
                bundleA0C.putParcelable("thread_key", threadKey);
                bundleA0C.putSerializable("group_member_chat_type", enumC25897CIv);
                B3j b3j = new B3j();
                b3j.setArguments(bundleA0C);
                AbstractC44921yC.A00(view).DA5(b3j, "GroupMemberSeeAllFriendListFragment");
            }
            i = -2132476676;
        } else {
            iA05 = C0DX.A05(-1245556138);
            if (!AnonymousClass001.A1U(C272118f.A01(65719)) || (threadSummary = (ThreadSummary) this.A04) == null) {
                i = -623855939;
            } else {
                ChangeThemeAdminMessageWithLink changeThemeAdminMessageWithLink = (ChangeThemeAdminMessageWithLink) this.A06;
                if (((C113355Tl) C273418w.A0D(changeThemeAdminMessageWithLink.A02)).A03(threadSummary)) {
                    ((C134986Uu) AbstractC165617oR.A0o(this.A00)).A01("Click on Change thread theme");
                    GSY gsy = (GSY) AbstractC165617oR.A0o(this.A02);
                    ThreadKey threadKey2 = (ThreadKey) this.A03;
                    String strA00 = AbstractC93724aA.A00(290);
                    gsy.A06(threadKey2, strA00);
                    C273418w.A0G(changeThemeAdminMessageWithLink.A04);
                    C0X0 c0x02 = (C0X0) this.A01;
                    InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) this.A05;
                    ThreadThemeInfo threadThemeInfoBIk = null;
                    if (interfaceC187048r6 != null) {
                        threadCustomizationAiP = interfaceC187048r6.AiP();
                        threadThemeInfoBIk = interfaceC187048r6.BIk();
                    } else {
                        threadCustomizationAiP = null;
                    }
                    C157397Zw.A00(c0x02, EnumC680338f.A03, threadKey2, threadCustomizationAiP, interfaceC187048r6 != null ? interfaceC187048r6.B0P() : AbstractC165627oS.A0o(changeThemeAdminMessageWithLink.A05), threadThemeInfoBIk, strA00);
                    i = -392031946;
                } else {
                    i = 1777526761;
                }
            }
        }
        C0DX.A0B(i, iA05);
    }
}
