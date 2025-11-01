package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.groupmembersectionheader.GroupMembersSectionHeader;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threaddetails.customizationsectionheader.CustomizationSectionHeaderImplementation;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H67 implements HOV {
    public int A00;
    public HRZ A01;
    public C32819Fcg A02;

    /* JADX WARN: Code restructure failed: missing block: B:795:0x0bab, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(r3) != false) goto L796;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:581:0x088d A[Catch: Exception -> 0x0897, all -> 0x089d, TRY_ENTER, TryCatch #13 {Exception -> 0x0897, blocks: (B:565:0x083f, B:567:0x0843, B:569:0x0849, B:572:0x0854, B:574:0x085a, B:576:0x0871, B:579:0x087f, B:582:0x0890, B:583:0x0894, B:581:0x088d, B:570:0x084e), top: B:838:0x083f, outer: #46 }] */
    @Override // p000X.HOV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        long j;
        boolean zA0F;
        int i;
        C34197GCa c34197GCa;
        long j2;
        Boolean boolBZU;
        ImmutableList immutableList;
        Object obj3;
        ThreadSummary threadSummary;
        Boolean boolBZU2;
        Boolean boolBZU3;
        Boolean boolBZU4;
        Boolean boolBZU5;
        Boolean boolBZU6;
        Object obj4;
        Boolean boolBZU7;
        Boolean boolBZU8;
        Boolean boolBZU9;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU10;
        boolean zA002;
        Boolean bool2;
        Boolean boolBZU11;
        boolean zA003;
        Boolean bool3;
        Boolean boolBZU12;
        boolean zA004;
        Boolean bool4;
        Boolean boolBZU13;
        boolean zA005;
        Boolean bool5;
        Boolean boolBZU14;
        boolean zBooleanValue;
        Boolean bool6;
        Boolean boolBZU15;
        boolean zA006;
        Boolean bool7;
        Boolean boolBZU16;
        boolean zA007;
        Boolean bool8;
        Boolean boolBZU17;
        Context context;
        int i2;
        Boolean boolBZU18;
        boolean zA008;
        Boolean bool9;
        Boolean boolBZU19;
        boolean zA009;
        Boolean bool10;
        Boolean boolBZU20;
        boolean zA0010;
        Boolean bool11;
        Boolean boolBZU21;
        C31785EtL c31785EtL;
        boolean zBooleanValue2;
        Boolean bool12;
        Boolean boolBZU22;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        C32819Fcg c32819Fcg = this.A02;
        C33681Ftj c33681Ftj = (C33681Ftj) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_sectionheader_SectionHeaderInterfaceSpec", "SectionHeaders", new Object[]{c32819Fcg.A00, c32819Fcg.A07, this.A01, c32819Fcg.A08.A01, c31753Es0.A04, c32819Fcg.A03, c31753Es0.A00});
        int i3 = this.A00;
        C32834Fd1 c32834Fd1 = c33681Ftj.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c32834Fd1.A06;
        c1ye.A05("messaging.threadsettings.sectionheader.SectionHeaderInterfaceSpec", "getSectionHeader");
        try {
            try {
                try {
                    if (i3 == 9) {
                        if (c32834Fd1.A0N == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye2 = c32834Fd1.A06;
                            c1ye2.A02("messaging.cutover.threadsettings.sectionheader.internalsettings.InternalSettingsSectionHeader");
                            try {
                                try {
                                    C4H2 c4h2 = c32834Fd1.A02;
                                    if (c4h2 == null || (boolBZU22 = c4h2.BZU("com.facebook.messaging.cutover.plugins.threadsettings.sectionheader.CutoverThreadsettingsSectionheaderKillSwitch")) == null) {
                                        int i4 = C1Y5.A00;
                                        int i5 = FRI.A00;
                                        if (i5 != i4 || (bool12 = FRI.A01) == null) {
                                            if (FRI.A01 == null || i5 != i4) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A03("messaging.cutover.threadsettings.sectionheader.CutoverThreadsettingsSectionheaderKillSwitch");
                                                try {
                                                    try {
                                                        FRI.A01 = true;
                                                        FRI.A00 = i4;
                                                    } finally {
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            zBooleanValue2 = FRI.A01.booleanValue();
                                        } else {
                                            zBooleanValue2 = bool12.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue2 = boolBZU22.booleanValue();
                                    }
                                    c32834Fd1.A0N = zBooleanValue2 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye2);
                                } catch (Exception e2) {
                                    c32834Fd1.A0N = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye2.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0N != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.cutover.threadsettings.sectionheader.internalsettings.InternalSettingsSectionHeader", "getSectionHeader");
                            Context context2 = c32834Fd1.A00;
                            C24750yX.A0G(context2, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context2, 2132034399));
                            j2 = c1ye.A00;
                        }
                        return null;
                    }
                    if (i3 == 1) {
                        if (c32834Fd1.A0V == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye3 = c32834Fd1.A06;
                            c1ye3.A02("messaging.threadsettings.core.sectionheader.moreactions.MoreActionsSectionHeader");
                            try {
                                try {
                                    C4H2 c4h22 = c32834Fd1.A02;
                                    if (c4h22 == null || (boolBZU21 = c4h22.BZU("com.facebook.messaging.threadsettings.plugins.core.ThreadsettingsCoreKillSwitch")) == null) {
                                        int i6 = C1Y5.A00;
                                        zA0010 = (AbstractC33615Fsa.A00 != i6 || (bool11 = AbstractC33615Fsa.A01) == null) ? AbstractC33615Fsa.A00(c1ye3, atomicIntegerA15, i6) : bool11.booleanValue();
                                    } else {
                                        zA0010 = boolBZU21.booleanValue();
                                    }
                                    c32834Fd1.A0V = zA0010 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye3);
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                c32834Fd1.A0V = C1Y5.A03;
                                throw e3;
                            }
                        }
                        if (c32834Fd1.A0V != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.core.sectionheader.moreactions.MoreActionsSectionHeader", "getSectionHeader");
                            Context context3 = c32834Fd1.A00;
                            C24750yX.A0G(context3, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context3, 2132034430));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 23) {
                        if (c32834Fd1.A0T == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye4 = c32834Fd1.A06;
                            c1ye4.A02("messaging.threadsettings.core.sectionheader.action.ActionsSectionHeader");
                            try {
                                try {
                                    C4H2 c4h23 = c32834Fd1.A02;
                                    if (c4h23 == null || (boolBZU20 = c4h23.BZU("com.facebook.messaging.threadsettings.plugins.core.ThreadsettingsCoreKillSwitch")) == null) {
                                        int i7 = C1Y5.A00;
                                        zA009 = (AbstractC33615Fsa.A00 != i7 || (bool10 = AbstractC33615Fsa.A01) == null) ? AbstractC33615Fsa.A00(c1ye4, atomicIntegerA15, i7) : bool10.booleanValue();
                                    } else {
                                        zA009 = boolBZU20.booleanValue();
                                    }
                                    c32834Fd1.A0T = zA009 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye4);
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye4.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e4) {
                                c32834Fd1.A0T = C1Y5.A03;
                                throw e4;
                            }
                        }
                        if (c32834Fd1.A0T != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.core.sectionheader.action.ActionsSectionHeader", "getSectionHeader");
                            Context context4 = c32834Fd1.A00;
                            C24750yX.A0G(context4, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context4, 2132034281));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 24) {
                        if (c32834Fd1.A0U == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye5 = c32834Fd1.A06;
                            c1ye5.A02("messaging.threadsettings.core.sectionheader.chatinfo.ChatInfoSectionHeader");
                            try {
                                try {
                                    C4H2 c4h24 = c32834Fd1.A02;
                                    if (c4h24 == null || (boolBZU19 = c4h24.BZU("com.facebook.messaging.threadsettings.plugins.core.ThreadsettingsCoreKillSwitch")) == null) {
                                        int i8 = C1Y5.A00;
                                        zA008 = (AbstractC33615Fsa.A00 != i8 || (bool9 = AbstractC33615Fsa.A01) == null) ? AbstractC33615Fsa.A00(c1ye5, atomicIntegerA15, i8) : bool9.booleanValue();
                                    } else {
                                        zA008 = boolBZU19.booleanValue();
                                    }
                                    c32834Fd1.A0U = zA008 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye5);
                                } catch (Throwable th4) {
                                    th = th4;
                                    j = c1ye5.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e5) {
                                c32834Fd1.A0U = C1Y5.A03;
                                throw e5;
                            }
                        }
                        if (c32834Fd1.A0U != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.core.sectionheader.chatinfo.ChatInfoSectionHeader", "getSectionHeader");
                            Context context5 = c32834Fd1.A00;
                            C24750yX.A0G(context5, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context5, 2132034326));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 2) {
                        if (c32834Fd1.A0P == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye6 = c32834Fd1.A06;
                            c1ye6.A02("messaging.groups.core.threadsettingssectionheader.GroupsSectionHeader");
                            try {
                                try {
                                    C4H2 c4h25 = c32834Fd1.A02;
                                    c32834Fd1.A0P = (!((c4h25 == null || (boolBZU18 = c4h25.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye6, atomicIntegerA15) : boolBZU18.booleanValue()) || c32834Fd1.A05 == null) ? C1Y5.A03 : C1Y5.A02;
                                    C18P.A17(c1ye6);
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye6.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e6) {
                                c32834Fd1.A0P = C1Y5.A03;
                                throw e6;
                            }
                        }
                        if (c32834Fd1.A0P != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettingssectionheader.GroupsSectionHeader", "getSectionHeader");
                            ThreadSummary threadSummary2 = c32834Fd1.A05;
                            C33769FvQ c33769FvQ = (C33769FvQ) AbstractC272018e.A05(101342);
                            if (threadSummary2 == null) {
                                throw C18N.A0j();
                            }
                            if (C2TH.A08(threadSummary2) || C2TH.A07(threadSummary2)) {
                                context = c33769FvQ.A00;
                                i2 = 2132034371;
                            } else {
                                context = c33769FvQ.A00;
                                i2 = 2132034372;
                            }
                            c34197GCa = new C34197GCa(null, null, C18N.A0t(context, i2));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 4) {
                        if (c32834Fd1.A0W == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye7 = c32834Fd1.A06;
                            c1ye7.A02("messaging.threadsettings.core.sectionheader.privacy.PrivacySectionHeader");
                            try {
                                try {
                                    C4H2 c4h26 = c32834Fd1.A02;
                                    if (c4h26 == null || (boolBZU17 = c4h26.BZU("com.facebook.messaging.threadsettings.plugins.core.ThreadsettingsCoreKillSwitch")) == null) {
                                        int i9 = C1Y5.A00;
                                        zA007 = (AbstractC33615Fsa.A00 != i9 || (bool8 = AbstractC33615Fsa.A01) == null) ? AbstractC33615Fsa.A00(c1ye7, atomicIntegerA15, i9) : bool8.booleanValue();
                                    } else {
                                        zA007 = boolBZU17.booleanValue();
                                    }
                                    c32834Fd1.A0W = zA007 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye7);
                                } catch (Exception e7) {
                                    c32834Fd1.A0W = C1Y5.A03;
                                    throw e7;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = c1ye7.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0W != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.core.sectionheader.privacy.PrivacySectionHeader", "getSectionHeader");
                            Context context6 = c32834Fd1.A00;
                            C24750yX.A0G(context6, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context6, 2132034452));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 5) {
                        if (c32834Fd1.A0M == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye8 = c32834Fd1.A06;
                            String strA00 = AbstractC165597oP.A00(166);
                            c1ye8.A02("messaging.customthreads.threadsettings.sectionheader.CustomizationSectionHeader");
                            try {
                                try {
                                    C4H2 c4h27 = c32834Fd1.A02;
                                    if (c4h27 == null || (boolBZU16 = c4h27.BZU(strA00)) == null) {
                                        int i10 = C1Y5.A00;
                                        zA006 = (AbstractC33581Frz.A00 != i10 || (bool7 = AbstractC33581Frz.A01) == null) ? AbstractC33581Frz.A00(c1ye8, atomicIntegerA15, i10) : bool7.booleanValue();
                                    } else {
                                        zA006 = boolBZU16.booleanValue();
                                    }
                                    c32834Fd1.A0M = zA006 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye8);
                                } catch (Exception e8) {
                                    c32834Fd1.A0M = C1Y5.A03;
                                    throw e8;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j = c1ye8.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0M != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.customthreads.threadsettings.sectionheader.CustomizationSectionHeader", "getSectionHeader");
                            Context context7 = c32834Fd1.A00;
                            C24750yX.A0G(context7, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context7, 2132034333));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 6) {
                        if (c32834Fd1.A0Q == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye9 = c32834Fd1.A06;
                            c1ye9.A02("messaging.pagesurface.core.threadsettingssectionheader.AboutSectionHeader");
                            try {
                                try {
                                    C4H2 c4h28 = c32834Fd1.A02;
                                    if (c4h28 == null || (boolBZU15 = c4h28.BZU("com.facebook.messaging.pagesurface.plugins.core.PagesurfaceCoreKillSwitch")) == null) {
                                        int i11 = C1Y5.A00;
                                        int i12 = AbstractC32611FRj.A00;
                                        if (i12 != i11 || (bool6 = AbstractC32611FRj.A01) == null) {
                                            if (AbstractC32611FRj.A01 == null || i12 != i11) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye9.A03("messaging.pagesurface.core.PagesurfaceCoreKillSwitch");
                                                try {
                                                    try {
                                                        AbstractC32611FRj.A01 = true;
                                                        AbstractC32611FRj.A00 = i11;
                                                    } catch (Exception e9) {
                                                        throw e9;
                                                    }
                                                } finally {
                                                }
                                            }
                                            zBooleanValue = AbstractC32611FRj.A01.booleanValue();
                                        } else {
                                            zBooleanValue = bool6.booleanValue();
                                        }
                                    } else {
                                        zBooleanValue = boolBZU15.booleanValue();
                                    }
                                    c32834Fd1.A0Q = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye9);
                                } catch (Exception e10) {
                                    c32834Fd1.A0Q = C1Y5.A03;
                                    throw e10;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                j = c1ye9.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0Q != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.pagesurface.core.threadsettingssectionheader.AboutSectionHeader", "getSectionHeader");
                            Context context8 = c32834Fd1.A00;
                            C24750yX.A0G(context8, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context8, 2132034444));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 12) {
                        if (c32834Fd1.A0G == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye10 = c32834Fd1.A06;
                            String strA002 = AbstractC93724aA.A00(2);
                            c1ye10.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.aboutbusinessheader.AboutBusinessSectionHeader");
                            try {
                                try {
                                    C4H2 c4h29 = c32834Fd1.A02;
                                    if (c4h29 == null || (boolBZU14 = c4h29.BZU(strA002)) == null) {
                                        int i13 = C1Y5.A00;
                                        zA005 = (AbstractC182878j6.A00 != i13 || (bool5 = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye10, atomicIntegerA15, i13) : bool5.booleanValue();
                                    } else {
                                        zA005 = boolBZU14.booleanValue();
                                    }
                                    c32834Fd1.A0G = zA005 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye10);
                                } catch (Exception e11) {
                                    c32834Fd1.A0G = C1Y5.A03;
                                    throw e11;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                j = c1ye10.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0G != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.aboutbusinessheader.AboutBusinessSectionHeader", "getSectionHeader");
                            Context context9 = c32834Fd1.A00;
                            C24750yX.A0G(context9, 0);
                            c34197GCa = new C34197GCa(null, null, C18N.A0t(context9, 2132034278));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i3 == 8) {
                        if (c32834Fd1.A0F == null) {
                            atomicIntegerA15.getAndIncrement();
                            C1YE c1ye11 = c32834Fd1.A06;
                            String strA003 = AbstractC165597oP.A00(80);
                            c1ye11.A02("messaging.business.ads.orderhistory.threadorderhistory.threadsettingssectionheader.OrdersSectionHeaderImplementation");
                            try {
                                try {
                                    C4H2 c4h210 = c32834Fd1.A02;
                                    if (c4h210 == null || (boolBZU13 = c4h210.BZU(strA003)) == null) {
                                        int i14 = C1Y5.A00;
                                        zA004 = (AbstractC47569MkZ.A00 != i14 || (bool4 = AbstractC47569MkZ.A01) == null) ? AbstractC47569MkZ.A00(c1ye11, atomicIntegerA15, i14) : bool4.booleanValue();
                                    } else {
                                        zA004 = boolBZU13.booleanValue();
                                    }
                                    c32834Fd1.A0F = zA004 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye11);
                                } catch (Exception e12) {
                                    c32834Fd1.A0F = C1Y5.A03;
                                    throw e12;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                j = c1ye11.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c32834Fd1.A0F != C1Y5.A03) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.ads.orderhistory.threadorderhistory.threadsettingssectionheader.OrdersSectionHeaderImplementation", "getSectionHeader");
                            Context context10 = c32834Fd1.A00;
                            C24750yX.A0G(context10, 0);
                            c34197GCa = new C34197GCa(null, null, ECH.A0u(context10, 2132034443));
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    try {
                        try {
                            if (i3 == 10) {
                                if (c32834Fd1.A0H == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye12 = c32834Fd1.A06;
                                    String strA004 = AbstractC93724aA.A00(2);
                                    c1ye12.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.photosheader.PhotosSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h211 = c32834Fd1.A02;
                                            if (c4h211 == null || (boolBZU12 = c4h211.BZU(strA004)) == null) {
                                                int i15 = C1Y5.A00;
                                                zA003 = (AbstractC182878j6.A00 != i15 || (bool3 = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye12, atomicIntegerA15, i15) : bool3.booleanValue();
                                            } else {
                                                zA003 = boolBZU12.booleanValue();
                                            }
                                            c32834Fd1.A0H = zA003 ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye12);
                                        } catch (Exception e13) {
                                            c32834Fd1.A0H = C1Y5.A03;
                                            throw e13;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        j = c1ye12.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (c32834Fd1.A0H != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.photosheader.PhotosSectionHeader", "getSectionHeader");
                                    Context context11 = c32834Fd1.A00;
                                    ThreadKey threadKey = c32834Fd1.A04;
                                    AbstractC22357AkI.A1T(context11, threadKey, 2);
                                    c34197GCa = new C34197GCa(new ViewOnClickListenerC34508Gag(context11, threadKey, 7), context11.getString(2132034464), C18N.A0t(context11, 2132034458));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 17) {
                                if (c32834Fd1.A0I == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye13 = c32834Fd1.A06;
                                    String strA005 = AbstractC93724aA.A00(2);
                                    c1ye13.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.productsheader.ProductsSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h212 = c32834Fd1.A02;
                                            if (c4h212 == null || (boolBZU11 = c4h212.BZU(strA005)) == null) {
                                                int i16 = C1Y5.A00;
                                                zA002 = (AbstractC182878j6.A00 != i16 || (bool2 = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye13, atomicIntegerA15, i16) : bool2.booleanValue();
                                            } else {
                                                zA002 = boolBZU11.booleanValue();
                                            }
                                            c32834Fd1.A0I = zA002 ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye13);
                                        } catch (Exception e14) {
                                            c32834Fd1.A0I = C1Y5.A03;
                                            throw e14;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        j = c1ye13.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (c32834Fd1.A0I != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.productsheader.ProductsSectionHeader", "getSectionHeader");
                                    Context context12 = c32834Fd1.A00;
                                    ThreadKey threadKey2 = c32834Fd1.A04;
                                    FbUserSession fbUserSession = c32834Fd1.A01;
                                    C18O.A1K(context12, 0, threadKey2);
                                    C24750yX.A0G(fbUserSession, 2);
                                    c34197GCa = new C34197GCa(new GaD(0, AbstractC29061Hl.A00(context12, fbUserSession, 67361), context12, threadKey2), context12.getString(2132034464), C18N.A0t(context12, 2132034455));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 11) {
                                if (c32834Fd1.A0J == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye14 = c32834Fd1.A06;
                                    String strA006 = AbstractC93724aA.A00(2);
                                    c1ye14.A02("messaging.business.bmcconsiderationgrowth.sellerprofile.reviewsheader.ReviewsSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h213 = c32834Fd1.A02;
                                            if (c4h213 == null || (boolBZU10 = c4h213.BZU(strA006)) == null) {
                                                int i17 = C1Y5.A00;
                                                zA00 = (AbstractC182878j6.A00 != i17 || (bool = AbstractC182878j6.A01) == null) ? AbstractC182878j6.A00(c1ye14, atomicIntegerA15, i17) : bool.booleanValue();
                                            } else {
                                                zA00 = boolBZU10.booleanValue();
                                            }
                                            c32834Fd1.A0J = zA00 ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye14);
                                        } catch (Throwable th13) {
                                            th = th13;
                                            j = c1ye14.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e15) {
                                        c32834Fd1.A0J = C1Y5.A03;
                                        throw e15;
                                    }
                                }
                                if (c32834Fd1.A0J != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.reviewsheader.ReviewsSectionHeader", "getSectionHeader");
                                    Context context13 = c32834Fd1.A00;
                                    ThreadKey threadKey3 = c32834Fd1.A04;
                                    FbUserSession fbUserSession2 = c32834Fd1.A01;
                                    boolean zA0Q = C24750yX.A0Q(0, context13, threadKey3);
                                    C24750yX.A0G(fbUserSession2, 2);
                                    c34197GCa = new C34197GCa(new GaD(zA0Q ? 1 : 0, context13, fbUserSession2, threadKey3), context13.getString(2132034464), C18N.A0t(context13, 2132034461));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 13) {
                                if (c32834Fd1.A0K == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye15 = c32834Fd1.A06;
                                    c1ye15.A02("messaging.communitymessaging.communityinfo.communityinfosectionheader.CommunityInfoSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h214 = c32834Fd1.A02;
                                            c32834Fd1.A0K = (c4h214 == null || (boolBZU9 = c4h214.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye15, atomicIntegerA15) : boolBZU9.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye15);
                                        } catch (Throwable th14) {
                                            th = th14;
                                            j = c1ye15.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e16) {
                                        c32834Fd1.A0K = C1Y5.A03;
                                        throw e16;
                                    }
                                }
                                if (c32834Fd1.A0K != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.communityinfo.communityinfosectionheader.CommunityInfoSectionHeader", "getSectionHeader");
                                    Context context14 = c32834Fd1.A00;
                                    C24750yX.A0G(context14, 0);
                                    c34197GCa = new C34197GCa(null, null, C18N.A0t(context14, 2132020396));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 14) {
                                if (c32834Fd1.A0L == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye16 = c32834Fd1.A06;
                                    c1ye16.A02("messaging.communitymessaging.communityinfo.privacyandsupportsectionheader.PrivacyAndSupportSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h215 = c32834Fd1.A02;
                                            c32834Fd1.A0L = (c4h215 == null || (boolBZU8 = c4h215.BZU("com.facebook.messaging.communitymessaging.plugins.communityinfo.CommunitymessagingCommunityinfoKillSwitch")) == null) ? AbstractC33572Frq.A00(c1ye16, atomicIntegerA15) : boolBZU8.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye16);
                                        } catch (Throwable th15) {
                                            th = th15;
                                            j = c1ye16.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e17) {
                                        c32834Fd1.A0L = C1Y5.A03;
                                        throw e17;
                                    }
                                }
                                if (c32834Fd1.A0L != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.communityinfo.privacyandsupportsectionheader.PrivacyAndSupportSectionHeader", "getSectionHeader");
                                    Context context15 = c32834Fd1.A00;
                                    C24750yX.A0G(context15, 0);
                                    c34197GCa = new C34197GCa(null, null, C18N.A0t(context15, 2132030961));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 16) {
                                if (c32834Fd1.A0R == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye17 = c32834Fd1.A06;
                                    String strA007 = AbstractC165597oP.A00(3);
                                    c1ye17.A02("messaging.publicchats.threaddetails.customizationsectionheader.CustomizationSectionHeaderImplementation");
                                    try {
                                        try {
                                            C4H2 c4h216 = c32834Fd1.A02;
                                            if ((c4h216 == null || (boolBZU7 = c4h216.BZU(strA007)) == null) ? AbstractC33604FsM.A00(c1ye17, atomicIntegerA15) : boolBZU7.booleanValue()) {
                                                Context context16 = c32834Fd1.A00;
                                                ThreadSummary threadSummary3 = c32834Fd1.A05;
                                                if (threadSummary3 != null) {
                                                    C271918d c271918dA00 = C271918d.A00(100163);
                                                    AbstractC272018e.A05(67868);
                                                    boolean zA0011 = C52952Xu.A00(threadSummary3);
                                                    if (C2TH.A04(threadSummary3) && ((C113355Tl) c271918dA00.get()).A09(threadSummary3) && !zA0011) {
                                                        C24750yX.A0G(context16, 1);
                                                        CustomizationSectionHeaderImplementation customizationSectionHeaderImplementation = new CustomizationSectionHeaderImplementation();
                                                        customizationSectionHeaderImplementation.A00 = context16;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c32834Fd1.A07 = customizationSectionHeaderImplementation;
                                                        obj4 = C1Y5.A02;
                                                    } else {
                                                        obj4 = C1Y5.A03;
                                                    }
                                                    c32834Fd1.A0R = obj4;
                                                    C18P.A17(c1ye17);
                                                }
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            j = c1ye17.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e18) {
                                        c32834Fd1.A0R = C1Y5.A03;
                                        throw e18;
                                    }
                                }
                                if (c32834Fd1.A0R != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.publicchats.threaddetails.customizationsectionheader.CustomizationSectionHeaderImplementation", "getSectionHeader");
                                    c34197GCa = new C34197GCa(null, null, C18N.A0t(c32834Fd1.A07.A00, 2132031213));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 20) {
                                if (c32834Fd1.A0D == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye18 = c32834Fd1.A06;
                                    c1ye18.A02("messaging.aibot.core.threadsettings.creatorinfosectionheader.ThreadSettingsAiBotCreatorInfoSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h217 = c32834Fd1.A02;
                                            c32834Fd1.A0D = (c4h217 == null || (boolBZU6 = c4h217.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye18, atomicIntegerA15) : boolBZU6.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye18);
                                        } catch (Throwable th17) {
                                            th = th17;
                                            j = c1ye18.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e19) {
                                        c32834Fd1.A0D = C1Y5.A03;
                                        throw e19;
                                    }
                                }
                                if (c32834Fd1.A0D != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.core.threadsettings.creatorinfosectionheader.ThreadSettingsAiBotCreatorInfoSectionHeader", "getSectionHeader");
                                    Context context17 = c32834Fd1.A00;
                                    C24750yX.A0G(context17, 0);
                                    c34197GCa = new C34197GCa(null, null, ECH.A0u(context17, 2132034293));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 21) {
                                if (c32834Fd1.A0B == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye19 = c32834Fd1.A06;
                                    c1ye19.A02("messaging.aibot.core.threadsettings.actionssectionheader.ThreadSettingsAiBotActionsSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h218 = c32834Fd1.A02;
                                            c32834Fd1.A0B = (c4h218 == null || (boolBZU5 = c4h218.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye19, atomicIntegerA15) : boolBZU5.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye19);
                                        } catch (Throwable th18) {
                                            th = th18;
                                            j = c1ye19.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e20) {
                                        c32834Fd1.A0B = C1Y5.A03;
                                        throw e20;
                                    }
                                }
                                if (c32834Fd1.A0B != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.core.threadsettings.actionssectionheader.ThreadSettingsAiBotActionsSectionHeader", "getSectionHeader");
                                    Context context18 = c32834Fd1.A00;
                                    C24750yX.A0G(context18, 0);
                                    c34197GCa = new C34197GCa(null, null, ECH.A0u(context18, 2132034286));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 19) {
                                if (c32834Fd1.A0E == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye20 = c32834Fd1.A06;
                                    c1ye20.A02("messaging.aibot.core.threadsettings.privacysectionheader.ThreadSettingsAiBotPrivacySectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h219 = c32834Fd1.A02;
                                            c32834Fd1.A0E = (c4h219 == null || (boolBZU4 = c4h219.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye20, atomicIntegerA15) : boolBZU4.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye20);
                                        } catch (Throwable th19) {
                                            th = th19;
                                            j = c1ye20.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e21) {
                                        c32834Fd1.A0E = C1Y5.A03;
                                        throw e21;
                                    }
                                }
                                if (c32834Fd1.A0E != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.core.threadsettings.privacysectionheader.ThreadSettingsAiBotPrivacySectionHeader", "getSectionHeader");
                                    Context context19 = c32834Fd1.A00;
                                    C24750yX.A0G(context19, 0);
                                    c34197GCa = new C34197GCa(null, null, ECH.A0u(context19, 2132034304));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 == 22) {
                                if (c32834Fd1.A0C == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye21 = c32834Fd1.A06;
                                    c1ye21.A02("messaging.aibot.core.threadsettings.aiinfosectionheader.ThreadSettingsAiBotInfoSectionHeader");
                                    try {
                                        try {
                                            C4H2 c4h220 = c32834Fd1.A02;
                                            c32834Fd1.A0C = (c4h220 == null || (boolBZU3 = c4h220.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye21, atomicIntegerA15) : boolBZU3.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                            C18P.A17(c1ye21);
                                        } catch (Exception e22) {
                                            c32834Fd1.A0C = C1Y5.A03;
                                            throw e22;
                                        }
                                    } catch (Throwable th20) {
                                        th = th20;
                                        j = c1ye21.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                                if (c32834Fd1.A0C != C1Y5.A03) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.core.threadsettings.aiinfosectionheader.ThreadSettingsAiBotInfoSectionHeader", "getSectionHeader");
                                    Context context20 = c32834Fd1.A00;
                                    C24750yX.A0G(context20, 0);
                                    c34197GCa = new C34197GCa(null, null, ECH.A0u(context20, 2132034297));
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i3 != 26) {
                                if (i3 == 27) {
                                    if (c32834Fd1.A0S == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye22 = c32834Fd1.A06;
                                        String strA008 = AbstractC165597oP.A00(3);
                                        c1ye22.A02("messaging.publicchats.threaddetails.stayconnectedsectionheader.StayConnectedSectionHeader");
                                        try {
                                            try {
                                                C4H2 c4h221 = c32834Fd1.A02;
                                                c32834Fd1.A0S = (c4h221 == null || (boolBZU = c4h221.BZU(strA008)) == null) ? AbstractC33604FsM.A00(c1ye22, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                                                C18P.A17(c1ye22);
                                            } finally {
                                                th = th;
                                                j = c1ye22.A00;
                                                if (!Systrace.A0F(j)) {
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        } catch (Exception e23) {
                                            c32834Fd1.A0S = C1Y5.A03;
                                            throw e23;
                                        }
                                    }
                                    if (c32834Fd1.A0S != C1Y5.A03) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.publicchats.threaddetails.stayconnectedsectionheader.StayConnectedSectionHeader", "getSectionHeader");
                                        Context context21 = c32834Fd1.A00;
                                        C24750yX.A0G(context21, 0);
                                        c34197GCa = new C34197GCa(null, null, ECH.A0u(context21, 2132034474));
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    }
                                }
                                return null;
                            }
                            if (c32834Fd1.A0O == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye23 = c32834Fd1.A06;
                                c1ye23.A02("messaging.groups.core.groupmembersectionheader.GroupMembersSectionHeader");
                                try {
                                    try {
                                        C4H2 c4h222 = c32834Fd1.A02;
                                        if (!((c4h222 == null || (boolBZU2 = c4h222.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye23, atomicIntegerA15) : boolBZU2.booleanValue()) || (threadSummary = c32834Fd1.A05) == null) {
                                            obj3 = C1Y5.A03;
                                        } else {
                                            Context context22 = c32834Fd1.A00;
                                            C24750yX.A0G(context22, 1);
                                            GroupMembersSectionHeader groupMembersSectionHeader = new GroupMembersSectionHeader();
                                            groupMembersSectionHeader.A00 = context22;
                                            groupMembersSectionHeader.A01 = threadSummary;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c32834Fd1.A03 = groupMembersSectionHeader;
                                            obj3 = C1Y5.A02;
                                        }
                                        c32834Fd1.A0O = obj3;
                                        C18P.A17(c1ye23);
                                    } catch (Exception e24) {
                                        c32834Fd1.A0O = C1Y5.A03;
                                        throw e24;
                                    }
                                } catch (Throwable th21) {
                                    th = th21;
                                    j = c1ye23.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            if (c32834Fd1.A0O != C1Y5.A03) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.groupmembersectionheader.GroupMembersSectionHeader", "getSectionHeader");
                                GroupMembersSectionHeader groupMembersSectionHeader2 = c32834Fd1.A03;
                                ThreadSummary threadSummary4 = groupMembersSectionHeader2.A01;
                                int size = (threadSummary4 == null || (immutableList = threadSummary4.A1B) == null) ? 0 : immutableList.size();
                                String quantityString = groupMembersSectionHeader2.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120111, size, Integer.valueOf(size));
                                ECF.A1Y(quantityString);
                                c34197GCa = new C34197GCa(null, null, quantityString);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            return null;
                        } catch (Exception e25) {
                            throw e25;
                        }
                    } catch (Throwable th22) {
                        th = th22;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                    c1ye.A00();
                    String str = c34197GCa.A01;
                    String str2 = c34197GCa.A02;
                    if (str == null) {
                        C24750yX.A0C(str2);
                        C31784EtK c31784EtK = new C31784EtK();
                        c31784EtK.A01 = str2;
                        c31784EtK.A00 = AbstractC10760Rg.A0Z("Header_", str2);
                        c31785EtL = c31784EtK;
                    } else {
                        C24750yX.A0C(str2);
                        View.OnClickListener onClickListener = c34197GCa.A00;
                        if (onClickListener == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C31785EtL c31785EtL2 = new C31785EtL();
                        c31785EtL2.A03 = str2;
                        c31785EtL2.A01 = str;
                        c31785EtL2.A00 = onClickListener;
                        c31785EtL2.A02 = AbstractC10760Rg.A0Z("Header_", str2);
                        c31785EtL = c31785EtL2;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c31785EtL;
                } finally {
                    c1ye.A00();
                }
            } finally {
                th = th;
                if (!zA0F) {
                }
                i = 820237276;
                C0CT.A00(j, i);
                throw th;
            }
        } catch (Exception e26) {
            throw e26;
        }
    }
}
