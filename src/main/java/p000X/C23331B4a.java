package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4a */
/* loaded from: classes6.dex */
public final class C23331B4a extends C62082rd {
    public static final String __redex_internal_original_name = "NotesFullScreenSelfConsumptionFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C30296EHb A02;
    public Note A03;
    public C81433qH A04;
    public BS3 A05;
    public User A06;
    public String A07;
    public LithoView A0B;
    public C122775qE A0C;
    public boolean A0D;
    public boolean A0A = true;
    public boolean A09 = true;
    public final C0K4 A0H = C29685Dwe.A00(C0RG.A0C, this, 39);
    public final C273418w A0F = AbstractC22354AkF.A0P();
    public List A08 = C17700kr.A00;
    public final DUM A0G = new DUM(this);
    public final C34631eO A0E = new C34631eO(500);
    public final C22617Aoc A0I = new C22617Aoc(this, 2);

    public static final void A01(C23331B4a c23331B4a) {
        InterfaceC875145m interfaceC875145m = c23331B4a.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = c23331B4a.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23331B4a c23331B4a) {
        String str;
        C1GB c1gbA0P;
        LithoView lithoView = c23331B4a.A0B;
        if (lithoView != null) {
            C24750yX.A0C(lithoView.A0A);
            User user = c23331B4a.A06;
            if (user != null) {
                Note note = c23331B4a.A03;
                if (note == null) {
                    str = "note";
                } else {
                    MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23331B4a);
                    FbUserSession fbUserSessionA0L = C18P.A0L(c23331B4a);
                    List list = c23331B4a.A08;
                    String str2 = c23331B4a.A07;
                    boolean z = c23331B4a.A0A;
                    DUM dum = c23331B4a.A0G;
                    BS3 bs3 = c23331B4a.A05;
                    if (bs3 == null) {
                        str = "consumptionViewDataModel";
                    } else {
                        C18P.A1I(fbUserSessionA0L, migColorSchemeA0V);
                        AbstractC165617oR.A1U(list, 5, dum);
                        C24775BlE c24775BlE = new C24775BlE();
                        c24775BlE.A00 = fbUserSessionA0L;
                        c24775BlE.A01 = migColorSchemeA0V;
                        c24775BlE.A05 = user;
                        c24775BlE.A02 = note;
                        c24775BlE.A07 = list;
                        c24775BlE.A06 = str2;
                        c24775BlE.A08 = z;
                        c24775BlE.A04 = dum;
                        c24775BlE.A03 = bs3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c1gbA0P = c24775BlE;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            c1gbA0P = AbstractC22352AkD.A0P();
            lithoView.A11(c1gbA0P);
        }
    }

    public static final void A03(C23331B4a c23331B4a, User user) {
        C34156G9t c34156G9t = (C34156G9t) AbstractC272018e.A05(99174);
        Context contextRequireContext = c23331B4a.requireContext();
        FbUserSession fbUserSession = c23331B4a.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c34156G9t.A00(contextRequireContext, fbUserSession, user, "note_full_screen_self_consumption_fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x008d  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        Bundle bundleRequireArguments = requireArguments();
        Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(User.class.getDeclaredField("CREATOR"));
        if (creatorA0F == null) {
            throw AbstractC22361AkM.A0i(User.class);
        }
        this.A06 = (User) AbstractC22358AkJ.A0I(bundleRequireArguments, creatorA0F, User.class, "user");
        Bundle bundleRequireArguments2 = requireArguments();
        Object objA0r = AbstractC22355AkG.A0r(Note.class);
        if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
            throw AbstractC22361AkM.A0i(Note.class);
        }
        Note note = (Note) AbstractC22358AkJ.A0I(bundleRequireArguments2, creator, Note.class, "note");
        if (note == null) {
            throw AnonymousClass001.A0P("Note required");
        }
        this.A03 = note;
        this.A07 = requireArguments().getString(C18M.A00(957));
        this.A0D = requireArguments().getBoolean("has_active_story");
        Serializable serializable = requireArguments().getSerializable("notification_type");
        EnumC56827SXp enumC56827SXp = serializable instanceof EnumC56827SXp ? (EnumC56827SXp) serializable : null;
        this.A00 = C18P.A0L(this);
        if (enumC56827SXp != null) {
            C273418w.A0G(this.A0F);
            if (this.A00 != null) {
                boolean z = C18N.A1X(C1CO.A03(), 72340576555243044L) ? false : true;
                this.A0A = z;
                this.A02 = new C30296EHb(requireContext(), this.A0I, false, true);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    this.A04 = (C81433qH) C1C7.A02(null, fbUserSession, 83211);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        C81343q8 c81343q8 = (C81343q8) C1C7.A02(null, fbUserSession2, 82481);
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 != null) {
                            this.A0C = (C122775qE) C1C7.A02(null, fbUserSession3, 83140);
                            Context contextRequireContext = requireContext();
                            EnumC131656Hr enumC131656Hr = enumC56827SXp != null ? EnumC131656Hr.A0Y : EnumC131656Hr.A0D;
                            User user = this.A06;
                            if (user == null) {
                                throw AnonymousClass001.A0P("User required");
                            }
                            EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(__redex_internal_original_name);
                            boolean z2 = this.A0D;
                            Note note2 = this.A03;
                            if (note2 != null) {
                                this.A05 = new BS3(contextRequireContext, enumC131656Hr, enumC56827SXp, c81343q8.A00(note2), null, navigationTriggerA03, user, enumC51172Oe, 0, false, z2);
                                getParentFragmentManager().A1M(new DG6(this, 18), this, "SelfConsumptionActionSheetFragment");
                                Note note3 = this.A03;
                                if (note3 != null) {
                                    if (!note3.A0R) {
                                        AbstractC42681u7.A02(null, null, new C22550AnU(this, String.valueOf(note3.A05), null, 43), AbstractC22355AkG.A0E(this), 3);
                                        return;
                                    }
                                    return;
                                }
                            }
                            C24750yX.A0O("note");
                        }
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-221730459);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A0B = lithoViewA0Q;
        C0DX.A08(2075865232, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(481032714);
        super.onDestroyView();
        this.A0B = null;
        if (this.A09) {
            C81433qH c81433qH = this.A04;
            if (c81433qH == null) {
                C24750yX.A0O("notesLogger");
                throw C0RU.createAndThrow();
            }
            c81433qH.A08();
        } else {
            this.A09 = true;
        }
        C0DX.A08(1756889638, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i;
        int iA02 = C0DX.A02(-637005410);
        super.onPause();
        Note note = this.A03;
        if (note == null) {
            C24750yX.A0O("note");
            throw C0RU.createAndThrow();
        }
        String strValueOf = String.valueOf(note.A09);
        if (strValueOf == null) {
            i = 713966134;
        } else {
            NotesMusicGrootComponent$Companion.A00(PlayerOrigin.A0Q, strValueOf);
            i = 243402754;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        C122775qE c122775qE = this.A0C;
        if (c122775qE == null) {
            C24750yX.A0O("notesTrayReactionManager");
            throw C0RU.createAndThrow();
        }
        synchronized (c122775qE.A06) {
            List list = c122775qE.A07;
            if (!list.isEmpty()) {
                C126815yE c126815yE = (C126815yE) C273418w.A0D(c122775qE.A04);
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Object next = it.next();
                if (it.hasNext()) {
                    int i = ((Reaction) next).A00;
                    do {
                        Object next2 = it.next();
                        int i2 = ((Reaction) next2).A00;
                        if (i < i2) {
                            next = next2;
                            i = i2;
                        }
                    } while (it.hasNext());
                }
                int i3 = ((Reaction) next).A00;
                C28061Ce c28061Ce = C126815yE.A05;
                C48c c48cEdit = C273418w.A0B(c126815yE.A01).edit();
                c48cEdit.Ck8(C126815yE.A07, i3);
                c48cEdit.commit();
            }
            list.clear();
        }
        A02(this);
    }
}
