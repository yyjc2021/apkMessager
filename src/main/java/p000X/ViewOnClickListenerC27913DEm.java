package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.quicksilver.views.loading.QuicksilverComponentLoadingContent;
import com.facebook.xapp.messaging.publicchats.join.jointointeract.ChannelJoinToInteractBottomSheetFragment;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.DEm */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27913DEm implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1176$t;
    public final Object A00;

    @NeverInline
    public ViewOnClickListenerC27913DEm(Object obj, int i) {
        this.f1176$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        String str;
        ImmutableSet immutableSetA08;
        WeakReference weakReference;
        C9W0 c9w0;
        switch (this.f1176$t) {
            case 0:
                iA05 = C0DX.A05(624693871);
                C23353B4z c23353B4z = (C23353B4z) this.A00;
                int i2 = C23353B4z.A0H;
                C30601EVp c30601EVp = c23353B4z.A04;
                if (c30601EVp != null && (immutableSetA08 = ImmutableSet.A08(c30601EVp.A0N)) != null) {
                    C4GG c4ggA0e = C18N.A0e(immutableSetA08);
                    while (c4ggA0e.hasNext()) {
                        ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
                        C30601EVp c30601EVp2 = c23353B4z.A04;
                        if (c30601EVp2 != null) {
                            c30601EVp2.A1X(threadKey, false);
                        }
                    }
                }
                C23141Axs c23141Axs = c23353B4z.A08;
                if (c23141Axs == null) {
                    str = "viewModel";
                    break;
                } else {
                    C30601EVp c30601EVp3 = c23353B4z.A04;
                    ImmutableSet immutableSetA082 = c30601EVp3 != null ? ImmutableSet.A08(c30601EVp3.A0N) : null;
                    NotesAudienceControlType notesAudienceControlType = c23353B4z.A09;
                    if (notesAudienceControlType != null) {
                        c23141Axs.A00(notesAudienceControlType, immutableSetA082);
                        i = 939206117;
                        C0DX.A0B(i, iA05);
                        return;
                    }
                    str = "selectedOptionTag";
                    break;
                }
                break;
            case 1:
                iA05 = C0DX.A05(859389240);
                C27770D3f c27770D3f = ((B55) this.A00).A0E;
                if (c27770D3f != null && c27770D3f.A0C) {
                    C27770D3f.A00(c27770D3f);
                }
                i = -2141024964;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA05 = C0DX.A05(437315897);
                AbstractC22352AkD.A1V(this.A00, view);
                i = 746231777;
                C0DX.A0B(i, iA05);
                return;
            case 3:
                iA05 = C0DX.A05(-780275937);
                ((C25256BtC) this.A00).A03.invoke();
                i = 113342169;
                C0DX.A0B(i, iA05);
                return;
            case 4:
                iA05 = C0DX.A05(558258348);
                QuicksilverComponentLoadingContent quicksilverComponentLoadingContent = (QuicksilverComponentLoadingContent) this.A00;
                String str2 = quicksilverComponentLoadingContent.A03;
                if (str2 != null) {
                    ((C06I) quicksilverComponentLoadingContent.A0B.get()).A05().A0B(quicksilverComponentLoadingContent.getContext(), AbstractC27654CzP.A00(C0C4.A04(str2)));
                }
                i = 499712584;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-150592499);
                InterfaceC50540OXo interfaceC50540OXo = ((QuicksilverComponentLoadingContent) this.A00).A01;
                if (interfaceC50540OXo != null) {
                    interfaceC50540OXo.CKI();
                }
                i = 1006008734;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA05 = C0DX.A05(778109999);
                AbstractC22352AkD.A1V(this.A00, view);
                i = -595898965;
                C0DX.A0B(i, iA05);
                return;
            case 7:
                iA05 = C0DX.A05(1138949657);
                C09Z c09z = (C09Z) this.A00;
                AbstractC22354AkF.A14(AbstractC071909t.A00(AbstractC93754aD.A1b("action", "continue")), c09z, "result_key");
                c09z.A0z();
                i = -376411304;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(-41937867);
                C09Z c09z2 = (C09Z) this.A00;
                AbstractC22354AkF.A14(AbstractC071909t.A00(AbstractC93754aD.A1b("action", "cancel")), c09z2, "result_key");
                c09z2.A0z();
                i = 753665060;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(703923007);
                ((C24303Bdc) this.A00).A00.onClick(view);
                i = 601604356;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = C0DX.A05(1805177957);
                B3W b3w = (B3W) this.A00;
                InterfaceC875145m interfaceC875145m = b3w.A00;
                str = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (interfaceC875145m.Baj()) {
                        InterfaceC875145m interfaceC875145m2 = b3w.A00;
                        if (interfaceC875145m2 != null) {
                            interfaceC875145m2.Coh("EMPLOYEE_DISCLOSURE_NUX_FRAGMENT_TAG");
                        }
                    }
                    i = 227051467;
                    C0DX.A0B(i, iA05);
                    return;
                }
                break;
            case 11:
                iA05 = C0DX.A05(1827092252);
                ((C24304Bdd) this.A00).A00.onClick(view);
                i = 1952622813;
                C0DX.A0B(i, iA05);
                return;
            case 12:
                iA05 = C0DX.A05(1877059678);
                B3X b3x = (B3X) this.A00;
                InterfaceC875145m interfaceC875145m3 = b3x.A00;
                str = "contentViewManager";
                if (interfaceC875145m3 != null) {
                    if (interfaceC875145m3.Baj()) {
                        InterfaceC875145m interfaceC875145m4 = b3x.A00;
                        if (interfaceC875145m4 != null) {
                            interfaceC875145m4.Coh("META_AI_DISCLOSURE_NUX_FRAGMENT_TAG");
                        }
                    }
                    i = -441422974;
                    C0DX.A0B(i, iA05);
                    return;
                }
                break;
            case 13:
                iA05 = C0DX.A05(155811471);
                ((C24443Bfs) this.A00).A00.onClick(view);
                i = -1429777055;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(1142749117);
                B3h b3h = (B3h) this.A00;
                InterfaceC875145m interfaceC875145m5 = b3h.A01;
                str = "contentViewManager";
                if (interfaceC875145m5 != null) {
                    if (interfaceC875145m5.Baj()) {
                        InterfaceC875145m interfaceC875145m6 = b3h.A01;
                        if (interfaceC875145m6 != null) {
                            interfaceC875145m6.Coh("PUBLIC_TEST_DISCLOSURE_NUX_FRAGMENT_TAG");
                        }
                    }
                    i = -1649303436;
                    C0DX.A0B(i, iA05);
                    return;
                }
                break;
            case 15:
                iA05 = C0DX.A05(542148594);
                ((C24444Bft) this.A00).A02.invoke();
                i = -1145583463;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = C0DX.A05(-376307758);
                AbstractC22352AkD.A1Q(this.A00);
                i = -1308321650;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = C0DX.A05(1811455234);
                ChannelJoinToInteractBottomSheetFragment channelJoinToInteractBottomSheetFragment = (ChannelJoinToInteractBottomSheetFragment) this.A00;
                FbUserSession fbUserSession = channelJoinToInteractBottomSheetFragment.fbUserSession;
                long jA0B = AbstractC22360AkL.A0B(channelJoinToInteractBottomSheetFragment.A01, ChannelJoinToInteractBottomSheetFragment.A02, 0);
                C24750yX.A0G(fbUserSession, 0);
                C22369AkV.A02(CO7.A0L, Long.valueOf(jA0B), 94, 54, C22369AkV.A00());
                channelJoinToInteractBottomSheetFragment.A10();
                i = -1231438593;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-1505645721);
                C207799ta c207799ta = ((C9W0) this.A00).A0C;
                if (c207799ta != null && (weakReference = c207799ta.A00) != null && (c9w0 = (C9W0) weakReference.get()) != null) {
                    c9w0.A0E();
                }
                i = -501044889;
                C0DX.A0B(i, iA05);
                return;
            default:
                iA05 = C0DX.A05(929960982);
                AbstractC22352AkD.A1R(this.A00);
                i = -264118370;
                C0DX.A0B(i, iA05);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
