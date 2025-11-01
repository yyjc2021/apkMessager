package p000X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ez2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32104Ez2 extends AbstractC874845h {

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
    public InterfaceC875145m A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30148EAi A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    public C32104Ez2() {
        super("ProfileBottomSheetSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A06;
        String str = this.A0C;
        User user = this.A0A;
        EBN ebn = this.A08;
        MigColorScheme migColorScheme = this.A09;
        EnumC28011By enumC28011By = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        Bundle bundle = this.A00;
        C0X0 c0x0 = this.A01;
        InterfaceC875145m interfaceC875145m = this.A04;
        LifecycleOwner lifecycleOwner = this.A02;
        InterfaceC30148EAi interfaceC30148EAi = this.A07;
        C24750yX.A0G(c44101wk, 0);
        C18O.A1N(fbUserSession, 1, user);
        C24750yX.A0G(ebn, 6);
        C24750yX.A0G(migColorScheme, 8);
        C24750yX.A0G(lifecycleOwner, 14);
        C24750yX.A0G(interfaceC30148EAi, 15);
        C45141yZ c45141yZ = new C45141yZ();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C32006ExS c32006ExS = new C32006ExS();
        C31837EuC c31837EuC = new C31837EuC(c32006ExS, c44101wk, 0, 0);
        String[] strArr = {"colorScheme", "contentViewManager", "contextualProfileActionsListener", "extraData", "fbUserSession", "folderName", "fragmentManager", "friendRequestSentListener", "lifecycleOwner", "profileBundle", "profileId", "shouldDisplayContextualProfilePhoto", "threadCapabilities", "threadSummary", "user"};
        c31837EuC.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(15);
        c31837EuC.A02 = bitSetA1D;
        c31837EuC.A01 = c32006ExS;
        c31837EuC.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32006ExS.A03 = fbUserSession;
        bitSetA1D.set(4);
        c32006ExS.A0C = str;
        bitSetA1D.set(10);
        c32006ExS.A06 = threadSummary;
        bitSetA1D.set(13);
        bitSetA1D.set(12);
        c32006ExS.A08 = ebn;
        bitSetA1D.set(2);
        c32006ExS.A0A = user;
        bitSetA1D.set(14);
        c32006ExS.A09 = migColorScheme;
        bitSetA1D.set(0);
        c32006ExS.A05 = enumC28011By;
        bitSetA1D.set(5);
        c32006ExS.A0B = parcelableSecondaryData;
        bitSetA1D.set(3);
        c32006ExS.A01 = c0x0;
        bitSetA1D.set(6);
        c32006ExS.A04 = interfaceC875145m;
        bitSetA1D.set(1);
        c32006ExS.A00 = bundle;
        bitSetA1D.set(9);
        c32006ExS.A0D = true;
        bitSetA1D.set(11);
        c32006ExS.A02 = lifecycleOwner;
        bitSetA1D.set(8);
        c32006ExS.A07 = interfaceC30148EAi;
        AbstractC93744aC.A1G(c31837EuC, bitSetA1D, strArr, 7, 15);
        c51502PvA00.A05(c31837EuC.A01);
        c45141yZ.A00.add(c51502PvA00.A01());
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32104Ez2 c32104Ez2 = (C32104Ez2) abstractC874845h;
                MigColorScheme migColorScheme = this.A09;
                MigColorScheme migColorScheme2 = c32104Ez2.A09;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                InterfaceC875145m interfaceC875145m = this.A04;
                InterfaceC875145m interfaceC875145m2 = c32104Ez2.A04;
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.equals(interfaceC875145m2)) {
                        return false;
                    }
                } else if (interfaceC875145m2 != null) {
                    return false;
                }
                EBN ebn = this.A08;
                EBN ebn2 = c32104Ez2.A08;
                if (ebn != null) {
                    if (!ebn.equals(ebn2)) {
                        return false;
                    }
                } else if (ebn2 != null) {
                    return false;
                }
                ParcelableSecondaryData parcelableSecondaryData = this.A0B;
                ParcelableSecondaryData parcelableSecondaryData2 = c32104Ez2.A0B;
                if (parcelableSecondaryData != null) {
                    if (!parcelableSecondaryData.equals(parcelableSecondaryData2)) {
                        return false;
                    }
                } else if (parcelableSecondaryData2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = c32104Ez2.A03;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EnumC28011By enumC28011By = this.A05;
                EnumC28011By enumC28011By2 = c32104Ez2.A05;
                if (enumC28011By != null) {
                    if (!enumC28011By.equals(enumC28011By2)) {
                        return false;
                    }
                } else if (enumC28011By2 != null) {
                    return false;
                }
                C0X0 c0x0 = this.A01;
                C0X0 c0x02 = c32104Ez2.A01;
                if (c0x0 != null) {
                    if (!c0x0.equals(c0x02)) {
                        return false;
                    }
                } else if (c0x02 != null) {
                    return false;
                }
                InterfaceC30148EAi interfaceC30148EAi = this.A07;
                InterfaceC30148EAi interfaceC30148EAi2 = c32104Ez2.A07;
                if (interfaceC30148EAi != null) {
                    if (!interfaceC30148EAi.equals(interfaceC30148EAi2)) {
                        return false;
                    }
                } else if (interfaceC30148EAi2 != null) {
                    return false;
                }
                LifecycleOwner lifecycleOwner = this.A02;
                LifecycleOwner lifecycleOwner2 = c32104Ez2.A02;
                if (lifecycleOwner != null) {
                    if (!lifecycleOwner.equals(lifecycleOwner2)) {
                        return false;
                    }
                } else if (lifecycleOwner2 != null) {
                    return false;
                }
                Bundle bundle = this.A00;
                Bundle bundle2 = c32104Ez2.A00;
                if (bundle != null) {
                    if (!bundle.equals(bundle2)) {
                        return false;
                    }
                } else if (bundle2 != null) {
                    return false;
                }
                ThreadSummary threadSummary = this.A06;
                ThreadSummary threadSummary2 = c32104Ez2.A06;
                if (threadSummary != null) {
                    if (!threadSummary.equals(threadSummary2)) {
                        return false;
                    }
                } else if (threadSummary2 != null) {
                    return false;
                }
                User user = this.A0A;
                User user2 = c32104Ez2.A0A;
                if (user != null) {
                    if (!user.equals(user2)) {
                        return false;
                    }
                } else if (user2 != null) {
                    return false;
                }
                String str = this.A0C;
                String str2 = c32104Ez2.A0C;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
