package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gmx */
/* loaded from: classes7.dex */
public final class C35212Gmx implements HPG {
    public C56662gH A00;
    public C1Ae A01;
    public C5R1 A02;

    @Override // p000X.HPG
    public C35773H1p ACf(FbTraceNode fbTraceNode, Object obj, long j) throws NumberFormatException, C36183HHx {
        Optional present;
        Optional present2;
        Optional present3;
        Optional present4;
        boolean zA0Q = C24750yX.A0Q(0, obj, fbTraceNode);
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        long j2 = Long.parseLong((String) AbstractC272018e.A09(interfaceC76673fl, 66270));
        String str = createCustomizableGroupParams.A0C;
        Optional optionalM407of = (str == null || str.length() == 0) ? Absent.INSTANCE : Optional.m407of(C18O.A0c(str));
        long j3 = createCustomizableGroupParams.A00;
        Optional optionalM407of2 = j3 != 0 ? Optional.m407of(Long.valueOf(j3)) : Absent.INSTANCE;
        boolean z = createCustomizableGroupParams.A0N;
        ImmutableList immutableListA05 = createCustomizableGroupParams.A05();
        C24750yX.A0C(immutableListA05);
        C1F6 c1f6A17 = ECF.A17();
        c1f6A17.A08(new H5H(C18O.A0c((String) AbstractC93744aC.A0f(this.A01, 66270)), null, null));
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA05);
        Iterator<E> it = immutableListA05.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(new H5H(Long.valueOf(AbstractC22358AkJ.A0B(C18N.A0Z(it))), null, null));
        }
        c1f6A17.A07(arrayListA1S);
        ImmutableList immutableListAsList = c1f6A17.build().asList();
        C24750yX.A0C(immutableListAsList);
        ImmutableList immutableListA04 = createCustomizableGroupParams.A04();
        C24750yX.A0C(immutableListA04);
        ImmutableList.Builder builder = ImmutableList.builder();
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA04);
        Iterator<E> it2 = immutableListA04.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(ECG.A14(it2));
        }
        ImmutableList immutableListA0k = ECI.A0k(builder, arrayListA1S2);
        String str2 = createCustomizableGroupParams.A0E;
        Optional present5 = (str2 == null || str2.length() == 0) ? Absent.INSTANCE : new Present(str2);
        String str3 = createCustomizableGroupParams.A0D;
        Optional present6 = (str3 == null || str3.length() == 0) ? Absent.INSTANCE : new Present(str3);
        TriState triStateA03 = createCustomizableGroupParams.A03();
        if (triStateA03.isSet()) {
            present = new Present(triStateA03.asBoolean(false) ? FPH.APPROVALS : FPH.OPEN);
        } else {
            present = Absent.INSTANCE;
        }
        TriState triStateA01 = createCustomizableGroupParams.A01();
        if (triStateA01.isSet()) {
            present2 = new Present(triStateA01.asBoolean(zA0Q) ? FPJ.JOINABLE : FPJ.PRIVATE);
        } else {
            present2 = Absent.INSTANCE;
        }
        TriState triStateA00 = createCustomizableGroupParams.A00();
        if (triStateA00.isSet()) {
            present3 = new Present(triStateA00.asBoolean(false) ? FPI.DISCOVERABLE : FPI.HIDDEN);
        } else {
            present3 = Absent.INSTANCE;
        }
        TriState triStateA02 = createCustomizableGroupParams.A02();
        if (triStateA02.isSet()) {
            present4 = new Present(triStateA02.asBoolean(false) ? FPK.VIDEO_ROOM : FPK.NON_VIDEO_ROOM);
        } else {
            present4 = Absent.INSTANCE;
        }
        String str4 = createCustomizableGroupParams.A0B;
        Optional present7 = (str4 == null || str4.length() == 0) ? Absent.INSTANCE : new Present(str4);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl, 65552));
        C5R1 c5r1 = this.A02;
        C24750yX.A0G(fbUserSessionA08, 0);
        long jA00 = C5R1.A00(c5r1);
        long jA002 = C5R1.A00(c5r1);
        long jA09 = c5r1.A09();
        long j4 = 2 * jA09;
        long jA08 = c5r1.A08();
        long j5 = 2 * jA08;
        long jA07 = c5r1.A07();
        long j6 = 2 * jA07;
        C56662gH c56662gH = this.A00;
        long jA02 = c56662gH.A02(320);
        long jA003 = c56662gH.A00();
        long jA01 = c56662gH.A01();
        try {
            Long l = (Long) optionalM407of2.orNull();
            C58962lG c58962lGA0e = ECI.A0e();
            Long lValueOf = Long.valueOf(j2);
            Long l2 = (Long) optionalM407of.orNull();
            Long l3 = (Long) optionalM407of2.orNull();
            String str5 = (String) present5.orNull();
            String str6 = (String) present6.orNull();
            FPH fph = (FPH) present.orNull();
            FPJ fpj = (FPJ) present2.orNull();
            FPI fpi = (FPI) present3.orNull();
            FPK fpk = (FPK) present4.orNull();
            String str7 = (String) present7.orNull();
            Boolean boolValueOf = Boolean.valueOf(zA0Q);
            Long lValueOf2 = Long.valueOf(jA002);
            Long lValueOf3 = Long.valueOf(jA00);
            Long lValueOf4 = Long.valueOf(j6);
            Long lValueOf5 = Long.valueOf(jA07);
            Long lValueOf6 = Long.valueOf(j5);
            Long lValueOf7 = Long.valueOf(jA08);
            Long lValueOf8 = Long.valueOf(jA02);
            Long lValueOf9 = Long.valueOf(jA003);
            Long lValueOf10 = Long.valueOf(jA01);
            Long lValueOf11 = Long.valueOf(j4);
            Long lValueOf12 = Long.valueOf(jA09);
            C35821H3l c35821H3l = new C35821H3l();
            c35821H3l.managingNeosCount = null;
            c35821H3l.eventCount = null;
            c35821H3l.fetchUsersSeparately = null;
            c35821H3l.fullScreenHeight = lValueOf2;
            c35821H3l.fullScreenWidth = lValueOf3;
            c35821H3l.hashKey = null;
            c35821H3l.includeFullUserInfo = boolValueOf;
            c35821H3l.includeMessageInfo = boolValueOf;
            c35821H3l.itemCount = null;
            c35821H3l.largePreviewWidth = lValueOf4;
            c35821H3l.largePreviewHeight = lValueOf5;
            c35821H3l.mediumPreviewWidth = lValueOf6;
            c35821H3l.mediumPreviewHeight = lValueOf7;
            c35821H3l.msgCount = 20L;
            c35821H3l.profilePicLargeSize = lValueOf8;
            c35821H3l.profilePicMediumSize = lValueOf9;
            c35821H3l.profilePicSmallSize = lValueOf10;
            c35821H3l.smallPreviewWidth = lValueOf11;
            c35821H3l.smallPreviewHeight = lValueOf12;
            c35821H3l.includeCustomerData = false;
            c35821H3l.customerTagCount = null;
            c35821H3l.includeBookingRequests = boolValueOf;
            c35821H3l.pollVotersCount = null;
            c35821H3l.verificationType = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Long lValueOf13 = Long.valueOf(j);
            C35820H3k c35820H3k = new C35820H3k();
            c35820H3k.senderId = lValueOf;
            c35820H3k.participants = immutableListAsList;
            c35820H3k.fbGroupId = l2;
            c35820H3k.coCreatorIds = immutableListA0k;
            c35820H3k.offlineThreadingId = l3;
            c35820H3k.name = str5;
            c35820H3k.description = str6;
            c35820H3k.approvalMode = fph;
            c35820H3k.joinableMode = fpj;
            c35820H3k.discoverableMode = fpi;
            c35820H3k.videoRoomMode = fpk;
            c35820H3k.emoji = null;
            c35820H3k.backgroundColor = null;
            c35820H3k.themeColor = null;
            c35820H3k.outgoingBubbleColor = null;
            c35820H3k.incomingBubbleColor = null;
            c35820H3k.entryPoint = str7;
            c35820H3k.shouldFetchThreadInfo = boolValueOf;
            c35820H3k.createGroupMutationParams = c35821H3l;
            c35820H3k.useExistingGroup = boolValueOf2;
            c35820H3k.attemptId = lValueOf13;
            c35820H3k.optInGroupsSync = null;
            c35820H3k.extra = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            byte[] bArrA00 = c58962lGA0e.A00(c35820H3k);
            C35773H1p c35773H1p = new C35773H1p();
            c35773H1p.requestId = l;
            c35773H1p.payload = bArrA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35773H1p;
        } catch (C79233mE e) {
            C35211Gmw c35211GmwA01 = AbstractC34252GEv.A01(e, EnumC32527FOd.A09.errorCode);
            C36183HHx c36183HHx = new C36183HHx();
            c36183HHx.mMqttRequestResult = c35211GmwA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c36183HHx;
        }
    }

    @Override // p000X.HPG
    public boolean Bbw(HPF hpf) {
        return hpf == EnumC32526FOc.A02;
    }
}
