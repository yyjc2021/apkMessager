package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.jeweltab.plugins.core.tabcontent.JewelTabContentImplementation;
import com.facebook.messaging.inbox.tab.badging.InboxBadgeController;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.messaging.nativepagereply.plugins.toolstab.tabcontent.BusinessToolsTabContentImplementation;
import com.facebook.messaging.peopletab.plugins.tab.tabcontent.PeopleTabContentImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34551e9 {
    public final C34531e7 A00;

    public C34551e9(C34531e7 c34531e7) {
        this.A00 = c34531e7;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x024e A[Catch: Exception -> 0x026e, all -> 0x0270, TRY_LEAVE, TryCatch #1 {Exception -> 0x026e, blocks: (B:8:0x0029, B:17:0x0055, B:19:0x006f, B:20:0x0079, B:26:0x0091, B:28:0x00a6, B:32:0x00e4, B:33:0x00eb, B:39:0x00fd, B:48:0x012a, B:57:0x014f, B:66:0x0177, B:75:0x0197, B:84:0x01bc, B:93:0x01eb, B:95:0x0207, B:97:0x0215, B:99:0x022d, B:101:0x023e, B:102:0x024e), top: B:121:0x0019, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4C0 A00(String str) {
        C4C0 c4c0;
        long j;
        C34541e8 c34541e8 = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34541e8.A0O;
        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "getBadgeController");
        try {
            try {
                try {
                    if (str.equals("inbox") && C34541e8.A07(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.inbox.tab.core.tabcontent.InboxTabContentImplementation", "getBadgeController");
                        c4c0 = (InboxBadgeController) c34541e8.A06.A06.A00.get();
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("montage") && C34541e8.A04(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.contactstab.tab.tabcontent.MontageTabContentImplementation", "getBadgeController");
                        C273418w c273418wA02 = AbstractC29061Hl.A02(c34541e8.A03.A01, 67892);
                        if (((MontageTabGatingUtil) C272118f.A01(98441)).A01()) {
                            c4c0 = (C45361z4) c273418wA02.A00.get();
                        } else {
                            c4c0 = AnonymousClass200.A00;
                            C24750yX.A0F(c4c0);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("business_tools") && C34541e8.A0A(c34541e8)) {
                        C18O.A16(c1ye, "getBadgeController", atomicInteger);
                        BusinessToolsTabContentImplementation businessToolsTabContentImplementation = c34541e8.A09;
                        Context context = businessToolsTabContentImplementation.A00;
                        C24750yX.A0G(context, 1);
                        C32150Ezq c32150Ezq = (C32150Ezq) C28231Dh.A01(context, 99640);
                        businessToolsTabContentImplementation.A04 = c32150Ezq;
                        if (c32150Ezq == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        FbUserSession fbUserSession = businessToolsTabContentImplementation.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        c32150Ezq.A02 = fbUserSession;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(C32150Ezq.A00(c32150Ezq, "BusinessTools"));
                        builder.addAll(C32150Ezq.A00(c32150Ezq, "Catalog"));
                        builder.addAll(C32150Ezq.A00(c32150Ezq, "AdsEntryPoint"));
                        c32150Ezq.A07 = builder.build();
                        c4c0 = businessToolsTabContentImplementation.A04;
                        C24750yX.A0K(c4c0, "null cannot be cast to non-null type com.facebook.messaging.nativepagereply.toolstab.badgecontroller.ToolsTabBadgeController");
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("private_replies") && C34541e8.A09(c34541e8)) {
                        C18O.A17(c1ye, "getBadgeController", atomicInteger);
                        c4c0 = (C4C0) AbstractC29061Hl.A06(c34541e8.A08.A01, 99617);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai") && C34541e8.A03(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.aibot.aitab.tabcontent.AiTabContentImplementation", "getBadgeController");
                        c4c0 = AnonymousClass200.A00;
                        C24750yX.A0D(c4c0);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("more") && C34541e8.A08(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "getBadgeController");
                        c4c0 = (C4C0) C28231Dh.A01(c34541e8.A07.A00, 82675);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("fb") && C34541e8.A05(c34541e8)) {
                        C18O.A1A(c1ye, "getBadgeController", atomicInteger);
                        c4c0 = AnonymousClass200.A00;
                        C24750yX.A0D(c4c0);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("ai_studio") && C34541e8.A02(c34541e8)) {
                        C18O.A14(c1ye, "getBadgeController", atomicInteger);
                        c4c0 = AnonymousClass200.A00;
                        C24750yX.A0D(c4c0);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("jewel") && C34541e8.A06(c34541e8)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.inbox.jewel.jeweltab.core.tabcontent.JewelTabContentImplementation", "getBadgeController");
                        JewelTabContentImplementation jewelTabContentImplementation = c34541e8.A05;
                        c4c0 = (C4C0) AbstractC29061Hl.A04(jewelTabContentImplementation.A00, jewelTabContentImplementation.A01, 67961);
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!str.equals("people") || !C34541e8.A0B(c34541e8)) {
                            return null;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.peopletab.tab.tabcontent.PeopleTabContentImplementation", "getBadgeController");
                        PeopleTabContentImplementation peopleTabContentImplementation = c34541e8.A0A;
                        MontageTabGatingUtil montageTabGatingUtil = (MontageTabGatingUtil) C272118f.A01(98441);
                        FbUserSession fbUserSession2 = peopleTabContentImplementation.A01;
                        C57582i0 c57582i0 = (C57582i0) AbstractC29061Hl.A06(fbUserSession2, 68095);
                        if (montageTabGatingUtil.A02() && ((EnumC57592i1) c57582i0.A00.base.get()) == EnumC57592i1.A03) {
                            peopleTabContentImplementation.A03.A00.get();
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184436138L) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342595184894895L)) {
                                c4c0 = (C80373oC) AbstractC29061Hl.A02(fbUserSession2, 131457).A00.get();
                            }
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            c4c0 = AnonymousClass200.A00;
                            C24750yX.A0D(c4c0);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    }
                    return c4c0;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public boolean A01(String str) {
        boolean z;
        long j;
        C34541e8 c34541e8 = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c34541e8.A0O;
        c1ye.A05("messaging.navigation.home.tabs.tabcontent.TabContentInterfaceSpec", "isLongPressEnabled");
        try {
            if (str.equals("more") && C34541e8.A08(c34541e8)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.moretab.core.tabcontent.MoreTabContentImplementation", "isLongPressEnabled");
                z = true;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            } else {
                if (!str.equals("ai_studio") || !C34541e8.A02(c34541e8)) {
                    c1ye.A00();
                    return false;
                }
                C18O.A14(c1ye, "isLongPressEnabled", atomicInteger);
                z = false;
                j = c1ye.A00;
                if (Systrace.A0F(j)) {
                    C0CT.A00(j, 820237276);
                }
            }
            return z;
        } finally {
            c1ye.A00();
        }
    }

    public String[] A02() {
        C34541e8 c34541e8 = this.A00.A00;
        String[] strArr = c34541e8.A0B;
        if (strArr != null) {
            return strArr;
        }
        int i = c34541e8.A00;
        if (i == -1) {
            i = C34541e8.A07(c34541e8) ? 1 : 0;
            if (C34541e8.A04(c34541e8)) {
                i++;
            }
            if (C34541e8.A0A(c34541e8)) {
                i++;
            }
            if (C34541e8.A09(c34541e8)) {
                i++;
            }
            if (C34541e8.A03(c34541e8)) {
                i++;
            }
            if (C34541e8.A08(c34541e8)) {
                i++;
            }
            if (C34541e8.A05(c34541e8)) {
                i++;
            }
            if (C34541e8.A02(c34541e8)) {
                i++;
            }
            if (C34541e8.A06(c34541e8)) {
                i++;
            }
            if (C34541e8.A0B(c34541e8)) {
                i++;
            }
            c34541e8.A00 = i;
        }
        String[] strArr2 = new String[i];
        int i2 = 0;
        if (C34541e8.A07(c34541e8)) {
            strArr2[0] = "inbox";
            i2 = 1;
        }
        if (C34541e8.A04(c34541e8)) {
            strArr2[i2] = "montage";
            i2++;
        }
        if (C34541e8.A0A(c34541e8)) {
            strArr2[i2] = "business_tools";
            i2++;
        }
        if (C34541e8.A09(c34541e8)) {
            strArr2[i2] = "private_replies";
            i2++;
        }
        if (C34541e8.A03(c34541e8)) {
            strArr2[i2] = "ai";
            i2++;
        }
        if (C34541e8.A08(c34541e8)) {
            strArr2[i2] = "more";
            i2++;
        }
        if (C34541e8.A05(c34541e8)) {
            strArr2[i2] = "fb";
            i2++;
        }
        if (C34541e8.A02(c34541e8)) {
            strArr2[i2] = "ai_studio";
            i2++;
        }
        if (C34541e8.A06(c34541e8)) {
            strArr2[i2] = "jewel";
            i2++;
        }
        if (C34541e8.A0B(c34541e8)) {
            strArr2[i2] = "people";
        }
        c34541e8.A0B = strArr2;
        return strArr2;
    }
}
