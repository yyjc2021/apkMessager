package p000X;

import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DTP implements MailboxCallback {
    public Function1 A00;
    public final C273418w A01 = C273518x.A00(284);

    /* JADX WARN: Removed duplicated region for block: B:239:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x034d  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCompletion(MailboxNullable mailboxNullable) {
        Function1 function1;
        ImmutableList immutableListM410of;
        List listA0w;
        Long nullableLong;
        Integer nullableInteger;
        Integer nullableInteger2;
        C24750yX.A0G(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        ImmutableList immutableListA01 = null;
        if (ecs != null) {
            C271818c c271818cA00 = C271818c.A00(65608);
            ecs.mResultSet.getCount();
            C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                long jA07 = AbstractC22353AkE.A07(ecs, iA03, 0);
                boolean zA1Y = AbstractC22361AkM.A1Y(ecs.mResultSet, iA03, 14);
                long j = ecs.mResultSet.getLong(iA03, 13);
                boolean z = !zA1Y;
                int integer = ecs.mResultSet.getInteger(iA03, 30);
                int iIntValue = 0;
                if (z && AbstractC181028fT.A00(Integer.valueOf(integer)) == EnumC182918jA.A04 && (nullableInteger2 = ecs.mResultSet.getNullableInteger(iA03, 54)) != null) {
                    iIntValue = nullableInteger2.intValue();
                }
                int iIntValue2 = 0;
                if (z && AbstractC181028fT.A00(Integer.valueOf(integer)) == EnumC182918jA.A04 && (nullableInteger = ecs.mResultSet.getNullableInteger(iA03, 53)) != null) {
                    iIntValue2 = nullableInteger.intValue();
                }
                int i = iIntValue + iIntValue2;
                String strA0o = AbstractC22357AkI.A0o(ecs, iA03);
                int i2 = (int) ecs.mResultSet.getLong(iA03, 3);
                int i3 = (int) ecs.mResultSet.getLong(iA03, 29);
                Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(iA03, 17);
                int iIntValue3 = nullableInteger3 != null ? nullableInteger3.intValue() : EnumC50832Ma.A05.value;
                Integer nullableInteger4 = ecs.mResultSet.getNullableInteger(iA03, 50);
                if (nullableInteger4 == null) {
                    nullableInteger4 = null;
                }
                String string = ecs.mResultSet.getString(iA03, 32);
                Long nullableLong2 = ecs.mResultSet.getNullableLong(iA03, 31);
                int iLongValue = nullableLong2 != null ? (int) nullableLong2.longValue() : 0;
                String string2 = ecs.mResultSet.getString(iA03, 34);
                Long nullableLong3 = ecs.mResultSet.getNullableLong(iA03, 33);
                int iLongValue2 = nullableLong3 != null ? (int) nullableLong3.longValue() : 0;
                int iLongValue3 = (!((C46M) c271818cA00.get()).BZJ() || (nullableLong = ecs.mResultSet.getNullableLong(iA03, 55)) == null) ? 0 : (int) nullableLong.longValue();
                int iA032 = C18P.A03(ecs.mResultSet.getNullableInteger(iA03, 59));
                String string3 = ecs.mResultSet.getString(iA03, 57);
                if (string3 == null || (listA0w = C18O.A0w(string3, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    Iterator it2 = listA0w.iterator();
                    while (it2.hasNext()) {
                        Long lA0g = AbstractC18180ln.A0g(AbstractC93744aC.A0r(AnonymousClass001.A0h(it2)));
                        if (lA0g != null) {
                            builder2.add((Object) lA0g);
                        }
                    }
                    immutableListM410of = builder2.build();
                }
                C24750yX.A0C(immutableListM410of);
                int size = immutableListM410of.size() + C18P.A03(ecs.mResultSet.getNullableInteger(iA03, 58));
                Integer nullableInteger5 = ecs.mResultSet.getNullableInteger(iA03, 40);
                Integer numA00 = AbstractC182178hg.A00(nullableInteger5 != null ? nullableInteger5 : null);
                Integer nullableInteger6 = ecs.mResultSet.getNullableInteger(iA03, 44);
                Integer numA002 = AbstractC22718AqM.A00(nullableInteger6 != null ? nullableInteger6 : null);
                Long nullableLong4 = ecs.mResultSet.getNullableLong(iA03, 45);
                int iLongValue4 = nullableLong4 != null ? (int) nullableLong4.longValue() : 0;
                Integer nullableInteger7 = ecs.mResultSet.getNullableInteger(iA03, 46);
                if (nullableInteger7 == null) {
                    nullableInteger7 = null;
                }
                Integer numA003 = AbstractC22719AqN.A00(nullableInteger7);
                Long nullableLong5 = ecs.mResultSet.getNullableLong(iA03, 51);
                int iLongValue5 = nullableLong5 != null ? (int) nullableLong5.longValue() : 0;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String strValueOf = String.valueOf(jA07);
                if (strValueOf == null) {
                    C2N6.A07(strValueOf, "id");
                    break;
                }
                String strValueOf2 = String.valueOf(AbstractC22358AkJ.A0A(ecs, iA03));
                if (strValueOf2 == null) {
                    C2N6.A07(strValueOf2, "groupId");
                    break;
                }
                if (strA0o == null) {
                    C2N6.A07(strA0o, "name");
                    break;
                }
                String strA04 = ((C0C9) C273418w.A0D(this.A01)).A04(ecs.mResultSet.getNullableLong(iA03, 6), String.valueOf(AbstractC22357AkI.A0q(ecs, iA03)), String.valueOf(AbstractC22357AkI.A0r(ecs, iA03)), false);
                if (strA04 == null) {
                    strA04 = "";
                }
                String strA10 = AbstractC22357AkI.A10(ecs, iA03);
                EnumC50832Ma enumC50832Ma = (EnumC50832Ma) ((Map) EnumC50832Ma.A00.getValue()).get(Integer.valueOf(iIntValue3));
                EnumC50842Md enumC50842Md = (EnumC50842Md) ((Map) EnumC50842Md.A00.getValue()).get(nullableInteger4);
                Long nullableLong6 = ecs.mResultSet.getNullableLong(iA03, 24);
                int iLongValue6 = nullableLong6 != null ? (int) nullableLong6.longValue() : -1;
                Long nullableLong7 = ecs.mResultSet.getNullableLong(iA03, 28);
                String string4 = ecs.mResultSet.getString(iA03, 23);
                String str = string4 != null ? string4 : "";
                long jA0A = AbstractC93754aD.A0A(ecs.mResultSet.getNullableLong(iA03, 39));
                Integer nullableInteger8 = ecs.mResultSet.getNullableInteger(iA03, 35);
                if (nullableInteger8 == null) {
                    nullableInteger8 = null;
                }
                MemberRequestApprovalSetting memberRequestApprovalSetting = (MemberRequestApprovalSetting) MemberRequestApprovalSetting.A00.get(nullableInteger8);
                if (memberRequestApprovalSetting == null) {
                    memberRequestApprovalSetting = MemberRequestApprovalSetting.A03;
                }
                HashSet hashSetA0e = AbstractC93764aE.A0e("memberRequestApprovalSetting", hashSetA0x, hashSetA0x);
                Integer nullableInteger9 = ecs.mResultSet.getNullableInteger(iA03, 36);
                if (nullableInteger9 == null) {
                    nullableInteger9 = null;
                }
                CommunityNewBadgeStatus communityNewBadgeStatus = (CommunityNewBadgeStatus) CommunityNewBadgeStatus.A00.get(nullableInteger9);
                if (communityNewBadgeStatus == null) {
                    communityNewBadgeStatus = CommunityNewBadgeStatus.A03;
                }
                HashSet hashSetA13 = AbstractC22362AkN.A13("groupParticipationApprovalStatus", AbstractC22362AkN.A13("communityNewBadgeStatus", hashSetA0e));
                Integer nullableInteger10 = ecs.mResultSet.getNullableInteger(iA03, 42);
                if (nullableInteger10 == null) {
                    nullableInteger10 = null;
                }
                EnumC22730Aqb enumC22730Aqb = (EnumC22730Aqb) EnumC22730Aqb.A00.get(nullableInteger10);
                if (enumC22730Aqb == null) {
                    enumC22730Aqb = EnumC22730Aqb.A03;
                }
                builder.add((Object) new Community(enumC22730Aqb, AbstractC22717AqK.A00(ecs.mResultSet.getNullableInteger(iA03, 41)), enumC50832Ma, null, enumC50842Md, communityNewBadgeStatus, memberRequestApprovalSetting, null, null, numA002, numA00, numA003, nullableLong7, null, str, string, strValueOf2, strValueOf, strA10, strA0o, strA04, string2, AbstractC22362AkN.A13("pauseStatus", AbstractC22362AkN.A13("attachEventToChatPermission", AbstractC22362AkN.A13("communityChatsAdminAssistRegistrationStatus", hashSetA13))), i3, size, iLongValue2, iIntValue, iLongValue6, integer, iA032, i2, iLongValue3, iLongValue5, iLongValue4, iLongValue, i, jA0A, j, AbstractC93754aD.A09(ecs.mResultSet.getNullableLong(iA03, 43)), 0L, 0L, zA1Y, AbstractC22361AkM.A1Y(ecs.mResultSet, iA03, 52)));
            }
            immutableListA01 = C1C4.A01(builder);
            function1 = this.A00;
            if (function1 == null) {
                function1.invoke(immutableListA01);
                return;
            }
            C24750yX.A0O("resultReceiver");
        } else {
            function1 = this.A00;
            if (function1 == null) {
            }
        }
        throw C0RU.createAndThrow();
    }
}
