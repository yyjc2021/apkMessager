package com.facebook.messaging.customthreads.plugins.core.theme.threadsettingsrow;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import p000X.A4p;
import p000X.AbstractC114135Xg;
import p000X.AbstractC93764aE;
import p000X.C0C4;
import p000X.C0CS;
import p000X.C0DB;
import p000X.C0M4;
import p000X.C113965Wh;
import p000X.C18N;
import p000X.C1TD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C31759Es8;
import p000X.C32963Fg7;
import p000X.C33291be;
import p000X.C35533Gtw;
import p000X.C37066Hhz;
import p000X.C41201r9;
import p000X.C5O9;
import p000X.ECS;
import p000X.EnumC84453wE;
import p000X.FND;
import p000X.G3U;
import p000X.GCN;
import p000X.GL2;
import p000X.GS9;
import p000X.GaD;
import p000X.InterfaceC30126E9m;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ThreadSettingsChangeThemeRow {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public ThreadSettingsChangeThemeRow(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(67388);
        this.A01 = C273318u.A00(69528);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String A00(C5O9 c5o9, EnumC84453wE enumC84453wE) {
        if (c5o9 != 0) {
            ECS ecs = (ECS) c5o9;
            if (C18N.A04(ecs) != 0) {
                int i = 0;
                while (true) {
                    if (i >= C18N.A04(ecs)) {
                        break;
                    }
                    if (C24750yX.areEqual(AbstractC114135Xg.A03(ecs.mResultSet.getInteger(i, 8)), enumC84453wE.text)) {
                        String string = ecs.mResultSet.getString(i, 13);
                        if (string != null) {
                            return string;
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C35533Gtw A01(Context context, ThreadSummary threadSummary, InterfaceC30126E9m interfaceC30126E9m, MigColorScheme migColorScheme, C31759Es8 c31759Es8) {
        int[] iArrA01;
        Uri uriA04;
        G3U g3u;
        AbstractC93764aE.A0j(1, context, interfaceC30126E9m, migColorScheme);
        C24750yX.A0G(c31759Es8, 4);
        C0M4 c0m4 = this.A01.A00;
        A4p a4p = (A4p) c0m4.get();
        Object objA00 = c31759Es8.A00();
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if ((threadKey.A15() || ((C41201r9) C273418w.A0D(a4p.A01)).A07(threadKey)) && objA00 != null) {
                ECS ecs = (ECS) objA00;
                if (C18N.A04(ecs) != 0) {
                    ImmutableList immutableListA02 = AbstractC114135Xg.A02(ecs.mResultSet.getString(0, 34));
                    if (C0DB.A01(immutableListA02)) {
                        iArrA01 = new int[]{ECS.A00(ecs, 0, 4) != -1 ? ECS.A00(ecs, 0, 4) : A4p.A00(a4p, migColorScheme)};
                    } else {
                        iArrA01 = C1TD.A04(immutableListA02);
                        C24750yX.A0F(iArrA01);
                    }
                } else {
                    iArrA01 = A4p.A01(a4p, threadSummary, migColorScheme);
                }
            }
        }
        A4p a4p2 = (A4p) c0m4.get();
        C5O9 c5o9A00 = c31759Es8.A00();
        if (threadSummary != null) {
            ThreadKey threadKey2 = threadSummary.A0i;
            if (threadKey2.A15() || ((C41201r9) C273418w.A0D(a4p2.A01)).A07(threadKey2)) {
                String strA00 = A00(c5o9A00, EnumC84453wE.A03);
                String strA002 = A00(c5o9A00, EnumC84453wE.A02);
                C33291be c33291be = new C33291be();
                c33291be.A01 = strA00;
                c33291be.A00 = strA002;
                String str = (String) migColorScheme.CsK(c33291be.A00());
                if (str.length() != 0) {
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                } else {
                    uriA04 = null;
                }
            } else {
                C273418w.A0G(a4p2.A04);
                CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
                C24750yX.A0C(compositeThreadThemeInfoAfc);
                ThreadThemeInfo threadThemeInfoA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoAfc);
                if (threadThemeInfoA00 != null) {
                    uriA04 = threadThemeInfoA00.A0Z;
                }
            }
        }
        float fA00 = C0CS.A00(context, 12.0f);
        float fA002 = C0CS.A00(context, 4.0f);
        float fA003 = C0CS.A00(context, 4.0f);
        int iBHB = migColorScheme.BHB();
        C24750yX.A0G(iArrA01, 1);
        C37066Hhz c37066Hhz = new C37066Hhz();
        Paint paint = new Paint(5);
        c37066Hhz.A04 = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint paint2 = new Paint(5);
        c37066Hhz.A03 = paint2;
        paint2.setStyle(style);
        paint2.setColor(iBHB);
        c37066Hhz.A05 = iArrA01;
        c37066Hhz.A01 = fA00;
        c37066Hhz.A00 = fA002;
        c37066Hhz.A02 = fA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GS9 gs9A00 = GS9.A00();
        C273418w.A0G(this.A00);
        gs9A00.A05(C18N.A0t(context, 2132034324));
        gs9A00.A02 = FND.A2b;
        gs9A00.A00 = -233029702L;
        gs9A00.A01 = new GaD(6, interfaceC30126E9m, threadSummary, this);
        if (uriA04 != null) {
            gs9A00.A07 = new GCN(c37066Hhz, uriA04);
            g3u = new G3U();
            g3u.A03 = true;
            g3u.A01 = uriA04;
        } else {
            C32963Fg7 c32963Fg7 = new C32963Fg7();
            c32963Fg7.A00 = c37066Hhz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            gs9A00.A03 = c32963Fg7;
            g3u = new G3U();
        }
        g3u.A00 = c37066Hhz;
        gs9A00.A05 = new GL2(g3u);
        return new C35533Gtw(gs9A00);
    }
}
