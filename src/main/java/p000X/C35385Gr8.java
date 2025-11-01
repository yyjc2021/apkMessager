package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.search.perf.events.common.SearchResultClick;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetModel;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.item.aiagent.contextmenu.AiSearchSnippetContextMenuFragment;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.search.messages.bottomsheet.SyncingChatHistoryBottomsheetFragment;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gr8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35385Gr8 implements HRI {
    public final /* synthetic */ C30229EEa A00;

    public C35385Gr8(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    public static void A00(C30229EEa c30229EEa, Object obj) {
        C0M4 c0m4;
        Executor executor;
        EVj eVj = (EVj) obj;
        if (eVj == null || (c0m4 = c30229EEa.A06) == null || (executor = (Executor) c0m4.get()) == null) {
            return;
        }
        executor.execute(new RunnableC35992HAm(eVj));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    @Override // p000X.HRI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Boo(InterfaceC36423HSd interfaceC36423HSd, String str, String str2, int i, int i2, int i3, boolean z) throws Resources.NotFoundException {
        C18O.A1M(str, 0, interfaceC36423HSd);
        ((C2JA) C272118f.A01(68515)).A00();
        C30229EEa c30229EEa = this.A00;
        FN5 fn5A1Y = c30229EEa.A1Y();
        ((C9Xo) C272118f.A01(69236)).A09();
        ImmutableList immutableListA05 = C30229EEa.A05(c30229EEa);
        if (immutableListA05 != null) {
            C5TV c5tv = c30229EEa.A0A;
            if (c5tv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv.A0D(c30229EEa.A1Y(), interfaceC36423HSd, immutableListA05, C30229EEa.A06(c30229EEa), c30229EEa.A0f, str2);
        }
        C5TV c5tv2 = c30229EEa.A0A;
        if (c5tv2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30229EEa.getContext();
        C51b c51b = C51b.A03;
        String str3 = c30229EEa.A0f;
        EEe.A00(fn5A1Y);
        C41321rL c41321rL = c5tv2.A0I;
        FbUserSession fbUserSession = c5tv2.A09;
        c5tv2.A0B(null, null, null, ClientDataSourceIdentifier.A0L, c51b, fn5A1Y, interfaceC36423HSd, EnumC32529FOf.A02, null, null, false, null, null, c41321rL.A02(fbUserSession) == null ? null : c41321rL.A02(fbUserSession).toString(), str3, str2, null, null, null, i3, i2, -1, i, false, false);
        if (c30229EEa.getContext() == null || c30229EEa.A0L == null || c30229EEa.A1Z() == null) {
            Go3 go3 = c30229EEa.A1B;
            String str4 = c30229EEa.A0f;
            go3.CfR((str4 == null || str4.length() == 0) ? EnumC28021Bz.A29 : EnumC28021Bz.A2A, str, null, null, null, null, null, null, null, null, null);
        } else {
            if (c30229EEa.A05 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18N.A1X(C1CO.A08(), 36321052379006119L) && z) {
                HSX hsxA1Z = c30229EEa.A1Z();
                if (hsxA1Z != null) {
                    hsxA1Z.D4g(true, "typeahead");
                }
                if (C30229EEa.A0X(c30229EEa, str)) {
                    C30229EEa.A0Q(c30229EEa, str, false, false, true);
                } else {
                    C64492w3 c64492w3 = c30229EEa.A0L;
                    if (c64492w3 != null) {
                        c64492w3.A0D.A01(c64492w3.A03, str);
                    }
                }
                HSX hsxA1Z2 = c30229EEa.A1Z();
                if (hsxA1Z2 != null) {
                    hsxA1Z2.D4g(false, "");
                }
                C35333GqF c35333GqF = c30229EEa.A0R;
                if (c35333GqF != null) {
                    c35333GqF.A02 = true;
                }
                C30229EEa.A0J(c30229EEa);
            }
        }
        C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
        FbUserSession fbUserSession2 = c30229EEa.A05;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c41321rLA0R.A0E(fbUserSession2)) {
            C34206GCk c34206GCk = c30229EEa.A1E;
            c34206GCk.A02 = true;
            c34206GCk.A01 = true;
        }
    }

    @Override // p000X.HRI
    public void Boq(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, int i, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        C18Q.A0W(str2, str3, str4);
        if (z2) {
            return;
        }
        C30229EEa c30229EEa = this.A00;
        if (c30229EEa.A05 == null) {
            throw AnonymousClass001.A0O();
        }
        if (C18N.A1X(C1CO.A08(), 36321052379268265L) || !z) {
            return;
        }
        C30229EEa.A0L(c30229EEa, C51b.A0N, str3, -1, i);
        c30229EEa.A1B.CfR(EnumC28021Bz.A2H, str, str4, str3, str2, null, str7, str5, str6, list, list2);
    }

    @Override // p000X.HRI
    public void Bor(int i, int i2, String str, String str2, boolean z) {
        C24750yX.A0I(str, str2);
        C30229EEa c30229EEa = this.A00;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0O();
        }
        c5tv.A0J(FLC.A0D, C18N.A0l(str.length()));
        C0X0 parentFragmentManager = c30229EEa.getParentFragmentManager();
        AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment = new AiSearchSnippetContextMenuFragment();
        aiSearchSnippetContextMenuFragment.setArguments(AbstractC071909t.A00(C18N.A17(AbstractC22351AkC.A00(254), str), C18N.A17(AbstractC22351AkC.A00(253), str2), C18N.A17(AbstractC22351AkC.A00(252), Boolean.valueOf(z))));
        aiSearchSnippetContextMenuFragment.A1V(parentFragmentManager, Integer.valueOf(i), "ai_search_snippet_context_menu_tag", i2);
    }

    @Override // p000X.HRI
    public void Bos(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, int i, int i2) {
        C24750yX.A0G(str, 0);
        AbstractC22363AkO.A1U(str2, str3, str4, str5);
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A0L(c30229EEa, C51b.A0O, str4, i, i2);
        c30229EEa.A1B.CfR(EnumC28021Bz.A2I, str, str5, str4, str2, str3, str8, str6, str7, list, list2);
    }

    @Override // p000X.HRI
    public void Bot() {
        HSX hsxA1Z;
        C30229EEa c30229EEa = this.A00;
        if (c30229EEa.A0f == null || (hsxA1Z = c30229EEa.A1Z()) == null) {
            return;
        }
        hsxA1Z.Ckc();
    }

    @Override // p000X.HRI
    public void C79(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) throws NumberFormatException {
        View view;
        C24750yX.A0G(c30246EEu, 0);
        C18P.A1I(interfaceC36423HSd, fn5);
        C30229EEa c30229EEa = this.A00;
        if (c30229EEa.getContext() == null || (view = c30229EEa.mView) == null) {
            return;
        }
        C28061Ce c28061Ce = EEk.A02;
        Context contextRequireContext = c30229EEa.requireContext();
        FbUserSession fbUserSession = c30229EEa.A05;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        User user = (User) c30246EEu.A08(EFD.A00);
        if (user != null) {
            C0X0 parentFragmentManager = c30229EEa.getParentFragmentManager();
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c30229EEa);
            C24750yX.A0G(migColorSchemeA0V, 3);
            DAU dau = (DAU) AbstractC272018e.A05(82533);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            C51b c51b = c30246EEu.A08;
            C51b c51b2 = C51b.A0V;
            String strA00 = c51b == c51b2 ? "pymk_messenger_universal_search" : AbstractC22351AkC.A00(698);
            int i4 = c51b == c51b2 ? 5 : 13;
            C1CQ c1cq = C1CQ.CAN_REQUEST;
            C1CQ c1cq2 = user.A0e;
            if (c1cq == c1cq2) {
                C22833AsR c22833AsR = (C22833AsR) C272118f.A01(82512);
                String str = user.A17;
                c22833AsR.A08(strA00, null, AbstractC93734aB.A09(str));
                D9N.A01(contextRequireContext, fbUserSession, user, i4);
                C1070651d c1070651d = (C1070651d) AbstractC29061Hl.A06(fbUserSession, 99116);
                long j = Long.parseLong(str);
                C1CQ c1cq3 = C1CQ.OUTGOING_REQUEST;
                c1070651d.A06(3, j);
                C48c c48cEdit = fbSharedPreferencesA0W.edit();
                c48cEdit.Ck8(EEk.A02.A06(str), 3);
                c48cEdit.commit();
                if (c30229EEa.A0f != null) {
                    HSX hsxA1Z = c30229EEa.A1Z();
                    if (hsxA1Z != null) {
                        hsxA1Z.Ckc();
                    }
                    Fragment fragment = c30229EEa.mParentFragment;
                    if (fragment != null) {
                        C0X0 childFragmentManager = fragment.getChildFragmentManager();
                        A00(c30229EEa, childFragmentManager != null ? childFragmentManager.A0a("cap_section_fragment_tag") : null);
                    }
                }
                AbstractC22359AkK.A17(contextRequireContext, view, migColorSchemeA0V, ECK.A0f(contextRequireContext), 2132020839);
                ((C26971CmZ) C273418w.A0D(dau.A00)).A00 = c1cq3;
            } else if (C1CQ.OUTGOING_REQUEST == c1cq2) {
                D9N.A00(contextRequireContext, fbUserSession, user, i4);
                if (c30229EEa.A0f != null) {
                    HSX hsxA1Z2 = c30229EEa.A1Z();
                    if (hsxA1Z2 != null) {
                        hsxA1Z2.Ckc();
                    }
                    Fragment fragment2 = c30229EEa.mParentFragment;
                    if (fragment2 != null) {
                        C0X0 childFragmentManager2 = fragment2.getChildFragmentManager();
                        A00(c30229EEa, childFragmentManager2 != null ? childFragmentManager2.A0a("cap_section_fragment_tag") : null);
                    }
                }
                AbstractC22359AkK.A17(contextRequireContext, view, migColorSchemeA0V, ECK.A0f(contextRequireContext), 2132020810);
                C1070651d c1070651d2 = (C1070651d) C1C7.A02(null, fbUserSession, 99116);
                String str2 = user.A17;
                c1070651d2.A06(4, AbstractC93734aB.A09(str2));
                C48c c48cEdit2 = fbSharedPreferencesA0W.edit();
                c48cEdit2.Ck8(EEk.A02.A06(str2), 4);
                c48cEdit2.commit();
                if (c30229EEa.A0f != null) {
                    HSX hsxA1Z3 = c30229EEa.A1Z();
                    if (hsxA1Z3 != null) {
                        hsxA1Z3.Ckc();
                    }
                    Fragment fragment3 = c30229EEa.mParentFragment;
                    if (fragment3 != null) {
                        C0X0 childFragmentManager3 = fragment3.getChildFragmentManager();
                        A00(c30229EEa, childFragmentManager3 != null ? childFragmentManager3.A0a("cap_section_fragment_tag") : null);
                    }
                }
                parentFragmentManager.A1P("request_key_cancel_friend_request_click", new Bundle(0));
                ((C26971CmZ) C273418w.A0D(dau.A00)).A00 = c1cq;
            }
            C30229EEa.A07(c30229EEa.requireContext(), c30229EEa, fn5, interfaceC36423HSd, c30246EEu, c1cq2, ImmutableList.m411of((Object) user), null, C30246EEu.A06(c30246EEu), null, i, i2, i3, 0, false);
        }
    }

    @Override // p000X.HRI
    public void C86() {
        InterfaceC36377HQc interfaceC36377HQc;
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A0J(c30229EEa);
        String str = c30229EEa.A0f;
        if (str != null && (interfaceC36377HQc = c30229EEa.A0F) != null) {
            interfaceC36377HQc.Cfk(str);
        }
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0O();
        }
        c5tv.A0E.get();
    }

    @Override // p000X.HRI
    public void CFE(FN5 fn5) {
        C24750yX.A0G(fn5, 0);
        C30229EEa c30229EEa = this.A00;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Long l = c5tv.A0G.A02;
        ImmutableList immutableListA05 = C30229EEa.A05(c30229EEa);
        EEe.A00(c30229EEa.A1Y());
        if (immutableListA05 != null) {
            C5TV c5tv2 = c30229EEa.A0A;
            if (c5tv2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c5tv2.A0E(null, immutableListA05, C30229EEa.A06(c30229EEa), c30229EEa.A0f);
        }
        C5TV c5tv3 = c30229EEa.A0A;
        if (c5tv3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c5tv3.A08(-1);
        C273418w.A0G(c30229EEa.A10);
        if (c30229EEa.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC33332Fnn.A00(c30229EEa.requireContext(), null, null, c30229EEa.A0f, "universal_search", null, String.valueOf(l));
    }

    @Override // p000X.HRI
    public void CSB(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, Integer num, Integer num2, String str) {
        InterfaceC36377HQc interfaceC36377HQc;
        String str2;
        FN5 fn52;
        C24750yX.A0G(num, 0);
        C18Q.A0W(interfaceC36423HSd, fn5, str);
        C30229EEa c30229EEa = this.A00;
        c30229EEa.A0e = num2;
        AbstractC33278Fms abstractC33278Fms = AbstractC33278Fms.$redex_init_class;
        switch (num.intValue()) {
            case 0:
                C5TV c5tv = c30229EEa.A0A;
                if (c5tv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int iIntValue = num2.intValue();
                EEe.A00(fn5);
                c5tv.A08(iIntValue);
                C30229EEa.A0F(null, c30229EEa, C0RG.A00, C0RG.A0C);
                C273418w.A0G(c30229EEa.A10);
                Context contextRequireContext = c30229EEa.requireContext();
                String str3 = c30229EEa.A0f;
                C5TV c5tv2 = c30229EEa.A0A;
                if (c5tv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strValueOf = String.valueOf(c5tv2.A0G.A02);
                AbstractC93754aD.A13(contextRequireContext);
                AbstractC33332Fnn.A00(contextRequireContext, null, null, str3, "integrated_message_search_server", "see_all", strValueOf);
                return;
            case 1:
                ImmutableList immutableListA05 = C30229EEa.A05(c30229EEa);
                if (immutableListA05 != null) {
                    C5TV c5tv3 = c30229EEa.A0A;
                    if (c5tv3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv3.A0E(c30229EEa.A1Y(), immutableListA05, C30229EEa.A06(c30229EEa), c30229EEa.A0f);
                }
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str4 = c30229EEa.A0f;
                str2 = str4 != null ? str4 : "";
                fn52 = FN5.A0A;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 2:
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str5 = c30229EEa.A0f;
                str2 = str5 != null ? str5 : "";
                fn52 = FN5.A06;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 3:
                ImmutableList immutableListA052 = C30229EEa.A05(c30229EEa);
                if (immutableListA052 != null) {
                    C5TV c5tv4 = c30229EEa.A0A;
                    if (c5tv4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv4.A0E(c30229EEa.A1Y(), immutableListA052, C30229EEa.A06(c30229EEa), c30229EEa.A0f);
                }
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str6 = c30229EEa.A0f;
                str2 = str6 != null ? str6 : "";
                fn52 = FN5.A0T;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 4:
                InterfaceC36377HQc interfaceC36377HQc2 = c30229EEa.A0F;
                if (interfaceC36377HQc2 != null) {
                    String str7 = c30229EEa.A0f;
                    interfaceC36377HQc2.Cg0(FN5.A03, AbstractC22354AkF.A0r(), str7 != null ? str7 : "", str);
                    return;
                }
                return;
            case 5:
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str8 = c30229EEa.A0f;
                str2 = str8 != null ? str8 : "";
                fn52 = FN5.A0b;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 6:
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str9 = c30229EEa.A0f;
                str2 = str9 != null ? str9 : "";
                fn52 = FN5.A0N;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            case 7:
                ImmutableList immutableListA053 = C30229EEa.A05(c30229EEa);
                if (immutableListA053 != null) {
                    C5TV c5tv5 = c30229EEa.A0A;
                    if (c5tv5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv5.A0E(c30229EEa.A1Y(), immutableListA053, C30229EEa.A06(c30229EEa), c30229EEa.A0f);
                }
                interfaceC36377HQc = c30229EEa.A0F;
                if (interfaceC36377HQc == null) {
                    return;
                }
                String str10 = c30229EEa.A0f;
                str2 = str10 != null ? str10 : "";
                fn52 = FN5.A0V;
                if (num2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                break;
            default:
                return;
        }
        interfaceC36377HQc.Cg0(fn52, num2, str2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    @Override // p000X.HRI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CSJ(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        C5TV c5tv;
        C31755Es2 c31755Es2;
        EnumC28021Bz enumC28021Bz;
        Integer num;
        Uri uri;
        Executor executorA14;
        Long l;
        C31757Es4 c31757Es4;
        String str;
        C31757Es4 c31757Es42;
        Long l2;
        String str2;
        ImmutableList immutableList;
        C5TV c5tv2;
        int iIntValue = i4;
        boolean zA1a = AbstractC22361AkM.A1a(c30246EEu, interfaceC36423HSd, fn5);
        C30229EEa c30229EEa = this.A00;
        if (c30229EEa.A05 != null) {
            C30229EEa.A02(c30229EEa);
            if (c30229EEa.A05 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18N.A1X(C1CO.A03(), 72341976707506244L)) {
                C30233EEf c30233EEf = c30229EEa.A08;
                if (c30233EEf != null) {
                    C273418w.A0C(c30233EEf.A02).markerAnnotate(C30233EEf.A00(c30233EEf), c30233EEf.A09, "cancel_reason", "result_click");
                    C30233EEf.A03(c30233EEf, (short) 615);
                }
                C30229EEa.A02(c30229EEa);
                if (c30229EEa.A05 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (C18N.A1X(C1CO.A03(), 72341976708227148L) && (immutableList = c30229EEa.A0c) != null) {
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if ((next instanceof C31768EsK) && (c5tv2 = c30229EEa.A0A) != null) {
                            c5tv2.A0M(next, i5);
                        }
                    }
                }
            }
        }
        Context contextRequireContext = c30229EEa.requireContext();
        ThreadSummary threadSummary = (ThreadSummary) c30246EEu.A08(C30248EEx.A00);
        if (threadSummary == null || !C2TH.A04(threadSummary)) {
            z = false;
        } else {
            z = true;
            if (threadSummary.A2W) {
            }
        }
        if (interfaceC36423HSd != EL0.A0g && !z) {
            C30229EEa.A0M(c30229EEa, interfaceC36423HSd, c30246EEu);
        }
        User user = c30246EEu.A0C;
        if (user != null) {
            int i6 = 0;
            String str3 = null;
            if (c30229EEa.A0Q != null) {
                long jA0B = AbstractC22358AkJ.A0B(user);
                C30461EOj c30461EOj = c30229EEa.A0Q;
                if (c30461EOj != null && (l2 = c30461EOj.A02) != null && l2.longValue() == jA0B) {
                    C31757Es4 c31757Es43 = (C31757Es4) c30461EOj.A05.getValue();
                    if (c31757Es43 != null && (str2 = c31757Es43.A08) != null && !AbstractC18130li.A0Q(str2)) {
                        C31757Es4 c31757Es44 = (C31757Es4) c30461EOj.A05.getValue();
                        FO0 fo0A01 = EEY.A01(c31757Es44 != null ? c31757Es44.A03 : null);
                        if (fo0A01 != null) {
                            i6 = (int) fo0A01.mValue;
                        }
                    }
                }
                C30461EOj c30461EOj2 = c30229EEa.A0Q;
                if (c30461EOj2 != null && (l = c30461EOj2.A02) != null && l.longValue() == jA0B && (c31757Es4 = (C31757Es4) c30461EOj2.A05.getValue()) != null && (str = c31757Es4.A08) != null && !AbstractC18130li.A0Q(str) && (c31757Es42 = (C31757Es4) c30461EOj2.A05.getValue()) != null) {
                    str3 = c31757Es42.A07;
                }
            }
            c31755Es2 = new C31755Es2(contextRequireContext, null, null, fn5, interfaceC36423HSd, c30246EEu, AbstractC93734aB.A0y(user), str3, i, i2, i3, iIntValue, i5, i6, zA1a);
        } else {
            ThreadSummary threadSummary2 = c30246EEu.A04;
            if (threadSummary2 != null) {
                ThreadKey threadKey = threadSummary2.A0i;
                boolean zA0a = ThreadKey.A0a(threadKey);
                if (zA0a && threadKey != null && !threadSummary2.A2W && c30229EEa.mFragmentManager != null && interfaceC36423HSd != EL0.A0j) {
                    AbstractC272018e.A05(163934);
                    C0X0 c0x0 = c30229EEa.mFragmentManager;
                    if (c0x0 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C32734FaJ c32734FaJ = new C32734FaJ();
                    c32734FaJ.A00 = contextRequireContext;
                    c32734FaJ.A03 = threadSummary2;
                    c32734FaJ.A01 = c0x0;
                    C273418w c273418wA01 = C273318u.A01(contextRequireContext, 82747);
                    c32734FaJ.A02 = c273418wA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    CtW ctW = new CtW(contextRequireContext, threadSummary2, c30229EEa, fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, i5);
                    FbUserSession fbUserSession = c30229EEa.A05;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c32734FaJ.A04 = ctW;
                    D3K d3k = (D3K) C273418w.A0D(c273418wA01);
                    Context context = c32734FaJ.A00;
                    ThreadSummary threadSummary3 = c32734FaJ.A03;
                    C0X0 c0x02 = c32734FaJ.A01;
                    List listA0B = c0x02.A0U.A0B();
                    C24750yX.A0C(listA0B);
                    Fragment fragment = (Fragment) AbstractC12100Xa.A0X(listA0B);
                    D3K.A00(context, c0x02, fragment != null ? fragment.getViewLifecycleOwner() : null, Pj8.A0u, fbUserSession, d3k, CL6.A03, null, threadSummary3, C0RG.A0C, AbstractC22351AkC.A00(631), new C22592AoB(c32734FaJ, 21));
                    String strA06 = C30246EEu.A06(c30246EEu);
                    Long lA1A = ECF.A1A(threadSummary2);
                    C1072752b c1072752b = c30229EEa.A0C;
                    if (c1072752b == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C30229EEa.A07(contextRequireContext, c30229EEa, fn5, interfaceC36423HSd, c30246EEu, null, C1072752b.A01(c1072752b, threadSummary2, zA1a), lA1A, strA06, null, i2, i3, iIntValue, 0, false);
                    return;
                }
                if (C2TH.A04(threadSummary2) && !threadSummary2.A2W && (uri = threadSummary2.A0R) != null) {
                    C30229EEa.A07(contextRequireContext, c30229EEa, fn5, interfaceC36423HSd, c30246EEu, null, null, null, C30246EEu.A06(c30246EEu), null, i2, i3, iIntValue, 0, false);
                    ((C179708cY) C273418w.A0D(c30229EEa.A0x)).A0A("search");
                    Context contextRequireContext2 = c30229EEa.requireContext();
                    C0X0 c0x03 = c30229EEa.mFragmentManager;
                    C24750yX.A0C(c0x03);
                    C271918d c271918dA00 = C271918d.A00(98604);
                    long jNow = ECI.A0G().now();
                    Intent intentA03 = AbstractC76803hP.A03();
                    intentA03.setData(uri);
                    C0M4 c0m4 = c30229EEa.A06;
                    if (c0m4 == null || (executorA14 = C18N.A14(c0m4)) == null) {
                        return;
                    }
                    G9R g9r = (G9R) c271918dA00.get();
                    FbUserSession fbUserSession2 = c30229EEa.A05;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    g9r.A00(intentA03, fbUserSession2, new C35138GlD(contextRequireContext2, c0x03, threadSummary2, c30229EEa, fn5, interfaceC36423HSd, c30246EEu, i, i2, i3, iIntValue, i5, jNow), executorA14);
                    return;
                }
                if (threadSummary2.A0c == EnumC28011By.A0F) {
                    String strA062 = C30246EEu.A06(c30246EEu);
                    long j = threadSummary2.A06;
                    C30229EEa.A07(contextRequireContext, c30229EEa, fn5, interfaceC36423HSd, c30246EEu, null, null, Long.valueOf(j), strA062, null, i2, i3, iIntValue, 0, false);
                    C30229EEa.A0J(c30229EEa);
                    Context contextRequireContext3 = c30229EEa.requireContext();
                    AbstractC272018e.A05(163933);
                    FbUserSession fbUserSession3 = c30229EEa.A05;
                    if (fbUserSession3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    DAS dasA00 = D0A.A00(contextRequireContext3, c30229EEa.mFragmentManager, Pj8.A0u, fbUserSession3, new C35042GjZ(c30229EEa, c30246EEu), CommunityMessagingJoinFlowEntrypoint.A0K, null, new C22538AnI(20, contextRequireContext3, c30229EEa));
                    FbUserSession fbUserSession4 = c30229EEa.A05;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    dasA00.A05(fbUserSession4, C18O.A0g(threadKey), String.valueOf(j));
                    return;
                }
                if (zA0a) {
                    C30229EEa.A0M(c30229EEa, interfaceC36423HSd, c30246EEu);
                }
                if (C2TH.A04(threadSummary2) && (num = threadSummary2.A1T) != null && num == Integer.valueOf(C2TG.A05.takedownState)) {
                    ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = new ChannelTakedownBottomSheetModel(threadSummary2, null, null, false);
                    C27412Cub c27412Cub = ChannelTakedownBottomSheetDialogFragment.A03;
                    C0X0 c0x04 = c30229EEa.mFragmentManager;
                    C24750yX.A0C(c0x04);
                    c27412Cub.A00(c0x04, channelTakedownBottomSheetModel);
                    return;
                }
                if (C2TH.A07(threadSummary2)) {
                    C0Js c0JsA0G = ECI.A0G();
                    C141006ie c141006ie = new C141006ie();
                    C24750yX.A0C(threadKey);
                    c141006ie.A08 = threadKey;
                    c141006ie.A02(EnumC28021Bz.A25);
                    ECI.A1G(null, c141006ie, 152, zA1a);
                    c141006ie.A0D = FKV.A02;
                    ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
                    long jNow2 = c0JsA0G.now();
                    FbUserSession fbUserSession5 = c30229EEa.A05;
                    if (fbUserSession5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C25W.A00(fbUserSession5, contextRequireContext);
                    ThreadKey threadKey2 = threadViewParams.A08;
                    ECJ.A19(threadKey2, threadViewParams, C18O.A03(threadKey2), jNow2);
                }
                if (c30246EEu.A08 == C51b.A0a) {
                    C30229EEa.A0M(c30229EEa, interfaceC36423HSd, c30246EEu);
                    enumC28021Bz = fn5 == FN5.A0a ? EnumC28021Bz.A2E : EnumC28021Bz.A2F;
                } else {
                    enumC28021Bz = EnumC28021Bz.A25;
                }
                C1072752b c1072752b2 = c30229EEa.A0C;
                if (c1072752b2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableList immutableListA01 = C1072752b.A01(c1072752b2, threadSummary2, zA1a);
                C24750yX.A0C(immutableListA01);
                C30229EEa.A0G(new C31755Es2(contextRequireContext, null, threadSummary2, fn5, interfaceC36423HSd, c30246EEu, immutableListA01, null, i, i2, i3, iIntValue, i5, 0, zA1a), c30229EEa, enumC28021Bz);
                return;
            }
            if (c30246EEu.A02 == null) {
                MessageSearchThreadModel messageSearchThreadModel = c30246EEu.A0A;
                if (messageSearchThreadModel != null) {
                    String strA063 = C30246EEu.A06(c30246EEu);
                    ThreadSummary threadSummary4 = messageSearchThreadModel.A02;
                    if (threadSummary4 != null) {
                        ImmutableList immutableListA05 = C30229EEa.A05(c30229EEa);
                        if (immutableListA05 != null) {
                            C5TV c5tv3 = c30229EEa.A0A;
                            if (c5tv3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c5tv3.A0D(fn5, interfaceC36423HSd, immutableListA05, C30229EEa.A06(c30229EEa), c30229EEa.A0f, strA063);
                        }
                        EEe.A00(c30229EEa.A1Y());
                        C5TV c5tv4 = c30229EEa.A0A;
                        if (c5tv4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
                        RankingLoggingItem rankingLoggingItem = c30246EEu.A03;
                        String str4 = c30229EEa.A0f;
                        C51b c51b = messageSearchThreadModel.A03;
                        C1072752b c1072752b3 = c30229EEa.A0C;
                        if (c1072752b3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        boolean zA04 = c1072752b3.A04(threadSummary4);
                        ImmutableList immutableList2 = threadSummary4.A1B;
                        C24750yX.A0C(immutableList2);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableList2);
                        while (c4ggA0e.hasNext()) {
                            String strA11 = ECI.A11(c4ggA0e);
                            if (strA11 != null) {
                                builder.add((Object) strA11);
                            }
                        }
                        c5tv4.A0A(EEZ.A08, rankingLoggingItem, dataSourceIdentifier, c51b, fn5, interfaceC36423HSd, C1C4.A01(builder), str4, strA063, i2, i3, iIntValue, zA04);
                        C30229EEa.A0F(threadSummary4, c30229EEa, C0RG.A01, C0RG.A0N);
                        C6VF c6vf = c30229EEa.A09;
                        if (c6vf != null) {
                            c6vf.A05(threadSummary4);
                        }
                        C273418w.A0G(c30229EEa.A10);
                        Context contextRequireContext4 = c30229EEa.requireContext();
                        String str5 = c30229EEa.A0f;
                        C5TV c5tv5 = c30229EEa.A0A;
                        if (c5tv5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strValueOf = String.valueOf(c5tv5.A0G.A02);
                        AbstractC93754aD.A13(contextRequireContext4);
                        AbstractC33330Fnl.A00(contextRequireContext4, threadSummary4, str5, "integrated_message_search_server", "message_multiple", strValueOf);
                        C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
                        FbUserSession fbUserSession6 = c30229EEa.A05;
                        if (fbUserSession6 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!c41321rLA0R.A0C(fbUserSession6) || (c5tv = c30229EEa.A0A) == null) {
                            return;
                        }
                        c5tv.A07();
                        return;
                    }
                    return;
                }
                MessageSearchMessageModel messageSearchMessageModel = c30246EEu.A09;
                if (messageSearchMessageModel == null) {
                    if (c30246EEu.A00 == null) {
                        C32998Fgy c32998Fgy = c30246EEu.A0B;
                        if (c32998Fgy == null) {
                            if (c30246EEu.A05 == null && c30246EEu.A06 == null) {
                                throw ECG.A0l();
                            }
                            return;
                        }
                        C5TV c5tv6 = c30229EEa.A0A;
                        if (c5tv6 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strValueOf2 = String.valueOf(C18P.A06(c32998Fgy.A01));
                        Long lA0Z = C18O.A0Z();
                        C51b c51b2 = C51b.A0X;
                        DataSourceIdentifier dataSourceIdentifier2 = c30246EEu.A07;
                        Integer num2 = c30229EEa.A0e;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                        String str6 = c30229EEa.A0f;
                        EEe.A00(fn5);
                        RankingLoggingItem rankingLoggingItem2 = c30246EEu.A03;
                        C30229EEa.A0O(c30229EEa, c30246EEu);
                        c5tv6.A0B(rankingLoggingItem2, null, threadSummary, dataSourceIdentifier2, c51b2, fn5, interfaceC36423HSd, AbstractC33294FnA.A00(fn5), null, null, false, null, lA0Z, strValueOf2, str6, null, null, null, c30229EEa.A1b(), i2, i3, iIntValue, 0, false, false);
                        C5TV c5tv7 = c30229EEa.A0A;
                        if (c5tv7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C51b c51b3 = c30246EEu.A08;
                        if (c5tv7.A0R() && c51b3.ordinal() == 37) {
                            C5UK c5ukA01 = C5TV.A01(c5tv7);
                            C5UK.A08(C4SM.DWELL, c5ukA01, c5ukA01.A08, null, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                String strA064 = C30246EEu.A06(c30246EEu);
                ImmutableList immutableListA052 = C30229EEa.A05(c30229EEa);
                if (immutableListA052 != null) {
                    C5TV c5tv8 = c30229EEa.A0A;
                    if (c5tv8 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv8.A0D(null, interfaceC36423HSd, immutableListA052, C30229EEa.A06(c30229EEa), c30229EEa.A0f, strA064);
                }
                EEe.A00(c30229EEa.A1Y());
                ThreadSummary threadSummary5 = messageSearchMessageModel.A01;
                if (threadSummary5 != null) {
                    C5TV c5tv9 = c30229EEa.A0A;
                    if (c5tv9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    DataSourceIdentifier dataSourceIdentifier3 = c30246EEu.A07;
                    RankingLoggingItem rankingLoggingItem3 = c30246EEu.A03;
                    String str7 = c30229EEa.A0f;
                    C51b c51b4 = messageSearchMessageModel.A02;
                    String str8 = messageSearchMessageModel.A09;
                    C1072752b c1072752b4 = c30229EEa.A0C;
                    if (c1072752b4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean zA042 = c1072752b4.A04(threadSummary5);
                    ImmutableList immutableList3 = threadSummary5.A1B;
                    C24750yX.A0C(immutableList3);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG c4ggA0e2 = C18N.A0e(immutableList3);
                    while (c4ggA0e2.hasNext()) {
                        String strA112 = ECI.A11(c4ggA0e2);
                        if (strA112 != null) {
                            builder2.add((Object) strA112);
                        }
                    }
                    ImmutableList immutableListA012 = C1C4.A01(builder2);
                    if (c5tv9.A0G.A02 != null) {
                        c5tv9.A0A(EEZ.A08, rankingLoggingItem3, dataSourceIdentifier3, c51b4, fn5, interfaceC36423HSd, immutableListA012, str7, strA064, i2, i3, iIntValue, zA042);
                    }
                    C5TV c5tv10 = c30229EEa.A0A;
                    if (c5tv10 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c5tv10.A07();
                    Integer num3 = C0RG.A0C;
                    C30229EEa.A0F(threadSummary5, c30229EEa, num3, C0RG.A0N);
                    C6VF c6vf2 = c30229EEa.A09;
                    if (c6vf2 != null) {
                        c6vf2.A04(new C31752Erz(threadSummary5, num3, null, null, null, null, c30229EEa.A0f));
                    }
                    C6VF c6vf3 = c30229EEa.A09;
                    if (c6vf3 != null) {
                        c6vf3.A05(threadSummary5);
                    }
                    C273418w.A0G(c30229EEa.A11);
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary5);
                    C144996pk.A00(new SearchResultClick(threadKeyA0b, messageSearchMessageModel.A04, Boolean.valueOf(threadSummary5.A2L), num3, C0RG.A00, str8, ((C126125wc) C273418w.A0D(c30229EEa.A13)).A00.A0R()));
                    if (c30229EEa.A0H == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ImmutableList immutableListA0c = C18N.A0c();
                    ImmutableList immutableListM410of = messageSearchMessageModel.A03;
                    if (immutableListM410of == null) {
                        immutableListM410of = ImmutableList.m410of();
                    } else if (!immutableListM410of.isEmpty()) {
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        C4GG c4ggA0e3 = C18N.A0e(immutableListM410of);
                        while (c4ggA0e3.hasNext()) {
                            ECJ.A1C(builder3, c4ggA0e3);
                        }
                        immutableListA0c = builder3.build();
                    }
                    long jA09 = AbstractC93754aD.A09(messageSearchMessageModel.A05);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    HashSet hashSetA0m = ECJ.A0m(immutableListA0c, "highlightRanges", hashSetA0x, hashSetA0x);
                    String str9 = c30229EEa.A0f;
                    if (str9 == null) {
                        str9 = "";
                    }
                    String strA00 = AbstractC93724aA.A00(1322);
                    C2N6.A07(immutableListM410of, strA00);
                    MessageDeepLinkInfo messageDeepLinkInfo = new MessageDeepLinkInfo(immutableListA0c, immutableListM410of, str8, str9, AbstractC22362AkN.A13(strA00, hashSetA0m), jA09, -1L, false);
                    G8T g8t = c30229EEa.A0H;
                    if (g8t == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    g8t.A00(threadKeyA0b, threadSummary5, messageDeepLinkInfo, EnumC28021Bz.A1V);
                    return;
                }
                return;
            }
            c31755Es2 = new C31755Es2(contextRequireContext, null, null, fn5, interfaceC36423HSd, c30246EEu, C18N.A0c(), null, i, i2, i3, iIntValue, i5, 0, zA1a);
        }
        C30229EEa.A0G(c31755Es2, c30229EEa, EnumC28021Bz.A25);
    }

    @Override // p000X.HRI
    public void CSK(View view, FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3) {
        C24750yX.A0G(c30246EEu, 0);
        C18Q.A0W(view, interfaceC36423HSd, fn5);
        C30229EEa c30229EEa = this.A00;
        User user = c30246EEu.A0C;
        if (user == null) {
            if (c30246EEu.A04 == null && c30246EEu.A02 == null && c30246EEu.A0A == null && c30246EEu.A09 == null && c30246EEu.A00 == null && c30246EEu.A0B == null && c30246EEu.A05 == null && c30246EEu.A06 == null) {
                throw ECG.A0l();
            }
            return;
        }
        GBI gbi = new GBI(c30229EEa, fn5, interfaceC36423HSd, c30246EEu, user, i, i2, i3);
        if (c30229EEa.getContext() != null) {
            C33884FxZ c33884FxZ = (C33884FxZ) C273418w.A0D(c30229EEa.A12);
            C0X0 parentFragmentManager = c30229EEa.getParentFragmentManager();
            Context context = c30229EEa.getContext();
            EnumC32441FKi enumC32441FKi = c30229EEa.A0M;
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            if (context != null) {
                C273418w.A0G(c33884FxZ.A00);
                C34662GdG.A00(view, C2w4.NONE, fbUserSession, C34244GEn.A00(context, parentFragmentManager, null), null, null, gbi, enumC32441FKi, AbstractC93754aD.A0Y(context), null, user, interfaceC36423HSd == EL0.A0f ? "universal_search_people_you_may_know_long_click" : user.A0A() ? "universal_search_contact_long_click" : "universal_search_noncontact_long_click", null, -1);
            }
        }
    }

    @Override // p000X.HRI
    public void CSb() throws Resources.NotFoundException {
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A0P(c30229EEa, c30229EEa.A0f, false);
        C30229EEa.A0N(c30229EEa, EnumC32441FKi.A04, false);
        C30229EEa.A0J(c30229EEa);
    }

    @Override // p000X.HRI
    public void CXG(FN5 fn5, InterfaceC36423HSd interfaceC36423HSd, C30246EEu c30246EEu, int i, int i2, int i3, long j) {
        boolean zA1a = AbstractC22361AkM.A1a(c30246EEu, interfaceC36423HSd, fn5);
        Object objA08 = c30246EEu.A08(EFD.A00);
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A07(c30229EEa.requireContext(), c30229EEa, fn5, interfaceC36423HSd, c30246EEu, null, objA08 != null ? ImmutableList.m411of(objA08) : null, null, C30246EEu.A06(c30246EEu), null, i, i2, i3, 0, zA1a);
        C145666r4 c145666r4 = c30229EEa.A0E;
        if (c145666r4 != null) {
            FbUserSession fbUserSession = c30229EEa.A05;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession, fn5 == FN5.A0Q ? EnumC143056mU.A0W : EnumC143056mU.A0V);
            c34365GKbA02.A0K = ImmutableList.m411of((Object) String.valueOf(j));
            c34365GKbA02.A09 = c30229EEa.A1A;
            c34365GKbA02.A02(c30229EEa.getChildFragmentManager());
        }
    }

    @Override // p000X.HRI
    public void D3n(String str) {
    }

    @Override // p000X.HRI
    public void DAd() {
        new SyncingChatHistoryBottomsheetFragment().A0x(this.A00.getParentFragmentManager(), "SyncingChatHistoryBottomsheetFragment");
    }
}
