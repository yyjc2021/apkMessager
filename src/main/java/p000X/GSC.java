package p000X;

import android.content.res.Resources;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningAdditionalActionsPageConfig;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GSC {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final FRXPage A00(AdditionalActionsPage additionalActionsPage, ImmutableList immutableList) {
        new HashSet();
        String str = additionalActionsPage.A05;
        String str2 = additionalActionsPage.A06;
        ImmutableList immutableList2 = additionalActionsPage.A02;
        String str3 = additionalActionsPage.A07;
        ImmutableList immutableList3 = additionalActionsPage.A03;
        Integer num = additionalActionsPage.A04;
        ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = additionalActionsPage.A00;
        boolean z = additionalActionsPage.A0C;
        boolean z2 = additionalActionsPage.A0D;
        String str4 = additionalActionsPage.A08;
        String str5 = additionalActionsPage.A09;
        String str6 = additionalActionsPage.A0A;
        HashSet hashSetA0y = C18N.A0y(additionalActionsPage.A0B);
        C2N6.A07(immutableList, "additionalActions");
        AdditionalActionsPage additionalActionsPage2 = new AdditionalActionsPage(proactiveWarningAdditionalActionsPageConfig, immutableList, immutableList2, immutableList3, num, str, str2, str3, str4, str5, str6, hashSetA0y, z, z2);
        FRXPage fRXPage = new FRXPage(additionalActionsPage2.A00(), additionalActionsPage2.A07);
        fRXPage.A01 = additionalActionsPage2;
        return fRXPage;
    }

    public static final FRXPage A01(EvidencePage evidencePage, boolean z) {
        String str = evidencePage.A05;
        FLV flv = evidencePage.A00;
        String str2 = evidencePage.A06;
        String str3 = evidencePage.A07;
        ImmutableList immutableList = evidencePage.A02;
        boolean z2 = evidencePage.A09;
        Integer num = evidencePage.A04;
        User user = evidencePage.A01;
        ImmutableList immutableList2 = evidencePage.A03;
        HashSet hashSetA0y = C18N.A0y(evidencePage.A08);
        EvidencePage evidencePage2 = new EvidencePage();
        evidencePage2.A05 = str;
        evidencePage2.A00 = flv;
        evidencePage2.A06 = str2;
        evidencePage2.A07 = str3;
        evidencePage2.A02 = immutableList;
        evidencePage2.A09 = z2;
        evidencePage2.A0A = z;
        evidencePage2.A04 = num;
        evidencePage2.A01 = user;
        C2N6.A07(immutableList2, "topContactsList");
        evidencePage2.A03 = immutableList2;
        evidencePage2.A08 = Collections.unmodifiableSet(hashSetA0y);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FRXPage fRXPage = new FRXPage(evidencePage2.A00(), evidencePage2.A05);
        fRXPage.A03 = evidencePage2;
        return fRXPage;
    }

    public static final FRXPage A02(GroupMembersPage groupMembersPage, List list) {
        C24750yX.A0G(list, 1);
        String str = groupMembersPage.A04;
        ImmutableList immutableList = groupMembersPage.A00;
        Integer num = groupMembersPage.A02;
        Integer num2 = groupMembersPage.A03;
        HashSet hashSetA0y = C18N.A0y(groupMembersPage.A05);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        C2N6.A07(immutableListCopyOf, "reportedUserIds");
        GroupMembersPage groupMembersPage2 = new GroupMembersPage(immutableList, immutableListCopyOf, num, num2, str, hashSetA0y);
        FRXPage fRXPage = new FRXPage(groupMembersPage2.A00(), groupMembersPage2.A04);
        fRXPage.A06 = groupMembersPage2;
        return fRXPage;
    }

    public static final FRXPage A03(ImmutableList immutableList, String str) {
        HashSet hashSetA12 = ECH.A12();
        EvidenceSearchPage evidenceSearchPage = new EvidenceSearchPage();
        evidenceSearchPage.A02 = null;
        evidenceSearchPage.A01 = null;
        evidenceSearchPage.A00 = immutableList;
        evidenceSearchPage.A03 = str;
        evidenceSearchPage.A04 = Collections.unmodifiableSet(hashSetA12);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FRXPage fRXPage = new FRXPage(evidenceSearchPage.A00(), evidenceSearchPage.A02);
        fRXPage.A04 = evidenceSearchPage;
        return fRXPage;
    }

    public static final ImmutableList A04(GSC gsc, ImmutableList immutableList) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            User userA0Z = C18N.A0Z(c4ggA0e);
            if (userA0Z != null && !C24750yX.areEqual(userA0Z.A17, ECH.A0i(gsc.A01).A17)) {
                builderA0x.add((Object) userA0Z);
            }
        }
        return C1C4.A01(builderA0x);
    }

    public final FRXPage A05(AdditionalActionsPage additionalActionsPage, User user) {
        GL8 gl8;
        ImmutableList immutableList = additionalActionsPage.A01;
        C24750yX.A0C(immutableList);
        C34298GHc c34298GHc = (C34298GHc) C273418w.A0D(this.A03);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            AdditionalAction additionalAction = (AdditionalAction) c4ggA0e.next();
            FLF flfA01 = additionalAction.A01();
            if ((flfA01 == FLF.A03 || flfA01 == FLF.A05) && user != null) {
                int iOrdinal = user.A02().ordinal();
                boolean z = false;
                if (iOrdinal == 2) {
                    gl8 = new GL8(additionalAction);
                } else if (iOrdinal == 1) {
                    C0M4 c0m4 = c34298GHc.A00.A00;
                    String strA0x = ECG.A0x((Resources) c0m4.get());
                    String strA03 = user.A0a.A03();
                    boolean zA0D = user.A0D();
                    gl8 = new GL8(additionalAction);
                    String strA0l = AbstractC93744aC.A0l((Resources) c0m4.get(), strA03, 2132026196);
                    gl8.A05 = strA0l;
                    ECF.A1Y(strA0l);
                    gl8.A04 = AbstractC165617oR.A0t((Resources) c0m4.get(), strA03, strA0x, zA0D ? 2132026202 : 2132026195);
                    if (!zA0D && additionalAction.A09) {
                        z = true;
                    }
                }
                gl8.A09 = z;
                additionalAction = new AdditionalAction(gl8);
            }
            builderA0x.add((Object) additionalAction);
        }
        return A00(additionalActionsPage, C1C4.A01(builderA0x));
    }

    public final FRXPage A06(AdditionalActionsPage additionalActionsPage, FLF... flfArr) {
        C24750yX.A0G(flfArr, 2);
        C273418w.A0G(this.A03);
        ImmutableList immutableList = additionalActionsPage.A01;
        C24750yX.A0C(immutableList);
        FLF[] flfArr2 = (FLF[]) Arrays.copyOf(flfArr, flfArr.length);
        return A00(additionalActionsPage, C34298GHc.A00(immutableList, (FLF[]) Arrays.copyOf(flfArr2, flfArr2.length), AbstractC93744aC.A1W(flfArr2)));
    }

    public final FRXPage A07(ImmutableList immutableList) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListA04 = A04(this, immutableList);
        C2N6.A07(immutableListA04, "members");
        Integer num = C0RG.A01;
        GroupMembersPage groupMembersPage = new GroupMembersPage(immutableListA04, immutableListM410of, null, num, null, ECJ.A0m(num, Property.SYMBOL_Z_ORDER_SOURCE, hashSetA0x, hashSetA0x));
        FRXPage fRXPage = new FRXPage(groupMembersPage.A00(), groupMembersPage.A04);
        fRXPage.A06 = groupMembersPage;
        return fRXPage;
    }
}
