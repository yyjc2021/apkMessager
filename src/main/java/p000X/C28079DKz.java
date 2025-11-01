package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DKz */
/* loaded from: classes6.dex */
public final class C28079DKz implements EBI {
    public final C273418w A00 = C273318u.A00(82871);

    /* JADX WARN: Removed duplicated region for block: B:47:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    @Override // p000X.EBI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DAS(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, FLX flx, ThreadKey threadKey, String str, String str2) {
        CLR clr;
        C0M4 c0m4;
        C24750yX.A0G(interfaceC875145m, 4);
        String strA0i = C18P.A0i();
        int iHashCode = str.hashCode();
        if (iHashCode == -855114483) {
            if (str.equals("thread_details")) {
                clr = CLR.A0F;
                C0M4 c0m42 = this.A00.A00;
                c0m42.get();
                AbstractC272018e.A05(67335);
                C2BJ c2bjA00 = C2B3.A00(context, fbUserSession, C2B8.A0M);
                c0m4 = c2bjA00.A03;
                if (((C2BP) c0m4.get()).A04 == null) {
                }
                String str3 = ((C2BP) c0m4.get()).A04;
                if (flx == FLX.A06) {
                }
                c0m42.get();
                GJP gjp = C30604EVu.A0d;
                Pj8 pj8 = Pj8.A0u;
                Integer numValueOf = Integer.valueOf(CommunityMemberListSource.A09.value);
                Integer num = C0RG.A00;
                interfaceC875145m.DA5(GJP.A00(pj8, clr, threadKey, numValueOf, num, null, null, strA0i, null, null, null, null, str2, null, null, null, true), ECE.A00(121));
                return;
            }
            throw AnonymousClass001.A0P("Public channel entrypoint not from post-creation, thread view or thread details");
        }
        if (iHashCode == 1931090874) {
            if (str.equals("thread_view")) {
                clr = CLR.A09;
                C0M4 c0m422 = this.A00.A00;
                c0m422.get();
                AbstractC272018e.A05(67335);
                C2BJ c2bjA002 = C2B3.A00(context, fbUserSession, C2B8.A0M);
                c0m4 = c2bjA002.A03;
                if (((C2BP) c0m4.get()).A04 == null) {
                }
                String str32 = ((C2BP) c0m4.get()).A04;
                if (flx == FLX.A06) {
                }
                c0m422.get();
                GJP gjp2 = C30604EVu.A0d;
                Pj8 pj82 = Pj8.A0u;
                Integer numValueOf2 = Integer.valueOf(CommunityMemberListSource.A09.value);
                Integer num2 = C0RG.A00;
                interfaceC875145m.DA5(GJP.A00(pj82, clr, threadKey, numValueOf2, num2, null, null, strA0i, null, null, null, null, str2, null, null, null, true), ECE.A00(121));
                return;
            }
            throw AnonymousClass001.A0P("Public channel entrypoint not from post-creation, thread view or thread details");
        }
        if (iHashCode == 1970277318 && str.equals("chat_creation_sheet")) {
            clr = CLR.A0D;
            C0M4 c0m4222 = this.A00.A00;
            c0m4222.get();
            AbstractC272018e.A05(67335);
            C2BJ c2bjA0022 = C2B3.A00(context, fbUserSession, C2B8.A0M);
            c0m4 = c2bjA0022.A03;
            if (((C2BP) c0m4.get()).A04 == null) {
                EnumC32536FOm enumC32536FOm = EnumC32536FOm.A03;
                String.valueOf(AbstractC165607oQ.A12(threadKey));
                c2bjA0022.A0D(enumC32536FOm);
            }
            String str322 = ((C2BP) c0m4.get()).A04;
            if (flx == FLX.A06) {
                C272118f.A01(100340);
                long j = threadKey.A04;
                int iA01 = C30185ECc.A01(str);
                if (iA01 != 2) {
                    C30185ECc.A0A(fbUserSession, Long.valueOf(j), strA0i, null, C05A.A03(AbstractC93754aD.A1b("search_session_id", str322)), 182, 2, 93, iA01, 1);
                }
            } else if (flx == FLX.A05) {
                C272118f.A01(68126);
                long j2 = threadKey.A04;
                CO7 co7A04 = C118315hS.A04(str);
                if (co7A04 != CO7.A0Q) {
                    C22369AkV.A04(co7A04, Long.valueOf(j2), strA0i, null, C05A.A03(AbstractC93754aD.A1b("search_session_id", str322)), 121, 1, 61, C22369AkV.A00());
                }
            }
            c0m4222.get();
            GJP gjp22 = C30604EVu.A0d;
            Pj8 pj822 = Pj8.A0u;
            Integer numValueOf22 = Integer.valueOf(CommunityMemberListSource.A09.value);
            Integer num22 = C0RG.A00;
            interfaceC875145m.DA5(GJP.A00(pj822, clr, threadKey, numValueOf22, num22, null, null, strA0i, null, null, null, null, str2, null, null, null, true), ECE.A00(121));
            return;
        }
        throw AnonymousClass001.A0P("Public channel entrypoint not from post-creation, thread view or thread details");
    }
}
