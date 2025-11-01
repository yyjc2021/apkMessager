package p000X;

import android.os.Bundle;
import android.view.MotionEvent;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.consumption.self.C0220x329e849;
import com.facebook.presence.note.p096ui.consumption.self.SelfConsumptionActionSheetFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.user.model.User;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class DUM implements EB5 {
    public final /* synthetic */ C23331B4a A00;

    public DUM(C23331B4a c23331B4a) {
        this.A00 = c23331B4a;
    }

    @Override // p000X.EB5
    public void BnY() {
        C23331B4a c23331B4a = this.A00;
        SelfConsumptionActionSheetFragment selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("delete_action_label_res", 2132021552);
        selfConsumptionActionSheetFragment.setArguments(bundleA0G);
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(c23331B4a);
        if (c0x0A0C.A0a("SelfConsumptionActionSheetFragment") == null) {
            selfConsumptionActionSheetFragment.A0x(c0x0A0C, "SelfConsumptionActionSheetFragment");
        }
    }

    @Override // p000X.EB5
    public void Bnx() {
        C23331B4a c23331B4a = this.A00;
        c23331B4a.A0A = false;
        C81433qH c81433qH = c23331B4a.A04;
        if (c81433qH == null) {
            C24750yX.A0O("notesLogger");
            throw C0RU.createAndThrow();
        }
        C81433qH.A06(c81433qH, 27, 1);
        C23331B4a.A02(c23331B4a);
    }

    @Override // p000X.EB5
    public void Bzl() {
        String str;
        C23331B4a c23331B4a = this.A00;
        C81433qH c81433qH = c23331B4a.A04;
        if (c81433qH == null) {
            str = "notesLogger";
        } else {
            C81433qH.A06(c81433qH, 8, 4);
            Note note = c23331B4a.A03;
            if (note == null) {
                str = "note";
            } else {
                AbstractC42681u7.A02(null, new C0220x329e849(CoroutineExceptionHandler.Key), new C29049DmB(c23331B4a, note, null, 27), AbstractC93754aD.A10(), 2);
                InterfaceC875145m interfaceC875145m = c23331B4a.A01;
                if (interfaceC875145m != null) {
                    if (interfaceC875145m.Baj()) {
                        C23331B4a.A01(c23331B4a);
                        return;
                    }
                    return;
                }
                str = "contentViewManager";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB5
    public void C40() {
        String str;
        C23331B4a c23331B4a = this.A00;
        C23331B4a.A01(c23331B4a);
        Note note = c23331B4a.A03;
        if (note != null) {
            C81433qH c81433qH = c23331B4a.A04;
            if (c81433qH != null) {
                BS3 bs3 = c23331B4a.A05;
                if (bs3 != null) {
                    EnumC131656Hr enumC131656Hr = bs3.A02;
                    EnumC56827SXp enumC56827SXp = bs3.A03;
                    boolean z = bs3.A0A;
                    str = "note";
                    long j = note.A05;
                    long jA00 = BS3.A00(bs3);
                    Note note2 = c23331B4a.A03;
                    if (note2 != null) {
                        long j2 = note2.A02;
                        C2KO c2ko = C2KO.A06;
                        C2KS c2ks = C2KS.A06;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A0Q;
                        BS3 bs32 = c23331B4a.A05;
                        if (bs32 != null) {
                            c81433qH.A0E(enumC81693qi, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, true);
                            return;
                        }
                    }
                }
                C24750yX.A0O("consumptionViewDataModel");
                throw C0RU.createAndThrow();
            }
            str = "notesLogger";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EB5
    public void C8G(User user) {
        String str;
        C24750yX.A0G(user, 0);
        C23331B4a c23331B4a = this.A00;
        C23331B4a.A01(c23331B4a);
        C23331B4a.A03(c23331B4a, user);
        Note note = c23331B4a.A03;
        if (note != null) {
            C81433qH c81433qH = c23331B4a.A04;
            if (c81433qH != null) {
                BS3 bs3 = c23331B4a.A05;
                if (bs3 != null) {
                    EnumC131656Hr enumC131656Hr = bs3.A02;
                    EnumC56827SXp enumC56827SXp = bs3.A03;
                    boolean z = bs3.A0A;
                    str = "note";
                    long j = note.A05;
                    long jA00 = BS3.A00(bs3);
                    Note note2 = c23331B4a.A03;
                    if (note2 != null) {
                        long j2 = note2.A02;
                        C2KO c2ko = C2KO.A06;
                        C2KS c2ks = C2KS.A12;
                        BS3 bs32 = c23331B4a.A05;
                        if (bs32 != null) {
                            c81433qH.A0E(null, enumC131656Hr, c2ko, enumC56827SXp, c2ks, bs32.A01(), bs32.A00, j, jA00, j2, z, bs32.A09, true);
                            return;
                        }
                    }
                }
                C24750yX.A0O("consumptionViewDataModel");
                throw C0RU.createAndThrow();
            }
            str = "notesLogger";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.EB5
    public void C9i() {
        C23331B4a c23331B4a = this.A00;
        c23331B4a.A0A = true;
        C23331B4a.A02(c23331B4a);
    }

    @Override // p000X.EB5
    public void CBe(User user) {
        C23331B4a.A03(this.A00, user);
    }

    @Override // p000X.EB5
    public void CBf(User user) {
        C23331B4a.A03(this.A00, user);
    }

    @Override // p000X.EB5
    public void CPL() {
        String str;
        C23331B4a c23331B4a = this.A00;
        C81433qH c81433qH = c23331B4a.A04;
        if (c81433qH == null) {
            str = "notesLogger";
        } else {
            C81433qH.A05(c81433qH, 5);
            InterfaceC875145m interfaceC875145m = c23331B4a.A01;
            str = "contentViewManager";
            if (interfaceC875145m != null) {
                if (!interfaceC875145m.Baj()) {
                    return;
                }
                c23331B4a.A09 = false;
                C23331B4a.A01(c23331B4a);
                C27423Cuq c27423Cuq = NotesCreationFragment.A0f;
                InterfaceC875145m interfaceC875145m2 = c23331B4a.A01;
                if (interfaceC875145m2 != null) {
                    c27423Cuq.A00(null, EnumC131656Hr.A0D, EnumC81683qh.AN_TRAY, interfaceC875145m2, null, false);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EB5
    public void CaY(MotionEvent motionEvent) {
        C30296EHb c30296EHb = this.A00.A02;
        if (c30296EHb == null) {
            C24750yX.A0O("swipeGestureController");
            throw C0RU.createAndThrow();
        }
        c30296EHb.A02(motionEvent);
    }
}
