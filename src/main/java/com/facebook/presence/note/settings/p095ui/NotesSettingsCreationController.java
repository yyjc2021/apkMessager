package com.facebook.presence.note.settings.p095ui;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.util.NotesCustomAudienceParser;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C126815yE;
import p000X.C18N;
import p000X.C1C4;
import p000X.C23943BRu;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C28987Dkd;
import p000X.EB7;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class NotesSettingsCreationController {
    public InputMethodManager A00;
    public Fragment A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public List A08;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Context context, NotesSettingsCreationController notesSettingsCreationController, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        C28987Dkd c28987Dkd;
        C03R c03r;
        Context context2 = context;
        boolean z2 = z;
        if (interfaceC09350Kg instanceof C28987Dkd) {
            c28987Dkd = (C28987Dkd) interfaceC09350Kg;
            int i2 = c28987Dkd.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28987Dkd.label = i2 - Integer.MIN_VALUE;
            } else {
                c28987Dkd = new C28987Dkd(notesSettingsCreationController, interfaceC09350Kg);
            }
        }
        Object objATX = c28987Dkd.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c28987Dkd.label;
        if (i3 == 0) {
            C0AX.A01(objATX);
            EB7 eb7 = (EB7) AbstractC29061Hl.A06(notesSettingsCreationController.A02, 65623);
            NotesAudienceListType notesAudienceListType = NotesAudienceListType.A02;
            c28987Dkd.L$0 = notesSettingsCreationController;
            c28987Dkd.L$1 = context;
            c28987Dkd.I$0 = i;
            c28987Dkd.Z$0 = z2;
            c28987Dkd.label = 1;
            objATX = eb7.ATX(notesAudienceListType, c28987Dkd);
            if (objATX == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                z2 = c28987Dkd.Z$0;
                i = c28987Dkd.I$0;
                context2 = (Context) c28987Dkd.L$1;
                notesSettingsCreationController = (NotesSettingsCreationController) c28987Dkd.L$0;
                C0AX.A01(objATX);
                c03r = (C03R) objATX;
                if (c03r != null) {
                    return new C23943BRu((String) c03r.first, (String) c03r.second, i, 1);
                }
                return notesSettingsCreationController.A01(context2, z2);
            }
            z2 = c28987Dkd.Z$0;
            i = c28987Dkd.I$0;
            context2 = (Context) c28987Dkd.L$1;
            notesSettingsCreationController = (NotesSettingsCreationController) c28987Dkd.L$0;
            C0AX.A01(objATX);
        }
        List list = (List) objATX;
        if (list != null) {
            notesSettingsCreationController.A08 = list;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                builderA0x.add((Object) UserKey.A00(AbstractC22352AkD.A0l(AnonymousClass001.A07(it.next()))));
            }
            NotesCustomAudienceParser notesCustomAudienceParser = (NotesCustomAudienceParser) C273418w.A0D(notesSettingsCreationController.A05);
            FbUserSession fbUserSession = notesSettingsCreationController.A02;
            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
            c28987Dkd.L$0 = notesSettingsCreationController;
            c28987Dkd.L$1 = context2;
            c28987Dkd.I$0 = i;
            c28987Dkd.Z$0 = z2;
            c28987Dkd.label = 2;
            objATX = notesCustomAudienceParser.A00(context2, fbUserSession, immutableListA01, c28987Dkd, false);
            if (objATX == c0ay) {
                return c0ay;
            }
            c03r = (C03R) objATX;
            if (c03r != null) {
            }
        }
        return notesSettingsCreationController.A01(context2, z2);
    }

    public final C23943BRu A01(Context context, boolean z) {
        C24750yX.A0G(context, 0);
        return new C23943BRu(C18N.A0t(context, 2132029273), C18N.A0t(context, z ? 2132029311 : 2132029312), ((C126815yE) C273418w.A0D(this.A07)).A00(), 1);
    }

    public final NotesAudienceListType A02() {
        int iOrdinal = ((C126815yE) C273418w.A0D(this.A07)).A01().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            C126815yE c126815yE = (C126815yE) C273418w.A0D(this.A07);
            NotesAudienceListType notesAudienceListType = NotesAudienceListType.A03;
            if (C273418w.A0B(c126815yE.A01).Atr(AbstractC22356AkH.A0a(C28061Ce.A01, C126815yE.A02, c126815yE.A00), 0) > 0) {
                return notesAudienceListType;
            }
        } else {
            if (iOrdinal == 2) {
                return NotesAudienceListType.A02;
            }
            if (iOrdinal != 3 && iOrdinal != 4) {
                throw C18N.A16();
            }
        }
        return null;
    }
}
