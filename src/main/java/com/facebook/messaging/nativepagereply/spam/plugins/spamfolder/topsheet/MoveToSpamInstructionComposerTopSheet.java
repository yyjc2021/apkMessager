package com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC30254EFd;
import p000X.AbstractC43861wL;
import p000X.AnonymousClass277;
import p000X.C0DK;
import p000X.C0RG;
import p000X.C1287564u;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C28u;
import p000X.C29T;
import p000X.C29V;
import p000X.C29X;
import p000X.C29Y;
import p000X.C2H1;
import p000X.C41681s6;
import p000X.C61682qx;
import p000X.C61692qy;
import p000X.EBB;
import p000X.EFW;
import p000X.EnumC49722Gy;
import p000X.ViewOnClickListenerC34488GaM;

/* loaded from: classes7.dex */
public final class MoveToSpamInstructionComposerTopSheet {
    public LithoView A00;
    public ThreadViewColorScheme A01;

    public static final void A00(Context context, FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey, MoveToSpamInstructionComposerTopSheet moveToSpamInstructionComposerTopSheet) {
        MigColorScheme migColorScheme;
        if (threadKey != null) {
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            ThreadViewColorScheme threadViewColorScheme = moveToSpamInstructionComposerTopSheet.A01;
            if (threadViewColorScheme == null || (migColorScheme = threadViewColorScheme.A0E) == null) {
                return;
            }
            String strA0t = C18N.A0t(context, 2132027041);
            String strA0t2 = C18N.A0t(context, 2132027040);
            ViewOnClickListenerC34488GaM viewOnClickListenerC34488GaM = new ViewOnClickListenerC34488GaM(2, c41681s6A0L, migColorScheme, ebb, moveToSpamInstructionComposerTopSheet, fbUserSession, threadKey);
            EFW efwA0p = AbstractC165627oS.A0p();
            Context contextA00 = C41681s6.A00(c41681s6A0L);
            Integer num = C0RG.A00;
            AbstractC30254EFd abstractC30254EFdA00 = efwA0p.A00(contextA00, viewOnClickListenerC34488GaM, C29V.A07, migColorScheme, num, strA0t2);
            C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA00, strA0t);
            c0dkA0D.A03(" ");
            AbstractC165617oR.A15(c0dkA0D, strA0t2, abstractC30254EFdA00, 33);
            SpannableString spannableStringA00 = c0dkA0D.A00();
            C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
            C24750yX.A0G(c41681s6A0L, 0);
            C1287564u c1287564u = new C1287564u(c41681s6A0L);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
            c1287564u.A08(anonymousClass277, migColorScheme.Aw9());
            c1287564u.A07(anonymousClass277, 0.5f);
            c26uA01.A1U(c1287564u.A01());
            C29T c29t = C29T.A04;
            C29V c29v = C29V.A0B;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(null, num, C28u.CENTER, 1);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(16.0d);
            C26T c26tA0X = AbstractC165607oQ.A0X(c26uA01, new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61682qx.A00(AbstractC22362AkN.A0W(c29xA01, AbstractC165607oQ.A0s(C0RG.A1G, 0, jDoubleToRawLongBits), 0, AbstractC165627oS.A0G()), C0RG.A02, 0, jDoubleToRawLongBits), C0RG.A03, 0, Double.doubleToRawLongBits(4.0d)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, spannableStringA00, null, spannableStringA00, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
            LithoView lithoView = moveToSpamInstructionComposerTopSheet.A00;
            if (lithoView != null) {
                lithoView.A10(c26tA0X);
            }
        }
    }
}
