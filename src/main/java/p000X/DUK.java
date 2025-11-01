package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.presence.note.p096ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptResponseConsumptionActionSheetFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DUK implements EB2 {

    /* renamed from: $t */
    public final int f1362$t;
    public final Object A00;

    public DUK(Object obj, int i) {
        this.f1362$t = i;
        this.A00 = obj;
    }

    @Override // p000X.EB2
    public void ASl() {
        switch (this.f1362$t) {
            case 0:
                FhG fhG = ((EW8) this.A00).A03;
                if (fhG != null) {
                    fhG.A03();
                    break;
                }
                break;
            case 1:
                B55 b55 = (B55) this.A00;
                B55.A05(b55);
                b55.A1X();
                break;
            case 2:
                break;
            default:
                C27617Cyh c27617Cyh = (C27617Cyh) this.A00;
                c27617Cyh.A01();
                InterfaceC875145m interfaceC875145m = c27617Cyh.A07;
                if (interfaceC875145m.Baj()) {
                    c27617Cyh.A01();
                    interfaceC875145m.Coh(C23346B4r.__redex_internal_original_name);
                    break;
                }
                break;
        }
    }

    @Override // p000X.EB2
    public void BSI() {
        switch (this.f1362$t) {
            case 0:
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                c25693C4o.A0I = false;
                C25693C4o.A02(c25693C4o);
                AbstractC22359AkK.A1O(c25693C4o);
                C25693C4o.A01(c25693C4o);
                AbstractC22363AkO.A14(c25693C4o);
                C25693C4o.A03(c25693C4o);
                break;
            case 1:
                B55 b55 = (B55) this.A00;
                B55.A06(b55);
                B55.A05(b55);
                break;
            case 2:
                break;
            default:
                C27617Cyh c27617Cyh = (C27617Cyh) this.A00;
                c27617Cyh.A02();
                c27617Cyh.A01();
                break;
        }
    }

    @Override // p000X.EB2
    public void Bl1(C2KO c2ko, User user) {
        String str;
        String str2;
        switch (this.f1362$t) {
            case 0:
                C24750yX.A0G(user, 0);
                C25693C4o c25693C4o = (C25693C4o) this.A00;
                C81433qH c81433qH = c25693C4o.A0B;
                if (c81433qH != null) {
                    str = "notesLogger";
                    if (c25693C4o.A04 != null) {
                        c81433qH.A0J(null, null);
                        C81433qH c81433qH2 = c25693C4o.A0B;
                        if (c81433qH2 == null) {
                            C24750yX.A0O(str);
                        } else {
                            BS3 bs3 = c25693C4o.A0C;
                            if (bs3 != null) {
                                EnumC131656Hr enumC131656Hr = bs3.A02;
                                EnumC56827SXp enumC56827SXp = bs3.A03;
                                boolean z = bs3.A0A;
                                Note note = c25693C4o.A0A;
                                str2 = "note";
                                if (note != null) {
                                    long j = note.A05;
                                    long jA00 = BS3.A00(bs3);
                                    Note note2 = c25693C4o.A0A;
                                    if (note2 != null) {
                                        long j2 = note2.A07;
                                        C2KS c2ks = C2KS.A12;
                                        BS3 bs32 = c25693C4o.A0C;
                                        if (bs32 != null) {
                                            c81433qH2.A0E(null, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, false);
                                            C81433qH c81433qH3 = c25693C4o.A0B;
                                            if (c81433qH3 != null) {
                                                c81433qH3.A08();
                                            }
                                            C24750yX.A0O(str);
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O("consumptionViewDataModel");
                        }
                        throw C0RU.createAndThrow();
                    }
                    str2 = "fbUserSession";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C273418w.A0C(((C27041Cns) AbstractC272018e.A05(83216)).A00).markerEnd(91365879, (short) 2);
                FhG fhG = ((EW8) c25693C4o).A03;
                if (fhG != null) {
                    UserKey userKey = user.A0n;
                    C24750yX.A0C(userKey);
                    fhG.A0B(userKey);
                    return;
                }
                return;
            case 1:
                C24750yX.A0G(user, 0);
                B55 b55 = (B55) this.A00;
                C273418w.A0C(((C27041Cns) AbstractC272018e.A05(83216)).A00).markerEnd(91365879, (short) 2);
                C81433qH c81433qH4 = b55.A0B;
                if (c81433qH4 != null) {
                    BS3 bs33 = b55.A0C;
                    str = "consumptionViewDataModel";
                    if (bs33 != null) {
                        EnumC131656Hr enumC131656Hr2 = bs33.A02;
                        EnumC56827SXp enumC56827SXp2 = bs33.A03;
                        boolean z2 = bs33.A0A;
                        Note note3 = b55.A0A;
                        str2 = "note";
                        if (note3 != null) {
                            long j3 = note3.A05;
                            long jA002 = BS3.A00(bs33);
                            Note note4 = b55.A0A;
                            if (note4 != null) {
                                long j4 = note4.A07;
                                C2KS c2ks2 = C2KS.A12;
                                BS3 bs34 = b55.A0C;
                                if (bs34 != null) {
                                    c81433qH4.A0E(null, enumC131656Hr2, c2ko, enumC56827SXp2, c2ks2, bs34.A01(), bs34.A00, j3, jA002, j4, z2, bs34.A09, false);
                                    b55.A0L = true;
                                    BS3 bs35 = b55.A0C;
                                    if (bs35 != null) {
                                        ThreadKey threadKey = bs35.A05;
                                        if (threadKey != null) {
                                            b55.A0K.invoke(user, threadKey);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str2 = "notesLogger";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 2:
                C24750yX.A0G(user, 0);
                C27365CtU c27365CtU = (C27365CtU) this.A00;
                if (C24750yX.areEqual(((FbUserSessionImpl) c27365CtU.A03).A02, user.A17) || !c27365CtU.A06.A06.A1m) {
                    return;
                }
                C27365CtU.A00(c27365CtU, user);
                return;
            default:
                C24750yX.A0G(user, 0);
                C27617Cyh c27617Cyh = (C27617Cyh) this.A00;
                InterfaceC875145m interfaceC875145m = c27617Cyh.A07;
                if (interfaceC875145m.Baj()) {
                    c27617Cyh.A01();
                    interfaceC875145m.Coh(C23346B4r.__redex_internal_original_name);
                }
                ((C34156G9t) AbstractC272018e.A05(99174)).A00(c27617Cyh.A00, c27617Cyh.A06, user, C23346B4r.__redex_internal_original_name);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.EB2
    public void BnY() {
        String str;
        C0X0 c0x0A09;
        String str2;
        Function0 function0;
        NoteViewerActionSheetFragment noteViewerActionSheetFragment;
        switch (this.f1362$t) {
            case 0:
                return;
            case 1:
                B55 b55 = (B55) this.A00;
                C27507CwN c27507CwN = b55.A0D;
                if (c27507CwN == null) {
                    str = "notesMusicPlayerController";
                } else {
                    Note note = b55.A0A;
                    if (note != null) {
                        c27507CwN.A00(String.valueOf(note.A09));
                        B55.A07(b55);
                        C27770D3f c27770D3f = b55.A0E;
                        if (c27770D3f != null && c27770D3f.A0C && (function0 = b55.A0I) != null) {
                            function0.invoke();
                        }
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        BS3 bs3 = b55.A0C;
                        str = "consumptionViewDataModel";
                        if (bs3 != null) {
                            ThreadKey threadKey = bs3.A05;
                            if (threadKey == null) {
                                throw AnonymousClass001.A0P("threadKey required");
                            }
                            Note note2 = b55.A0A;
                            if (note2 != null) {
                                NoteViewerActionSheetFragment noteViewerActionSheetFragmentA00 = AbstractC26553Cfb.A00(bs3.A02, bs3.A03, threadKey, bs3.A01(), note2, b55.A0X, bs3.A07, bs3.A00, bs3.A0A, bs3.A09);
                                c0x0A09 = AbstractC22352AkD.A09(b55);
                                str2 = "NotesViewerActionSheetFragment";
                                noteViewerActionSheetFragment = noteViewerActionSheetFragmentA00;
                                if (c0x0A09.A0a("NotesViewerActionSheetFragment") != null) {
                                    return;
                                }
                            }
                            str = "note";
                        }
                    } else {
                        str = "note";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                C27365CtU c27365CtU = (C27365CtU) this.A00;
                AbstractC42681u7.A02(null, null, new C29028Dlq(c27365CtU, null), c27365CtU.A02, 3);
                return;
            default:
                C27617Cyh c27617Cyh = (C27617Cyh) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                ThreadKey threadKey2 = c27617Cyh.A0C.A05;
                if (threadKey2 == null) {
                    throw AnonymousClass001.A0P("threadKey required");
                }
                NotePromptResponse notePromptResponse = c27617Cyh.A0B;
                EB2 eb2 = c27617Cyh.A0E;
                C18P.A1I(notePromptResponse, eb2);
                NotePromptResponseConsumptionActionSheetFragment notePromptResponseConsumptionActionSheetFragment = new NotePromptResponseConsumptionActionSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                AbstractC22364AkP.A0o(bundleA0G, threadKey2);
                bundleA0G.putParcelable("note_prompt_response", new OpaqueParcelable(notePromptResponse));
                notePromptResponseConsumptionActionSheetFragment.setArguments(bundleA0G);
                notePromptResponseConsumptionActionSheetFragment.A00 = eb2;
                c0x0A09 = AbstractC22355AkG.A0C(c27617Cyh.A05);
                str2 = "NotePromptResponseConsumptionActionSheetFragment";
                if (c0x0A09.A0a("NotePromptResponseConsumptionActionSheetFragment") != null) {
                    return;
                }
                noteViewerActionSheetFragment = notePromptResponseConsumptionActionSheetFragment;
                if (!C0A8.A01(c0x0A09)) {
                    return;
                }
                break;
        }
        noteViewerActionSheetFragment.A0x(c0x0A09, str2);
    }

    @Override // p000X.EB2
    public void BnZ() {
        Function0 function0;
        switch (this.f1362$t) {
            case 0:
                AbstractC22359AkK.A1O((EW8) this.A00);
                break;
            case 1:
                B55 b55 = (B55) this.A00;
                C27770D3f c27770D3f = b55.A0E;
                if (c27770D3f != null && c27770D3f.A0C && (function0 = b55.A0J) != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }

    @Override // p000X.EB2
    public void C40() {
        String str;
        switch (this.f1362$t) {
            case 0:
                return;
            case 1:
                ASl();
                B55 b55 = (B55) this.A00;
                C81433qH c81433qH = b55.A0B;
                if (c81433qH != null) {
                    BS3 bs3 = b55.A0C;
                    if (bs3 != null) {
                        EnumC131656Hr enumC131656Hr = bs3.A02;
                        EnumC56827SXp enumC56827SXp = bs3.A03;
                        boolean z = bs3.A0A;
                        Note note = b55.A0A;
                        str = "note";
                        if (note != null) {
                            long j = note.A05;
                            long jA00 = BS3.A00(bs3);
                            Note note2 = b55.A0A;
                            if (note2 != null) {
                                long j2 = note2.A07;
                                C2KO c2ko = C2KO.A06;
                                C2KS c2ks = C2KS.A06;
                                EnumC81693qi enumC81693qi = EnumC81693qi.A0Q;
                                BS3 bs32 = b55.A0C;
                                if (bs32 != null) {
                                    c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, false);
                                    return;
                                }
                            }
                        }
                    }
                    C24750yX.A0O("consumptionViewDataModel");
                    throw C0RU.createAndThrow();
                }
                str = "notesLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                InterfaceC875145m interfaceC875145m = ((C27365CtU) this.A00).A04;
                if (interfaceC875145m.Baj()) {
                    interfaceC875145m.Coh("PromptConsumptionFragment");
                    return;
                }
                return;
            default:
                ASl();
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00b3  */
    @Override // p000X.EB2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void C6J(String str) {
        String str2;
        String str3;
        if (1 - this.f1362$t == 0) {
            B55 b55 = (B55) this.A00;
            C27507CwN c27507CwN = b55.A0D;
            if (c27507CwN != null) {
                c27507CwN.A00(str);
                B55.A07(b55);
                B55.A06(b55);
                AbstractC272018e.A05(83226);
                Note note = b55.A0A;
                if (note == null) {
                    str2 = "note";
                } else {
                    boolean zA1W = C18O.A1W(note.A0C, NoteTypeEnum.A03);
                    EnumC81683qh enumC81683qh = EnumC81683qh.NOTE_CONSUMPTION_MIMICRY;
                    BS3 bs3 = b55.A0C;
                    if (bs3 == null) {
                        str2 = "consumptionViewDataModel";
                    } else {
                        EnumC131656Hr enumC131656Hr = bs3.A0A ? EnumC131656Hr.A03 : EnumC131656Hr.A0Q;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A0u;
                        AbstractC272018e.A05(68418);
                        FbUserSession fbUserSession = b55.A05;
                        str2 = "fbUserSession";
                        if (fbUserSession != null) {
                            if (C35791gc.A05(fbUserSession, zA1W)) {
                                AbstractC272018e.A05(68418);
                                if (b55.A05 != null) {
                                    if (zA1W) {
                                        boolean z = C18N.A1X(C1CO.A03(), 72340576556553775L);
                                        D15.A00(b55, enumC81693qi, enumC131656Hr, enumC81683qh, null, C29685Dwe.A01(b55, 3), C29685Dwe.A01(b55, 4), z);
                                        C81433qH c81433qH = b55.A0B;
                                        if (c81433qH == null) {
                                            str2 = "notesLogger";
                                        } else {
                                            BS3 bs32 = b55.A0C;
                                            str3 = "consumptionViewDataModel";
                                            if (bs32 != null) {
                                                EnumC131656Hr enumC131656Hr2 = bs32.A02;
                                                EnumC56827SXp enumC56827SXp = bs32.A03;
                                                boolean z2 = bs32.A0A;
                                                Note note2 = b55.A0A;
                                                str2 = "note";
                                                if (note2 != null) {
                                                    long j = note2.A05;
                                                    long jA00 = BS3.A00(bs32);
                                                    Note note3 = b55.A0A;
                                                    if (note3 != null) {
                                                        long j2 = note3.A07;
                                                        C2KO c2ko = C2KO.A05;
                                                        C2KS c2ks = C2KS.A06;
                                                        BS3 bs33 = b55.A0C;
                                                        if (bs33 != null) {
                                                            c81433qH.A0E(enumC81693qi, enumC131656Hr2, c2ko, enumC56827SXp, c2ks, bs33.A01(), bs33.A00, j, jA00, j2, z2, bs33.A09, false);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            throw C0RU.createAndThrow();
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            str3 = "notesMusicPlayerController";
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EB2
    public void CGW() {
        String str;
        switch (this.f1362$t) {
            case 0:
                AbstractC22359AkK.A1O((EW8) this.A00);
                return;
            case 1:
                B55 b55 = (B55) this.A00;
                C27507CwN c27507CwN = b55.A0D;
                if (c27507CwN == null) {
                    str = "notesMusicPlayerController";
                } else {
                    Note note = b55.A0A;
                    str = "note";
                    if (note != null) {
                        String strValueOf = String.valueOf(note.A09);
                        int i = (int) note.A08;
                        if (c27507CwN.A01) {
                            PlayerOrigin playerOrigin = PlayerOrigin.A0Q;
                            NotesMusicGrootComponent$Companion.A04(playerOrigin, strValueOf, i);
                            NotesMusicGrootComponent$Companion.A03(playerOrigin, strValueOf);
                            c27507CwN.A00 = true;
                        }
                        B55.A07(b55);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return;
        }
    }

    @Override // p000X.EB2
    public void CGZ() {
        String str;
        switch (this.f1362$t) {
            case 0:
                ((EW8) this.A00).A1e();
                return;
            case 1:
                B55 b55 = (B55) this.A00;
                C27507CwN c27507CwN = b55.A0D;
                if (c27507CwN == null) {
                    str = "notesMusicPlayerController";
                } else {
                    Note note = b55.A0A;
                    if (note != null) {
                        c27507CwN.A00(String.valueOf(note.A09));
                        B55.A07(b55);
                        return;
                    }
                    str = "note";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                return;
        }
    }
}
