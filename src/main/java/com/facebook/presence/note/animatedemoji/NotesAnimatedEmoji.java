package com.facebook.presence.note.animatedemoji;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass000;
import p000X.C02M;
import p000X.C05B;
import p000X.C0CQ;
import p000X.C0M4;
import p000X.C120335lm;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2IN;
import p000X.InterfaceC77103i2;

/* loaded from: classes3.dex */
public final class NotesAnimatedEmoji {
    public boolean A00;
    public final C273418w A02 = C273518x.A00(66287);
    public final C273418w A03 = C273518x.A00(65842);
    public final C273418w A01 = C273518x.A00(82586);
    public final List A04 = new ArrayList();

    public static final List A00(NotesAnimatedEmoji notesAnimatedEmoji, String str) {
        int i;
        C02M.A05("NotesAnimatedEmoji.getEmojis", -380239279);
        try {
            C0M4 c0m4 = notesAnimatedEmoji.A02.A00;
            List listAlg = ((InterfaceC77103i2) c0m4.get()).Alg(str);
            if (listAlg.isEmpty()) {
                String strA03 = ((C2IN) C273418w.A0D(notesAnimatedEmoji.A03)).A03(str);
                listAlg = strA03 != null ? ((InterfaceC77103i2) c0m4.get()).Alg(strA03) : C17700kr.A00;
                i = -1046118588;
            } else {
                i = -1850331598;
            }
            C02M.A00(i);
            return listAlg;
        } catch (Throwable th) {
            C02M.A00(-1600231864);
            throw th;
        }
    }

    public final Uri A01(FbUserSession fbUserSession, String str, Function1 function1) {
        String strA00;
        C24750yX.A0I(fbUserSession, str);
        C02M.A05("NotesAnimatedEmoji.getAnimatedEmojiFileUri", -1675953038);
        try {
            Emoji emoji = (Emoji) AbstractC12100Xa.A0V(A00(this, str));
            if (emoji == null || (strA00 = emoji.A00()) == null) {
                C02M.A00(977341076);
                return null;
            }
            Uri uriA01 = ((C120335lm) C273418w.A0D(this.A01)).A01(strA00, function1);
            C02M.A00(1925659167);
            return uriA01;
        } catch (Throwable th) {
            C02M.A00(855458282);
            throw th;
        }
    }

    public final boolean A02(FbUserSession fbUserSession, String str) {
        String strA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str, 1);
        Emoji emoji = (Emoji) AbstractC12100Xa.A0V(A00(this, str));
        if (emoji != null && (strA00 = emoji.A00()) != null) {
            this.A01.A00.get();
            if (C120335lm.A00(strA00) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean A03(String str) {
        C24750yX.A0G(str, 1);
        if (!((InterfaceC77103i2) this.A02.A00.get()).Bbq(str, 1)) {
            return false;
        }
        if (str.length() != 0) {
            return (C05B.A00(str.charAt(0)) || C05B.A00(C0CQ.A00(str))) ? false : true;
        }
        throw new NoSuchElementException(AnonymousClass000.A00(34));
    }
}
