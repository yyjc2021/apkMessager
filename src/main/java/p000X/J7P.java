package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class J7P {
    public FbUserSession A00;
    public C0M4 A01;
    public C273418w A02;
    public C40677JNu A03;

    public final void A00(C40677JNu c40677JNu, String str) {
        String str2;
        FbUserSession fbUserSession = this.A00;
        C40677JNu c40677JNu2 = this.A03;
        if (c40677JNu2 != null) {
            J6E j6e = (J6E) C273418w.A0D(this.A02);
            C24750yX.A0G(fbUserSession, 0);
            C1NF c1nf = (C1NF) AbstractC93754aD.A0K();
            C1OD c1od = C1OD.A02;
            C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "mn_rtc_cowatch_classic_video_duration");
            if (c62112rgA00.isSampled() && j6e.A00 != 0 && (str2 = j6e.A07) != null && str2.length() != 0) {
                C0M4 c0m4 = j6e.A01;
                c62112rgA00.A7f("living_room_id", ((JB7) c0m4.get()).A02());
                Double dValueOf = Double.valueOf((C18P.A0E(j6e.A02) - j6e.A00) / 1000.0f);
                c62112rgA00.A5g(AbstractC93724aA.A00(496), dValueOf);
                c62112rgA00.A7f(TraceFieldType.VideoId, j6e.A07);
                c62112rgA00.A7f("server_info", ((JB7) c0m4.get()).A04());
                c62112rgA00.A7f(AbstractC93724aA.A00(1077), j6e.A05);
                c62112rgA00.A7f(TraceFieldType.ContentType, j6e.A06);
                c62112rgA00.A7f("amd_source", j6e.A04);
                C78343kV.A03.A05("CoWatchVideoDurationLogger", "Video Ended. ID:%s Type:%s Source:%s AmdSource:%s Duration:%f", j6e.A07, j6e.A06, j6e.A05, j6e.A04, dValueOf);
                c62112rgA00.A7f(AbstractC76793hO.A00(141), ((JB7) c0m4.get()).A03());
                c62112rgA00.Beo();
                j6e.A07 = null;
                j6e.A06 = null;
                j6e.A05 = null;
                j6e.A00 = 0L;
                j6e.A04 = null;
            }
            J6D j6d = (J6D) this.A01.get();
            String str3 = c40677JNu2.A00.mediaID;
            if (str3 == null) {
                str3 = "";
            }
            Map map = j6d.A06;
            J5Y j5y = (J5Y) map.get(str3);
            if (j5y != null) {
                C62112rg c62112rgA002 = C1NF.A00((C1NF) C273418w.A03(j6d.A03), c1od, "ls_cowatch_video_end");
                if (c62112rgA002.isSampled()) {
                    if (j5y.A03 == C6IX.A08) {
                        j5y.A00 += j5y.A02.now() - j5y.A01;
                    }
                    String str4 = j5y.A04;
                    if (str4 != null) {
                        c62112rgA002.A7f(TraceFieldType.VideoId, str4);
                        c62112rgA002.A5g("video_duration_played_ms", Double.valueOf(j5y.A00));
                        c62112rgA002.A7f("cowatch_session_id", ((JB7) C273418w.A0D(j6d.A02)).A02());
                        c62112rgA002.A7f("rtc_group_call_id", ((JB7) C273418w.A0D(j6d.A02)).A04());
                        c62112rgA002.A7f("ls_local_call_id", ((JB7) C273418w.A0D(j6d.A02)).A03());
                        int i = j6d.A00;
                        if (i != Integer.MIN_VALUE) {
                            C62112rg.A07(c62112rgA002, "end_trigger", i);
                        } else {
                            c62112rgA002.A7f("end_trigger", null);
                        }
                        c62112rgA002.A7u("cowatch_userids", ((JB7) C273418w.A0D(j6d.A02)).A00());
                        c62112rgA002.Beo();
                    }
                }
                map.remove(str3);
                j6d.A00 = Integer.MIN_VALUE;
            }
        }
        if (c40677JNu != null) {
            CowatchMediaInfoModel cowatchMediaInfoModel = c40677JNu.A00;
            int i2 = cowatchMediaInfoModel.mediaType;
            String str5 = i2 == 2 ? "video" : i2 == 1 ? "image" : null;
            J6E j6e2 = (J6E) C273418w.A0D(this.A02);
            String str6 = cowatchMediaInfoModel.mediaID;
            if (str6 == null) {
                str6 = "";
            }
            int iIntValue = JEX.A00(cowatchMediaInfoModel.mediaSource).intValue();
            String str7 = iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? XplatRemoteAsset.UNKNOWN : "messaging" : "fb" : "ig";
            C78343kV.A03.A05("CoWatchVideoDurationLogger", "Video started. ID:%s Type:%s Source:%s AmdSource:%s", str6, str5, str7, str);
            j6e2.A07 = str6;
            j6e2.A06 = str5;
            j6e2.A05 = str7;
            j6e2.A00 = C18P.A0E(j6e2.A02);
            j6e2.A04 = str;
            J6D j6d2 = (J6D) this.A01.get();
            String str8 = cowatchMediaInfoModel.mediaID;
            if (str8 == null) {
                str8 = "";
            }
            if (str8.length() != 0) {
                String strA02 = ((JB7) C273418w.A0D(j6d2.A02)).A02();
                int i3 = j6d2.A01;
                if (i3 == Integer.MIN_VALUE || i3 != 0 || strA02 != null) {
                    Map map2 = j6d2.A06;
                    J5Y j5y2 = (J5Y) map2.get(str8);
                    if (j5y2 == null) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(j6d2.A03), "ls_cowatch_video_start");
                        if (c62112rgA0A.isSampled()) {
                            j6d2.A07.get(str8);
                            c62112rgA0A.A7f(TraceFieldType.VideoId, str8);
                            c62112rgA0A.A7f("cowatch_session_id", strA02);
                            c62112rgA0A.A7f("cowatch_ranking_session_id", ((JYB) C273418w.A0D(j6d2.A05)).A01);
                            c62112rgA0A.A7f("tab_name", null);
                            c62112rgA0A.A0E("is_from_search");
                            c62112rgA0A.A7f("rtc_group_call_id", ((JB7) C273418w.A0D(j6d2.A02)).A04());
                            c62112rgA0A.A7f("ls_local_call_id", ((JB7) C273418w.A0D(j6d2.A02)).A03());
                            int i4 = j6d2.A01;
                            if (i4 != Integer.MIN_VALUE) {
                                C62112rg.A07(c62112rgA0A, "play_trigger", i4);
                            } else {
                                c62112rgA0A.A7f("play_trigger", null);
                            }
                            c62112rgA0A.A7f(TraceFieldType.RequestID, null);
                            c62112rgA0A.A7f("call_type", ((JB7) C273418w.A0D(j6d2.A02)).A01());
                            c62112rgA0A.A7u("cowatch_userids", ((JB7) C273418w.A0D(j6d2.A02)).A00());
                            c62112rgA0A.A7f("section_id", null);
                            c62112rgA0A.A6X("section_index", null);
                            c62112rgA0A.Beo();
                        }
                        j6d2.A07.remove(str8);
                        C0Js c0Js = (C0Js) C273418w.A0D(j6d2.A04);
                        C24750yX.A0G(c0Js, 1);
                        j5y2 = new J5Y();
                        j5y2.A02 = c0Js;
                        j5y2.A04 = str8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    j5y2.A01 = j5y2.A02.now();
                    map2.put(str8, j5y2);
                    j6d2.A01 = Integer.MIN_VALUE;
                }
            }
        }
        this.A03 = c40677JNu;
    }
}
