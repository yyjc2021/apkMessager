package com.facebook.presence.note.msys.customaudience;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C23000AvB;
import p000X.C273418w;
import p000X.C2C2;
import p000X.C59032Th5;
import p000X.C5RU;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class MsysNotesCustomAudienceMutator {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Removed duplicated region for block: B:41:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(14, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01);
            int i3 = notesAudienceListType.value;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C59032Th5(i3, 4, mailboxFeatureA0Z, immutableList, mailboxFutureImplA04, mailboxFutureImplA042), false);
            c23000AvB.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA042, c23000AvB);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return Boolean.valueOf(((C5RU) objA00).A00 == 0);
    }
}
