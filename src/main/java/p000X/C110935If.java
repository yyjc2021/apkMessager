package p000X;

import android.content.Context;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.UUID;

/* renamed from: X.5If, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110935If {
    public final Context A00;
    public final InterfaceC12540aG A01;
    public final C4JT A02;
    public final C4DV A03;
    public final QuickPerformanceLogger A04;
    public final InterfaceC162717jF A05;

    @NeverInline
    public C110935If(Context context, InterfaceC12540aG interfaceC12540aG, C4JT c4jt, InterfaceC162717jF interfaceC162717jF, C4DV c4dv) {
        C24750yX.A0G(interfaceC162717jF, 1);
        C24750yX.A0G(context, 4);
        this.A05 = interfaceC162717jF;
        this.A03 = c4dv;
        this.A01 = interfaceC12540aG;
        this.A00 = context;
        this.A02 = c4jt;
        this.A04 = QuickPerformanceLoggerProvider.getQPLInstance();
    }

    public static final int A00(PushInfraMetaData pushInfraMetaData) {
        String str;
        if (pushInfraMetaData == null || (str = pushInfraMetaData.A0E) == null) {
            return 1;
        }
        return UUID.fromString(str).hashCode();
    }

    public static final MarkerEditor A01(C110935If c110935If, PushInfraMetaData pushInfraMetaData) {
        QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
        if (quickPerformanceLogger != null) {
            return quickPerformanceLogger.withMarker(875309620, A00(pushInfraMetaData));
        }
        return null;
    }

    public static final void A02(C110935If c110935If, PushInfraMetaData pushInfraMetaData) {
        String str = pushInfraMetaData.A0E;
        QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
        if (str != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "push_infra_notif_id", str);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "push_infra_notif_id_missing");
        }
        Long l = pushInfraMetaData.A03;
        if (l != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "push_infra_use_case_id", l.longValue());
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "push_infra_use_case_id_missing");
        }
        String str2 = pushInfraMetaData.A0F;
        if (str2 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "token_fbid", str2);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "token_fbid_missing");
        }
        String str3 = pushInfraMetaData.A0B;
        if (str3 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "log_notification_request_on_client", str3);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, "log_notification_request_on_client_missing");
        }
        String str4 = pushInfraMetaData.A05;
        if (str4 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "compression_algorithm", str4);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "compression_flag_not_present");
        }
        String str5 = pushInfraMetaData.A06;
        if (str5 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "hpke_ciphersuite", str5);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "hpke_ciphersuite_not_present");
        }
        String str6 = pushInfraMetaData.A0D;
        if (str6 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "pre_fan_out_notification_request_identifier", str6);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "pre_fan_out_notification_request_identifier_missing");
        }
        String str7 = pushInfraMetaData.A08;
        if (str7 != null) {
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, A00(pushInfraMetaData), "hpke_keystore_id", str7);
            }
        } else if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerPoint(875309620, A00(pushInfraMetaData), "hpke_keystore_id_not_present");
        }
    }

    public static final void A03(C110935If c110935If, PushInfraMetaData pushInfraMetaData) {
        QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerEnd(875309620, A00(pushInfraMetaData), (short) 3);
        }
    }

    /* JADX WARN: Not initialized variable reg: 0, insn: 0x01e2: INVOKE (r2 I:com.facebook.quicklog.MarkerEditor) = (r0 I:X.5If), (r5 I:com.facebook.pushlite.model.PushInfraMetaData) STATIC call: X.5If.A01(X.5If, com.facebook.pushlite.model.PushInfraMetaData):com.facebook.quicklog.MarkerEditor A[MD:(X.5If, com.facebook.pushlite.model.PushInfraMetaData):com.facebook.quicklog.MarkerEditor (m)], block:B:74:0x01d9 */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x01e0: IGET (r5 I:com.facebook.pushlite.model.PushInfraMetaData) = (r1 I:X.5Ih) X.5Ih.A07 com.facebook.pushlite.model.PushInfraMetaData, block:B:74:0x01d9 */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.5If] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.5Ih] */
    public static final void A04(C110935If c110935If, C110955Ih c110955Ih) {
        ?? r1;
        ?? A01;
        InterfaceC164307lv[] interfaceC164307lvArr;
        MarkerEditor markerEditorA01;
        try {
            InterfaceC12540aG interfaceC12540aG = c110935If.A01;
            if (interfaceC12540aG != null) {
                final C110965Ii c110965Ii = new C110965Ii(interfaceC12540aG);
                InterfaceC164307lv interfaceC164307lv = new InterfaceC164307lv(c110965Ii) { // from class: X.5Ij
                    public final C110965Ii A00;

                    {
                        this.A00 = c110965Ii;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "client_received_logging";
                    }

                    @Override // p000X.InterfaceC164307lv
                    public Object Cj7(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        if (c110955Ih2.A09 instanceof C111065Is) {
                            return C0AX.A00(AnonymousClass001.A0L("logging ByteArray not supported"));
                        }
                        PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                        String str = c110955Ih2.A0D;
                        boolean zEquals = str.equals("FCM");
                        C110965Ii c110965Ii2 = this.A00;
                        if (zEquals) {
                            Integer num = c110955Ih2.A00;
                            int iIntValue = num != null ? num.intValue() : 0;
                            C24750yX.A0G(pushInfraMetaData, 0);
                            C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_received_push", "FCM", C05A.A07(new C03R("priority_lowered", iIntValue < 0 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT)));
                        } else {
                            C24750yX.A0G(pushInfraMetaData, 0);
                            C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_received_push", "FBNS", new LinkedHashMap());
                        }
                        if (pushInfraMetaData.A06 == null) {
                            return c110955Ih2;
                        }
                        C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_received_push_hpke_encrypted", str, C18N.A10());
                        return c110955Ih2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public boolean D8L(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        String str = c110955Ih2.A07.A0B;
                        return (str == null || str.equals(ConstantsKt.CAMERA_ID_FRONT)) ? false : true;
                    }
                };
                final Context context = c110935If.A00;
                final C4JT c4jt = c110935If.A02;
                final C4DV c4dv = c110935If.A03;
                interfaceC164307lvArr = new InterfaceC164307lv[]{interfaceC164307lv, new InterfaceC164307lv(context, c4jt, c4dv) { // from class: X.5Ik
                    public final Context A00;
                    public final C4JT A01;
                    public final C4DV A02;

                    {
                        this.A00 = context;
                        this.A01 = c4jt;
                        this.A02 = c4dv;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "token_ack";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Object Cj7(C110955Ih c110955Ih2) {
                        C4DV c4dv2;
                        C24750yX.A0G(c110955Ih2, 0);
                        try {
                            PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                            String str = pushInfraMetaData.A0F;
                            C4JT c4jt2 = this.A01;
                            if (c4jt2 != null && (c4dv2 = this.A02) != null && str != null) {
                                Long l = pushInfraMetaData.A03;
                                if (l != null) {
                                    boolean z = l.longValue() == 52;
                                    C5J4 c5j4 = new C5J4(this.A00, c4jt2, c4dv2, c110955Ih2.A0D);
                                    String str2 = c5j4.A03;
                                    if (!C24750yX.areEqual(str2, "FCM") || c5j4.A02.BDh()) {
                                        if (C24750yX.areEqual(str2, "FBNS") && !c5j4.A02.BDf()) {
                                            return c110955Ih2;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                        if (!z && ((int) jCurrentTimeMillis) - c5j4.A00.getSharedPreferences("token_ack_prefs", 0).getInt(str, 0) < c5j4.A02.BKC()) {
                                            return c110955Ih2;
                                        }
                                        try {
                                            Object objA0n = AbstractC93754aD.A0n(GEL.class);
                                            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.pushlite.token_ack.AcknowledgePushTokenMutation.BuilderForTokenFbid");
                                            C34880Ggv c34880Ggv = (C34880Ggv) objA0n;
                                            GraphQlQueryParamSet graphQlQueryParamSet = c34880Ggv.A01;
                                            graphQlQueryParamSet.A06("token_fbid", str);
                                            graphQlQueryParamSet.A05("timestamp", Integer.valueOf((int) jCurrentTimeMillis));
                                            c5j4.A01.ASb(new C44881L9x(c5j4, 11), new C49375Nmz(c5j4, str, jCurrentTimeMillis), C34880Ggv.A00(c34880Ggv));
                                            return c110955Ih2;
                                        } catch (Exception e) {
                                            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                                throw AnonymousClass001.A0U(e);
                                            }
                                            throw e;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        return c110955Ih2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public boolean D8L(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return (this.A01 == null || this.A02 == null || c110955Ih2.A07.A0F == null) ? false : true;
                    }
                }, C110995Il.A00, C111005Im.A00, C111015In.A00, C111025Io.A00, C111035Ip.A00, new InterfaceC164307lv(c4jt, c110965Ii, c4dv) { // from class: X.5Iq
                    public final C4JT A00;
                    public final C110965Ii A01;
                    public final C4DV A02;

                    {
                        this.A00 = c4jt;
                        this.A02 = c4dv;
                        this.A01 = c110965Ii;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "push_iris_cursor_ack";
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Object Cj7(C110955Ih c110955Ih2) throws Exception {
                        String str;
                        C24750yX.A0G(c110955Ih2, 0);
                        PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                        C4JT c4jt2 = this.A00;
                        String strValueOf = String.valueOf(pushInfraMetaData.A00);
                        String str2 = pushInfraMetaData.A09;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = pushInfraMetaData.A0A;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = pushInfraMetaData.A0B;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = pushInfraMetaData.A0E;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String strValueOf2 = String.valueOf(pushInfraMetaData.A01);
                        C110965Ii c110965Ii2 = this.A01;
                        C18O.A1N(strValueOf, 0, strValueOf2);
                        try {
                            Object objA0n = AbstractC93754aD.A0n(GEK.class);
                            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.pushlite.push_iris_cursor_ack.AckPushIrisCursorMutation.BuilderForIrisAppId");
                            C34879Ggu c34879Ggu = (C34879Ggu) objA0n;
                            GraphQlQueryParamSet graphQlQueryParamSet = c34879Ggu.A01;
                            graphQlQueryParamSet.A06("iris_app_id", strValueOf);
                            graphQlQueryParamSet.A06("iris_domain", str2);
                            graphQlQueryParamSet.A06("iris_topic", str3);
                            switch (str4.hashCode()) {
                                case 49:
                                    if (!str4.equals(ConstantsKt.CAMERA_ID_BACK)) {
                                        str = "KILLSWITCH";
                                        break;
                                    } else {
                                        str = "LOG_TO_ALL";
                                        break;
                                    }
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    if (str4.equals("2")) {
                                        str = "LOG_TO_ODS_ONLY";
                                        break;
                                    }
                                    break;
                                case 51:
                                    if (str4.equals("3")) {
                                        str = "LOG_TO_SCUBA_ONLY";
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (str4.equals("4")) {
                                        str = "LOG_TO_HIVE_ONLY";
                                        break;
                                    }
                                    break;
                            }
                            graphQlQueryParamSet.A06("log_sampling", str);
                            graphQlQueryParamSet.A06("push_infra_notif_id", str5);
                            graphQlQueryParamSet.A06("sequence_id", strValueOf2);
                            C99824lL c99824lLA00 = C34879Ggu.A00(c34879Ggu);
                            if (c4jt2 != null) {
                                c4jt2.ASb(new C49367Nmr(c110965Ii2, pushInfraMetaData, 0), new C44880L9w(c110965Ii2, pushInfraMetaData, 1), c99824lLA00);
                            }
                            return c110955Ih2;
                        } catch (Exception e) {
                            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                throw AnonymousClass001.A0U(e);
                            }
                            throw e;
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean D8L(C110955Ih c110955Ih2) {
                        Integer num;
                        int iIntValue;
                        C110965Ii c110965Ii2;
                        String str;
                        C24750yX.A0G(c110955Ih2, 0);
                        PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                        if (this.A00 == null) {
                            c110965Ii2 = this.A01;
                            if (c110965Ii2 != null) {
                                str = "gql executor is null";
                                C24750yX.A0G(pushInfraMetaData, 0);
                                LinkedHashMap linkedHashMapA10 = C18N.A10();
                                linkedHashMapA10.put("exception", str);
                                C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA10);
                            }
                        } else {
                            C4DV c4dv2 = this.A02;
                            if (c4dv2 == null) {
                                c110965Ii2 = this.A01;
                                if (c110965Ii2 != null) {
                                    str = "config provider is null";
                                    C24750yX.A0G(pushInfraMetaData, 0);
                                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                                    linkedHashMapA102.put("exception", str);
                                    C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA102);
                                }
                            } else {
                                boolean z = pushInfraMetaData.A00 != null;
                                String str2 = pushInfraMetaData.A09;
                                boolean z2 = str2 != null;
                                boolean z3 = pushInfraMetaData.A0A != null;
                                boolean z4 = pushInfraMetaData.A01 != null;
                                if (z) {
                                    if (z2 && z3 && z4) {
                                        num = C0RG.A01;
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue != 0) {
                                    }
                                } else {
                                    num = (z2 || z3 || z4) ? C0RG.A0C : C0RG.A00;
                                    iIntValue = num.intValue();
                                    if (iIntValue != 0) {
                                        if (iIntValue == 2) {
                                            c110965Ii2 = this.A01;
                                            if (c110965Ii2 != null) {
                                                str = "missing partial iris metadata";
                                                C24750yX.A0G(pushInfraMetaData, 0);
                                                LinkedHashMap linkedHashMapA1022 = C18N.A10();
                                                linkedHashMapA1022.put("exception", str);
                                                C110965Ii.A00(c110965Ii2, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA1022);
                                            }
                                        } else if (C24750yX.areEqual(str2, "push/google_replay") || c4dv2.BDg()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                        return false;
                    }
                }, new InterfaceC164307lv(c110965Ii) { // from class: X.5Ir
                    public final C110965Ii A00;

                    {
                        this.A00 = c110965Ii;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "push_notification_suppression";
                    }

                    @Override // p000X.InterfaceC164307lv
                    public Object Cj7(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return c110955Ih2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public boolean D8L(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return c110955Ih2.A01;
                    }
                }};
            } else {
                C110995Il c110995Il = C110995Il.A00;
                final Context context2 = c110935If.A00;
                final C4JT c4jt2 = c110935If.A02;
                final C4DV c4dv2 = c110935If.A03;
                final C110965Ii c110965Ii2 = null;
                interfaceC164307lvArr = new InterfaceC164307lv[]{c110995Il, new InterfaceC164307lv(context2, c4jt2, c4dv2) { // from class: X.5Ik
                    public final Context A00;
                    public final C4JT A01;
                    public final C4DV A02;

                    {
                        this.A00 = context2;
                        this.A01 = c4jt2;
                        this.A02 = c4dv2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "token_ack";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Object Cj7(C110955Ih c110955Ih2) {
                        C4DV c4dv22;
                        C24750yX.A0G(c110955Ih2, 0);
                        try {
                            PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                            String str = pushInfraMetaData.A0F;
                            C4JT c4jt22 = this.A01;
                            if (c4jt22 != null && (c4dv22 = this.A02) != null && str != null) {
                                Long l = pushInfraMetaData.A03;
                                if (l != null) {
                                    boolean z = l.longValue() == 52;
                                    C5J4 c5j4 = new C5J4(this.A00, c4jt22, c4dv22, c110955Ih2.A0D);
                                    String str2 = c5j4.A03;
                                    if (!C24750yX.areEqual(str2, "FCM") || c5j4.A02.BDh()) {
                                        if (C24750yX.areEqual(str2, "FBNS") && !c5j4.A02.BDf()) {
                                            return c110955Ih2;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                        if (!z && ((int) jCurrentTimeMillis) - c5j4.A00.getSharedPreferences("token_ack_prefs", 0).getInt(str, 0) < c5j4.A02.BKC()) {
                                            return c110955Ih2;
                                        }
                                        try {
                                            Object objA0n = AbstractC93754aD.A0n(GEL.class);
                                            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.pushlite.token_ack.AcknowledgePushTokenMutation.BuilderForTokenFbid");
                                            C34880Ggv c34880Ggv = (C34880Ggv) objA0n;
                                            GraphQlQueryParamSet graphQlQueryParamSet = c34880Ggv.A01;
                                            graphQlQueryParamSet.A06("token_fbid", str);
                                            graphQlQueryParamSet.A05("timestamp", Integer.valueOf((int) jCurrentTimeMillis));
                                            c5j4.A01.ASb(new C44881L9x(c5j4, 11), new C49375Nmz(c5j4, str, jCurrentTimeMillis), C34880Ggv.A00(c34880Ggv));
                                            return c110955Ih2;
                                        } catch (Exception e) {
                                            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                                throw AnonymousClass001.A0U(e);
                                            }
                                            throw e;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        return c110955Ih2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public boolean D8L(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return (this.A01 == null || this.A02 == null || c110955Ih2.A07.A0F == null) ? false : true;
                    }
                }, C111005Im.A00, C111015In.A00, C111025Io.A00, C111035Ip.A00, new InterfaceC164307lv(c4jt2, c110965Ii2, c4dv2) { // from class: X.5Iq
                    public final C4JT A00;
                    public final C110965Ii A01;
                    public final C4DV A02;

                    {
                        this.A00 = c4jt2;
                        this.A02 = c4dv2;
                        this.A01 = c110965Ii2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "push_iris_cursor_ack";
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Object Cj7(C110955Ih c110955Ih2) throws Exception {
                        String str;
                        C24750yX.A0G(c110955Ih2, 0);
                        PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                        C4JT c4jt22 = this.A00;
                        String strValueOf = String.valueOf(pushInfraMetaData.A00);
                        String str2 = pushInfraMetaData.A09;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = pushInfraMetaData.A0A;
                        if (str3 == null) {
                            str3 = "";
                        }
                        String str4 = pushInfraMetaData.A0B;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = pushInfraMetaData.A0E;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String strValueOf2 = String.valueOf(pushInfraMetaData.A01);
                        C110965Ii c110965Ii22 = this.A01;
                        C18O.A1N(strValueOf, 0, strValueOf2);
                        try {
                            Object objA0n = AbstractC93754aD.A0n(GEK.class);
                            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.pushlite.push_iris_cursor_ack.AckPushIrisCursorMutation.BuilderForIrisAppId");
                            C34879Ggu c34879Ggu = (C34879Ggu) objA0n;
                            GraphQlQueryParamSet graphQlQueryParamSet = c34879Ggu.A01;
                            graphQlQueryParamSet.A06("iris_app_id", strValueOf);
                            graphQlQueryParamSet.A06("iris_domain", str2);
                            graphQlQueryParamSet.A06("iris_topic", str3);
                            switch (str4.hashCode()) {
                                case 49:
                                    if (!str4.equals(ConstantsKt.CAMERA_ID_BACK)) {
                                        str = "KILLSWITCH";
                                        break;
                                    } else {
                                        str = "LOG_TO_ALL";
                                        break;
                                    }
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    if (str4.equals("2")) {
                                        str = "LOG_TO_ODS_ONLY";
                                        break;
                                    }
                                    break;
                                case 51:
                                    if (str4.equals("3")) {
                                        str = "LOG_TO_SCUBA_ONLY";
                                        break;
                                    }
                                    break;
                                case 52:
                                    if (str4.equals("4")) {
                                        str = "LOG_TO_HIVE_ONLY";
                                        break;
                                    }
                                    break;
                            }
                            graphQlQueryParamSet.A06("log_sampling", str);
                            graphQlQueryParamSet.A06("push_infra_notif_id", str5);
                            graphQlQueryParamSet.A06("sequence_id", strValueOf2);
                            C99824lL c99824lLA00 = C34879Ggu.A00(c34879Ggu);
                            if (c4jt22 != null) {
                                c4jt22.ASb(new C49367Nmr(c110965Ii22, pushInfraMetaData, 0), new C44880L9w(c110965Ii22, pushInfraMetaData, 1), c99824lLA00);
                            }
                            return c110955Ih2;
                        } catch (Exception e) {
                            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                                throw AnonymousClass001.A0U(e);
                            }
                            throw e;
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
                    @Override // p000X.InterfaceC164307lv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean D8L(C110955Ih c110955Ih2) {
                        Integer num;
                        int iIntValue;
                        C110965Ii c110965Ii22;
                        String str;
                        C24750yX.A0G(c110955Ih2, 0);
                        PushInfraMetaData pushInfraMetaData = c110955Ih2.A07;
                        if (this.A00 == null) {
                            c110965Ii22 = this.A01;
                            if (c110965Ii22 != null) {
                                str = "gql executor is null";
                                C24750yX.A0G(pushInfraMetaData, 0);
                                LinkedHashMap linkedHashMapA1022 = C18N.A10();
                                linkedHashMapA1022.put("exception", str);
                                C110965Ii.A00(c110965Ii22, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA1022);
                            }
                        } else {
                            C4DV c4dv22 = this.A02;
                            if (c4dv22 == null) {
                                c110965Ii22 = this.A01;
                                if (c110965Ii22 != null) {
                                    str = "config provider is null";
                                    C24750yX.A0G(pushInfraMetaData, 0);
                                    LinkedHashMap linkedHashMapA10222 = C18N.A10();
                                    linkedHashMapA10222.put("exception", str);
                                    C110965Ii.A00(c110965Ii22, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA10222);
                                }
                            } else {
                                boolean z = pushInfraMetaData.A00 != null;
                                String str2 = pushInfraMetaData.A09;
                                boolean z2 = str2 != null;
                                boolean z3 = pushInfraMetaData.A0A != null;
                                boolean z4 = pushInfraMetaData.A01 != null;
                                if (z) {
                                    if (z2 && z3 && z4) {
                                        num = C0RG.A01;
                                    }
                                    iIntValue = num.intValue();
                                    if (iIntValue != 0) {
                                    }
                                } else {
                                    num = (z2 || z3 || z4) ? C0RG.A0C : C0RG.A00;
                                    iIntValue = num.intValue();
                                    if (iIntValue != 0) {
                                        if (iIntValue == 2) {
                                            c110965Ii22 = this.A01;
                                            if (c110965Ii22 != null) {
                                                str = "missing partial iris metadata";
                                                C24750yX.A0G(pushInfraMetaData, 0);
                                                LinkedHashMap linkedHashMapA102222 = C18N.A10();
                                                linkedHashMapA102222.put("exception", str);
                                                C110965Ii.A00(c110965Ii22, pushInfraMetaData, "notif_ack_failure", "", linkedHashMapA102222);
                                            }
                                        } else if (C24750yX.areEqual(str2, "push/google_replay") || c4dv22.BDg()) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                        return false;
                    }
                }, new InterfaceC164307lv(c110965Ii2) { // from class: X.5Ir
                    public final C110965Ii A00;

                    {
                        this.A00 = c110965Ii2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public String B6R() {
                        return "push_notification_suppression";
                    }

                    @Override // p000X.InterfaceC164307lv
                    public Object Cj7(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return c110955Ih2;
                    }

                    @Override // p000X.InterfaceC164307lv
                    public boolean D8L(C110955Ih c110955Ih2) {
                        C24750yX.A0G(c110955Ih2, 0);
                        return c110955Ih2.A01;
                    }
                }};
            }
            C110955Ih c110955Ih2 = c110955Ih;
            for (InterfaceC164307lv interfaceC164307lv2 : AbstractC16250gj.A1H(interfaceC164307lvArr)) {
                if (interfaceC164307lv2.D8L(c110955Ih2)) {
                    PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
                    MarkerEditor markerEditorA012 = A01(c110935If, pushInfraMetaData);
                    if (markerEditorA012 != null) {
                        markerEditorA012.point(AbstractC10760Rg.A0Z(interfaceC164307lv2.B6R(), "_start"));
                    }
                    Object objCj7 = interfaceC164307lv2.Cj7(c110955Ih2);
                    if ((!(objCj7 instanceof C0AK)) && (markerEditorA01 = A01(c110935If, pushInfraMetaData)) != null) {
                        markerEditorA01.point(AbstractC10760Rg.A0Z(interfaceC164307lv2.B6R(), "_end_success"));
                    }
                    if (!(objCj7 instanceof C0AK)) {
                        c110955Ih2 = (C110955Ih) objCj7;
                    }
                    Throwable thA00 = C0AW.A00(objCj7);
                    if (thA00 != null) {
                        String strB6R = interfaceC164307lv2.B6R();
                        C18960nH.A0K("PushProcessor", "The plugin returned a failure outcome: %s", thA00, strB6R);
                        MarkerEditor markerEditorA013 = A01(c110935If, pushInfraMetaData);
                        if (markerEditorA013 != null) {
                            markerEditorA013.annotate("error_from_plugin", thA00.getMessage());
                        }
                        MarkerEditor markerEditorA014 = A01(c110935If, pushInfraMetaData);
                        if (markerEditorA014 != null) {
                            markerEditorA014.annotate("stack_from_plugin", AbstractC22810u3.A00(thA00));
                        }
                        MarkerEditor markerEditorA015 = A01(c110935If, pushInfraMetaData);
                        if (markerEditorA015 != null) {
                            markerEditorA015.point(AbstractC10760Rg.A0Z(strB6R, "_end_failure"));
                        }
                        MarkerEditor markerEditorA016 = A01(c110935If, pushInfraMetaData);
                        if (markerEditorA016 != null) {
                            markerEditorA016.point("received_end_via_plugins");
                        }
                        A03(c110935If, pushInfraMetaData);
                        String str = c110955Ih.A0D;
                        if (interfaceC12540aG != null) {
                            C110965Ii c110965Ii3 = new C110965Ii(interfaceC12540aG);
                            String str2 = strB6R.equals("hpke_notif_decryption") ? "notif_hpke_decryption_failed" : strB6R.equals("zstd_notif_decompression") ? "notif_decompression_failed" : "notif_error";
                            C24750yX.A0G(pushInfraMetaData, 0);
                            C24750yX.A0G(str, 3);
                            C110965Ii.A00(c110965Ii3, pushInfraMetaData, str2, str, C05A.A07(AbstractC93754aD.A1b("exception", thA00.toString())));
                            return;
                        }
                        return;
                    }
                } else {
                    MarkerEditor markerEditorA017 = A01(c110935If, c110955Ih.A07);
                    if (markerEditorA017 != null) {
                        markerEditorA017.point(AbstractC10760Rg.A0Z(interfaceC164307lv2.B6R(), "_skipped"));
                    }
                }
            }
            String str3 = c110955Ih2.A0D;
            PushInfraMetaData pushInfraMetaData2 = c110955Ih.A07;
            C5J5 c5j5 = new C5J5(pushInfraMetaData2, str3, c110955Ih.A0C, c110955Ih.A0B, c110955Ih.A0A, c110955Ih2.A05, c110955Ih2.A04);
            InterfaceC163817l6 interfaceC163817l6 = c110955Ih2.A09;
            String strBMg = interfaceC163817l6 != null ? interfaceC163817l6.BMg() : null;
            InterfaceC163817l6 interfaceC163817l62 = c110955Ih2.A08;
            C186398pv c186398pv = new C186398pv(strBMg, interfaceC163817l62 != null ? interfaceC163817l62.BMf() : null);
            if (c110955Ih2.A01) {
                c110935If.A05.CNU(c186398pv, c5j5);
                MarkerEditor markerEditorA018 = A01(c110935If, pushInfraMetaData2);
                if (markerEditorA018 != null) {
                    markerEditorA018.point("notif_dispatched");
                }
            } else {
                MarkerEditor markerEditorA019 = A01(c110935If, pushInfraMetaData2);
                if (markerEditorA019 != null) {
                    markerEditorA019.point("notif_not_dispatched");
                }
            }
            MarkerEditor markerEditorA0110 = A01(c110935If, pushInfraMetaData2);
            if (markerEditorA0110 != null) {
                markerEditorA0110.point("received_end_via_plugins");
            }
            QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerEnd(875309620, A00(pushInfraMetaData2), (short) 2);
            }
        } catch (Throwable th) {
            C18960nH.A0Q("PushProcessor", th, "Unexpected error when processing plugin pipeline: %s");
            PushInfraMetaData pushInfraMetaData3 = r1.A07;
            MarkerEditor markerEditorA0111 = A01(A01, pushInfraMetaData3);
            if (markerEditorA0111 != null) {
                markerEditorA0111.annotate("error_from_plugin", th.getMessage());
            }
            MarkerEditor markerEditorA0112 = A01(A01, pushInfraMetaData3);
            if (markerEditorA0112 != null) {
                markerEditorA0112.point("received_end_via_plugins");
            }
            A03(A01, pushInfraMetaData3);
        }
    }
}
