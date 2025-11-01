package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.settings.audiencepicker.C0211xe32210f0;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class DS1 implements S2B {

    /* renamed from: $t */
    public final int f1300$t;
    public final Object A00;

    public DS1(Object obj, int i) {
        this.f1300$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        String str;
        ImmutableSet immutableSetA08;
        int i;
        C126815yE c126815yE;
        switch (this.f1300$t) {
            case 0:
                C24976BoT c24976BoT = (C24976BoT) this.A00;
                long j = C24976BoT.A04;
                C27044Cnv c27044Cnv = c24976BoT.A02;
                ImmutableList.Builder builder = ImmutableList.builder();
                C23353B4z c23353B4z = c27044Cnv.A00;
                int i2 = C23353B4z.A0H;
                FbUserSession fbUserSession = c23353B4z.A02;
                if (fbUserSession != null) {
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65623);
                    C30601EVp c30601EVp = c23353B4z.A04;
                    if (c30601EVp == null || (immutableSetA08 = ImmutableSet.A08(c30601EVp.A0N)) == null) {
                        return;
                    }
                    C4GG c4ggA0e = C18N.A0e(immutableSetA08);
                    while (c4ggA0e.hasNext()) {
                        builder.add((Object) AbstractC165617oR.A0j((ThreadKey) c4ggA0e.next()));
                    }
                    NotesAudienceControlType notesAudienceControlType = c23353B4z.A09;
                    if (notesAudienceControlType == null) {
                        str = "selectedOptionTag";
                    } else {
                        NotesAudienceListType notesAudienceListType = notesAudienceControlType == NotesAudienceControlType.A03 ? NotesAudienceListType.A02 : NotesAudienceListType.A03;
                        NotesAudienceListType notesAudienceListType2 = NotesAudienceListType.A02;
                        str = "notesCreationLogger";
                        C81443qI c81443qI = c23353B4z.A06;
                        if (notesAudienceListType == notesAudienceListType2) {
                            if (c81443qI != null) {
                                i = 7;
                                c81443qI.A07(i);
                                c126815yE = c23353B4z.A0A;
                                if (c126815yE != null) {
                                    c126815yE.A03(notesAudienceListType, immutableSetA08.size());
                                    AbstractC42681u7.A02(null, new C0211xe32210f0(CoroutineExceptionHandler.Key), new C22684Apk(builder.build(), c23353B4z, notesAudienceListType, immutableSetA08, c273418wA02, (InterfaceC09350Kg) null, 36), AbstractC22355AkG.A0E(c23353B4z), 2);
                                    return;
                                }
                            }
                        } else if (c81443qI != null) {
                            i = 15;
                            c81443qI.A07(i);
                            c126815yE = c23353B4z.A0A;
                            if (c126815yE != null) {
                            }
                        }
                        str = "notesSharedPreferences";
                    }
                } else {
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                AbstractC22352AkD.A1T(this.A00);
                return;
            case 2:
                B52 b52 = ((C25121Bqo) this.A00).A09.A00;
                C81443qI c81443qI2 = b52.A07;
                str = "notesCreationLogger";
                if (c81443qI2 != null) {
                    c81443qI2.A07(5);
                    C81443qI c81443qI3 = b52.A07;
                    if (c81443qI3 != null) {
                        if (b52.A06 != null) {
                            c81443qI3.A08(null, EnumC81693qi.A0h, b52.A04, null, b52.A05, b52.A0D);
                            NotesAudienceControlType notesAudienceControlType2 = b52.A09;
                            if (notesAudienceControlType2 == null) {
                                str = "selectedAudienceOptionTag";
                            } else {
                                NotesCreationScreenInfoManager notesCreationScreenInfoManager = b52.A0A;
                                if (notesCreationScreenInfoManager == null) {
                                    str = "notesCreationScreenInfoManager";
                                } else {
                                    notesCreationScreenInfoManager.A03(notesAudienceControlType2);
                                    C126815yE c126815yE2 = b52.A0B;
                                    if (c126815yE2 != null) {
                                        int i3 = b52.A01;
                                        C28061Ce c28061Ce = C126815yE.A05;
                                        C48c c48cEdit = C273418w.A0B(c126815yE2.A01).edit();
                                        c48cEdit.Ck8(AbstractC22356AkH.A0a(C28061Ce.A01, C126815yE.A06, c126815yE2.A00), i3);
                                        c48cEdit.commit();
                                        B52.A01(b52);
                                        return;
                                    }
                                    str = "notesSharedPreferences";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C27365CtU c27365CtU = (C27365CtU) ((DUK) ((C24743Bki) this.A00).A05).A00;
                InterfaceC875145m interfaceC875145m = c27365CtU.A04;
                if (interfaceC875145m.Baj()) {
                    C81433qH c81433qH = (C81433qH) C273418w.A0D(c27365CtU.A05);
                    NotePrompt notePrompt = c27365CtU.A06;
                    c81433qH.A0B(notePrompt.A03, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePrompt.A06)));
                    NoteViewerDataModel noteViewerDataModel = c27365CtU.A07;
                    boolean z = c27365CtU.A09;
                    C24750yX.A0G(noteViewerDataModel, 3);
                    AbstractC22352AkD.A19(AbstractC26559Cfi.A00(notePrompt, noteViewerDataModel, z), interfaceC875145m, "PromptResponseCreationFragment");
                    return;
                }
                return;
            case 4:
                ((C24560Bhl) this.A00).A04.BnY();
                return;
            case 5:
                ((C24747Bkm) this.A00).A02.CU7();
                return;
            default:
                ((C24444Bft) this.A00).A03.invoke();
                return;
        }
    }
}
