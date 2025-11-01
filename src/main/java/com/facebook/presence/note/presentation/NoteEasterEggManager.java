package com.facebook.presence.note.presentation;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import java.util.List;
import java.util.Set;
import p000X.AbstractC22352AkD;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.BT0;
import p000X.BT2;
import p000X.C03L;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C28995Dkl;
import p000X.EnumC18340m4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NoteEasterEggManager {
    public FbUserSession A00;
    public Object A01;
    public List A02;
    public Set A03;

    public static final boolean A00(BT2 bt2, String str, String str2) {
        C03L c03l;
        C24750yX.A0G(bt2, 0);
        List<BT0> list = (List) bt2.A02;
        if (!list.isEmpty()) {
            for (BT0 bt0 : list) {
                boolean z = bt0.A01;
                String str3 = bt0.A00;
                if (!z) {
                    if (str3 != null) {
                        c03l = AbstractC22352AkD.A0y(str3);
                        if (!c03l.A07(str)) {
                        }
                        return true;
                    }
                    continue;
                } else if (str3 != null) {
                    c03l = new C03L(str3, EnumC18340m4.A04);
                    if (!c03l.A07(str) || c03l.A07(str2)) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        NoteEasterEggManager noteEasterEggManager;
        C0Es c0Es;
        if (C28995Dkl.A00(38, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 38);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            NoteEasterEggCreationTriggerFetcher noteEasterEggCreationTriggerFetcher = (NoteEasterEggCreationTriggerFetcher) AbstractC29061Hl.A06(this.A00, 83155);
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = noteEasterEggCreationTriggerFetcher.A00(c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
            noteEasterEggManager = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            noteEasterEggManager = (NoteEasterEggManager) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        List list = (List) objA00;
        synchronized (noteEasterEggManager.A01) {
            noteEasterEggManager.A02 = list;
            c0Es = C0Es.A00;
        }
        return c0Es;
    }
}
