package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ExM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32000ExM extends AbstractC63432tz {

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
    public C58462jc A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28011By A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadSummary A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Capabilities A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ParcelableSecondaryData A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0D;

    public C32000ExM() {
        super("ProfileHeaderUnitContainerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1064355589:
                C4AQ c4aq = c89744Gn.A00.A01;
                String str = (String) c89744Gn.A03[0];
                C35254Gon c35254Gon = (C35254Gon) ((C32000ExM) c4aq).A07;
                if (2 - c35254Gon.f1900$t == 0) {
                    EVt eVt = (EVt) c35254Gon.A00;
                    if (eVt.A01 != null) {
                        C34120G7w c34120G7w = (C34120G7w) C272118f.A01(99675);
                        Context context = eVt.A01;
                        FbUserSession fbUserSession = eVt.A04;
                        Preconditions.checkNotNull(fbUserSession);
                        c34120G7w.A00(context, fbUserSession, str);
                        break;
                    }
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 41825311:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                String str2 = (String) c89744Gn.A03[0];
                C32000ExM c32000ExM = (C32000ExM) c4aq2;
                FbUserSession fbUserSession2 = c32000ExM.A03;
                String str3 = c32000ExM.A0D;
                EBN ebn = c32000ExM.A07;
                ParcelableSecondaryData parcelableSecondaryData = c32000ExM.A0B;
                C5TV c5tv = (C5TV) AbstractC93734aB.A0L(fbUserSession2, 49281).get();
                if (c5tv.A0R() && c5tv.A0J) {
                    C5UK c5ukA01 = C5TV.A01(c5tv);
                    C5UK.A08(C4SM.VIEW_PROFILE_ON_FACEBOOK, c5ukA01, c5ukA01.A08, null, null);
                }
                ebn.Bvf(parcelableSecondaryData, str3, str2);
                break;
            case 1046174140:
                ((C32000ExM) c89744Gn.A00.A01).A07.C13("close_button");
                break;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ba A[PHI: r2
      0x00ba: PHI (r2v13 java.lang.String) = (r2v0 java.lang.String), (r2v14 java.lang.String) binds: [B:97:0x031f, B:15:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0323  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String strA00;
        String strA0t;
        String strA002;
        String strA0n;
        boolean z;
        boolean z2;
        C1CR c1cr;
        EnumC28011By enumC28011By;
        HT4 ht4;
        HT4 ht4A0O;
        HT4 ht42;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0Q;
        HT4 ht43;
        HT4 ht44;
        FbUserSession fbUserSession = this.A03;
        String str = this.A0D;
        ThreadSummary threadSummary = this.A06;
        Capabilities capabilities = this.A0A;
        User user = this.A09;
        EBN ebn = this.A07;
        C58462jc c58462jc = this.A04;
        String str2 = this.A0C;
        MigColorScheme migColorScheme = this.A08;
        EnumC28011By enumC28011By2 = this.A05;
        ParcelableSecondaryData parcelableSecondaryData = this.A0B;
        C0X0 c0x0 = this.A01;
        Bundle bundle = this.A00;
        LifecycleOwner lifecycleOwner = this.A02;
        AbstractC272018e.A05(68277);
        String str3 = ((FbUserSessionImpl) fbUserSession).A00;
        boolean zA00 = ((C1YA) C272118f.A01(67656)).A00();
        C31838EuD c31838EuDA05 = null;
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A1Q(AbstractC50172Iv.A05(AbstractC165627oS.A04(c41681s6.A0C), migColorScheme.AeB()));
        C24014BXn c24014BXnA06 = C25492BxU.A06(c41681s6);
        c24014BXnA06.A01.A00 = fbUserSession;
        c24014BXnA06.A02.set(3);
        if (c58462jc == null || (ht44 = (HT4) c58462jc.A0V(C58462jc.class, -352953873)) == null || (strA00 = ht44.A0l()) == null) {
            Name name = user.A0a;
            strA00 = name.A00() != null ? name.A00() : "";
        }
        c24014BXnA06.A01.A04 = strA00;
        c24014BXnA06.A02.set(4);
        if (c58462jc == null || (ht43 = (HT4) c58462jc.A0V(C58462jc.class, -352953873)) == null) {
            strA0t = user.A1S;
            if (Platform.stringIsNullOrEmpty(strA0t) || !C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136152093928L)) {
                strA002 = null;
            } else if (strA0t != null) {
                strA002 = AbstractC22999AvA.A00(strA0t);
            }
        } else {
            strA0t = ht43.A0t(-265713450);
            if (Platform.stringIsNullOrEmpty(strA0t) || !C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136152093928L)) {
            }
        }
        C25492BxU c25492BxU = c24014BXnA06.A01;
        c25492BxU.A07 = strA002;
        c25492BxU.A01 = ebn;
        BitSet bitSet = c24014BXnA06.A02;
        bitSet.set(1);
        c25492BxU.A05 = str;
        bitSet.set(5);
        c24014BXnA06.A01.A03 = (c58462jc == null || (ht42 = (HT4) c58462jc.A0V(C58462jc.class, -352953873)) == null || (ht4A0J = C18N.A0J(ht42, C58462jc.class, 178851754, -147077083)) == null || zA00 || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 106642994, -560048329)) == null || (ht4A0Q = ECF.A0Q(ht4A0J2, C58462jc.class, 2077789424)) == null) ? null : ht4A0Q.A0n();
        c24014BXnA06.A02.set(2);
        if (c58462jc == null || (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -352953873)) == null || (ht4A0O = ECF.A0O(ht4, C58462jc.class, -1544114931)) == null || (strA0n = ht4A0O.A0n()) == null) {
            strA0n = user.A04() != null ? user.A04().A00(MinidumpReader.MODULE_FULL_SIZE).url : null;
        }
        C25492BxU c25492BxU2 = c24014BXnA06.A01;
        c25492BxU2.A06 = strA0n;
        BitSet bitSet2 = c24014BXnA06.A02;
        bitSet2.set(6);
        if (zA00 || user.A05) {
            z = false;
        } else {
            z = true;
            if (user.A0B()) {
            }
        }
        c25492BxU2.A0A = z;
        c25492BxU2.A09 = (zA00 || user.A05 || user.A0B()) ? false : true;
        c25492BxU2.A02 = migColorScheme;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c24014BXnA06.A03, 7);
        c24014BXnA06.A0D();
        c26uA0Q.A2P(c24014BXnA06.A01);
        boolean z3 = true;
        if (threadSummary == null || (enumC28011By = threadSummary.A0c) == null) {
            z2 = false;
        } else {
            z2 = true;
            if (!enumC28011By.A03()) {
            }
        }
        if (!str3.equals(user.A17) && !z2) {
            z3 = false;
        }
        C31995Ewz c31995Ewz = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        c26uA01.A2U();
        c26uA01.A0x(8.0f);
        if (!z3) {
            c31838EuDA05 = C32061EyL.A05(c41681s6);
            C32061EyL c32061EyL = c31838EuDA05.A01;
            c32061EyL.A01 = fbUserSession;
            BitSet bitSet3 = c31838EuDA05.A02;
            bitSet3.set(3);
            c32061EyL.A0A = str;
            bitSet3.set(5);
            c32061EyL.A09 = str2;
            bitSet3.set(2);
            c32061EyL.A06 = migColorScheme;
            bitSet3.set(0);
            c32061EyL.A03 = threadSummary;
            bitSet3.set(6);
            c32061EyL.A07 = user;
            bitSet3.set(7);
            c32061EyL.A02 = enumC28011By2;
            bitSet3.set(4);
            c32061EyL.A00 = c0x0;
            c32061EyL.A05 = ebn;
            bitSet3.set(1);
        }
        c26uA01.A2O(c31838EuDA05);
        C31840EuF c31840EuFA06 = C32053EyD.A06(c41681s6);
        C32053EyD c32053EyD = c31840EuFA06.A01;
        c32053EyD.A03 = fbUserSession;
        BitSet bitSet4 = c31840EuFA06.A02;
        bitSet4.set(3);
        c32053EyD.A06 = threadSummary;
        bitSet4.set(9);
        c32053EyD.A0A = capabilities;
        bitSet4.set(8);
        c32053EyD.A09 = user;
        bitSet4.set(10);
        c32053EyD.A08 = migColorScheme;
        bitSet4.set(0);
        c32053EyD.A07 = ebn;
        bitSet4.set(1);
        c32053EyD.A05 = enumC28011By2;
        bitSet4.set(4);
        c32053EyD.A00 = bundle;
        bitSet4.set(7);
        c32053EyD.A01 = c0x0;
        bitSet4.set(5);
        c32053EyD.A02 = lifecycleOwner;
        bitSet4.set(6);
        c32053EyD.A0B = parcelableSecondaryData;
        bitSet4.set(2);
        ECH.A1L(c31840EuFA06, bitSet4, c31840EuFA06.A03);
        c26uA01.A2P(c31840EuFA06.A01);
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 48) && !C5UL.A00(fbUserSession, user.A0n) && (c1cr = user.A0X) != C1CR.A07 && c1cr != C1CR.A0A && !zA00 && !user.A05 && !user.A0B()) {
            boolean zA1W = C18O.A1W(c1cr, C1CR.A05);
            C31995Ewz c31995Ewz2 = new C31995Ewz();
            C31839EuE c31839EuE = new C31839EuE(c31995Ewz2, c41681s6, 0, 0);
            c31839EuE.A03 = new String[]{"colorScheme", "fbUserSession", "title"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            c31839EuE.A02 = bitSetA1D;
            c31839EuE.A01 = c31995Ewz2;
            c31839EuE.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c31995Ewz2.A00 = fbUserSession;
            bitSetA1D.set(1);
            c31995Ewz2.A03 = ((AbstractC88894Cm) c31839EuE).A02.A0C(zA1W ? 2132035314 : 2132035313);
            BitSet bitSet5 = c31839EuE.A02;
            bitSet5.set(2);
            c31839EuE.A01.A02 = migColorScheme;
            bitSet5.set(0);
            c31839EuE.A01.A01 = zA1W ? c41681s6.A0G(C32000ExM.class, "ProfileHeaderUnitContainerComponent", new Object[]{user.A1S}, -1064355589) : C25492BxU.A05(c41681s6, "view_profile_button");
            AbstractC88894Cm.A05(c31839EuE.A02, c31839EuE.A03, 3);
            c31839EuE.A0D();
            c31995Ewz = c31839EuE.A01;
        }
        AbstractC22355AkG.A1C(c26uA01, c26uA0Q, c31995Ewz);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A07, this.A0C, this.A0B, this.A03, this.A05, this.A01, this.A02, this.A00, this.A0D, this.A04, this.A0A, this.A06, this.A09};
    }
}
