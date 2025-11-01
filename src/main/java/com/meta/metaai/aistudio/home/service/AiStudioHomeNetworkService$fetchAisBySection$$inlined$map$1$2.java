package com.meta.metaai.aistudio.home.service;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C40355JAy;
import p000X.C40907JXk;
import p000X.C41610JkQ;
import p000X.C41908JrX;
import p000X.C41974Jss;
import p000X.C43307Kcp;
import p000X.EnumC39956Ixd;
import p000X.HT4;
import p000X.I9D;
import p000X.I9E;
import p000X.I9F;
import p000X.I9G;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.InterfaceC60216UDy;
import p000X.JGU;
import p000X.JGX;
import p000X.L1J;
import p000X.L1K;
import p000X.L1L;
import p000X.L1M;
import p000X.L1N;
import p000X.L28;
import p000X.L2E;
import p000X.TSj;
import p000X.U5H;

/* loaded from: classes8.dex */
public final class AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2 implements InterfaceC17470kT {
    public final /* synthetic */ C41610JkQ A00;
    public final /* synthetic */ Integer A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ InterfaceC17470kT A04;
    public final /* synthetic */ boolean A05;

    public AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2(C41610JkQ c41610JkQ, Integer num, String str, String str2, InterfaceC17470kT interfaceC17470kT, boolean z) {
        this.A04 = interfaceC17470kT;
        this.A01 = num;
        this.A05 = z;
        this.A00 = c41610JkQ;
        this.A02 = str;
        this.A03 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0105 A[PHI: r8 r13
      0x0105: PHI (r8v11 java.lang.Object) = (r8v7 java.lang.Object), (r8v15 java.lang.Object) binds: [B:141:0x013e, B:125:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r13v5 X.UDy) = (r13v2 X.UDy), (r13v6 X.UDy) binds: [B:141:0x013e, B:125:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0141 A[PHI: r13
      0x0141: PHI (r13v3 X.UDy) = (r13v2 X.UDy), (r13v5 X.UDy), (r13v5 X.UDy) binds: [B:141:0x013e, B:127:0x0112, B:129:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0146  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        EnumC39956Ixd enumC39956Ixd;
        C41974Jss c41974Jss;
        Object obj2;
        InterfaceC60216UDy interfaceC60216UDyA01;
        L28 l28A0h;
        L2E l2eA0i;
        C40355JAy c40355JAyA00;
        if (C43307Kcp.A01(30, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(this, interfaceC09350Kg, 30);
            }
        }
        Object obj3 = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            InterfaceC17470kT interfaceC17470kT = this.A04;
            JGU jgu = (JGU) obj;
            if (jgu instanceof C25860CHg) {
                Object obj4 = (L1N) JGU.A01(jgu);
                if (obj4 != null) {
                    obj2 = (L1M) ((HT4) obj4).A0L(-1031102882, I9G.class, -339318618);
                    if (obj2 != null) {
                        ImmutableList immutableListA0b = ((HT4) obj2).A0b(-2019296884, I9E.class);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                        Iterator<E> it = immutableListA0b.iterator();
                        while (it.hasNext()) {
                            L1J l1j = (L1J) ((HT4) ((L1K) it.next())).A0T(I9D.class, 1906883062);
                            if (l1j != null && (l2eA0i = AbstractC36439HSu.A0i(l1j)) != null && (c40355JAyA00 = JGX.A00(l2eA0i, null, null, false)) != null) {
                                arrayListA0y.add(c40355JAyA00);
                            }
                        }
                        interfaceC60216UDyA01 = TSj.A01(arrayListA0y);
                        if (interfaceC60216UDyA01 != null) {
                            L1L l1l = (L1L) ((HT4) obj2).A0S(I9F.class, -120044658);
                            C41908JrX c41908JrXA00 = (l1l == null || (l28A0h = AbstractC36439HSu.A0h(l1l)) == null) ? C41908JrX.A00() : C41610JkQ.A01(l28A0h);
                            c41974Jss = new C41974Jss(this.A02 != null ? EnumC39956Ixd.A07 : EnumC39956Ixd.A09, c41908JrXA00, null, this.A03, null, interfaceC60216UDyA01, U5H.A01);
                        }
                    }
                } else {
                    obj2 = null;
                }
                interfaceC60216UDyA01 = U5H.A01;
                if (obj2 != null) {
                }
            } else {
                C24750yX.A0K(jgu, "null cannot be cast to non-null type com.meta.kotlin.Try.Failure<com.meta.metaai.shared.graphql.GraphQLError>");
                String string = ((C39433Iox) jgu).A00.toString();
                if (this.A02 == null) {
                    int iIntValue = this.A01.intValue();
                    if (iIntValue == 1) {
                        int i3 = this.A05 ? 921181636 : 921181739;
                        C41610JkQ c41610JkQ = this.A00;
                        ((C40907JXk) c41610JkQ.A02.getValue()).A00(i3, "fetch_view_all_characters_start_failed");
                        QuickPerformanceLogger quickPerformanceLogger = ((C40907JXk) c41610JkQ.A02.getValue()).A00;
                        if (quickPerformanceLogger != null) {
                            quickPerformanceLogger.markerAnnotate(i3, "error", string);
                        }
                    } else if (iIntValue != 0) {
                        throw C18N.A16();
                    }
                    enumC39956Ixd = EnumC39956Ixd.A02;
                } else {
                    enumC39956Ixd = EnumC39956Ixd.A05;
                }
                String str = this.A03;
                C41908JrX c41908JrX = new C41908JrX(null, null, false, false, null, string);
                U5H u5h = U5H.A01;
                c41974Jss = new C41974Jss(enumC39956Ixd, c41908JrX, null, str, null, u5h, u5h);
            }
            c43307Kcp.A00 = 1;
            if (interfaceC17470kT.emit(c41974Jss, c43307Kcp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }
}
