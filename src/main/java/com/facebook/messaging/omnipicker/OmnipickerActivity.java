package com.facebook.messaging.omnipicker;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.omnipicker.plugins.threadhostprovider.defaults.forfragment.DefaultThreadHostForFragmentProvider;
import com.facebook.messaging.omnipicker.plugins.threadhostprovider.defaults.forthreadkey.DefaultThreadHostForThreadKeyProvider;
import com.facebook.messaging.omnipicker.plugins.threadhostprovider.msys.forfragment.MsysThreadHostForFragmentProvider;
import com.facebook.messaging.omnipicker.plugins.threadhostprovider.msys.forthreadkey.MsysThreadHostForThreadKeyProvider;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.systrace.Systrace;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33602FsK;
import p000X.AbstractC33603FsL;
import p000X.AbstractC34101dM;
import p000X.AbstractC34501e4;
import p000X.AbstractC93734aB;
import p000X.C02M;
import p000X.C0A7;
import p000X.C0A8;
import p000X.C0CT;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C126565xc;
import p000X.C141006ie;
import p000X.C141106is;
import p000X.C143516nI;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C22408Al8;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C2S9;
import p000X.C30607EVz;
import p000X.C32791Fbu;
import p000X.C32820Fch;
import p000X.C33664FtS;
import p000X.C33665FtT;
import p000X.C34231dc;
import p000X.C34251de;
import p000X.C35211fZ;
import p000X.C35242Gob;
import p000X.C36453HTn;
import p000X.C3S7;
import p000X.C41161r5;
import p000X.C4H2;
import p000X.C81163pn;
import p000X.D8Q;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.EN4;
import p000X.EnumC28021Bz;
import p000X.EnumC32536FOm;
import p000X.FLD;
import p000X.G8I;
import p000X.G8J;
import p000X.GzD;
import p000X.HNH;
import p000X.HOM;
import p000X.HRH;
import p000X.InterfaceC877446q;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class OmnipickerActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C41161r5 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public ThreadKey A05;
    public C30607EVz A06;
    public HRH A07;
    public final HOM A0A = new GzD(this);
    public final C0M4 A09 = C271818c.A00(82842);
    public final InterfaceC877446q A08 = new EN4(this, 4);
    public final HNH A0B = new HNH() { // from class: X.GnQ
        @Override // p000X.HNH
        public final void BQu(ThreadKey threadKey, ThreadKey threadKey2) {
            OmnipickerActivity omnipickerActivity = this.A00;
            if (omnipickerActivity.A05 == threadKey) {
                omnipickerActivity.A05 = threadKey2;
                OmnipickerActivity.A1A(threadKey2, omnipickerActivity);
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:120:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125 A[Catch: Exception -> 0x026d, all -> 0x0273, TryCatch #3 {Exception -> 0x026d, blocks: (B:46:0x00d3, B:48:0x00d7, B:50:0x00dd, B:58:0x00f7, B:60:0x010f, B:62:0x0127, B:61:0x0125, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f1), top: B:152:0x00d3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0132 A[Catch: all -> 0x02a8, TRY_LEAVE, TryCatch #5 {all -> 0x02a8, blocks: (B:43:0x00c3, B:45:0x00c7, B:63:0x0129, B:126:0x0274, B:145:0x02a4, B:146:0x02a7, B:64:0x012c, B:66:0x0132, B:115:0x0250, B:117:0x0258, B:142:0x0299, B:75:0x017f, B:77:0x0184, B:93:0x01dc, B:97:0x01e7, B:133:0x0282, B:98:0x01ea, B:100:0x01ee, B:112:0x0247, B:78:0x0190, B:80:0x0194, B:82:0x019a, B:90:0x01b4, B:92:0x01bc, B:95:0x01e1, B:96:0x01e5, B:83:0x019f, B:85:0x01a5, B:87:0x01a9, B:88:0x01ae, B:130:0x027e, B:131:0x0280, B:46:0x00d3, B:48:0x00d7, B:50:0x00dd, B:58:0x00f7, B:60:0x010f, B:62:0x0127, B:61:0x0125, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f1, B:123:0x026e, B:124:0x0272, B:67:0x013a, B:69:0x0140, B:71:0x0144, B:73:0x014a, B:74:0x0166, B:140:0x0297, B:101:0x01f6, B:107:0x0234, B:111:0x0241, B:137:0x028f, B:138:0x0295), top: B:155:0x00c3, inners: #0, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017f A[Catch: all -> 0x02a8, TRY_ENTER, TryCatch #5 {all -> 0x02a8, blocks: (B:43:0x00c3, B:45:0x00c7, B:63:0x0129, B:126:0x0274, B:145:0x02a4, B:146:0x02a7, B:64:0x012c, B:66:0x0132, B:115:0x0250, B:117:0x0258, B:142:0x0299, B:75:0x017f, B:77:0x0184, B:93:0x01dc, B:97:0x01e7, B:133:0x0282, B:98:0x01ea, B:100:0x01ee, B:112:0x0247, B:78:0x0190, B:80:0x0194, B:82:0x019a, B:90:0x01b4, B:92:0x01bc, B:95:0x01e1, B:96:0x01e5, B:83:0x019f, B:85:0x01a5, B:87:0x01a9, B:88:0x01ae, B:130:0x027e, B:131:0x0280, B:46:0x00d3, B:48:0x00d7, B:50:0x00dd, B:58:0x00f7, B:60:0x010f, B:62:0x0127, B:61:0x0125, B:51:0x00e2, B:53:0x00e8, B:55:0x00ec, B:56:0x00f1, B:123:0x026e, B:124:0x0272, B:67:0x013a, B:69:0x0140, B:71:0x0144, B:73:0x014a, B:74:0x0166, B:140:0x0297, B:101:0x01f6, B:107:0x0234, B:111:0x0241, B:137:0x028f, B:138:0x0295), top: B:155:0x00c3, inners: #0, #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A1A(ThreadKey threadKey, OmnipickerActivity omnipickerActivity) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        ThreadViewParams threadViewParams;
        long j2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        HRH hrh;
        HRH hrh2;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        HRH hrh3;
        HRH hrh4;
        ThreadKey threadKeyBIw;
        C0X0 c0x0BH4 = omnipickerActivity.BH4();
        if (C0A8.A01(c0x0BH4)) {
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            NavigationTrigger navigationTrigger = C30607EVz.A1A;
            HRH hrh5 = omnipickerActivity.A07;
            boolean z = false;
            if (hrh5 == null || (threadKeyBIw = hrh5.BIw()) == null || !threadKeyBIw.equals(threadKey)) {
                HRH c35242Gob = null;
                c35242Gob = null;
                C33665FtT c33665FtT = (C33665FtT) C1Y5.A00("com_facebook_messaging_omnipicker_plugins_interfaces_threadhostprovider_forthreadkey_OmnipickerThreadHostForThreadKeyProviderInterfaceSpec", "All", new Object[]{omnipickerActivity, threadKey, hrh5, navigationTrigger, omnipickerActivity.A00});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C32820Fch c32820Fch = c33665FtT.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c32820Fch.A07;
                c1ye.A05("messaging.omnipicker.threadhostprovider.forthreadkey.OmnipickerThreadHostForThreadKeyProviderInterfaceSpec", "createThreadHost");
                try {
                    if (c32820Fch.A0A == null) {
                        atomicIntegerA15.getAndIncrement();
                        C1YE c1ye2 = c32820Fch.A07;
                        c1ye2.A02("messaging.omnipicker.threadhostprovider.msys.forthreadkey.MsysThreadHostForThreadKeyProvider");
                        try {
                            try {
                                C4H2 c4h2 = c32820Fch.A02;
                                if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.omnipicker.plugins.threadhostprovider.msys.OmnipickerThreadhostproviderMsysKillSwitch")) == null) {
                                    int i2 = C1Y5.A00;
                                    zA002 = (AbstractC33603FsL.A00 != i2 || (bool2 = AbstractC33603FsL.A01) == null) ? AbstractC33603FsL.A00(c1ye2, atomicIntegerA15, i2) : bool2.booleanValue();
                                } else {
                                    zA002 = boolBZU2.booleanValue();
                                }
                                if (zA002) {
                                    FbUserSession fbUserSession = c32820Fch.A01;
                                    Context context = c32820Fch.A00;
                                    ThreadKey threadKey2 = c32820Fch.A03;
                                    C24750yX.A0G(fbUserSession, 0);
                                    if (C126565xc.A00(threadKey2, (C126565xc) AbstractC272018e.A05(100098))) {
                                        C24750yX.A0G(context, 2);
                                        MsysThreadHostForThreadKeyProvider msysThreadHostForThreadKeyProvider = new MsysThreadHostForThreadKeyProvider();
                                        msysThreadHostForThreadKeyProvider.A02 = threadKey2;
                                        msysThreadHostForThreadKeyProvider.A00 = context;
                                        msysThreadHostForThreadKeyProvider.A01 = fbUserSession;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c32820Fch.A05 = msysThreadHostForThreadKeyProvider;
                                        obj4 = C1Y5.A02;
                                    } else {
                                        obj4 = C1Y5.A03;
                                    }
                                    c32820Fch.A0A = obj4;
                                    C18P.A17(c1ye2);
                                    obj = c32820Fch.A0A;
                                    obj2 = C1Y5.A03;
                                    try {
                                        try {
                                            if (obj == obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.omnipicker.threadhostprovider.msys.forthreadkey.MsysThreadHostForThreadKeyProvider", "createThreadHost");
                                                MsysThreadHostForThreadKeyProvider msysThreadHostForThreadKeyProvider2 = c32820Fch.A05;
                                                ThreadKey threadKey3 = msysThreadHostForThreadKeyProvider2.A02;
                                                if (threadKey3 != null && msysThreadHostForThreadKeyProvider2.A00 != null) {
                                                    if (threadKey3.A16()) {
                                                        ((C2S9) AbstractC29061Hl.A06(msysThreadHostForThreadKeyProvider2.A01, 65705)).A01(null, Integer.valueOf(ThreadKey.A00(threadKey3.A06)), threadKey3.A0x());
                                                    }
                                                    c35242Gob = new C35242Gob(C143516nI.A00(null, threadKey3, EnumC28021Bz.A1p, ECF.A12(), null, null, null, R.id._name_removed__res_0x7f0b0d25, false));
                                                }
                                                j2 = c1ye.A00;
                                                hrh2 = c35242Gob;
                                                hrh = c35242Gob;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                    hrh = hrh2;
                                                }
                                                if (hrh != null) {
                                                    omnipickerActivity.A07 = hrh;
                                                    z = true;
                                                }
                                            } else {
                                                if (c32820Fch.A09 == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    C1YE c1ye3 = c32820Fch.A07;
                                                    c1ye3.A02("messaging.omnipicker.threadhostprovider.defaults.forthreadkey.DefaultThreadHostForThreadKeyProvider");
                                                    try {
                                                        try {
                                                            C4H2 c4h22 = c32820Fch.A02;
                                                            if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.omnipicker.plugins.threadhostprovider.defaults.OmnipickerThreadhostproviderDefaultsKillSwitch")) == null) {
                                                                int i3 = C1Y5.A00;
                                                                zA00 = (AbstractC33602FsK.A00 != i3 || (bool = AbstractC33602FsK.A01) == null) ? AbstractC33602FsK.A00(c1ye3, atomicIntegerA15, i3) : bool.booleanValue();
                                                            } else {
                                                                zA00 = boolBZU.booleanValue();
                                                            }
                                                            if (zA00 && (!(c32820Fch.A06 instanceof C3S7))) {
                                                                FbUserSession fbUserSession2 = c32820Fch.A01;
                                                                Context context2 = c32820Fch.A00;
                                                                ThreadKey threadKey4 = c32820Fch.A03;
                                                                NavigationTrigger navigationTrigger2 = c32820Fch.A08;
                                                                C24750yX.A0H(fbUserSession2, 1, context2);
                                                                DefaultThreadHostForThreadKeyProvider defaultThreadHostForThreadKeyProvider = new DefaultThreadHostForThreadKeyProvider();
                                                                defaultThreadHostForThreadKeyProvider.A01 = fbUserSession2;
                                                                defaultThreadHostForThreadKeyProvider.A00 = context2;
                                                                defaultThreadHostForThreadKeyProvider.A02 = threadKey4;
                                                                defaultThreadHostForThreadKeyProvider.A03 = navigationTrigger2;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c32820Fch.A04 = defaultThreadHostForThreadKeyProvider;
                                                                obj3 = C1Y5.A02;
                                                            } else {
                                                                obj3 = obj2;
                                                            }
                                                            c32820Fch.A09 = obj3;
                                                            C18P.A17(c1ye3);
                                                        } catch (Exception e) {
                                                            c32820Fch.A09 = obj2;
                                                            throw e;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye3.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (c32820Fch.A09 != obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.omnipicker.threadhostprovider.defaults.forthreadkey.DefaultThreadHostForThreadKeyProvider", "createThreadHost");
                                                    DefaultThreadHostForThreadKeyProvider defaultThreadHostForThreadKeyProvider2 = c32820Fch.A04;
                                                    C35211fZ c35211fZ = (C35211fZ) AbstractC272018e.A05(67794);
                                                    C02M.A05("#create_thread_view_fragment", -1954430699);
                                                    try {
                                                        ThreadViewSurfaceOptions threadViewSurfaceOptions = AbstractC34101dM.A00;
                                                        ThreadKey threadKey5 = defaultThreadHostForThreadKeyProvider2.A02;
                                                        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1p;
                                                        NavigationTrigger navigationTrigger3 = defaultThreadHostForThreadKeyProvider2.A03;
                                                        if (threadKey5 != null) {
                                                            C141006ie c141006ieA0c = ECG.A0c(threadKey5);
                                                            c141006ieA0c.A02(enumC28021Bz);
                                                            c141006ieA0c.A0C = null;
                                                            c141006ieA0c.A09 = navigationTrigger3;
                                                            threadViewParams = new ThreadViewParams(c141006ieA0c);
                                                        } else {
                                                            threadViewParams = null;
                                                        }
                                                        C34231dc c34231dcA05 = C34231dc.A05(threadViewParams, threadViewSurfaceOptions);
                                                        C24750yX.A0G(c34231dcA05, 1);
                                                        C3S7 c3s7 = new C3S7();
                                                        c3s7.A00 = c34231dcA05;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C81163pn c81163pn = c35211fZ.A03.A00;
                                                        if (c81163pn != null) {
                                                            c81163pn.A02("new_thread_view");
                                                        }
                                                        C02M.A00(-1645720798);
                                                        j2 = c1ye.A00;
                                                        hrh = c3s7;
                                                        if (Systrace.A0F(j2)) {
                                                            hrh2 = c3s7;
                                                            C0CT.A00(j2, 820237276);
                                                            hrh = hrh2;
                                                        }
                                                        if (hrh != null) {
                                                        }
                                                    } catch (Throwable th) {
                                                        C02M.A00(491723753);
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (!zA0F) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                }
                            } catch (Exception e3) {
                                c32820Fch.A0A = C1Y5.A03;
                                throw e3;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j = c1ye2.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    } else {
                        obj = c32820Fch.A0A;
                        obj2 = C1Y5.A03;
                        if (obj == obj2) {
                        }
                    }
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            }
            C0M4 c0m4 = omnipickerActivity.A02;
            if (c0m4 != null) {
                C35211fZ c35211fZ2 = (C35211fZ) c0m4.get();
                String str = z ? "add_new_thread_view" : "cached_thread_view";
                C81163pn c81163pn2 = c35211fZ2.A03.A00;
                if (c81163pn2 != null) {
                    c81163pn2.A02(str);
                }
            }
            HRH hrh6 = omnipickerActivity.A07;
            if (hrh6 != null) {
                Fragment fragmentBJG = hrh6.BJG();
                if (!fragmentBJG.isAdded()) {
                    c0a7A0F.A0P(fragmentBJG, R.id._name_removed__res_0x7f0b0d25);
                }
            }
            EnumC28021Bz enumC28021Bz2 = EnumC28021Bz.A1p;
            if (!z && (hrh4 = omnipickerActivity.A07) != null) {
                if (threadKey != null) {
                    C141006ie c141006ieA0c2 = ECG.A0c(threadKey);
                    c141006ieA0c2.A02(enumC28021Bz2);
                    c141006ieA0c2.A0C = null;
                    c141006ieA0c2.A09 = navigationTrigger;
                    c141006ieA0c2.A0A = null;
                    hrh4.D5O(new ThreadViewParams(c141006ieA0c2));
                } else {
                    hrh4.AFw(enumC28021Bz2);
                }
            }
            HRH hrh7 = omnipickerActivity.A07;
            if (hrh7 != null) {
                hrh7.CW8();
                c0a7A0F.A0N(omnipickerActivity.A07.BJG());
            }
            c0a7A0F.A06();
            omnipickerActivity.A05 = threadKey;
            HRH hrh8 = omnipickerActivity.A07;
            if (hrh8 != null) {
                hrh8.DLq(omnipickerActivity.hasWindowFocus());
            }
            if (threadKey == null || (hrh3 = omnipickerActivity.A07) == null) {
                return;
            }
            hrh3.CZn();
        }
    }

    public static void A1B(OmnipickerActivity omnipickerActivity) {
        C0X0 c0x0BH4 = omnipickerActivity.BH4();
        if (omnipickerActivity.A06 == null || !C0A8.A01(c0x0BH4)) {
            return;
        }
        C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
        C30607EVz c30607EVz = omnipickerActivity.A06;
        Preconditions.checkNotNull(c30607EVz);
        c0a7A0F.A0L(c30607EVz);
        c0a7A0F.A06();
        omnipickerActivity.A06 = null;
    }

    public static void A1C(OmnipickerActivity omnipickerActivity) {
        C0X0 c0x0BH4 = omnipickerActivity.BH4();
        if (c0x0BH4.A0T() >= 1) {
            c0x0BH4.A0v();
        } else {
            omnipickerActivity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0094 A[Catch: Exception -> 0x018b, all -> 0x0191, TryCatch #3 {Exception -> 0x018b, blocks: (B:13:0x0059, B:15:0x005d, B:17:0x0063, B:25:0x007d, B:27:0x0086, B:29:0x008f, B:31:0x0096, B:30:0x0094, B:18:0x0068, B:20:0x006e, B:22:0x0072, B:23:0x0077), top: B:105:0x0059, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1 A[Catch: all -> 0x01be, TRY_LEAVE, TryCatch #5 {all -> 0x01be, blocks: (B:10:0x0049, B:12:0x004d, B:28:0x008d, B:32:0x0098, B:84:0x0192, B:100:0x01ba, B:101:0x01bd, B:33:0x009b, B:35:0x00a1, B:67:0x0138, B:69:0x0140, B:97:0x01af, B:37:0x00ba, B:39:0x00be, B:55:0x00fe, B:59:0x0109, B:91:0x01a0, B:60:0x010c, B:62:0x0110, B:64:0x012f, B:13:0x0059, B:15:0x005d, B:17:0x0063, B:25:0x007d, B:27:0x0086, B:29:0x008f, B:31:0x0096, B:30:0x0094, B:18:0x0068, B:20:0x006e, B:22:0x0072, B:23:0x0077, B:81:0x018c, B:82:0x0190, B:36:0x00a9, B:95:0x01ad, B:63:0x0118, B:40:0x00ca, B:42:0x00ce, B:44:0x00d4, B:52:0x00ee, B:54:0x00f7, B:57:0x0103, B:58:0x0107, B:45:0x00d9, B:47:0x00df, B:49:0x00e3, B:50:0x00e8, B:88:0x019c, B:89:0x019e), top: B:113:0x0049, inners: #0, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba A[Catch: all -> 0x01be, TRY_ENTER, TryCatch #5 {all -> 0x01be, blocks: (B:10:0x0049, B:12:0x004d, B:28:0x008d, B:32:0x0098, B:84:0x0192, B:100:0x01ba, B:101:0x01bd, B:33:0x009b, B:35:0x00a1, B:67:0x0138, B:69:0x0140, B:97:0x01af, B:37:0x00ba, B:39:0x00be, B:55:0x00fe, B:59:0x0109, B:91:0x01a0, B:60:0x010c, B:62:0x0110, B:64:0x012f, B:13:0x0059, B:15:0x005d, B:17:0x0063, B:25:0x007d, B:27:0x0086, B:29:0x008f, B:31:0x0096, B:30:0x0094, B:18:0x0068, B:20:0x006e, B:22:0x0072, B:23:0x0077, B:81:0x018c, B:82:0x0190, B:36:0x00a9, B:95:0x01ad, B:63:0x0118, B:40:0x00ca, B:42:0x00ce, B:44:0x00d4, B:52:0x00ee, B:54:0x00f7, B:57:0x0103, B:58:0x0107, B:45:0x00d9, B:47:0x00df, B:49:0x00e3, B:50:0x00e8, B:88:0x019c, B:89:0x019e), top: B:113:0x0049, inners: #0, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A2d(Fragment fragment) {
        Object obj;
        Object obj2;
        long j;
        int i;
        long j2;
        boolean zA0F;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        HRH hrh;
        HRH hrh2;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        super.A2d(fragment);
        if (!(fragment instanceof C30607EVz)) {
            HRH hrh3 = null;
            C33664FtS c33664FtS = (C33664FtS) C1Y5.A00("com_facebook_messaging_omnipicker_plugins_interfaces_threadhostprovider_forfragment_OmnipickerThreadHostForFragmentProviderInterfaceSpec", "All", new Object[]{fragment});
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C32791Fbu c32791Fbu = c33664FtS.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c32791Fbu.A04;
            c1ye.A05("messaging.omnipicker.threadhostprovider.forfragment.OmnipickerThreadHostForFragmentProviderInterfaceSpec", "createThreadHost");
            try {
                if (c32791Fbu.A06 == null) {
                    atomicIntegerA15.getAndIncrement();
                    C1YE c1ye2 = c32791Fbu.A04;
                    c1ye2.A02("messaging.omnipicker.threadhostprovider.msys.forfragment.MsysThreadHostForFragmentProvider");
                    try {
                        try {
                            C4H2 c4h2 = c32791Fbu.A01;
                            if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.omnipicker.plugins.threadhostprovider.msys.OmnipickerThreadhostproviderMsysKillSwitch")) == null) {
                                int i2 = C1Y5.A00;
                                zA002 = (AbstractC33603FsL.A00 != i2 || (bool2 = AbstractC33603FsL.A01) == null) ? AbstractC33603FsL.A00(c1ye2, atomicIntegerA15, i2) : bool2.booleanValue();
                            } else {
                                zA002 = boolBZU2.booleanValue();
                            }
                            if (zA002) {
                                Fragment fragment2 = c32791Fbu.A00;
                                C24750yX.A0G(fragment2, 0);
                                if (fragment2 instanceof C34251de) {
                                    MsysThreadHostForFragmentProvider msysThreadHostForFragmentProvider = new MsysThreadHostForFragmentProvider();
                                    msysThreadHostForFragmentProvider.A00 = fragment2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c32791Fbu.A03 = msysThreadHostForFragmentProvider;
                                    obj4 = C1Y5.A02;
                                } else {
                                    obj4 = C1Y5.A03;
                                }
                                c32791Fbu.A06 = obj4;
                                C18P.A17(c1ye2);
                                obj = c32791Fbu.A06;
                                obj2 = C1Y5.A03;
                                try {
                                    try {
                                        if (obj == obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.omnipicker.threadhostprovider.msys.forfragment.MsysThreadHostForFragmentProvider", "createThreadHost");
                                            Fragment fragment3 = c32791Fbu.A03.A00;
                                            C24750yX.A0K(fragment3, "null cannot be cast to non-null type com.facebook.messaging.msys.thread.fragment.MsysThreadViewFragment");
                                            C35242Gob c35242Gob = new C35242Gob((C34251de) fragment3);
                                            j2 = c1ye.A00;
                                            hrh2 = c35242Gob;
                                            hrh = c35242Gob;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                                hrh = hrh2;
                                            }
                                            this.A07 = hrh3;
                                            if (hrh3 != null) {
                                                hrh3.D2H(this.A0B);
                                                HRH hrh4 = this.A07;
                                                hrh4.D0k(new G8J(this));
                                                C30607EVz c30607EVz = this.A06;
                                                if (c30607EVz != null) {
                                                    c30607EVz.A0N = hrh4;
                                                    hrh4.CxU(new C141106is(c30607EVz));
                                                }
                                                if (this.A00 != null) {
                                                    D8Q d8q = (D8Q) this.A09.get();
                                                    FbUserSession fbUserSession = this.A00;
                                                    C24750yX.A0G(fbUserSession, 0);
                                                    D8Q.A01(d8q, new C22408Al8(7, fbUserSession, d8q));
                                                }
                                            }
                                        } else {
                                            if (c32791Fbu.A05 == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye3 = c32791Fbu.A04;
                                                c1ye3.A02("messaging.omnipicker.threadhostprovider.defaults.forfragment.DefaultThreadHostForFragmentProvider");
                                                try {
                                                    try {
                                                        C4H2 c4h22 = c32791Fbu.A01;
                                                        if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.omnipicker.plugins.threadhostprovider.defaults.OmnipickerThreadhostproviderDefaultsKillSwitch")) == null) {
                                                            int i3 = C1Y5.A00;
                                                            zA00 = (AbstractC33602FsK.A00 != i3 || (bool = AbstractC33602FsK.A01) == null) ? AbstractC33602FsK.A00(c1ye3, atomicIntegerA15, i3) : bool.booleanValue();
                                                        } else {
                                                            zA00 = boolBZU.booleanValue();
                                                        }
                                                        if (zA00) {
                                                            Fragment fragment4 = c32791Fbu.A00;
                                                            C24750yX.A0G(fragment4, 0);
                                                            if (fragment4 instanceof C34231dc) {
                                                                DefaultThreadHostForFragmentProvider defaultThreadHostForFragmentProvider = new DefaultThreadHostForFragmentProvider();
                                                                defaultThreadHostForFragmentProvider.A00 = fragment4;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c32791Fbu.A02 = defaultThreadHostForFragmentProvider;
                                                                obj3 = C1Y5.A02;
                                                            } else {
                                                                obj3 = obj2;
                                                            }
                                                            c32791Fbu.A05 = obj3;
                                                            C18P.A17(c1ye3);
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye3.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e) {
                                                    c32791Fbu.A05 = obj2;
                                                    throw e;
                                                }
                                            }
                                            if (c32791Fbu.A05 != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.omnipicker.threadhostprovider.defaults.forfragment.DefaultThreadHostForFragmentProvider", "createThreadHost");
                                                Fragment fragment5 = c32791Fbu.A02.A00;
                                                C24750yX.A0K(fragment5, "null cannot be cast to non-null type com.facebook.orca.threadview.ThreadViewFragment");
                                                C34231dc c34231dc = (C34231dc) fragment5;
                                                C24750yX.A0G(c34231dc, 1);
                                                C3S7 c3s7 = new C3S7();
                                                c3s7.A00 = c34231dc;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                if (zA0F) {
                                                    hrh2 = c3s7;
                                                    C0CT.A00(j2, 820237276);
                                                    hrh = hrh2;
                                                }
                                                this.A07 = hrh3;
                                                if (hrh3 != null) {
                                                }
                                            } else {
                                                c1ye.A00();
                                                this.A07 = hrh3;
                                                if (hrh3 != null) {
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            }
                        } catch (Exception e3) {
                            c32791Fbu.A06 = C1Y5.A03;
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye2.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                } else {
                    obj = c32791Fbu.A06;
                    obj2 = C1Y5.A03;
                    if (obj == obj2) {
                    }
                }
                C0CT.A00(j, i);
                throw th;
            } finally {
                c1ye.A00();
            }
        }
        C30607EVz c30607EVz2 = (C30607EVz) fragment;
        this.A06 = c30607EVz2;
        c30607EVz2.A0L = new G8I(this);
        HRH hrh5 = this.A07;
        if (hrh5 != null) {
            c30607EVz2.A0N = hrh5;
            hrh5.CxU(new C141106is(c30607EVz2));
        }
        AbstractC34501e4.A00(fragment, this.A08);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A01;
        if (c41161r5 != null) {
            c41161r5.A06();
            this.A01 = null;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A03 = AbstractC93734aB.A0L(this.A00, 66124);
        setContentView(C01932._name_removed__res_0x7f1e0542);
        this.A01 = C41161r5.A03((ViewGroup) this.A08.AVz(), BH4(), null, true);
        if (bundle == null) {
            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra("prepicked_users");
            FLD fld = (FLD) getIntent().getSerializableExtra("entry_point");
            getIntent().getParcelableExtra("extra_omnipicker_param");
            ImmutableList immutableListM410of = arrayList == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayList);
            NavigationTrigger navigationTrigger = C30607EVz.A1A;
            C02M.A05("OmniPickerFragment.newInstance", 1442599732);
            try {
                C30607EVz c30607EVz = new C30607EVz();
                C02M.A00(564029597);
                EnumC32536FOm enumC32536FOm = EnumC32536FOm.A0G;
                if (fld != null) {
                    switch (fld.ordinal()) {
                        case 1:
                            enumC32536FOm = EnumC32536FOm.A09;
                            break;
                        case 2:
                            enumC32536FOm = EnumC32536FOm.A03;
                            break;
                        case 3:
                            enumC32536FOm = EnumC32536FOm.A0D;
                            break;
                        case 4:
                            enumC32536FOm = EnumC32536FOm.A05;
                            break;
                        case 5:
                            enumC32536FOm = EnumC32536FOm.A06;
                            break;
                        case 6:
                            enumC32536FOm = EnumC32536FOm.A07;
                            break;
                        case 12:
                            enumC32536FOm = EnumC32536FOm.A0B;
                            break;
                    }
                }
                c30607EVz.A0P = enumC32536FOm;
                if (!c30607EVz.A0T.equals(immutableListM410of)) {
                    c30607EVz.A0T = immutableListM410of;
                    C30607EVz.A0C(c30607EVz);
                }
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0O(c30607EVz, R.id._name_removed__res_0x7f0b0fc9);
                c0a7A0F.A06();
                ECG.A1H((D8Q) this.A09.get(), 43);
            } catch (Throwable th) {
                C02M.A00(1327382279);
                throw th;
            }
        }
        C18P.A11(A2e(R.id._name_removed__res_0x7f0b0d25), ECH.A0V(this));
        ((C36453HTn) C1C7.A04(this.A00, 115244)).A01(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A00 = C18O.A0C().A03(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.A04 = C271918d.A00(66873);
        this.A02 = C271918d.A00(67794);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A01;
        if (c41161r5 == null || !c41161r5.A07()) {
            C30607EVz c30607EVz = this.A06;
            if (c30607EVz != null) {
                c30607EVz.A1Z(false);
                return;
            }
            HRH hrh = this.A07;
            if (hrh == null || !hrh.Bqr()) {
                A1C(this);
            }
        }
    }
}
