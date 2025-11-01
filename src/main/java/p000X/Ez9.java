package p000X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ez9 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Bundle A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public Ez9() {
        super("ProfileHeaderUnitSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C45131yY c45131yYA0W;
        int iOrdinal;
        C51502Pv c51502Pv;
        int i = c89744Gn.A01;
        if (i == 1046174140) {
            ((Ez9) c89744Gn.A00.A01).A06.C13(AbstractC22351AkC.A00(468));
        } else if (i == 1935729872) {
            JTJ jtj = (JTJ) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            EnumC46569MFw enumC46569MFw = jtj.A01;
            Object obj2 = jtj.A03;
            Ez9 ez9 = (Ez9) c4aq;
            FbUserSession fbUserSession = ez9.A03;
            String str = ez9.A0C;
            ThreadSummary threadSummary = ez9.A05;
            Capabilities capabilities = ez9.A09;
            User user = ez9.A08;
            EBN ebn = ez9.A06;
            boolean z = ez9.A0D;
            String str2 = ez9.A0B;
            MigColorScheme migColorScheme = ez9.A07;
            EnumC28011By enumC28011By = ez9.A04;
            ParcelableSecondaryData parcelableSecondaryData = ez9.A0A;
            C0X0 c0x0 = ez9.A01;
            Bundle bundle = ez9.A00;
            LifecycleOwner lifecycleOwner = ez9.A02;
            if (enumC46569MFw == null || (iOrdinal = enumC46569MFw.ordinal()) == 0) {
                c45131yYA0W = AbstractC22352AkD.A0W();
            } else {
                if (iOrdinal == 3) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                } else if (iOrdinal == 1) {
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                    c26uA01.A0y(56.0f);
                    c26uA01.A0x(12.0f);
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
                    anonymousClass273A01.A2V();
                    anonymousClass273A01.A1Q(AbstractC50172Iv.A05(AbstractC165627oS.A04(c44101wk.A0C), migColorScheme.AeB()));
                    anonymousClass273A01.A11(56.0f);
                    anonymousClass273A01.A2P(ECJ.A0R(fbUserSession, c44101wk, migColorScheme));
                    c26uA01.A2O(anonymousClass273A01);
                    c51502PvA00.A04(c26uA01);
                    c51502Pv = c51502PvA00;
                    c45131yYA0W.A01(c51502Pv.A01());
                } else {
                    if (iOrdinal != 2) {
                        throw AnonymousClass002.A05(enumC46569MFw, AbstractC22351AkC.A00(389), AnonymousClass001.A0k());
                    }
                    C58462jc c58462jc = (C58462jc) obj2;
                    AnonymousClass497 anonymousClass497 = (AnonymousClass497) C272118f.A01(65648);
                    c45131yYA0W = AbstractC22352AkD.A0W();
                    C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                    C51762Ra c51762RaA05 = C2RZ.A05(c44101wk);
                    c51762RaA05.A2P(0);
                    c51762RaA05.A0T();
                    c51762RaA05.A0a(56.0f);
                    c51762RaA05.A1a(AbstractC90174Ip.A0D(c44101wk, Ez9.class, "ProfileHeaderUnitSection", 1046174140));
                    c51502PvA002.A05(c51762RaA05.A2N());
                    c45131yYA0W.A00(c51502PvA002);
                    if (c58462jc != null || anonymousClass497.Aa9() == C0RG.A0C) {
                        C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
                        C32000ExM c32000ExM = new C32000ExM();
                        C31841EuG c31841EuG = new C31841EuG(c32000ExM, c44101wk, 0, 0);
                        c31841EuG.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "entryPoint", "extraData", "fbUserSession", "folderName", "fragmentManager", "lifecycleOwner", "profileBundle", "profileId", "queryModel", "threadCapabilities", "threadSummary", "user"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(14);
                        c31841EuG.A02 = bitSetA1D;
                        c31841EuG.A01 = c32000ExM;
                        c31841EuG.A00 = c44101wk;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32000ExM.A03 = fbUserSession;
                        bitSetA1D.set(4);
                        c32000ExM.A01 = c0x0;
                        bitSetA1D.set(6);
                        c32000ExM.A0D = str;
                        bitSetA1D.set(9);
                        c31841EuG.A0g(z ? 460.0f : 0.0f);
                        C32000ExM c32000ExM2 = c31841EuG.A01;
                        c32000ExM2.A06 = threadSummary;
                        BitSet bitSet = c31841EuG.A02;
                        bitSet.set(12);
                        c32000ExM2.A0A = capabilities;
                        bitSet.set(11);
                        c32000ExM2.A09 = user;
                        bitSet.set(13);
                        c32000ExM2.A04 = c58462jc;
                        bitSet.set(10);
                        c32000ExM2.A08 = migColorScheme;
                        bitSet.set(0);
                        c31841EuG.A0H();
                        C32000ExM c32000ExM3 = c31841EuG.A01;
                        c32000ExM3.A0C = str2;
                        BitSet bitSet2 = c31841EuG.A02;
                        bitSet2.set(2);
                        c32000ExM3.A07 = ebn;
                        bitSet2.set(1);
                        c32000ExM3.A05 = enumC28011By;
                        bitSet2.set(5);
                        c32000ExM3.A02 = lifecycleOwner;
                        bitSet2.set(7);
                        c32000ExM3.A00 = bundle;
                        bitSet2.set(8);
                        c32000ExM3.A0B = parcelableSecondaryData;
                        bitSet2.set(3);
                        AbstractC88894Cm.A05(bitSet2, c31841EuG.A03, 14);
                        c31841EuG.A0D();
                        c51502PvA003.A05(c31841EuG.A01);
                        c45131yYA0W.A00(c51502PvA003);
                        C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                        C51762Ra c51762RaA052 = C2RZ.A05(c44101wk);
                        c51762RaA052.A2P(0);
                        c51762RaA052.A0T();
                        c51762RaA052.A0a(8.0f);
                        c51502PvA004.A05(c51762RaA052.A2N());
                        c45131yYA0W.A00(c51502PvA004);
                    }
                }
                C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
                C25316Bue c25316Bue = new C25316Bue();
                C31842EuH c31842EuH = new C31842EuH(c25316Bue, c44101wk, 0, 0);
                c31842EuH.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "fbUserSession", "user"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(4);
                c31842EuH.A02 = bitSetA1D2;
                c31842EuH.A01 = c25316Bue;
                c31842EuH.A00 = c44101wk;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25316Bue.A00 = fbUserSession;
                bitSetA1D2.set(2);
                c25316Bue.A03 = user;
                bitSetA1D2.set(3);
                c25316Bue.A02 = migColorScheme;
                bitSetA1D2.set(0);
                c25316Bue.A01 = ebn;
                bitSetA1D2.set(1);
                c31842EuH.A0g(512.0f);
                AbstractC88894Cm.A05(c31842EuH.A02, c31842EuH.A03, 4);
                c31842EuH.A0D();
                c51502PvA005.A05(c31842EuH.A01);
                c51502Pv = c51502PvA005;
                c45131yYA0W.A01(c51502Pv.A01());
            }
            return c45131yYA0W.A00;
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A03;
        String str = this.A0C;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C38742IXf c38742IXf = new C38742IXf();
        c38742IXf.A03 = fbUserSession;
        c38742IXf.A01 = 86400L;
        c38742IXf.A05 = new C25641Bzt(str, 2);
        c38742IXf.A04 = AbstractC90174Ip.A06(c44101wk, Ez9.class, "ProfileHeaderUnitSection");
        c45131yYA0W.A01(c38742IXf);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                Ez9 ez9 = (Ez9) abstractC874845h;
                MigColorScheme migColorScheme = this.A07;
                MigColorScheme migColorScheme2 = ez9.A07;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                EBN ebn = this.A06;
                EBN ebn2 = ez9.A06;
                if (ebn != null) {
                    if (!ebn.equals(ebn2)) {
                        return false;
                    }
                } else if (ebn2 != null) {
                    return false;
                }
                String str = this.A0B;
                String str2 = ez9.A0B;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                ParcelableSecondaryData parcelableSecondaryData = this.A0A;
                ParcelableSecondaryData parcelableSecondaryData2 = ez9.A0A;
                if (parcelableSecondaryData != null) {
                    if (!parcelableSecondaryData.equals(parcelableSecondaryData2)) {
                        return false;
                    }
                } else if (parcelableSecondaryData2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = ez9.A03;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EnumC28011By enumC28011By = this.A04;
                EnumC28011By enumC28011By2 = ez9.A04;
                if (enumC28011By != null) {
                    if (!enumC28011By.equals(enumC28011By2)) {
                        return false;
                    }
                } else if (enumC28011By2 != null) {
                    return false;
                }
                C0X0 c0x0 = this.A01;
                C0X0 c0x02 = ez9.A01;
                if (c0x0 != null) {
                    if (!c0x0.equals(c0x02)) {
                        return false;
                    }
                } else if (c0x02 != null) {
                    return false;
                }
                LifecycleOwner lifecycleOwner = this.A02;
                LifecycleOwner lifecycleOwner2 = ez9.A02;
                if (lifecycleOwner != null) {
                    if (!lifecycleOwner.equals(lifecycleOwner2)) {
                        return false;
                    }
                } else if (lifecycleOwner2 != null) {
                    return false;
                }
                Bundle bundle = this.A00;
                Bundle bundle2 = ez9.A00;
                if (bundle != null) {
                    if (!bundle.equals(bundle2)) {
                        return false;
                    }
                } else if (bundle2 != null) {
                    return false;
                }
                String str3 = this.A0C;
                String str4 = ez9.A0C;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                if (this.A0D == ez9.A0D) {
                    Capabilities capabilities = this.A09;
                    Capabilities capabilities2 = ez9.A09;
                    if (capabilities != null) {
                        if (!capabilities.equals(capabilities2)) {
                            return false;
                        }
                    } else if (capabilities2 != null) {
                        return false;
                    }
                    ThreadSummary threadSummary = this.A05;
                    ThreadSummary threadSummary2 = ez9.A05;
                    if (threadSummary != null) {
                        if (!threadSummary.equals(threadSummary2)) {
                            return false;
                        }
                    } else if (threadSummary2 != null) {
                        return false;
                    }
                    User user = this.A08;
                    User user2 = ez9.A08;
                    if (user != null) {
                        if (!user.equals(user2)) {
                            return false;
                        }
                    } else if (user2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
