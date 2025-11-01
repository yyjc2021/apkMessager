package p000X;

/* renamed from: X.4h0 */
/* loaded from: classes4.dex */
public abstract class AbstractC97294h0 {
    /* JADX WARN: Removed duplicated region for block: B:52:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x008a A[PHI: r4
      0x008a: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:70:0x0087, B:48:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008e A[PHI: r4 r6
      0x008e: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:73:0x008b, B:51:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:73:0x008b, B:51:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0092 A[PHI: r4 r5 r6 r7
      0x0092: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:76:0x008f, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:76:0x008f, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:76:0x008f, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:76:0x008f, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(InterfaceC12540aG interfaceC12540aG, EnumC96704fv enumC96704fv, InterfaceC165307ni interfaceC165307ni, String str, String str2) {
        String strB0h;
        String strApB;
        String string;
        String strB0h2;
        Long lValueOf;
        C62112rg c62112rgA00;
        strB0h = "[null]";
        if (interfaceC165307ni == null || interfaceC165307ni.ApB() == null) {
            strApB = "[null]";
            if (interfaceC165307ni == null) {
                string = "[null]";
                if (interfaceC165307ni != null) {
                    if (interfaceC165307ni.B0h() == null) {
                        strB0h2 = interfaceC165307ni.B0h();
                    } else {
                        strB0h2 = "[null]";
                        if (interfaceC165307ni == null) {
                            lValueOf = null;
                        }
                    }
                    strB0h = interfaceC165307ni.B0j() != null ? interfaceC165307ni.B0h() : "[null]";
                    if (!interfaceC165307ni.BRx()) {
                        lValueOf = Long.valueOf(interfaceC165307ni.BLH());
                    }
                }
            }
            if (enumC96704fv != EnumC96704fv.CLIENT_RECEIVE_RESPONSE_NULL) {
                C18960nH.A0N("PrivacyFlowTriggerLogger", "%s; flowname '%s', behavior '%s', deeplink '%s', weburi '%s'", str2, strApB, string, strB0h2, strB0h);
            }
            c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "privacy_flow_trigger_event");
            if (c62112rgA00.isSampled()) {
                return;
            }
            c62112rgA00.A5q(enumC96704fv, "trigger_event");
            c62112rgA00.A7f("flow_name", strApB);
            c62112rgA00.A6X("ttl", lValueOf);
            c62112rgA00.A7f("extra_data_json", str);
            if (enumC96704fv == EnumC96704fv.CLIENT_ERROR) {
                c62112rgA00.A7f("trigger_error", str2);
            }
            c62112rgA00.Beo();
            return;
        }
        strApB = interfaceC165307ni.ApB();
        if (interfaceC165307ni.BL7() != null) {
            string = interfaceC165307ni.BL7().toString();
        }
        if (interfaceC165307ni.B0h() == null) {
        }
        if (interfaceC165307ni.B0j() != null) {
        }
        if (!interfaceC165307ni.BRx()) {
        }
        if (enumC96704fv != EnumC96704fv.CLIENT_RECEIVE_RESPONSE_NULL) {
        }
        c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "privacy_flow_trigger_event");
        if (c62112rgA00.isSampled()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0093 A[PHI: r4
      0x0093: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:70:0x008f, B:48:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0097 A[PHI: r4 r6
      0x0097: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:73:0x0094, B:51:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:73:0x0094, B:51:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009b A[PHI: r4 r5 r6 r7
      0x009b: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:76:0x0098, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:76:0x0098, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:76:0x0098, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:76:0x0098, B:57:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(InterfaceC12540aG interfaceC12540aG, EnumC96704fv enumC96704fv, InterfaceC165307ni interfaceC165307ni, String str, String str2, long j) {
        String strB0h;
        String strApB;
        String string;
        String strB0h2;
        Long lA0l;
        C62112rg c62112rgA0A;
        strB0h = "[null]";
        if (interfaceC165307ni == null || interfaceC165307ni.ApB() == null) {
            strApB = "[null]";
            if (interfaceC165307ni == null) {
                string = "[null]";
                if (interfaceC165307ni != null) {
                    if (interfaceC165307ni.B0h() == null) {
                        strB0h2 = interfaceC165307ni.B0h();
                    } else {
                        strB0h2 = "[null]";
                        if (interfaceC165307ni == null) {
                            lA0l = null;
                        }
                    }
                    strB0h = interfaceC165307ni.B0j() != null ? interfaceC165307ni.B0h() : "[null]";
                    if (!interfaceC165307ni.BRx()) {
                        lA0l = C18N.A0l(interfaceC165307ni.BLH());
                    }
                }
            }
            if (enumC96704fv != EnumC96704fv.CLIENT_FLOW_LAUNCH) {
                C18960nH.A0N("PrivacyFlowTriggerLogger", "%s; flowname '%s', behavior '%s', deeplink '%s', weburi '%s'", str2, strApB, string, strB0h2, strB0h);
            }
            c62112rgA0A = C18O.A0A(interfaceC12540aG, "privacy_flow_trigger_event");
            if (c62112rgA0A.isSampled()) {
                return;
            }
            c62112rgA0A.A5q(enumC96704fv, "trigger_event");
            c62112rgA0A.A7f("flow_name", strApB);
            c62112rgA0A.A6X("ttl", lA0l);
            c62112rgA0A.A7f("extra_data_json", str);
            if (enumC96704fv == EnumC96704fv.CLIENT_ERROR) {
                c62112rgA0A.A7f("trigger_error", str2);
            }
            c62112rgA0A.A6X(AbstractC44809L6o.A00(523), Long.valueOf(j));
            c62112rgA0A.Beo();
            return;
        }
        strApB = interfaceC165307ni.ApB();
        if (interfaceC165307ni.BL7() != null) {
            string = interfaceC165307ni.BL7().toString();
        }
        if (interfaceC165307ni.B0h() == null) {
        }
        if (interfaceC165307ni.B0j() != null) {
        }
        if (!interfaceC165307ni.BRx()) {
        }
        if (enumC96704fv != EnumC96704fv.CLIENT_FLOW_LAUNCH) {
        }
        c62112rgA0A = C18O.A0A(interfaceC12540aG, "privacy_flow_trigger_event");
        if (c62112rgA0A.isSampled()) {
        }
    }

    public static void A02(InterfaceC12540aG interfaceC12540aG, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(interfaceC12540aG, "privacy_flow_trigger_event");
        if (str == null) {
            str = "[null]";
        }
        C18960nH.A0N("PrivacyFlowTriggerLogger", "CLIENT_ERROR: %s; launch link '%s'", str3, str);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC96704fv.CLIENT_ERROR, "trigger_event");
            c62112rgA0A.A7f("extra_data_json", str2);
            c62112rgA0A.A7f("trigger_error", str3);
            c62112rgA0A.Beo();
        }
    }
}
