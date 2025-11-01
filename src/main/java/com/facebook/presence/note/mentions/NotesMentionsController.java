package com.facebook.presence.note.mentions;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C112695Px;
import p000X.C126815yE;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C23000AvB;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29001Dkr;
import p000X.C2BR;
import p000X.C2BT;
import p000X.C31481Sx;
import p000X.C5L7;
import p000X.EB7;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotesMentionsController {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public List A03;
    public C03R A04;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00c9 -> B:34:0x00cf). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, NotesMentionsController notesMentionsController, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C29001Dkr c29001Dkr;
        Set setA1B;
        Set setA1B2;
        C2BR c2br;
        Collection collectionA1B;
        Iterator it;
        boolean z;
        if (C29001Dkr.A00(4, interfaceC09350Kg)) {
            c29001Dkr = (C29001Dkr) interfaceC09350Kg;
            int i = c29001Dkr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29001Dkr.A00 = i - Integer.MIN_VALUE;
            } else {
                c29001Dkr = new C29001Dkr(notesMentionsController, interfaceC09350Kg, 4);
            }
        }
        Object objATX = c29001Dkr.A07;
        C0AY c0ay = C0AY.A02;
        int i2 = c29001Dkr.A00;
        if (i2 == 0) {
            C0AX.A01(objATX);
            setA1B = AbstractC165607oQ.A1B();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                setA1B.add(AbstractC22352AkD.A0l(((MentionData) it2.next()).A02));
            }
            setA1B2 = setA1B;
            int iOrdinal = ((C126815yE) C273418w.A0D(notesMentionsController.A02)).A01().ordinal();
            if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal == 2) {
                    EB7 eb7 = (EB7) AbstractC29061Hl.A04(context, notesMentionsController.A00, 65623);
                    NotesAudienceListType notesAudienceListType = NotesAudienceListType.A02;
                    c29001Dkr.A01 = setA1B;
                    c29001Dkr.A00 = 1;
                    objATX = eb7.ATX(notesAudienceListType, c29001Dkr);
                    if (objATX == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (iOrdinal != 3) {
                        throw C18N.A16();
                    }
                    c2br = (C2BR) C273318u.A05(context, 66826);
                    collectionA1B = AbstractC165607oQ.A1B();
                    it = setA1B.iterator();
                    if (it.hasNext()) {
                    }
                }
            }
            return setA1B2;
        }
        if (i2 == 1) {
            setA1B = (Set) c29001Dkr.A01;
            C0AX.A01(objATX);
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            Object next = c29001Dkr.A06;
            it = (Iterator) c29001Dkr.A05;
            collectionA1B = (Collection) c29001Dkr.A04;
            c2br = (C2BR) c29001Dkr.A03;
            context = (Context) c29001Dkr.A02;
            notesMentionsController = (NotesMentionsController) c29001Dkr.A01;
            try {
                C0AX.A01(objATX);
            } catch (Exception e) {
                C18960nH.A0H("NotesMentionsController", "Fetch user by userKey failed", e);
                z = false;
            }
            z = ((User) objATX).A1f;
            if (z) {
                collectionA1B.add(next);
            }
            if (it.hasNext()) {
                next = it.next();
                C2BT c2btA00 = c2br.A00(context, notesMentionsController.A00, C18N.A0a(String.valueOf(AnonymousClass001.A07(next))));
                c29001Dkr.A01 = notesMentionsController;
                c29001Dkr.A02 = context;
                c29001Dkr.A03 = c2br;
                c29001Dkr.A04 = collectionA1B;
                c29001Dkr.A05 = it;
                c29001Dkr.A06 = next;
                c29001Dkr.A00 = 2;
                objATX = C5L7.A00(c2btA00.A00(), c29001Dkr);
                if (objATX == c0ay) {
                    return c0ay;
                }
                z = ((User) objATX).A1f;
                if (z) {
                }
                if (it.hasNext()) {
                    return collectionA1B;
                }
            }
        }
        List list2 = (List) objATX;
        setA1B2 = AbstractC165607oQ.A1B();
        for (Object obj : setA1B) {
            long jA07 = AnonymousClass001.A07(obj);
            if (list2 != null && list2.contains(AbstractC22352AkD.A0l(jA07))) {
                setA1B2.add(obj);
            }
        }
        return setA1B2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Context context, NotesMentionsController notesMentionsController, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C23000AvB c23000AvB;
        ThreadKey threadKey;
        if (C23000AvB.A01(12, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(notesMentionsController, interfaceC09350Kg, 12);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
        } catch (Exception unused) {
            threadKey = null;
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC272018e.A05(68485);
            if (!C31481Sx.A00()) {
                SettableFuture settableFutureA04 = ((C112695Px) C273318u.A05(context, 82912)).A04(notesMentionsController.A00, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), String.valueOf(j)), false);
                c23000AvB.A00 = 1;
                objA00 = C5L7.A00(settableFutureA04, c23000AvB);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        threadKey = (ThreadKey) objA00;
        if (threadKey == null || !threadKey.A1B()) {
            return null;
        }
        return threadKey;
    }
}
