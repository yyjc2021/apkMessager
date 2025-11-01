package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.papaya.mldw.Event;
import com.facebook.papaya.mldw.Host;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class N2Q {
    public final C273418w A00;
    public final C273418w A01 = C273318u.A00(101287);
    public final C273418w A02;
    public final PrivacyContext A03;
    public final String A04;
    public final boolean A05;

    public N2Q() {
        Object objA0D = C273418w.A0D(C273318u.A00(66263));
        C273418w c273418wA00 = C273518x.A00(16469);
        this.A00 = c273418wA00;
        this.A02 = C18N.A0L();
        this.A04 = ((C1D3) C273418w.A0D(c273418wA00)).A04().getCountry();
        this.A05 = C18O.A1W(objA0D, TriState.YES);
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A03 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public final void A00(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        Host host = (Host) C1C7.A05(fbUserSession, 131936);
        if (!C18N.A1X(C273418w.A09(this.A01), 36319480405900627L) || host == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C48c c48cA0A = C273418w.A0A(this.A02);
        c48cA0A.CkB(C1DM.A6j, jCurrentTimeMillis);
        c48cA0A.commit();
        Event event = Event.$redex_init_class;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        DataValue dataValue = DataValue.$redex_init_class;
        builderA0O.put("is_employee", new DataValue(Long.valueOf(this.A05 ? 1L : 0L)));
        builderA0O.put("country", new DataValue(this.A04));
        builderA0O.put("device_os_version", AbstractC44811L6q.A0J(builderA0O, "device_id", AbstractC44811L6q.A0J(builderA0O, "app_major_version", new DataValue(""), ""), ""));
        builderA0O.put("confirmed_interface", new DataValue("messenger_android"));
        builderA0O.put("iab_session_id", AbstractC44811L6q.A0J(builderA0O, "url", AbstractC44811L6q.A0J(builderA0O, "timestamp_ms", new DataValue(Long.valueOf(jCurrentTimeMillis)), ""), ""));
        host.log(new Event(24L, ECF.A16(builderA0O, "action", AbstractC44811L6q.A0J(builderA0O, TraceFieldType.AdhocEventName, new DataValue("mwb_safe_browsing_event"), str))));
    }

    public final void A01(String str, String str2) {
        long j;
        C24750yX.A0G(str, 0);
        switch (str2.hashCode()) {
            case -1293965025:
                if (str2.equals("message_url_clicked")) {
                    j = 1;
                    break;
                } else {
                    return;
                }
            case -1271798875:
                if (str2.equals("warning_card_shown")) {
                    j = 2;
                    break;
                } else {
                    return;
                }
            case -1236977121:
                if (str2.equals("warning_go_back_selected")) {
                    j = 3;
                    break;
                } else {
                    return;
                }
            case -787443493:
                if (str2.equals("warning_learn_more_clicked")) {
                    j = 4;
                    break;
                } else {
                    return;
                }
            case 1491454287:
                if (str2.equals("warning_proceed_selected")) {
                    j = 5;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue >= 0) {
                D2A.A00(this.A03, str, jLongValue);
            }
        }
    }
}
