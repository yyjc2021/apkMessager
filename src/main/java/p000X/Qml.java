package p000X;

import android.location.Location;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthLte;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.papaya.mldw.Event;
import com.facebook.papaya.mldw.Host;
import com.facebook.papaya.store.PapayaStore;
import com.facebook.papaya.store.Property;
import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class Qml {
    public int A00;
    public int A01;
    public long A02;
    public C475727j A03;
    public C1Ae A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C52680PrY A0B;
    public AnonymousClass451 A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;

    public static C06T A00(C06T c06t, AnonymousClass067 anonymousClass067) {
        return c06t == null ? anonymousClass067.A02() : c06t;
    }

    public static C06T A01(AnonymousClass067 anonymousClass067, int i) {
        Integer numValueOf = Integer.valueOf(i);
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, numValueOf, "cell_id");
        return c06tA02;
    }

    public static Double A02(int i) {
        return Double.valueOf((i / 4.0d) / 3600.0d);
    }

    public static Integer A03(CellSignalStrength cellSignalStrength) {
        C24750yX.A0C(cellSignalStrength);
        return Integer.valueOf(cellSignalStrength.getDbm());
    }

    public static void A04(CellSignalStrengthCdma cellSignalStrengthCdma, C06T c06t, Object obj) {
        C06T.A00(c06t, obj, "cdma_ecio_db10");
        C06T.A00(c06t, Integer.valueOf(cellSignalStrengthCdma.getCdmaDbm()), "cdma_rssi_dbm");
        C06T.A00(c06t, Integer.valueOf(cellSignalStrengthCdma.getEvdoEcio()), "evdo_ecio_db10");
        C06T.A00(c06t, Integer.valueOf(cellSignalStrengthCdma.getEvdoDbm()), "evdo_rssi_dbm");
        C06T.A00(c06t, Integer.valueOf(cellSignalStrengthCdma.getEvdoSnr()), "evdo_signal_to_noise");
    }

    public static boolean A05(CellInfo cellInfo) {
        return cellInfo.isRegistered();
    }

    public final ListenableFuture A06(FbUserSession fbUserSession, C48212Mw1 c48212Mw1, String str, List list, boolean z) {
        String str2;
        Double d;
        Double d2;
        C06T c06tA01;
        String str3;
        int i;
        String string;
        A07(z);
        if (z) {
            C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(this.A05);
            try {
                C54046Qn1.A04(c54046Qn1, true);
                C54046Qn1.A02(c54046Qn1, true);
                C54046Qn1.A03(c54046Qn1, false);
                C54046Qn1.A05(c54046Qn1, false);
                c54046Qn1.A04++;
                c54046Qn1.A0A = c54046Qn1.A0B.now();
                C1BN.A09();
                AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_write_start");
                if (abstractC62122riA00 != null) {
                    abstractC62122riA00.A03();
                }
            } catch (IllegalStateException unused) {
            }
        }
        this.A0I = AnonymousClass001.A1O(new Random().nextInt((int) this.A02));
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        GraphQlCallInput ezi = new EZI(31);
        ezi.A0A(AbstractC93724aA.A00(313), str);
        ezi.A07("is_high_freq", false);
        Boolean bool = c48212Mw1.A04;
        if (bool != null) {
            ezi.A0A("app_use_state", bool.booleanValue() ? "FOREGROUND" : "BACKGROUND");
        }
        C52680PrY c52680PrY = this.A0B;
        ezi.A0A("device_id", ((C30851Pw) c52680PrY.A04.get()).A03());
        String strA04 = c52680PrY.A02.A04(C1QL.A0m);
        if (strA04 != null) {
            ezi.A0A(C18M.A00(1280), strA04);
        }
        C48673NGf c48673NGf = c48212Mw1.A01;
        if (c48673NGf != null) {
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(44);
            Location location = c48673NGf.A00;
            c58472jeA0H.A08(com.facebook.location.platform.api.Location.LATITUDE, Double.valueOf(location.getLatitude()));
            c58472jeA0H.A08("longitude", Double.valueOf(location.getLongitude()));
            if (c48673NGf.A02() != null) {
                c58472jeA0H.A08("accuracy_meters", Double.valueOf(c48673NGf.A02().floatValue()));
            }
            c58472jeA0H.A09("age_ms", Integer.valueOf((int) c52680PrY.A05.A01(c48673NGf)));
            Double dA01 = c48673NGf.A01();
            if (dA01 != null) {
                c58472jeA0H.A08(ECE.A00(426), dA01);
            }
            if (location.hasBearing()) {
                float bearing = location.getBearing();
                if (Float.valueOf(bearing) != null) {
                    c58472jeA0H.A08(ECE.A00(439), Double.valueOf(bearing));
                }
            }
            if (location.hasSpeed()) {
                float speed = location.getSpeed();
                if (Float.valueOf(speed) != null) {
                    c58472jeA0H.A08(ECE.A00(696), Double.valueOf(speed));
                }
            }
            if (Boolean.valueOf(location.isFromMockProvider()) != null) {
                c58472jeA0H.A07("is_spoofed", Boolean.valueOf(location.isFromMockProvider()));
            }
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(43);
            c58472jeA0H2.A0B("locations", ImmutableList.m411of((Object) c58472jeA0H));
            ezi.A06(c58472jeA0H2, "location_manager_info");
            if (this.A0G && this.A0I) {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                int i2 = this.A00;
                if (latitude < -85.05112878d || latitude > 85.05112878d || longitude < -180.0d || longitude > 180.0d) {
                    string = null;
                } else {
                    double radians = Math.toRadians(latitude);
                    double dPow = Math.pow(2.0d, i2);
                    int iFloor = (int) Math.floor(((longitude + 180.0d) / 360.0d) * dPow);
                    int iFloor2 = (int) Math.floor(((1.0d - (Math.log(Math.tan(radians) + (1.0d / Math.cos(radians))) / 3.141592653589793d)) / 2.0d) * dPow);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    while (i2 > 0) {
                        i2--;
                        int i3 = 1 << i2;
                        int i4 = 0;
                        int i5 = (iFloor & i3) <= 0 ? 0 : 1;
                        if ((i3 & iFloor2) > 0) {
                            i4 = 2;
                        }
                        sbA0k.append(i5 + i4);
                    }
                    string = sbA0k.toString();
                }
                if (string != null) {
                    InterfaceC76673fl interfaceC76673fl = this.A04.A00.A00;
                    C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 148395);
                    if (this.A0H) {
                        Host host = (Host) C1C7.A03(interfaceC76673fl, fbUserSession, 131931);
                        Event event = Event.$redex_init_class;
                        ImmutableMap.Builder builderA15 = ECF.A15();
                        builderA15.put("user_quadkey", new DataValue(string));
                        C24750yX.A0F(host.log(new Event(18L, ECF.A16(builderA15, "timestamp_ms", new DataValue(Long.valueOf(C273418w.A00(this.A06)))))));
                    } else if (this.A0J) {
                        PapayaStore papayaStore = (PapayaStore) C273418w.A0D(c273418wA01);
                        long millis = TimeUnit.DAYS.toMillis(this.A01);
                        ImmutableMap immutableMap = AbstractC51807P3p.A00;
                        ImmutableMap.Builder builderA152 = ECF.A15();
                        ImmutableMap.Builder builderA153 = ECF.A15();
                        ImmutableMap.Builder builderA154 = ECF.A15();
                        ImmutableMap.Builder builderA155 = ECF.A15();
                        ImmutableMap.Builder builderA156 = ECF.A15();
                        ImmutableMap.Builder builderA157 = ECF.A15();
                        ImmutableMap.Builder builderA158 = ECF.A15();
                        AbstractC50865Og0.A1P(builderA155, string, 42335592L);
                        AbstractC50867Og2.A0z(builderA153, builderA152, builderA154);
                        AbstractC50867Og2.A10(builderA155, builderA152, builderA156, builderA157, builderA158);
                        AbstractC53185Q6b.A00(papayaStore, AbstractC51808P3q.A00, builderA152.build(), null, 3549227375171372L, millis);
                    } else {
                        ImmutableMap immutableMap2 = AbstractC51807P3p.A00;
                        ImmutableMap.Builder builderA159 = ECF.A15();
                        EnumC52204Pfr enumC52204Pfr = EnumC52204Pfr.A0G;
                        ImmutableMap immutableMapA16 = ECF.A16(builderA159, 42335592L, new Property(42335592L, string, enumC52204Pfr));
                        ImmutableMap immutableMap3 = AbstractC51807P3p.A00;
                        PapayaStore papayaStore2 = (PapayaStore) C273418w.A0D(c273418wA01);
                        long millis2 = TimeUnit.DAYS.toMillis(this.A01);
                        C4GG it = immutableMap3.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            papayaStore2.registerProperty(AnonymousClass001.A07(entryA13.getKey()), (EnumC52204Pfr) entryA13.getValue(), millis2, "");
                        }
                        papayaStore2.registerRecord(3549227375171371L, immutableMap3.keySet(), millis2, "");
                        papayaStore2.write(3549227375171371L, immutableMapA16, null, 0L);
                        if (this.A0F) {
                            String str4 = this.A0E;
                            InterfaceC12540aG interfaceC12540aGA00 = AbstractC187008qz.A00();
                            Property property = (Property) immutableMapA16.get(42335592L);
                            if (property != null && property.type == enumC52204Pfr && property.value != null) {
                                C56332fO c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA00, "fa_verification_event"), 51);
                                C51586Ovs c51586Ovs = new C51586Ovs();
                                Property property2 = (Property) immutableMapA16.get(42335592L);
                                c51586Ovs.A07("quadkey", (property2 == null || property2.type != enumC52204Pfr) ? null : (String) property2.value);
                                if (C0JZ.A00(c56332fO)) {
                                    c56332fO.A0C("experiment_name", str4);
                                    c56332fO.A09(c51586Ovs, "metadata");
                                    c56332fO.Beo();
                                }
                            }
                        }
                    }
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "d4g_population");
                    if (c62112rgA0A.isSampled() && C18N.A1X(AbstractC93744aC.A0L(this.A09), 2342158619854776208L)) {
                        c62112rgA0A.A7f("quad_key", string);
                        c62112rgA0A.A7f("experiment_name", this.A0E);
                        c62112rgA0A.A7f("d4g_prod_experiment_name", this.A0D);
                        c62112rgA0A.A0E("background");
                        c62112rgA0A.Beo();
                    }
                }
                ezi.A0A("fa_experiment_name", this.A0E);
                ezi.A0A("fa_experiment_quadkey", string);
            }
        }
        List list2 = c48212Mw1.A0N;
        C4UK c4uk = c48212Mw1.A02;
        Boolean bool2 = c48212Mw1.A06;
        if (list2 != null || c4uk != null || bool2 != null) {
            GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(46);
            if (list2 != null) {
                list2.size();
                int size = list2.size();
                ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                for (int i6 = 0; i6 < size; i6++) {
                    C4UK c4uk2 = (C4UK) list2.get(i6);
                    C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(47);
                    c58472jeA0H3.A0A("hardware_address", c4uk2.A04);
                    c58472jeA0H3.A0A("network_name", c4uk2.A05);
                    c58472jeA0H3.A09("rssi_dbm", Integer.valueOf(c4uk2.A00));
                    c58472jeA0H3.A09("age_ms", Integer.valueOf((int) (((InterfaceC17960lN) c52680PrY.A03.get()).now() - c4uk2.A01)));
                    if (c52680PrY.A06.A00) {
                        c58472jeA0H3.A09("frequency_mhz", c4uk2.A03);
                    }
                    if (c4uk2.A02 != null) {
                        c58472jeA0H3.A07("is_captive_portal", c4uk2.A02);
                    }
                    arrayListA0u.add(c58472jeA0H3);
                }
                graphQlCallInputA0H.A0B("scan_results", arrayListA0u);
            }
            if (c4uk != null) {
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                String str5 = c4uk.A04;
                C06T c06tA02 = anonymousClass067.A02();
                C06T.A00(c06tA02, str5, "hardware_address");
                C06T.A00(c06tA02, c4uk.A05, "network_name");
                C06T.A00(c06tA02, Integer.valueOf(c4uk.A00), "rssi_dbm");
                if (c52680PrY.A06.A00) {
                    C06T.A00(c06tA02, c4uk.A03, "frequency_mhz");
                }
                Boolean bool3 = c4uk.A02;
                if (bool3 != null) {
                    C06T.A00(c06tA02, bool3, "is_captive_portal");
                }
                AbstractC22354AkF.A1B(c06tA02, graphQlCallInputA0H, "connected");
            }
            if (bool2 != null) {
                graphQlCallInputA0H.A07("enabled", bool2);
            }
            ezi.A06(graphQlCallInputA0H, "wifi_info");
        }
        List<C52585Pps> list3 = c48212Mw1.A0H;
        Boolean boolA0K = c48212Mw1.A03;
        if (list3 != null || boolA0K != null) {
            GraphQlCallInput graphQlCallInputA0H2 = AbstractC22352AkD.A0H(38);
            if (list3 != null) {
                list3.size();
                ArrayList arrayListA0r = C18O.A0r(list3);
                for (C52585Pps c52585Pps : list3) {
                    C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(39);
                    c58472jeA0H4.A09("age_ms", Integer.valueOf((int) (((InterfaceC17960lN) c52680PrY.A03.get()).now() - c52585Pps.A01)));
                    c58472jeA0H4.A0A("advertisement_payload_base64", c52585Pps.A03);
                    c58472jeA0H4.A0A("hardware_address", c52585Pps.A02);
                    c58472jeA0H4.A09("rssi_dbm", Integer.valueOf(c52585Pps.A00));
                    arrayListA0r.add(c58472jeA0H4);
                }
                graphQlCallInputA0H2.A0B("scan_results", arrayListA0r);
                if (boolA0K == null) {
                    boolA0K = AnonymousClass001.A0K();
                }
            } else {
                if (boolA0K != null) {
                }
                ezi.A06(graphQlCallInputA0H2, "bluetooth_info");
            }
            graphQlCallInputA0H2.A07("enabled", boolA0K);
            ezi.A06(graphQlCallInputA0H2, "bluetooth_info");
        }
        List list4 = c48212Mw1.A0G;
        if (list4 != null && !list4.isEmpty()) {
            list4.get(0);
        }
        C52714Ps6 c52714Ps6 = c48212Mw1.A00;
        List list5 = c48212Mw1.A0I;
        if (c52714Ps6 != null || list5 != null) {
            GraphQlCallInput graphQlCallInputA0H3 = AbstractC22352AkD.A0H(40);
            if (c52714Ps6 != null) {
                graphQlCallInputA0H3.A0A("phone_type", c52714Ps6.A05);
                graphQlCallInputA0H3.A0A("sim_country_iso", c52714Ps6.A06);
                graphQlCallInputA0H3.A0A(AbstractC93724aA.A00(463), c52714Ps6.A07);
                graphQlCallInputA0H3.A0A(AbstractC93724aA.A00(464), c52714Ps6.A08);
                graphQlCallInputA0H3.A07("has_icc_card", Boolean.valueOf(c52714Ps6.A09));
            }
            if (list5 != null) {
                ArrayList arrayListA0r2 = C18O.A0r(list5);
                int size2 = list5.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    CellInfo cellInfo = (CellInfo) list5.get(i7);
                    if (cellInfo != null) {
                        C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(41);
                        if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
                            c06tA01 = null;
                            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                            C24750yX.A0C(cellIdentity);
                            if (cellIdentity.getBasestationId() != Integer.MAX_VALUE) {
                                Integer numValueOf = Integer.valueOf(cellIdentity.getBasestationId());
                                c06tA01 = anonymousClass0672.A02();
                                C06T.A00(c06tA01, numValueOf, "base_station_id");
                            }
                            if (cellIdentity.getLatitude() != Integer.MAX_VALUE && cellIdentity.getLongitude() != Integer.MAX_VALUE) {
                                C58472je c58472jeA0H6 = AbstractC22352AkD.A0H(36);
                                c58472jeA0H6.A08(com.facebook.location.platform.api.Location.LATITUDE, A02(cellIdentity.getLatitude()));
                                c58472jeA0H6.A08("longitude", A02(cellIdentity.getLongitude()));
                                c06tA01 = A00(c06tA01, anonymousClass0672);
                                c06tA01.A0I(c58472jeA0H6.A03(), "base_station_coordinates");
                            }
                            if (cellIdentity.getNetworkId() != Integer.MAX_VALUE) {
                                Integer numValueOf2 = Integer.valueOf(cellIdentity.getNetworkId());
                                c06tA01 = A00(c06tA01, anonymousClass0672);
                                C06T.A00(c06tA01, numValueOf2, TraceFieldType.NetworkID);
                            }
                            if (cellIdentity.getSystemId() != Integer.MAX_VALUE) {
                                Integer numValueOf3 = Integer.valueOf(cellIdentity.getSystemId());
                                c06tA01 = A00(c06tA01, anonymousClass0672);
                                C06T.A00(c06tA01, numValueOf3, "system_id");
                            }
                            CellSignalStrengthCdma cellSignalStrength = cellInfoCdma.getCellSignalStrength();
                            C24750yX.A0C(cellSignalStrength);
                            Integer numValueOf4 = Integer.valueOf(cellSignalStrength.getCdmaEcio());
                            if (c06tA01 == null) {
                                c06tA01 = anonymousClass0672.A02();
                            }
                            A04(cellSignalStrength, c06tA01, numValueOf4);
                            str3 = "cdma_info";
                        } else if (cellInfo instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                            AnonymousClass067 anonymousClass0673 = GraphQlCallInput.A02;
                            CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                            C24750yX.A0C(cellIdentity2);
                            c06tA01 = cellIdentity2.getCid() != Integer.MAX_VALUE ? A01(anonymousClass0673, cellIdentity2.getCid()) : null;
                            if (cellIdentity2.getLac() != Integer.MAX_VALUE) {
                                Integer numValueOf5 = Integer.valueOf(cellIdentity2.getLac());
                                c06tA01 = A00(c06tA01, anonymousClass0673);
                                C06T.A00(c06tA01, numValueOf5, "location_area_code");
                            }
                            if (cellIdentity2.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf6 = Integer.valueOf(cellIdentity2.getMcc());
                                c06tA01 = A00(c06tA01, anonymousClass0673);
                                C06T.A00(c06tA01, numValueOf6, "mobile_country_code");
                            }
                            if (cellIdentity2.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf7 = Integer.valueOf(cellIdentity2.getMnc());
                                c06tA01 = A00(c06tA01, anonymousClass0673);
                                C06T.A00(c06tA01, numValueOf7, "mobile_network_code");
                            }
                            if (cellIdentity2.getArfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf8 = Integer.valueOf(cellIdentity2.getArfcn());
                                c06tA01 = A00(c06tA01, anonymousClass0673);
                                C06T.A00(c06tA01, numValueOf8, "arfcn");
                            }
                            Integer numA03 = A03(cellInfoGsm.getCellSignalStrength());
                            if (c06tA01 == null) {
                                c06tA01 = anonymousClass0673.A02();
                            }
                            C06T.A00(c06tA01, numA03, "rssi_dbm");
                            str3 = "gsm_info";
                        } else if (cellInfo instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                            AnonymousClass067 anonymousClass0674 = GraphQlCallInput.A02;
                            CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                            C24750yX.A0C(cellIdentity3);
                            c06tA01 = cellIdentity3.getCi() != Integer.MAX_VALUE ? A01(anonymousClass0674, cellIdentity3.getCi()) : null;
                            if (cellIdentity3.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf9 = Integer.valueOf(cellIdentity3.getMcc());
                                c06tA01 = A00(c06tA01, anonymousClass0674);
                                C06T.A00(c06tA01, numValueOf9, "mobile_country_code");
                            }
                            if (cellIdentity3.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf10 = Integer.valueOf(cellIdentity3.getMnc());
                                c06tA01 = A00(c06tA01, anonymousClass0674);
                                C06T.A00(c06tA01, numValueOf10, "mobile_network_code");
                            }
                            if (cellIdentity3.getPci() != Integer.MAX_VALUE) {
                                Integer numValueOf11 = Integer.valueOf(cellIdentity3.getPci());
                                c06tA01 = A00(c06tA01, anonymousClass0674);
                                C06T.A00(c06tA01, numValueOf11, "physical_cell_id");
                            }
                            if (cellIdentity3.getTac() != Integer.MAX_VALUE) {
                                Integer numValueOf12 = Integer.valueOf(cellIdentity3.getTac());
                                c06tA01 = A00(c06tA01, anonymousClass0674);
                                C06T.A00(c06tA01, numValueOf12, "tracking_area_code");
                            }
                            if (cellIdentity3.getEarfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf13 = Integer.valueOf(cellIdentity3.getEarfcn());
                                c06tA01 = A00(c06tA01, anonymousClass0674);
                                C06T.A00(c06tA01, numValueOf13, "earfcn");
                            }
                            CellSignalStrengthLte cellSignalStrength2 = cellInfoLte.getCellSignalStrength();
                            Integer numA032 = A03(cellSignalStrength2);
                            if (c06tA01 == null) {
                                c06tA01 = anonymousClass0674.A02();
                            }
                            C06T.A00(c06tA01, numA032, "rssi_dbm");
                            C06T.A00(c06tA01, Integer.valueOf(cellSignalStrength2.getTimingAdvance()), "timing_advance");
                            str3 = "lte_info";
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            AnonymousClass067 anonymousClass0675 = GraphQlCallInput.A02;
                            CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                            C24750yX.A0C(cellIdentity4);
                            c06tA01 = cellIdentity4.getCid() != Integer.MAX_VALUE ? A01(anonymousClass0675, cellIdentity4.getCid()) : null;
                            if (cellIdentity4.getLac() != Integer.MAX_VALUE) {
                                Integer numValueOf14 = Integer.valueOf(cellIdentity4.getLac());
                                c06tA01 = A00(c06tA01, anonymousClass0675);
                                C06T.A00(c06tA01, numValueOf14, "location_area_code");
                            }
                            if (cellIdentity4.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf15 = Integer.valueOf(cellIdentity4.getMcc());
                                c06tA01 = A00(c06tA01, anonymousClass0675);
                                C06T.A00(c06tA01, numValueOf15, "mobile_country_code");
                            }
                            if (cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf16 = Integer.valueOf(cellIdentity4.getMnc());
                                c06tA01 = A00(c06tA01, anonymousClass0675);
                                C06T.A00(c06tA01, numValueOf16, "mobile_network_code");
                            }
                            if (cellIdentity4.getPsc() != Integer.MAX_VALUE) {
                                Integer numValueOf17 = Integer.valueOf(cellIdentity4.getPsc());
                                c06tA01 = A00(c06tA01, anonymousClass0675);
                                C06T.A00(c06tA01, numValueOf17, "primary_scrambling_code");
                            }
                            if (cellIdentity4.getUarfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf18 = Integer.valueOf(cellIdentity4.getUarfcn());
                                c06tA01 = A00(c06tA01, anonymousClass0675);
                                C06T.A00(c06tA01, numValueOf18, "uarfcn");
                            }
                            Integer numA033 = A03(cellInfoWcdma.getCellSignalStrength());
                            if (c06tA01 == null) {
                                c06tA01 = anonymousClass0675.A02();
                            }
                            C06T.A00(c06tA01, numA033, "rssi_dbm");
                            str3 = "wcdma_info";
                        }
                        AbstractC22354AkF.A1B(c06tA01, c58472jeA0H5, str3);
                        c58472jeA0H5.A09("age_ms", 0);
                        arrayListA0r2.add(c58472jeA0H5);
                    }
                }
                graphQlCallInputA0H3.A0B("scan_results", arrayListA0r2);
                ArrayList arrayListA0r3 = C18O.A0r(list5);
                int size3 = list5.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    CellInfo cellInfo2 = (CellInfo) list5.get(i8);
                    if (A05(cellInfo2)) {
                        arrayListA0r3.add(cellInfo2);
                    }
                }
                ArrayList arrayList = arrayListA0r3.isEmpty() ? null : arrayListA0r3;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (arrayList != null) {
                    int size4 = arrayList.size();
                    for (int i9 = 0; i9 < size4; i9++) {
                        CellInfo cellInfo3 = (CellInfo) arrayList.get(i9);
                        C58472je c58472jeA0H7 = AbstractC22352AkD.A0H(42);
                        if (cellInfo3 instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma2 = (CellInfoCdma) cellInfo3;
                            C52638Pqk c52638Pqk = c52714Ps6 != null ? c52714Ps6.A00 : null;
                            AnonymousClass067 anonymousClass0676 = GraphQlCallInput.A02;
                            C06T c06tA00 = null;
                            CellIdentityCdma cellIdentity5 = cellInfoCdma2.getCellIdentity();
                            C24750yX.A0C(cellIdentity5);
                            if (cellIdentity5.getBasestationId() != Integer.MAX_VALUE) {
                                Integer numValueOf19 = Integer.valueOf(cellIdentity5.getBasestationId());
                                c06tA00 = anonymousClass0676.A02();
                                C06T.A00(c06tA00, numValueOf19, "base_station_id");
                            }
                            if (cellIdentity5.getLatitude() != Integer.MAX_VALUE && cellIdentity5.getLongitude() != Integer.MAX_VALUE && (cellIdentity5.getLatitude() != 0 || cellIdentity5.getLongitude() != 0)) {
                                C58472je c58472jeA0H8 = AbstractC22352AkD.A0H(36);
                                c58472jeA0H8.A08(com.facebook.location.platform.api.Location.LATITUDE, A02(cellIdentity5.getLatitude()));
                                c58472jeA0H8.A08("longitude", A02(cellIdentity5.getLongitude()));
                                c06tA00 = A00(c06tA00, anonymousClass0676);
                                c06tA00.A0I(c58472jeA0H8.A03(), "base_station_coordinates");
                            } else if (c52638Pqk != null && (d = c52638Pqk.A03) != null && (d2 = c52638Pqk.A04) != null && c52638Pqk.A00 == cellIdentity5.getBasestationId() && c52638Pqk.A02 == cellIdentity5.getSystemId() && c52638Pqk.A01 == cellIdentity5.getNetworkId()) {
                                C58472je c58472jeA0H9 = AbstractC22352AkD.A0H(36);
                                c58472jeA0H9.A08(com.facebook.location.platform.api.Location.LATITUDE, d);
                                c58472jeA0H9.A08("longitude", d2);
                                c06tA00 = A00(c06tA00, anonymousClass0676);
                                c06tA00.A0I(c58472jeA0H9.A03(), "base_station_coordinates");
                            }
                            if (cellIdentity5.getNetworkId() != Integer.MAX_VALUE) {
                                Integer numValueOf20 = Integer.valueOf(cellIdentity5.getNetworkId());
                                c06tA00 = A00(c06tA00, anonymousClass0676);
                                C06T.A00(c06tA00, numValueOf20, TraceFieldType.NetworkID);
                            }
                            if (cellIdentity5.getSystemId() != Integer.MAX_VALUE) {
                                Integer numValueOf21 = Integer.valueOf(cellIdentity5.getSystemId());
                                c06tA00 = A00(c06tA00, anonymousClass0676);
                                C06T.A00(c06tA00, numValueOf21, "system_id");
                            }
                            CellSignalStrengthCdma cellSignalStrength3 = cellInfoCdma2.getCellSignalStrength();
                            C24750yX.A0C(cellSignalStrength3);
                            Integer numValueOf22 = Integer.valueOf(cellSignalStrength3.getCdmaEcio());
                            if (c06tA00 == null) {
                                c06tA00 = anonymousClass0676.A02();
                            }
                            A04(cellSignalStrength3, c06tA00, numValueOf22);
                            AbstractC22354AkF.A1B(c06tA00, c58472jeA0H7, "cdma_info");
                        } else if (cellInfo3 instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm2 = (CellInfoGsm) cellInfo3;
                            AnonymousClass067 anonymousClass0677 = GraphQlCallInput.A02;
                            CellIdentityGsm cellIdentity6 = cellInfoGsm2.getCellIdentity();
                            C24750yX.A0C(cellIdentity6);
                            C06T c06tA012 = cellIdentity6.getCid() != Integer.MAX_VALUE ? A01(anonymousClass0677, cellIdentity6.getCid()) : null;
                            if (cellIdentity6.getLac() != Integer.MAX_VALUE) {
                                Integer numValueOf23 = Integer.valueOf(cellIdentity6.getLac());
                                c06tA012 = A00(c06tA012, anonymousClass0677);
                                C06T.A00(c06tA012, numValueOf23, "location_area_code");
                            }
                            if (cellIdentity6.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf24 = Integer.valueOf(cellIdentity6.getMcc());
                                c06tA012 = A00(c06tA012, anonymousClass0677);
                                C06T.A00(c06tA012, numValueOf24, "mobile_country_code");
                            }
                            if (cellIdentity6.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf25 = Integer.valueOf(cellIdentity6.getMnc());
                                c06tA012 = A00(c06tA012, anonymousClass0677);
                                C06T.A00(c06tA012, numValueOf25, "mobile_network_code");
                            }
                            if (cellIdentity6.getArfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf26 = Integer.valueOf(cellIdentity6.getArfcn());
                                c06tA012 = A00(c06tA012, anonymousClass0677);
                                C06T.A00(c06tA012, numValueOf26, "arfcn");
                            }
                            Integer numA034 = A03(cellInfoGsm2.getCellSignalStrength());
                            if (c06tA012 == null) {
                                c06tA012 = anonymousClass0677.A02();
                            }
                            C06T.A00(c06tA012, numA034, "rssi_dbm");
                            AbstractC22354AkF.A1B(c06tA012, c58472jeA0H7, "gsm_info");
                        } else if (cellInfo3 instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte2 = (CellInfoLte) cellInfo3;
                            AnonymousClass067 anonymousClass0678 = GraphQlCallInput.A02;
                            CellIdentityLte cellIdentity7 = cellInfoLte2.getCellIdentity();
                            C24750yX.A0C(cellIdentity7);
                            C06T c06tA013 = cellIdentity7.getCi() != Integer.MAX_VALUE ? A01(anonymousClass0678, cellIdentity7.getCi()) : null;
                            if (cellIdentity7.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf27 = Integer.valueOf(cellIdentity7.getMcc());
                                c06tA013 = A00(c06tA013, anonymousClass0678);
                                C06T.A00(c06tA013, numValueOf27, "mobile_country_code");
                            }
                            if (cellIdentity7.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf28 = Integer.valueOf(cellIdentity7.getMnc());
                                c06tA013 = A00(c06tA013, anonymousClass0678);
                                C06T.A00(c06tA013, numValueOf28, "mobile_network_code");
                            }
                            if (cellIdentity7.getPci() != Integer.MAX_VALUE) {
                                Integer numValueOf29 = Integer.valueOf(cellIdentity7.getPci());
                                c06tA013 = A00(c06tA013, anonymousClass0678);
                                C06T.A00(c06tA013, numValueOf29, "physical_cell_id");
                            }
                            if (cellIdentity7.getTac() != Integer.MAX_VALUE) {
                                Integer numValueOf30 = Integer.valueOf(cellIdentity7.getTac());
                                c06tA013 = A00(c06tA013, anonymousClass0678);
                                C06T.A00(c06tA013, numValueOf30, "tracking_area_code");
                            }
                            if (cellIdentity7.getEarfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf31 = Integer.valueOf(cellIdentity7.getEarfcn());
                                c06tA013 = A00(c06tA013, anonymousClass0678);
                                C06T.A00(c06tA013, numValueOf31, "earfcn");
                            }
                            CellSignalStrengthLte cellSignalStrength4 = cellInfoLte2.getCellSignalStrength();
                            Integer numA035 = A03(cellSignalStrength4);
                            if (c06tA013 == null) {
                                c06tA013 = anonymousClass0678.A02();
                            }
                            C06T.A00(c06tA013, numA035, "rssi_dbm");
                            C06T.A00(c06tA013, Integer.valueOf(cellSignalStrength4.getTimingAdvance()), "timing_advance");
                            AbstractC22354AkF.A1B(c06tA013, c58472jeA0H7, "lte_info");
                        } else if (cellInfo3 instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma2 = (CellInfoWcdma) cellInfo3;
                            AnonymousClass067 anonymousClass0679 = GraphQlCallInput.A02;
                            CellIdentityWcdma cellIdentity8 = cellInfoWcdma2.getCellIdentity();
                            C24750yX.A0C(cellIdentity8);
                            C06T c06tA014 = cellIdentity8.getCid() != Integer.MAX_VALUE ? A01(anonymousClass0679, cellIdentity8.getCid()) : null;
                            if (cellIdentity8.getLac() != Integer.MAX_VALUE) {
                                Integer numValueOf32 = Integer.valueOf(cellIdentity8.getLac());
                                c06tA014 = A00(c06tA014, anonymousClass0679);
                                C06T.A00(c06tA014, numValueOf32, "location_area_code");
                            }
                            if (cellIdentity8.getMcc() != Integer.MAX_VALUE) {
                                Integer numValueOf33 = Integer.valueOf(cellIdentity8.getMcc());
                                c06tA014 = A00(c06tA014, anonymousClass0679);
                                C06T.A00(c06tA014, numValueOf33, "mobile_country_code");
                            }
                            if (cellIdentity8.getMnc() != Integer.MAX_VALUE) {
                                Integer numValueOf34 = Integer.valueOf(cellIdentity8.getMnc());
                                c06tA014 = A00(c06tA014, anonymousClass0679);
                                C06T.A00(c06tA014, numValueOf34, "mobile_network_code");
                            }
                            if (cellIdentity8.getPsc() != Integer.MAX_VALUE) {
                                Integer numValueOf35 = Integer.valueOf(cellIdentity8.getPsc());
                                c06tA014 = A00(c06tA014, anonymousClass0679);
                                C06T.A00(c06tA014, numValueOf35, "primary_scrambling_code");
                            }
                            if (cellIdentity8.getUarfcn() != Integer.MAX_VALUE) {
                                Integer numValueOf36 = Integer.valueOf(cellIdentity8.getUarfcn());
                                c06tA014 = A00(c06tA014, anonymousClass0679);
                                C06T.A00(c06tA014, numValueOf36, "uarfcn");
                            }
                            Integer numA036 = A03(cellInfoWcdma2.getCellSignalStrength());
                            if (c06tA014 == null) {
                                c06tA014 = anonymousClass0679.A02();
                            }
                            C06T.A00(c06tA014, numA036, "rssi_dbm");
                            AbstractC22354AkF.A1B(c06tA014, c58472jeA0H7, "wcdma_info");
                        }
                        arrayListA0t.add(c58472jeA0H7);
                    }
                }
                if (c52714Ps6 != null && (str2 = c52714Ps6.A04) != null && !str2.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                    if (arrayListA0t.isEmpty()) {
                        arrayListA0t.add(AbstractC22352AkD.A0H(42));
                    }
                    GraphQlCallInput graphQlCallInput = (GraphQlCallInput) arrayListA0t.get(0);
                    graphQlCallInput.A0A(AnonymousClass000.A00(75), str2);
                    graphQlCallInput.A0A("network_operator_mcc_mnc", c52714Ps6.A02);
                    graphQlCallInput.A0A("network_operator_name", c52714Ps6.A03);
                    graphQlCallInput.A0A("network_country_iso", c52714Ps6.A01);
                    graphQlCallInput.A07(AbstractC93724aA.A00(377), Boolean.valueOf(c52714Ps6.A0A));
                }
                graphQlCallInputA0H3.A0B("connected", arrayListA0t.isEmpty() ? null : arrayListA0t);
            }
            ezi.A06(graphQlCallInputA0H3, "cell_info");
        }
        String str6 = c48212Mw1.A0B;
        if (str6 != null) {
            ezi.A0A("place_id", str6);
        }
        String str7 = c48212Mw1.A0C;
        if (str7 != null) {
            ezi.A0A("position_in_place", str7);
        }
        String str8 = c48212Mw1.A0D;
        if (str8 != null) {
            ezi.A0A("collection_source", str8);
        }
        List<MQX> list6 = c48212Mw1.A0J;
        if (list6 != null) {
            ArrayList arrayListA0r4 = C18O.A0r(list6);
            for (MQX mqx : list6) {
                C58472je c58472jeA0H10 = AbstractC22352AkD.A0H(45);
                c58472jeA0H10.A0A("message", mqx.A01);
                c58472jeA0H10.A0A("timestamp_ms", String.valueOf(mqx.A00));
                arrayListA0r4.add(c58472jeA0H10);
            }
            ezi.A0B("nmea_messages", arrayListA0r4);
        }
        ezi.A0A(AbstractC44809L6o.A00(458), AbstractC47175Mdf.A00(((C99214kJ) C273418w.A0D(this.A07)).A02(C0RG.A0C, false)));
        L77 l77 = (L77) C272118f.A01(65777);
        ezi.A0A("location_access_precision_level_state", l77.A08(AnonymousClass000.A00(38)) ? "PRECISE" : l77.A08(AnonymousClass000.A00(13)) ? "IMPRECISE" : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        if (!list.isEmpty()) {
            ArrayList arrayListA0r5 = C18O.A0r(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C42J c42j = (C42J) it2.next();
                C58472je c58472jeA0H11 = AbstractC22352AkD.A0H(35);
                C61462qZ c61462qZ = c42j.A01;
                long j = c42j.A00;
                if (Long.valueOf(j) == null) {
                    i = 0;
                } else {
                    long jA07 = AbstractC93734aB.A07(j);
                    i = jA07 > 2147483647L ? Integer.MAX_VALUE : jA07 < -2147483648L ? Integer.MIN_VALUE : (int) jA07;
                }
                c58472jeA0H11.A09("timestamp_sec", Integer.valueOf(i));
                c58472jeA0H11.A0A("hostname", c61462qZ.A04);
                c58472jeA0H11.A0A(C18M.A00(204), c61462qZ.A05);
                c58472jeA0H11.A09("time_to_first_byte_ms", Integer.valueOf((int) c61462qZ.A00));
                c58472jeA0H11.A09("time_to_last_byte_ms", Integer.valueOf((int) c61462qZ.A01));
                c58472jeA0H11.A09(C18M.A00(2211), Integer.valueOf((int) c61462qZ.A02));
                arrayListA0r5.add(c58472jeA0H11);
            }
            ezi.A0B("network_stats", arrayListA0r5);
        }
        graphQlQueryParamSet.A01(ezi, "input");
        C84803wu c84803wu = new C84803wu(C30780Ebr.class, "LocationUpdateMutation", null, "input", "fbandroid", 347706327, 384, 3080966637L, 3080966637L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C99824lL c99824lL = new C99824lL(c84803wu);
        AbstractC93734aB.A1N(c99824lL, 562956621032230L);
        C1OB c1ob = (C1OB) AbstractC93754aD.A0m(this.A04, fbUserSession, 16586);
        AbstractC93734aB.A1N(c99824lL, 562956621032230L);
        ListenableFuture listenableFutureA04 = c1ob.A04(c99824lL);
        C475727j c475727j = new C475727j(new C30618EWk(0, fbUserSession, this, z), listenableFutureA04);
        this.A03 = c475727j;
        C1E6.A0E(c475727j.A00, listenableFutureA04, this.A0C);
        return listenableFutureA04;
    }

    public final void A07(boolean z) {
        C475727j c475727j = this.A03;
        if (c475727j != null) {
            c475727j.A00(false);
            this.A03 = null;
            if (z) {
                ((C54046Qn1) C273418w.A0D(this.A05)).A0A = Long.MIN_VALUE;
            }
        }
    }
}
