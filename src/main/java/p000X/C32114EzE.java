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

/* renamed from: X.EzE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32114EzE extends AbstractC874845h {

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

    public C32114EzE() {
        super("ProfileSection");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C32073EyX) abstractC64162vT2).A00 = ((C32073EyX) abstractC64162vT).A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C32073EyX c32073EyX = (C32073EyX) super.A03;
        Object objA05 = AbstractC272018e.A05(68277);
        if (objA05 != null) {
            c32073EyX.A00 = (C5UL) objA05;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        FbUserSession fbUserSession = this.A03;
        ThreadSummary threadSummary = this.A05;
        Capabilities capabilities = this.A09;
        String str = this.A0C;
        User user = this.A08;
        EBN ebn = this.A06;
        String str2 = this.A0B;
        MigColorScheme migColorScheme = this.A07;
        EnumC28011By enumC28011By = this.A04;
        ParcelableSecondaryData parcelableSecondaryData = this.A0A;
        Bundle bundle = this.A00;
        C0X0 c0x0 = this.A01;
        LifecycleOwner lifecycleOwner = this.A02;
        boolean zA00 = ((C1YA) C272118f.A01(67656)).A00();
        if (C5UL.A00(fbUserSession, user.A0n) || zA00) {
            z = false;
        } else {
            z = true;
            if (user.A0B()) {
            }
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        Ez9 ez9 = new Ez9();
        ez9.A03 = fbUserSession;
        ez9.A0C = str;
        ez9.A05 = threadSummary;
        ez9.A09 = capabilities;
        ez9.A06 = ebn;
        ez9.A08 = user;
        ez9.A0B = str2;
        ez9.A07 = migColorScheme;
        ez9.A0D = !z;
        ez9.A04 = enumC28011By;
        ez9.A00 = bundle;
        ez9.A0A = parcelableSecondaryData;
        ez9.A01 = c0x0;
        ez9.A02 = lifecycleOwner;
        c45131yYA0W.A01(ez9);
        if (z) {
            C25608BzM c25608BzM = new C25608BzM();
            c25608BzM.A00 = fbUserSession;
            c25608BzM.A04 = str;
            c25608BzM.A03 = user;
            c25608BzM.A02 = migColorScheme;
            c25608BzM.A01 = ebn;
            c45131yYA0W.A01(c25608BzM);
        }
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32073EyX();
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
                C32114EzE c32114EzE = (C32114EzE) abstractC874845h;
                MigColorScheme migColorScheme = this.A07;
                MigColorScheme migColorScheme2 = c32114EzE.A07;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                EBN ebn = this.A06;
                EBN ebn2 = c32114EzE.A06;
                if (ebn != null) {
                    if (!ebn.equals(ebn2)) {
                        return false;
                    }
                } else if (ebn2 != null) {
                    return false;
                }
                String str = this.A0B;
                String str2 = c32114EzE.A0B;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                ParcelableSecondaryData parcelableSecondaryData = this.A0A;
                ParcelableSecondaryData parcelableSecondaryData2 = c32114EzE.A0A;
                if (parcelableSecondaryData != null) {
                    if (!parcelableSecondaryData.equals(parcelableSecondaryData2)) {
                        return false;
                    }
                } else if (parcelableSecondaryData2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A03;
                FbUserSession fbUserSession2 = c32114EzE.A03;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                EnumC28011By enumC28011By = this.A04;
                EnumC28011By enumC28011By2 = c32114EzE.A04;
                if (enumC28011By != null) {
                    if (!enumC28011By.equals(enumC28011By2)) {
                        return false;
                    }
                } else if (enumC28011By2 != null) {
                    return false;
                }
                C0X0 c0x0 = this.A01;
                C0X0 c0x02 = c32114EzE.A01;
                if (c0x0 != null) {
                    if (!c0x0.equals(c0x02)) {
                        return false;
                    }
                } else if (c0x02 != null) {
                    return false;
                }
                LifecycleOwner lifecycleOwner = this.A02;
                LifecycleOwner lifecycleOwner2 = c32114EzE.A02;
                if (lifecycleOwner != null) {
                    if (!lifecycleOwner.equals(lifecycleOwner2)) {
                        return false;
                    }
                } else if (lifecycleOwner2 != null) {
                    return false;
                }
                Bundle bundle = this.A00;
                Bundle bundle2 = c32114EzE.A00;
                if (bundle != null) {
                    if (!bundle.equals(bundle2)) {
                        return false;
                    }
                } else if (bundle2 != null) {
                    return false;
                }
                Capabilities capabilities = this.A09;
                Capabilities capabilities2 = c32114EzE.A09;
                if (capabilities != null) {
                    if (!capabilities.equals(capabilities2)) {
                        return false;
                    }
                } else if (capabilities2 != null) {
                    return false;
                }
                ThreadSummary threadSummary = this.A05;
                ThreadSummary threadSummary2 = c32114EzE.A05;
                if (threadSummary != null) {
                    if (!threadSummary.equals(threadSummary2)) {
                        return false;
                    }
                } else if (threadSummary2 != null) {
                    return false;
                }
                User user = this.A08;
                User user2 = c32114EzE.A08;
                if (user != null) {
                    if (!user.equals(user2)) {
                        return false;
                    }
                } else if (user2 != null) {
                    return false;
                }
                String str3 = this.A0C;
                String str4 = c32114EzE.A0C;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
