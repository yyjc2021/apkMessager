package com.facebook.presence.note.msys.customaudience;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import java.util.Iterator;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18P;
import p000X.C23000AvB;
import p000X.C273418w;
import p000X.C28285DTf;
import p000X.C2C2;
import p000X.ECS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class MsysNotesCustomAudienceFetcher {
    public C273418w A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(NotesAudienceListType notesAudienceListType, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(13, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c23000AvB.A01;
        Object objA1R = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
            int i3 = notesAudienceListType.value;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28285DTf(i3, 6, mailboxFeatureA0Z, mailboxFutureImplA04), false);
            c23000AvB.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c23000AvB);
            if (objA00 != objA1R) {
            }
            return objA1R;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        ECS ecsA0e = AbstractC22352AkD.A0e(objA00);
        if (ecsA0e == null) {
            return null;
        }
        C066307b c066307bA14 = AbstractC22359AkK.A14(ecsA0e);
        objA1R = AnonymousClass177.A1R(c066307bA14);
        Iterator it = c066307bA14.iterator();
        while (it.hasNext()) {
            objA1R.add(AbstractC22352AkD.A0l(AbstractC22353AkE.A07(ecsA0e, AbstractC22352AkD.A03(it), 0)));
        }
        return objA1R;
    }
}
