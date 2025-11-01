package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.communitycreation.navigation.impl.CommunityCreationNavigationImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.DLq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28096DLq implements InterfaceC36285HMl {
    public final /* synthetic */ CommunityCreationState A00;
    public final /* synthetic */ C23369B5p A01;

    public C28096DLq(CommunityCreationState communityCreationState, C23369B5p c23369B5p) {
        this.A01 = c23369B5p;
        this.A00 = communityCreationState;
    }

    @Override // p000X.InterfaceC36285HMl
    public final void CQG(Community community) {
        String str;
        if (community != null) {
            C23369B5p c23369B5p = this.A01;
            DAT dat = c23369B5p.A04;
            if (dat == null) {
                str = "communityCreationViewData";
            } else {
                dat.A04();
                Cv7 cv7 = c23369B5p.A05;
                if (cv7 != null) {
                    View view = c23369B5p.mView;
                    CommunityCreationState communityCreationState = this.A00;
                    String str2 = communityCreationState.A0C;
                    String string = c23369B5p.requireArguments().getString("community_creation_fragment_entry_point");
                    if (string == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Long lA0j = c23369B5p.requireArguments().getLong("community_creation_preview_upgraded_from_group_thread_id") != 0 ? AbstractC22356AkH.A0j(c23369B5p.requireArguments(), "community_creation_preview_upgraded_from_group_thread_id") : null;
                    String str3 = communityCreationState.A0B;
                    C27343Ct2 c27343Ct2 = cv7.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c27343Ct2.A06;
                    c1ye.A05("messaging.communitymessaging.communitycreation.navigation.CommunityCreationNavigationInterfaceSpec", "navigateToInvite");
                    try {
                        if (C27343Ct2.A00(c27343Ct2)) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.communitycreation.navigation.impl.CommunityCreationNavigationImplementation", "navigateToInvite");
                                try {
                                    CommunityCreationNavigationImplementation communityCreationNavigationImplementation = c27343Ct2.A04;
                                    InterfaceC875145m interfaceC875145m = communityCreationNavigationImplementation.A02;
                                    if (interfaceC875145m.Baj()) {
                                        AbstractC1072652a.A01(view);
                                        interfaceC875145m.Coh(C23339B4j.__redex_internal_original_name);
                                        interfaceC875145m.Coh(C23371B5r.__redex_internal_original_name);
                                        interfaceC875145m.Coh(C23372B5s.__redex_internal_original_name);
                                        interfaceC875145m.Coh(C23369B5p.__redex_internal_original_name);
                                    }
                                    C4CP c4cp = communityCreationNavigationImplementation.A05;
                                    if (c4cp != null) {
                                        c4cp.CfZ(AbstractC26637Ch2.A00.A00(communityCreationNavigationImplementation.A00, communityCreationNavigationImplementation.A01, community, CKX.A0I), EnumC680738j.COMMUNITY_CREATION);
                                    }
                                    String str4 = community.A0T;
                                    if (C1289065j.A02(str4)) {
                                        if (lA0j != null) {
                                            C272118f.A01(82554);
                                            if (C18N.A1X(C1CO.A0A(communityCreationNavigationImplementation.A01), 36324179100849529L)) {
                                                str3 = community.A0V;
                                            }
                                            InterfaceC875145m interfaceC875145m2 = communityCreationNavigationImplementation.A02;
                                            String str5 = community.A0R;
                                            C24750yX.A0C(str5);
                                            String str6 = community.A0U;
                                            C24750yX.A0C(str6);
                                            Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m2, 1);
                                            bundleA0C.putString("community_creation_group_upgrade_message_entry_point", string);
                                            bundleA0C.putString("community_creation_group_upgrade_message_community_creation_image_url", str2);
                                            bundleA0C.putString("community_creation_group_upgrade_message_community_description", str5);
                                            bundleA0C.putString("community_creation_group_upgrade_message_community_id", str6);
                                            bundleA0C.putString("community_creation_group_upgrade_message_invite_link", str3);
                                            bundleA0C.putLong("community_creation_group_upgrade_message_upgraded_from_group_thread_id", lA0j.longValue());
                                            C23351B4x c23351B4x = new C23351B4x();
                                            c23351B4x.setArguments(bundleA0C);
                                            AbstractC22352AkD.A17(c23351B4x, interfaceC875145m2, C23351B4x.__redex_internal_original_name);
                                        } else {
                                            String strA0i = C18P.A0i();
                                            String str7 = community.A0U;
                                            ThreadKey threadKeyA09 = ThreadKey.A09(AbstractC93734aB.A09(str7));
                                            C273418w.A0G(communityCreationNavigationImplementation.A04);
                                            FbUserSession fbUserSession = communityCreationNavigationImplementation.A01;
                                            Context context = communityCreationNavigationImplementation.A00;
                                            Pj8 pj8A01 = D0D.A01(string);
                                            DAA.A01(context, pj8A01, fbUserSession, threadKeyA09, str7, str4, strA0i, "ia_inbox", "community_creation_sheet_guided", "community_create_button", "render_direct_invite_sheet");
                                            C273418w.A0G(communityCreationNavigationImplementation.A04);
                                            DAA.A02(pj8A01, fbUserSession, communityCreationNavigationImplementation.A02, CLR.A06, threadKeyA09, str4, strA0i, null, str2);
                                        }
                                    }
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        return;
                    } finally {
                        c1ye.A00();
                    }
                }
                str = "communityCreationNavigator";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
