package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GrR implements HR5 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ G65 A04;
    public final /* synthetic */ EEv A05;
    public final /* synthetic */ C33892Fxh A06;
    public final /* synthetic */ C35347GqU A07;
    public final /* synthetic */ EMU A08;
    public final /* synthetic */ boolean A09;

    public GrR(G65 g65, EEv eEv, C33892Fxh c33892Fxh, C35347GqU c35347GqU, EMU emu, int i, int i2, int i3, int i4, boolean z) {
        this.A07 = c35347GqU;
        this.A04 = g65;
        this.A06 = c33892Fxh;
        this.A05 = eEv;
        this.A00 = i;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = i4;
        this.A08 = emu;
        this.A09 = z;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) throws Resources.NotFoundException {
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return null;
        }
        C35347GqU c35347GqU = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A08;
        GwG gwG = new GwG(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 1);
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 6);
        C30417EMf c30417EMf = c35347GqU.A0E;
        C24750yX.A0H(c30417EMf, 1, platformSearchUserData);
        EMC emc = c30417EMf.A04;
        InterfaceC162287iU interfaceC162287iUA0A = emc.A0A(platformSearchUserData);
        long jHashCode = platformSearchUserData.A05.hashCode();
        C51332Ox c51332OxA0N = ((C36571hz) C273418w.A0D(emc.A0F)).A0N(((PlatformSearchData) platformSearchUserData).A02, ((G7j) C273418w.A0D(emc.A0A)).A00(platformSearchUserData));
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        AnonymousClass573 anonymousClass573A05 = EMC.A05(emc, c53292Zf, c51332OxA0N);
        C109915Di c109915DiA04 = EMC.A04(platformSearchUserData, emc);
        if (interfaceC162287iUA0A == null) {
            C18960nH.A0E("PlatformSearchResult", "Could not create ListItemName for user with ID");
            return null;
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(c30417EMf.A05);
        c1083656wA0c.A00 = jHashCode;
        c1083656wA0c.A03(interfaceC162287iUA0A);
        c1083656wA0c.A03 = anonymousClass573A05;
        c1083656wA0c.A02 = c109915DiA04;
        c1083656wA0c.A06(C18N.A0c());
        c1083656wA0c.A04 = eg4;
        if (c35347GqU.A0I) {
            C35347GqU.A03(c30246EEu, c35347GqU, c1083656wA0c);
        }
        InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) eg4, (Object) gwG);
        C24750yX.A0G(immutableListM412of, 0);
        return ECI.A0K(interfaceC163557keA00, immutableListM412of);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e3  */
    @Override // p000X.HR5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) throws Resources.NotFoundException {
        boolean zA1O;
        AnonymousClass573 anonymousClass573A0Z;
        GKO gko;
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return null;
        }
        C35347GqU c35347GqU = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A08;
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 5);
        HashMap mapA0w = c35347GqU.A01;
        if (mapA0w == null) {
            mapA0w = AnonymousClass001.A0w();
        }
        EMS ems = new EMS(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 3);
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList.size() == 2) {
            String str = threadSummary.A1s;
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                if (AbstractC57752iI.A00(C2NN.A01(threadParticipantA0j), str)) {
                    gko = new GKO(threadSummary, interfaceC36423HSd, ems, c35347GqU.A0E, threadParticipantA0j.A05.A0G, mapA0w);
                    break;
                }
            }
            zA1O = AnonymousClass001.A1O((threadSummary.A0i.A04 > (-12L) ? 1 : (threadSummary.A0i.A04 == (-12L) ? 0 : -1)));
            C30417EMf c30417EMf = c35347GqU.A0E;
            if (zA1O) {
                AbstractC22357AkI.A1T(c30417EMf, interfaceC36423HSd, 3);
                anonymousClass573A0Z = ECI.A0Z(threadSummary, c30417EMf.A04);
            } else {
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4v;
                AbstractC22357AkI.A1T(c30417EMf, interfaceC36423HSd, 3);
                EMC emc = c30417EMf.A04;
                int iA04 = AbstractC165617oR.A0D(emc.A08).A04(enumC34131dQ);
                MigColorScheme migColorScheme = emc.A0H;
                int iBCJ = migColorScheme.BCJ();
                int iB7P = migColorScheme.B7P();
                Float fValueOf = Float.valueOf(36.0f);
                C5D8 c5d8 = new C5D8();
                c5d8.A03 = iA04;
                c5d8.A02 = iB7P;
                c5d8.A01 = iBCJ;
                c5d8.A00 = 12.0f;
                c5d8.A04 = fValueOf;
                c5d8.A05 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass573A0Z = c5d8;
            }
            gko = new GKO(anonymousClass573A0Z, threadSummary, interfaceC36423HSd, c30417EMf);
        } else {
            zA1O = AnonymousClass001.A1O((threadSummary.A0i.A04 > (-12L) ? 1 : (threadSummary.A0i.A04 == (-12L) ? 0 : -1)));
            C30417EMf c30417EMf2 = c35347GqU.A0E;
            if (zA1O) {
            }
            gko = new GKO(anonymousClass573A0Z, threadSummary, interfaceC36423HSd, c30417EMf2);
        }
        C1083656w c1083656wA00 = gko.A00();
        if (c35347GqU.A0I) {
            C35347GqU.A03(c30246EEu, c35347GqU, c1083656wA00);
        }
        c1083656wA00.A04 = eg4;
        return ECI.A0K(c1083656wA00.A00(), eg4);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(final G3O g3o, Object obj) throws Resources.NotFoundException {
        final C35347GqU c35347GqU = this.A07;
        final int i = this.A01;
        final int i2 = this.A02;
        final InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        C30417EMf c30417EMf = c35347GqU.A0E;
        UBW ubw = new UBW() { // from class: X.Guj
            @Override // p000X.UBW
            public final void onClick(View view) {
                C35347GqU c35347GqU2 = c35347GqU;
                G3O g3o2 = g3o;
                int i3 = i;
                int i4 = i2;
                InterfaceC36423HSd interfaceC36423HSd2 = interfaceC36423HSd;
                HRI hri = c35347GqU2.A0C;
                if (hri != null) {
                    hri.Boo(interfaceC36423HSd2, g3o2.A03, null, AbstractC33282Fmw.A00(g3o2.A01), i3, i4, true);
                }
            }
        };
        C24750yX.A0G(g3o, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        C5CF c5cf = C5CF.A0A;
        LinkedList linkedListA11 = C18N.A11();
        long j = g3o.A00;
        EMC emc = c30417EMf.A04;
        C1083956z c1083956zA00 = AbstractC1083856y.A00(g3o.A03);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        Drawable drawableA04 = c50202Iy.A04(emc.A02, emc.A03, C2J0.A0B);
        C5D4 c5d4 = new C5D4();
        c5d4.A01 = drawableA04;
        c5d4.A00 = 0.6f;
        c5d4.A02 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C79793nF c79793nF = C79793nF.A02;
        C5CH c5ch = C5CH.A05;
        Context context = c30417EMf.A00;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19003f);
        int iA00 = AbstractC22353AkE.A00();
        int iA01 = AbstractC22353AkE.A01();
        C5CG c5cg = new C5CG(C2I4.A03.A00(context), Layout.Alignment.ALIGN_NORMAL, 16, c30417EMf.A05.B7S(), 1, true);
        C24750yX.A0B(c5ch);
        C5CF c5cf2 = new C5CF(c5cg, c5ch, c79793nF, dimensionPixelSize, iA01, iA01, 0, 0, iA00, 0);
        linkedListA11.add(C57A.A09.A00(ubw, null));
        return C5CK.A00(c1083956zA00, null, c5d4, c5cf2, builder, null, linkedListA11, j);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        C35347GqU c35347GqU = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        int i = this.A02;
        int i2 = this.A01;
        C27543Cx4 c27543Cx4 = new C27543Cx4(interfaceC36423HSd, c35347GqU, null, i, false);
        String str = c31757Es4.A04;
        C27289Cs3 c27289Cs3 = new C27289Cs3(interfaceC36423HSd, c35347GqU, str, i2);
        EnumC32497FMp enumC32497FMp = c31757Es4.A00;
        String str2 = c31757Es4.A08;
        List list = c31757Es4.A0F;
        C31757Es4 c31757Es42 = new C31757Es4(enumC32497FMp, c27543Cx4, c27289Cs3, null, str, str2, c31757Es4.A07, c31757Es4.A06, c31757Es4.A0A, c31757Es4.A0B, c31757Es4.A09, null, null, list, c31757Es4.A0E, c31757Es4.A0D, c31757Es4.A0G, false);
        AnonymousClass595 anonymousClass595 = new AnonymousClass595();
        anonymousClass595.A00 = c31757Es42;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass595;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4, types: [X.0DK] */
    @Override // p000X.HR5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) throws Resources.NotFoundException {
        SpannableString spannableStringA00;
        AnonymousClass573 anonymousClass573A0Z;
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return null;
        }
        C35347GqU c35347GqU = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A08;
        C30417EMf c30417EMf = c35347GqU.A0E;
        C24750yX.A0H(c30417EMf, 1, messageSearchMessageModel);
        ThreadSummary threadSummary = messageSearchMessageModel.A01;
        Context context = c30417EMf.A00;
        FbUserSession fbUserSession = c30417EMf.A01;
        C2VJ c2vj = (C2VJ) AbstractC93744aC.A0c(context, 1, 68519);
        String str = messageSearchMessageModel.A08;
        if (str.length() == 0 && (str = messageSearchMessageModel.A07) == null) {
            str = "";
        }
        ImmutableList immutableList = messageSearchMessageModel.A03;
        MigColorScheme migColorScheme = c30417EMf.A05;
        ?? spannableStringBuilder = str;
        if (str == null) {
            spannableStringBuilder = "";
        } else if (immutableList != null) {
            spannableStringBuilder = new SpannableStringBuilder(str);
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ECJ.A0r(context, spannableStringBuilder, migColorScheme, c4ggA0e);
            }
        }
        InterfaceC162287iU interfaceC162287iUA0B = null;
        ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
        String str2 = messageSearchMessageModel.A0C;
        String string = messageSearchMessageModel.A0E;
        String str3 = messageSearchMessageModel.A0D;
        if (threadKey != null) {
            boolean zA1Z = AbstractC22355AkG.A1Z(fbUserSession, str2);
            if (ThreadKey.A0q(threadKey)) {
                string = !zA1Z ? "" : context.getResources().getString(2132025952);
                if (string != null || string.length() == 0) {
                    spannableStringA00 = spannableStringBuilder;
                } else {
                    ?? A0H = AbstractC165637oT.A0H(context);
                    A0H.A02(2132025953);
                    A0H.A07("%1$s", string);
                    A0H.A04(spannableStringBuilder, "%2$s", C18N.A1Z(), 33);
                    spannableStringA00 = A0H.A00();
                }
            } else {
                if (!zA1Z) {
                    if (string == null || string.length() == 0) {
                        string = str3;
                    }
                }
                if (string != null) {
                    spannableStringA00 = spannableStringBuilder;
                }
            }
        }
        String strA03 = c2vj.A03(messageSearchMessageModel.A00 * 1000);
        long jA06 = AbstractC165607oQ.A06(spannableStringBuilder);
        if (threadSummary != null) {
            EMC emc = c30417EMf.A04;
            anonymousClass573A0Z = ECI.A0Z(threadSummary, emc);
            interfaceC162287iUA0B = emc.A0B(threadSummary);
        } else {
            anonymousClass573A0Z = null;
        }
        C152467Be c152467Be = EMC.A0K;
        C24750yX.A0G(spannableStringA00, 0);
        C109935Dk c109935DkA00 = C7UQ.A00(C29V.A0B, C29T.A04, spannableStringA00, strA03, 1, false);
        if (anonymousClass573A0Z == null) {
            return null;
        }
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A00 = jA06;
        c1083656wA0W.A03 = anonymousClass573A0Z;
        if (interfaceC162287iUA0B == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0W.A03(interfaceC162287iUA0B);
        c1083656wA0W.A02 = c109935DkA00;
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 8);
        c1083656wA0W.A04 = eg4;
        if (c35347GqU.A0I) {
            C35347GqU.A03(c30246EEu, c35347GqU, c1083656wA0W);
        }
        return ECI.A0K(c1083656wA0W.A00(), eg4);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) throws Resources.NotFoundException {
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return null;
        }
        C35347GqU c35347GqU = this.A07;
        InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A01;
        int i4 = this.A03;
        EMU emu = this.A08;
        C30417EMf c30417EMf = c35347GqU.A0E;
        C18P.A1I(c30417EMf, messageSearchThreadModel);
        ThreadSummary threadSummary = messageSearchThreadModel.A02;
        long jA08 = ECF.A08(threadSummary);
        EMC emc = c30417EMf.A04;
        AnonymousClass573 anonymousClass573A0Z = ECI.A0Z(threadSummary, emc);
        InterfaceC162287iU interfaceC162287iUA0B = emc.A0B(threadSummary);
        String strA0r = messageSearchThreadModel.A08;
        AnonymousClass571 anonymousClass571A00 = ((strA0r == null || strA0r.length() == 0) && (strA0r = AbstractC22360AkL.A0r(c30417EMf.A00.getResources(), messageSearchThreadModel.A00, R.plurals._name_removed__res_0x7f12007f)) == null) ? null : AnonymousClass570.A00(strA0r);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A05(c30417EMf.A05);
        c1083656wA0c.A00 = jA08;
        c1083656wA0c.A03 = anonymousClass573A0Z;
        c1083656wA0c.A03(interfaceC162287iUA0B);
        c1083656wA0c.A02 = anonymousClass571A00;
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i, i2, i3, i4, 7);
        c1083656wA0c.A04 = eg4;
        if (c35347GqU.A0I) {
            C35347GqU.A03(c30246EEu, c35347GqU, c1083656wA0c);
        }
        return ECI.A0K(c1083656wA0c.A00(), eg4);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0115 A[PHI: r1
      0x0115: PHI (r1v27 int) = (r1v26 int), (r1v28 int) binds: [B:11:0x004e, B:15:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011b A[PHI: r0
      0x011b: PHI (r0v131 int) = (r0v130 int), (r0v132 int), (r0v133 int) binds: [B:9:0x004b, B:13:0x0051, B:16:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0161  */
    @Override // p000X.HR5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) throws Resources.NotFoundException, NumberFormatException {
        boolean z;
        boolean z2;
        C1CQ c1cq;
        boolean z3;
        C30461EOj c30461EOj;
        Integer num;
        int i;
        C31757Es4 c31757Es4;
        String str;
        FN5 fn5;
        C30246EEu c30246EEu = (C30246EEu) obj;
        if (c30246EEu == null) {
            return null;
        }
        final C35347GqU c35347GqU = this.A07;
        G65 g65 = this.A04;
        C33892Fxh c33892Fxh = this.A06;
        final InterfaceC36423HSd interfaceC36423HSd = this.A05.A00;
        final int i2 = this.A00;
        final int i3 = this.A02;
        final int i4 = this.A01;
        final int i5 = this.A03;
        EMU emu = this.A08;
        boolean z4 = this.A09;
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        C28061Ce c28061CeA06 = AbstractC28041Cc.A08.A06("messenger_search_friendship_status_update").A06(user.A17);
        C1CQ c1cq2 = user.A0e;
        Integer numValueOf = 5;
        if (c1cq2 != null) {
            int iOrdinal = c1cq2.ordinal();
            int i6 = 1;
            int i7 = 0;
            if (iOrdinal != 1) {
                i7 = 2;
                if (iOrdinal != 2) {
                    i6 = 3;
                    if (iOrdinal != 3) {
                        i7 = 4;
                        if (iOrdinal == 4) {
                            numValueOf = Integer.valueOf(i6);
                        } else if (iOrdinal == 5) {
                            numValueOf = Integer.valueOf(i7);
                        }
                    }
                }
            }
        }
        int iAtr = fbSharedPreferencesA0W.Atr(c28061CeA06, numValueOf.intValue());
        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
        boolean z5 = dataSourceIdentifier == ClientDataSourceIdentifier.A0K && ((fn5 = c35347GqU.A09) == FN5.A04 || fn5 == FN5.A0S);
        if ("sdk_server_entities_named_dsq1_contact_and_group".equals(interfaceC36423HSd.AxF()) || "sdk_server_entities_named_dsq1_non_contact".equals(interfaceC36423HSd.AxF())) {
            z = true;
        } else {
            z = false;
            if (z5) {
            }
        }
        Integer numValueOf2 = null;
        String str2 = g65 == null ? null : g65.A05;
        if (z) {
            z2 = C2wZ.A00(ECF.A0u(c35347GqU.A06), str2, user.A1S);
        }
        C1CP c1cpA0j = ECH.A0j(user);
        if (Integer.valueOf(iAtr) == null) {
            c1cq = C1CQ.UNKNOWN;
        } else if (iAtr == 0) {
            c1cq = C1CQ.CANNOT_REQUEST;
        } else if (iAtr == 1) {
            c1cq = C1CQ.ARE_FRIENDS;
        } else if (iAtr == 2) {
            c1cq = C1CQ.INCOMING_REQUEST;
        } else if (iAtr == 3) {
            c1cq = C1CQ.OUTGOING_REQUEST;
        } else if (iAtr == 4) {
            c1cq = C1CQ.CAN_REQUEST;
        }
        c1cpA0j.A0X = c1cq;
        if (z2) {
            String str3 = user.A1E;
            List listA0t = str3 == null ? AnonymousClass001.A0t() : Arrays.asList(str3.split(AbstractC93724aA.A00(285)));
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Iterator it = listA0t.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                try {
                    AnonymousClass001.A1J(hashSetA0x, Integer.parseInt(strA0h));
                } catch (NumberFormatException unused) {
                    AbstractC19000nL.A02("ListItemFromSearchItemTransformer", AbstractC10760Rg.A0Z("Failed to parse context type: ", strA0h));
                }
            }
            EnumC30391EKz enumC30391EKz = user.A0d;
            if (enumC30391EKz != null) {
                hashSetA0x.add(enumC30391EKz.mValue);
            }
            hashSetA0x.add(EnumC30391EKz.A0A.mValue);
            String strA06 = AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, hashSetA0x);
            c1cpA0j.A16 = strA06;
            c33892Fxh.A00 = strA06;
        }
        User userA11 = ECF.A11(c1cpA0j);
        final C30246EEu c30246EEuA03 = C30246EEu.A03(c30246EEu.A03, dataSourceIdentifier, c30246EEu.A08, userA11);
        FN5 fn52 = FN5.A0F;
        FN5 fn53 = c35347GqU.A09;
        boolean zBooleanValue = fn52.equals(fn53) ? false : c35347GqU.A0F.booleanValue();
        C2B8 c2b8 = c35347GqU.A0A;
        if (c2b8 != null) {
            z3 = c2b8 == C2B8.A02;
        }
        Integer num2 = ((interfaceC36423HSd == EL0.A0u || interfaceC36423HSd.AxF().contains("sdk_server_entities_named_dsq1_non_contact")) && C18N.A1X(ECI.A0b(c35347GqU.A06), 36324423913002540L)) ? C0RG.A0C : C0RG.A00;
        EMS ems = new EMS(interfaceC36423HSd, c30246EEu, c35347GqU, emu, i2, i3, i4, i5, 2);
        InterfaceC36300HNb interfaceC36300HNb = new InterfaceC36300HNb() { // from class: X.Gr0
            @Override // p000X.InterfaceC36300HNb
            public final void C78() {
                C35347GqU c35347GqU2 = c35347GqU;
                C30246EEu c30246EEu2 = c30246EEuA03;
                InterfaceC36423HSd interfaceC36423HSd2 = interfaceC36423HSd;
                int i8 = i3;
                int i9 = i4;
                int iIntValue = i5;
                HRI hri = c35347GqU2.A0C;
                if (hri != null) {
                    FN5 fn54 = c35347GqU2.A09;
                    Integer num3 = c35347GqU2.A0G;
                    if (num3 != null) {
                        iIntValue = num3.intValue();
                    }
                    hri.C79(fn54, interfaceC36423HSd2, c30246EEu2, i8, i9, iIntValue);
                }
            }
        };
        boolean zA1W = C18O.A1W(interfaceC36423HSd, EL0.A0f);
        C30417EMf c30417EMf = c35347GqU.A0E;
        EMD emd = new EMD(fn53, interfaceC36300HNb, ems, c30417EMf, c30246EEu, userA11, num2, c35347GqU.A01, zBooleanValue, z2, z3, zA1W);
        FbUserSession fbUserSession = c35347GqU.A03;
        C1083656w c1083656wA00 = emd.A00();
        if (c1083656wA00 == null) {
            return null;
        }
        EG4 eg4 = new EG4(interfaceC36423HSd, c30246EEuA03, c35347GqU, emu, i2, i3, i4, i5, 4);
        EMT emt = !C1070551c.A02(c30246EEuA03.A08) ? new EMT(interfaceC36423HSd, c30246EEuA03, c35347GqU, emu, i2, i3, i4, i5, 1) : null;
        if (c35347GqU.A0I) {
            C35347GqU.A03(c30246EEuA03, c35347GqU, c1083656wA00);
        }
        c1083656wA00.A04 = eg4;
        c1083656wA00.A05 = emt;
        long j = Long.parseLong(userA11.A17);
        if (i3 == 0 && fn53 == FN5.A04 && (c30461EOj = c35347GqU.A0D) != null && !userA11.A0B() && z4) {
            Long lValueOf = Long.valueOf(j);
            C31757Es4 c31757Es42 = null;
            if (!C24750yX.areEqual(lValueOf, c30461EOj.A02)) {
                c30461EOj.A05 = AbstractC07270Ab.A00(null);
                c30461EOj.A02 = lValueOf;
                Runnable runnable = c30461EOj.A03;
                if (runnable != null) {
                    c30461EOj.A00.removeCallbacks(runnable);
                }
                c30461EOj.A03 = null;
                C32712FZr c32712FZr = c30461EOj.A01;
                InterfaceC44248KtU interfaceC44248KtU = c32712FZr.A02;
                if (interfaceC44248KtU != null) {
                    interfaceC44248KtU.cancel();
                }
                c32712FZr.A02 = null;
            } else if (!C24750yX.areEqual(c30461EOj.A04, str2) && c30461EOj.A05.getValue() != null) {
                C0WC c0wc = c30461EOj.A05;
                C31757Es4 c31757Es43 = (C31757Es4) c0wc.getValue();
                if (c31757Es43 != null) {
                    EnumC32497FMp enumC32497FMp = c31757Es43.A00;
                    String str4 = c31757Es43.A04;
                    String str5 = c31757Es43.A08;
                    List list = c31757Es43.A0F;
                    String str6 = c31757Es43.A07;
                    String str7 = c31757Es43.A06;
                    C27543Cx4 c27543Cx4 = c31757Es43.A01;
                    C27289Cs3 c27289Cs3 = c31757Es43.A02;
                    boolean z6 = c31757Es43.A0G;
                    String str8 = c31757Es43.A0A;
                    String str9 = c31757Es43.A0B;
                    String str10 = c31757Es43.A09;
                    List list2 = c31757Es43.A0E;
                    List list3 = c31757Es43.A0D;
                    String str11 = c31757Es43.A05;
                    EnumC681038m enumC681038m = c31757Es43.A03;
                    String str12 = c31757Es43.A0C;
                    C24750yX.A0G(enumC32497FMp, 0);
                    AbstractC22360AkL.A0x(1, 2, str4, str5, list);
                    C18O.A1N(str6, 4, str7);
                    c31757Es42 = new C31757Es4(enumC32497FMp, c27543Cx4, c27289Cs3, enumC681038m, str4, str5, str6, str7, str8, str9, str10, str11, str12, list, list2, list3, z6, true);
                }
                c0wc.D60(c31757Es42);
                c30461EOj.A04 = str2;
            }
            EnumC681038m enumC681038m2 = userA11.A0c;
            if (enumC681038m2 != null && enumC681038m2 != EnumC681038m.A02) {
                C0M4 c0m4 = c35347GqU.A06;
                c0m4.get();
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342058311884968L) && (enumC681038m2 == EnumC681038m.A03 || C18N.A1X(C1CO.A04(c0m4), 72342058312081579L))) {
                    C34211GCr c34211GCr = new C34211GCr(interfaceC36423HSd, c35347GqU, enumC681038m2, str2, i4);
                    EnumC34131dQ enumC34131dQ = null;
                    if (C18N.A1X(C1CO.A04(c0m4), 72342058312212653L)) {
                        String strA0e = C18O.A0e();
                        long jA0B = C18N.A0B(C1CO.A04(c0m4), 72623533288981906L);
                        C24750yX.A0G(strA0e, 2);
                        if (c30461EOj.A03 == null && ((c31757Es4 = (C31757Es4) c30461EOj.A05.getValue()) == null || (str = c31757Es4.A0C) == null || j != Long.parseLong(str))) {
                            HF0 hf0 = new HF0(c30461EOj, c34211GCr, enumC681038m2, strA0e, j);
                            c30461EOj.A03 = hf0;
                            c30461EOj.A00.postDelayed(hf0, jA0B);
                        }
                        numValueOf2 = Integer.valueOf(C18N.A08(C1CO.A04(c0m4), 72623533289178515L));
                    }
                    int iA08 = C18N.A08(C1CO.A04(c0m4), 72623533289440661L);
                    Integer[] numArrA00 = C0RG.A00(4);
                    int length = numArrA00.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 < length) {
                            num = numArrA00[i8];
                            switch (num.intValue()) {
                                case 1:
                                    i = 2;
                                    break;
                                case 2:
                                    i = 3;
                                    break;
                                case 3:
                                    i = 4;
                                    break;
                                default:
                                    i = 1;
                                    break;
                            }
                            if (i != iA08) {
                                i8++;
                            }
                        } else {
                            num = null;
                        }
                    }
                    Integer num3 = C0RG.A01;
                    if ((num == num3 || num == C0RG.A0N) && c30461EOj.A05.getValue() == null) {
                        Context context = c35347GqU.A02;
                        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                        Integer num4 = C0RG.A0N;
                        String string = num == num4 ? context.getResources().getString(2132018320) : "";
                        boolean z7 = true;
                        if (num != num4) {
                            z7 = false;
                            if (num == num3) {
                                enumC34131dQ = EnumC34131dQ.A6d;
                            }
                        }
                        String string2 = context.getResources().getString(2132018323);
                        C207679tO c207679tO = new C207679tO(c34211GCr, c35347GqU, enumC681038m2, j);
                        C18O.A1L(string, 0, migColorSchemeA0Y);
                        C5BY c5by = new C5BY();
                        c5by.A04 = string;
                        c5by.A05 = z7;
                        c5by.A00 = enumC34131dQ;
                        c5by.A02 = migColorSchemeA0Y;
                        c5by.A03 = string2;
                        c5by.A01 = c207679tO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC22355AkG.A1S(c1083656wA00, c5by);
                    }
                    InterfaceC163557ke interfaceC163557keA00 = c1083656wA00.A00();
                    ImmutableList immutableListM412of = emt != null ? ImmutableList.m412of((Object) eg4, (Object) emt) : ImmutableList.m411of((Object) eg4);
                    C24750yX.A0G(immutableListM412of, 0);
                    AnonymousClass575 anonymousClass575A0K = ECI.A0K(interfaceC163557keA00, immutableListM412of);
                    C27543Cx4 c27543Cx42 = new C27543Cx4(interfaceC36423HSd, c35347GqU, eg4, 0, true);
                    C27289Cs3 c27289Cs32 = new C27289Cs3(interfaceC36423HSd, c35347GqU, str2, i4);
                    MigColorScheme migColorScheme = c30417EMf.A05;
                    C24750yX.A0G(migColorScheme, 3);
                    AnonymousClass597 anonymousClass597 = new AnonymousClass597();
                    anonymousClass597.A00 = j;
                    anonymousClass597.A01 = anonymousClass575A0K;
                    anonymousClass597.A06 = migColorScheme;
                    anonymousClass597.A02 = c30461EOj;
                    anonymousClass597.A07 = enumC681038m2;
                    anonymousClass597.A03 = c34211GCr;
                    anonymousClass597.A04 = c27543Cx42;
                    anonymousClass597.A05 = c27289Cs32;
                    anonymousClass597.A09 = numValueOf2;
                    anonymousClass597.A08 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return anonymousClass597;
                }
            }
        }
        InterfaceC163557ke interfaceC163557keA002 = c1083656wA00.A00();
        ImmutableList immutableListM412of2 = emt != null ? ImmutableList.m412of((Object) eg4, (Object) emt) : ImmutableList.m411of((Object) eg4);
        C24750yX.A0G(immutableListM412of2, 0);
        return ECI.A0K(interfaceC163557keA002, immutableListM412of2);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        return null;
    }
}
