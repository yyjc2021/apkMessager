package p000X;

import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.presence.model.PresenceItem;
import com.facebook.presence.model.PresenceList;
import com.facebook.presence.model.upi.PresenceDataStatus;
import com.facebook.presence.model.upi.PresenceInfo;
import com.facebook.presence.model.upi.PresenceResponse;
import com.facebook.presence.model.upi.PresenceResponseType;
import com.facebook.presence.model.upi.PresenceStatus;
import com.facebook.user.model.UserKey;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RQR implements Runnable {
    public static final String __redex_internal_original_name = "PresenceStreamHandler$onDataPayload$1";
    public final /* synthetic */ PresenceStreamHandler A00;
    public final /* synthetic */ byte[] A01;

    public RQR(PresenceStreamHandler presenceStreamHandler, byte[] bArr) {
        this.A00 = presenceStreamHandler;
        this.A01 = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        LinkedHashMap linkedHashMapA1F;
        String strA00;
        PresenceDataStatus presenceDataStatus;
        PresenceResponseType presenceResponseType;
        int i;
        PresenceStatus presenceStatus;
        InterfaceC55536Rk3 interfaceC55536Rk3 = this.A00.streamDataCallbacks;
        byte[] bArr = this.A01;
        R40 r40 = (R40) interfaceC55536Rk3;
        InterfaceC55938Rsp interfaceC55938Rsp = r40.A01;
        String str = r40.A02;
        int iA04 = AbstractC93754aD.A04(interfaceC55938Rsp, str, 1);
        if (bArr.length != 0) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(AbstractC44810L6p.A0v(bArr));
                EnumEntries enumEntries = PresenceDataStatus.A01;
                PresenceDataStatus presenceDataStatus2 = PresenceDataStatus.A03;
                int iOptInt = jSONObjectA18.optInt("ds", presenceDataStatus2.value);
                PresenceDataStatus[] presenceDataStatusArrValues = PresenceDataStatus.values();
                int length = presenceDataStatusArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        presenceDataStatus = presenceDataStatus2;
                        break;
                    }
                    presenceDataStatus = presenceDataStatusArrValues[i2];
                    if (presenceDataStatus.value == iOptInt) {
                        break;
                    } else {
                        i2++;
                    }
                }
                EnumEntries enumEntries2 = PresenceResponseType.A01;
                PresenceResponseType presenceResponseType2 = PresenceResponseType.A07;
                int iOptInt2 = jSONObjectA18.optInt("prt", presenceResponseType2.value);
                PresenceResponseType[] presenceResponseTypeArrValues = PresenceResponseType.values();
                int length2 = presenceResponseTypeArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        presenceResponseType = presenceResponseType2;
                        break;
                    }
                    presenceResponseType = presenceResponseTypeArrValues[i3];
                    if (presenceResponseType.value == iOptInt2) {
                        break;
                    } else {
                        i3++;
                    }
                }
                String strOptString = jSONObjectA18.optString("pid");
                jSONObjectA18.optString("stid");
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                JSONArray jSONArrayOptJSONArray = jSONObjectA18.optJSONArray("ul");
                if (jSONArrayOptJSONArray != null) {
                    int length3 = jSONArrayOptJSONArray.length();
                    int iA09 = 0;
                    while (iA09 < length3) {
                        JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(iA09);
                        long jOptLong = jSONObject.optLong("uid");
                        PresenceStatus presenceStatus2 = PresenceStatus.A05;
                        int iOptInt3 = jSONObject.optInt("ps", presenceStatus2.value);
                        PresenceStatus[] presenceStatusArrValues = PresenceStatus.values();
                        int length4 = presenceStatusArrValues.length;
                        while (true) {
                            if (i >= length4) {
                                presenceStatus = presenceStatus2;
                                break;
                            } else {
                                presenceStatus = presenceStatusArrValues[i];
                                i = presenceStatus.value != iOptInt3 ? i + 1 : 0;
                            }
                        }
                        long jOptLong2 = jSONObject.optLong("lat");
                        long jOptLong3 = jSONObject.optLong("c");
                        long jOptLong4 = jSONObject.optLong("cid");
                        long jOptLong5 = jSONObject.optLong("apu");
                        C47R[] c47rArr = PresenceInfo.A07;
                        Long lValueOf = Long.valueOf(jOptLong);
                        Long lValueOf2 = Long.valueOf(jOptLong2);
                        Long lValueOf3 = Long.valueOf(jOptLong3);
                        Long lValueOf4 = Long.valueOf(jOptLong4);
                        Long lValueOf5 = Long.valueOf(jOptLong5);
                        PresenceInfo presenceInfo = new PresenceInfo();
                        presenceInfo.A05 = lValueOf;
                        presenceInfo.A00 = presenceStatus;
                        presenceInfo.A04 = lValueOf2;
                        presenceInfo.A06 = lValueOf3;
                        presenceInfo.A02 = lValueOf4;
                        presenceInfo.A01 = lValueOf5;
                        presenceInfo.A03 = null;
                        iA09 = ECK.A09(presenceInfo, arrayListA0t, iA09);
                    }
                }
                arrayListA0t.size();
                C47R[] c47rArr2 = PresenceResponse.A05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                boolean zA1W = C18O.A1W(presenceDataStatus, presenceDataStatus2);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = arrayListA0t.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    PresenceInfo presenceInfo2 = (PresenceInfo) it.next();
                    Long l = presenceInfo2.A04;
                    long j = -1;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue != 0) {
                            j = jLongValue;
                        }
                    }
                    String strValueOf = String.valueOf(presenceInfo2.A05);
                    boolean z = false;
                    if (presenceInfo2.A00 == PresenceStatus.A02) {
                        z = true;
                        i4++;
                    }
                    builder.add((Object) new PresenceItem(new UserKey(EnumC27841Bf.FACEBOOK, strValueOf), presenceInfo2.A02, presenceInfo2.A01, presenceInfo2.A03, strOptString, 0, j, z));
                }
                ImmutableList immutableListBuild = builder.build();
                immutableListBuild.size();
                C1YM c1ym = r40.A00;
                PresenceList presenceList = new PresenceList(immutableListBuild);
                String strName = presenceResponseType.name();
                if (strName == null) {
                    strName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                c1ym.A02(presenceList, strOptString, strName, zA1W);
                String strA0j = C18O.A0j(", ", AbstractC12100Xa.A0s(immutableListBuild, new C50913Ogt(12)), C75133cX.A00);
                AbstractC53202Q6t abstractC53202Q6t = AbstractC53202Q6t.$redex_init_class;
                int iOrdinal = presenceResponseType.ordinal();
                Integer num = iOrdinal != 0 ? iOrdinal != iA04 ? iOrdinal != 1 ? iOrdinal != 3 ? C0RG.A09 : C0RG.A08 : C0RG.A07 : C0RG.A06 : C0RG.A05;
                linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
                linkedHashMapA1F.put("publish_id", String.valueOf(strOptString));
                AbstractC93744aC.A1P("fullist", zA1W, linkedHashMapA1F);
                linkedHashMapA1F.put("total_update_size", String.valueOf(immutableListBuild.size()));
                ECG.A1T("num_active_users", linkedHashMapA1F, i4);
                linkedHashMapA1F.put("presence_status_list", AbstractC10760Rg.A0O(strA0j, '[', ']'));
                strA00 = AbstractC152297Am.A00(num);
            } catch (Exception e) {
                linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown exception";
                }
                linkedHashMapA1F.put("exception", message);
                strA00 = AbstractC152297Am.A00(C0RG.A02);
                linkedHashMapA1F.put("reason", strA00);
            }
            interfaceC55938Rsp.A6d(strA00, linkedHashMapA1F);
        }
    }
}
