package com.facebook.messaging.avatar.hotlike.plugins.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import p000X.AbstractC165627oS;
import p000X.AbstractC18130li;
import p000X.AbstractC29061Hl;
import p000X.AbstractC36448HTg;
import p000X.AnonymousClass948;
import p000X.BWS;
import p000X.C0M4;
import p000X.C136696ax;
import p000X.C136706ay;
import p000X.C136716az;
import p000X.C141146iw;
import p000X.C146096ru;
import p000X.C18N;
import p000X.C18P;
import p000X.C21369AIz;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C2IP;
import p000X.EBB;
import p000X.InterfaceC161457h9;
import p000X.InterfaceC77103i2;

/* loaded from: classes5.dex */
public final class HotLikeAvatarExtensionImplementation {
    public Drawable A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C136706ay A07;
    public final InterfaceC161457h9 A08;
    public final AnonymousClass948 A09;
    public final C136716az A0A;
    public final EBB A0B;

    public HotLikeAvatarExtensionImplementation(Context context, FbUserSession fbUserSession, C136716az c136716az, C136706ay c136706ay, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 2);
        C24750yX.A0G(c136706ay, 3);
        C24750yX.A0G(c136716az, 4);
        C24750yX.A0G(interfaceC161457h9, 5);
        this.A01 = context;
        this.A0B = ebb;
        this.A07 = c136706ay;
        this.A0A = c136716az;
        this.A08 = interfaceC161457h9;
        this.A02 = fbUserSession;
        this.A04 = C273518x.A00(66287);
        this.A05 = C273318u.A00(148049);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67751);
        this.A06 = C27791Ba.A00(context, 69572);
        AnonymousClass948 anonymousClass948 = new AnonymousClass948(this, 0);
        this.A09 = anonymousClass948;
        ((AbstractC36448HTg) C272118f.A01(67689)).A09(anonymousClass948);
    }

    public static final void A00(Drawable drawable, HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation, String str) {
        Drawable drawable2 = hotLikeAvatarExtensionImplementation.A00;
        if ((drawable2 instanceof C141146iw) && (drawable instanceof C141146iw) && C24750yX.areEqual(((C141146iw) drawable2).A08, ((C141146iw) drawable).A08)) {
            return;
        }
        hotLikeAvatarExtensionImplementation.A00 = drawable;
        hotLikeAvatarExtensionImplementation.A0B.D0c(str, drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation, String str) {
        boolean z;
        Drawable drawableAlb;
        String strA00;
        if (str != null) {
            z = str.length() == 0;
        }
        C0M4 c0m4 = hotLikeAvatarExtensionImplementation.A04.A00;
        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) ((InterfaceC77103i2) c0m4.get()), str);
        if (basicEmojiA03 == null) {
            if (!z) {
                C18P.A0O().softReport("HotLikeAvatarExtensionImplementation", "Composer emoji unavailable", new Throwable(str));
            }
            strA00 = null;
            if (z || !C18N.A1X(C273418w.A09(hotLikeAvatarExtensionImplementation.A05), 36314712991867599L)) {
                drawableAlb = null;
            } else {
                InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c0m4.get();
                Context context = hotLikeAvatarExtensionImplementation.A01;
                drawableAlb = interfaceC77103i2.Ald(context, str, AbstractC165627oS.A03(context));
            }
        } else {
            drawableAlb = ((InterfaceC77103i2) c0m4.get()).Alb(basicEmojiA03, hotLikeAvatarExtensionImplementation.A01.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009));
            strA00 = basicEmojiA03.A00();
        }
        A00(drawableAlb, hotLikeAvatarExtensionImplementation, strA00);
    }

    public static final void A02(HotLikeAvatarExtensionImplementation hotLikeAvatarExtensionImplementation, String str, String str2) {
        if (str2 == null || AbstractC18130li.A0Q(str2) || !hotLikeAvatarExtensionImplementation.A03()) {
            A01(hotLikeAvatarExtensionImplementation, str);
            return;
        }
        C0M4 c0m4 = hotLikeAvatarExtensionImplementation.A03.A00;
        C141146iw c141146iwA00 = ((C146096ru) c0m4.get()).A00(null, str);
        if (c141146iwA00 != null) {
            BWS bwsA01 = ((C146096ru) c0m4.get()).A01(str);
            A00(c141146iwA00, hotLikeAvatarExtensionImplementation, bwsA01 != null ? bwsA01.label : null);
        }
        ((C146096ru) c0m4.get()).A03(new C21369AIz(hotLikeAvatarExtensionImplementation, str), str);
    }

    public final boolean A03() {
        if (this.A0A.A00.A0K == ComposerInitParamsSpec$ComposerLaunchSource.A05) {
            if (!ThreadKey.A0v(((C136696ax) this.A08).A00.A0I != null ? r0.A01 : null)) {
                return true;
            }
        }
        this.A00 = null;
        return false;
    }
}
