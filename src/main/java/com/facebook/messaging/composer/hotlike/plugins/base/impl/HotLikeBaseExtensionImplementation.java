package com.facebook.messaging.composer.hotlike.plugins.base.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import p000X.AbstractC165627oS;
import p000X.C0M4;
import p000X.C136706ay;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C2IP;
import p000X.EBB;
import p000X.InterfaceC161457h9;
import p000X.InterfaceC77103i2;

/* loaded from: classes5.dex */
public final class HotLikeBaseExtensionImplementation {
    public boolean A00;
    public String A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C136706ay A07;
    public final InterfaceC161457h9 A08;
    public final Context A09;
    public final EBB A0A;

    public HotLikeBaseExtensionImplementation(Context context, FbUserSession fbUserSession, C136706ay c136706ay, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 2);
        C24750yX.A0G(c136706ay, 3);
        C24750yX.A0G(interfaceC161457h9, 4);
        C24750yX.A0G(fbUserSession, 5);
        this.A09 = context;
        this.A0A = ebb;
        this.A07 = c136706ay;
        this.A08 = interfaceC161457h9;
        this.A02 = fbUserSession;
        this.A03 = C273518x.A00(66287);
        this.A04 = C273518x.A00(65727);
        this.A05 = C273318u.A00(148049);
        this.A06 = C27791Ba.A00(context, 69572);
    }

    public static final void A00(HotLikeBaseExtensionImplementation hotLikeBaseExtensionImplementation, String str) {
        Drawable drawableAlb;
        String strA00;
        if (!C24750yX.areEqual(str, hotLikeBaseExtensionImplementation.A01) || hotLikeBaseExtensionImplementation.A00) {
            hotLikeBaseExtensionImplementation.A01 = str;
            hotLikeBaseExtensionImplementation.A00 = false;
            boolean z = str == null || str.length() == 0;
            C0M4 c0m4 = hotLikeBaseExtensionImplementation.A03.A00;
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) ((InterfaceC77103i2) c0m4.get()), str);
            if (basicEmojiA03 == null) {
                if (!z) {
                    C273418w.A06(hotLikeBaseExtensionImplementation.A04).softReport("HotLikeBaseExtensionImplementation", "Composer emoji unavailable", new Throwable(str));
                }
                strA00 = null;
                if (z || !C18N.A1X(C273418w.A09(hotLikeBaseExtensionImplementation.A05), 36314712991867599L)) {
                    drawableAlb = null;
                } else {
                    InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c0m4.get();
                    Context context = hotLikeBaseExtensionImplementation.A09;
                    drawableAlb = interfaceC77103i2.Ald(context, str, AbstractC165627oS.A03(context));
                }
            } else {
                drawableAlb = ((InterfaceC77103i2) c0m4.get()).Alb(basicEmojiA03, AbstractC165627oS.A03(hotLikeBaseExtensionImplementation.A09));
                strA00 = basicEmojiA03.A00();
            }
            hotLikeBaseExtensionImplementation.A0A.D0c(strA00, drawableAlb);
        }
    }
}
