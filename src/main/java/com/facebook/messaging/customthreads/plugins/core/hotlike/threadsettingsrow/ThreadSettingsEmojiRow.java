package com.facebook.messaging.customthreads.plugins.core.hotlike.threadsettingsrow;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import p000X.AbstractC10760Rg;
import p000X.AbstractC143086mX;
import p000X.AbstractC165627oS;
import p000X.AbstractC22363AkO;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C113965Wh;
import p000X.C113975Wi;
import p000X.C146096ru;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C26158CUo;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2IP;
import p000X.C2N6;
import p000X.C32963Fg7;
import p000X.C35533Gtw;
import p000X.C45761zk;
import p000X.C84583wT;
import p000X.EnumC34131dQ;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30126E9m;
import p000X.InterfaceC76673fl;
import p000X.ViewOnClickListenerC34486GaJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ThreadSettingsEmojiRow {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public ThreadSettingsEmojiRow(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A02 = fbUserSession;
        this.A01 = C273318u.A01(context, 83166);
        this.A00 = C273318u.A00(148034);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a A[PHI: r7
      0x011a: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:40:0x0116, B:14:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC30126E9m interfaceC30126E9m, MigColorScheme migColorScheme) {
        ThreadThemeInfo threadThemeInfoA00;
        String str;
        String str2;
        InterfaceC76673fl interfaceC76673fl;
        Drawable drawableA0A;
        ThreadCustomization threadCustomizationBIp;
        ThreadCustomization threadCustomizationBIp2;
        AbstractC22363AkO.A1U(context, fbUserSession, interfaceC30126E9m, migColorScheme);
        C273418w c273418wA00 = C273518x.A00(100075);
        C0M4 c0m4 = this.A01.A00;
        C26158CUo c26158CUo = (C26158CUo) c0m4.get();
        C273418w.A0G(c26158CUo.A03);
        if (threadSummary != null) {
            CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
            C24750yX.A0C(compositeThreadThemeInfoAfc);
            threadThemeInfoA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoAfc);
        } else {
            threadThemeInfoA00 = null;
        }
        int iA03 = ((C84583wT) C273418w.A0D(c26158CUo.A02)).A03(migColorScheme, threadThemeInfoA00);
        if (iA03 == 0) {
            C273418w.A0G(this.A00);
            iA03 = -16089857;
        }
        C26158CUo c26158CUo2 = (C26158CUo) c0m4.get();
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        if (threadSummary == null || (threadCustomizationBIp2 = threadSummary.BIp()) == null) {
            str = null;
            if (threadSummary == null) {
                str2 = null;
            }
            interfaceC76673fl = c26158CUo2.A00.A00.A00;
            if ((((C113975Wi) C1C7.A03(interfaceC76673fl, fbUserSession, 67754)).A01() || str2 == null || str2.length() == 0 || (drawableA0A = ((C146096ru) C1C7.A03(interfaceC76673fl, fbUserSession, 67751)).A00(null, str)) == null) && (str == null || str.length() == 0 || (drawableA0A = ((C2IP) AbstractC165627oS.A0y(c26158CUo2.A01)).Alc(str, AbstractC143086mX.A00)) == null)) {
            }
            GS9 gs9A00 = GS9.A00();
            gs9A00.A05(C18N.A0t(context, 2132034325));
            gs9A00.A02 = FND.A2d;
            gs9A00.A00 = -261179310L;
            C2N6.A07(drawableA0A, "drawable");
            C32963Fg7 c32963Fg7 = new C32963Fg7();
            C2N6.A07(drawableA0A, "drawable");
            c32963Fg7.A00 = drawableA0A;
            if (drawableA0A != null) {
                throw AnonymousClass001.A0O();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gs9A00.A03 = c32963Fg7;
            gs9A00.A05 = new GL2(drawableA0A, null, null, null, null);
            gs9A00.A01 = new ViewOnClickListenerC34486GaJ(2, c273418wA00, interfaceC30126E9m, fbUserSession, threadSummary, this);
            gs9A00.A0C = AbstractC10760Rg.A0b((threadSummary == null || (threadCustomizationBIp = threadSummary.BIp()) == null) ? null : threadCustomizationBIp.A02, C18N.A0t(context, 2132034325), ' ');
            return new C35533Gtw(gs9A00);
        }
        str = threadCustomizationBIp2.A02;
        ThreadCustomization threadCustomizationBIp3 = threadSummary.BIp();
        if (threadCustomizationBIp3 != null) {
            str2 = threadCustomizationBIp3.A01;
        }
        interfaceC76673fl = c26158CUo2.A00.A00.A00;
        drawableA0A = ((C113975Wi) C1C7.A03(interfaceC76673fl, fbUserSession, 67754)).A01() ? c45761zkA0O.A0A(EnumC34131dQ.A4h, iA03) : c45761zkA0O.A0A(EnumC34131dQ.A4h, iA03);
        GS9 gs9A002 = GS9.A00();
        gs9A002.A05(C18N.A0t(context, 2132034325));
        gs9A002.A02 = FND.A2d;
        gs9A002.A00 = -261179310L;
        C2N6.A07(drawableA0A, "drawable");
        C32963Fg7 c32963Fg72 = new C32963Fg7();
        C2N6.A07(drawableA0A, "drawable");
        c32963Fg72.A00 = drawableA0A;
        if (drawableA0A != null) {
        }
    }
}
