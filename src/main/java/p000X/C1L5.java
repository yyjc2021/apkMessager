package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.common.hiddenapis2.ApiExemption;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.1L5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1L5 {
    public static final C1LC A06;
    public static final C48K A07 = C1L8.A00;
    public static final InterfaceC89094Dl A08 = new InterfaceC89094Dl() { // from class: X.1LA
        @Override // p000X.InterfaceC89094Dl
        public C48K AJc(C47B c47b, C1MI c1mi) {
            return null;
        }

        @Override // p000X.InterfaceC89094Dl
        public int B5t() {
            return 0;
        }

        @Override // p000X.InterfaceC89094Dl
        public int B5u() {
            return 0;
        }

        public String toString() throws JSONException {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("name", "none");
                jSONObjectA15.put("framework", "");
                jSONObjectA15.put("extra", "");
                return jSONObjectA15.toString();
            } catch (Exception unused) {
                return "";
            }
        }
    };
    public volatile boolean A05 = false;
    public InterfaceC89094Dl A01 = A08;
    public C47B A00 = A06;
    public boolean A02 = false;
    public final C4Ki A03 = new C4Ki() { // from class: X.1LD
        @Override // p000X.C4Ki
        public int A00() {
            return 1;
        }

        @Override // p000X.C4Ki
        public C48K A01(C1MI c1mi, int i) {
            if (c1mi != null) {
                C1L5 c1l5 = this.A00;
                C48K c48k = C1L5.A07;
                if (c1l5.A02) {
                    C48K c48kAJc = c1l5.A01.AJc(c1l5.A00, c1mi);
                    if (c48kAJc != null) {
                        return c48kAJc;
                    }
                    super.A00 = AbstractC10760Rg.A0V("failed_to_create_booster_", c1l5.A01.B5t());
                }
            }
            return C1L5.A07;
        }

        @Override // p000X.C4Ki
        public C1MI A02(JSONObject jSONObject, int i) {
            int iOptInt = jSONObject.optInt("timeout");
            int iOptInt2 = jSONObject.optInt("frequency");
            C1MI c1mi = new C1MI();
            c1mi.A02 = iOptInt2;
            c1mi.A00 = iOptInt;
            return c1mi;
        }

        @Override // p000X.C4Ki
        public Map A03() {
            String string;
            HashMap mapA0w = AnonymousClass001.A0w();
            C1L5 c1l5 = this.A00;
            C48K c48k = C1L5.A07;
            if (c1l5.A05) {
                mapA0w.put("is_supported", String.valueOf(c1l5.A02));
                mapA0w.put("platform", c1l5.A01.toString());
                string = c1l5.A00.toString();
            } else {
                mapA0w.put("is_supported", "false");
                string = "uninitialized";
                mapA0w.put("platform", "uninitialized");
            }
            mapA0w.put("model", string);
            return mapA0w;
        }

        @Override // p000X.C4Ki
        public void A04(Context context) {
            C1L5 c1l5 = this.A00;
            C1L5.A00(context, c1l5);
            if (c1l5.A02) {
                return;
            }
            super.A00 = C1L5.A06.A00;
        }
    };
    public final C4Ki A04 = new C4Ki() { // from class: X.1LE
        @Override // p000X.C4Ki
        public int A00() {
            return 2;
        }

        @Override // p000X.C4Ki
        public C48K A01(C1MI c1mi, int i) {
            C48K c48kAJc;
            if (c1mi != null) {
                C1L5 c1l5 = this.A00;
                C48K c48k = C1L5.A07;
                if (c1l5.A02 && (c48kAJc = c1l5.A01.AJc(c1l5.A00, c1mi)) != null) {
                    return c48kAJc;
                }
            }
            return C1L5.A07;
        }

        @Override // p000X.C4Ki
        public C1MI A02(JSONObject jSONObject, int i) {
            int iOptInt = jSONObject.optInt("timeout");
            int iOptInt2 = jSONObject.optInt("frequency");
            C1MI c1mi = new C1MI();
            c1mi.A02 = iOptInt2;
            c1mi.A00 = iOptInt;
            return c1mi;
        }

        @Override // p000X.C4Ki
        public void A04(Context context) {
            C1L5.A00(context, this.A00);
        }
    };

    static {
        C1LC c1lc = new C1LC();
        c1lc.A00 = "uninitialized";
        A06 = c1lc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01fc, code lost:
    
        if (r7 == 8) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x021c, code lost:
    
        r5 = new p000X.C57552hx(r9, false, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0254, code lost:
    
        r4 = 1073741824(0x40000000, float:2.0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0258, code lost:
    
        if (r7[0] < 1073741824) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x025e, code lost:
    
        r5 = new p000X.C57552hx(r9, true, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0283, code lost:
    
        r5 = new p000X.C34C(r9, r3);
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r21v0 X.1L5) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02d0 A[Catch: all -> 0x02ea, EDGE_INSN: B:209:0x02d0->B:180:0x02d0 BREAK  A[LOOP:0: B:57:0x00f4->B:61:0x0100], TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02ea, blocks: (B:7:0x0009, B:9:0x000f, B:15:0x0021, B:17:0x0031, B:27:0x0063, B:29:0x0067, B:35:0x007d, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00a1, B:45:0x00a9, B:47:0x00b1, B:49:0x00ba, B:51:0x00be, B:53:0x00c4, B:62:0x0101, B:64:0x0107, B:54:0x00c9, B:56:0x00cd, B:57:0x00f4, B:59:0x00fc, B:180:0x02d0, B:105:0x01b5, B:107:0x01bb, B:109:0x01c9, B:110:0x01ce, B:117:0x01dd, B:118:0x01e1, B:120:0x01e9, B:131:0x0204, B:132:0x020a, B:134:0x0210, B:138:0x0227, B:140:0x0235, B:142:0x0243, B:144:0x0251, B:146:0x0254, B:150:0x025e, B:137:0x0221, B:156:0x0283, B:149:0x025b, B:151:0x0264, B:153:0x0272, B:155:0x0280, B:157:0x0289, B:158:0x028d, B:160:0x0295, B:162:0x0299, B:163:0x029e, B:165:0x02a6, B:166:0x02ad, B:174:0x02bb, B:136:0x021c, B:113:0x01d7, B:127:0x01f4, B:130:0x01fe, B:65:0x010d, B:67:0x0117, B:69:0x011d, B:70:0x0127, B:72:0x012d, B:73:0x0137, B:75:0x013d, B:77:0x0143, B:78:0x0149, B:80:0x0151, B:82:0x0157, B:83:0x015e, B:85:0x0164, B:86:0x016b, B:88:0x0173, B:90:0x0179, B:91:0x0180, B:93:0x0186, B:94:0x018d, B:96:0x0195, B:98:0x0199, B:100:0x019f, B:101:0x01a6, B:103:0x01ac, B:19:0x0039, B:21:0x0041), top: B:204:0x0009, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063 A[Catch: all -> 0x02ea, TRY_ENTER, TryCatch #1 {all -> 0x02ea, blocks: (B:7:0x0009, B:9:0x000f, B:15:0x0021, B:17:0x0031, B:27:0x0063, B:29:0x0067, B:35:0x007d, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00a1, B:45:0x00a9, B:47:0x00b1, B:49:0x00ba, B:51:0x00be, B:53:0x00c4, B:62:0x0101, B:64:0x0107, B:54:0x00c9, B:56:0x00cd, B:57:0x00f4, B:59:0x00fc, B:180:0x02d0, B:105:0x01b5, B:107:0x01bb, B:109:0x01c9, B:110:0x01ce, B:117:0x01dd, B:118:0x01e1, B:120:0x01e9, B:131:0x0204, B:132:0x020a, B:134:0x0210, B:138:0x0227, B:140:0x0235, B:142:0x0243, B:144:0x0251, B:146:0x0254, B:150:0x025e, B:137:0x0221, B:156:0x0283, B:149:0x025b, B:151:0x0264, B:153:0x0272, B:155:0x0280, B:157:0x0289, B:158:0x028d, B:160:0x0295, B:162:0x0299, B:163:0x029e, B:165:0x02a6, B:166:0x02ad, B:174:0x02bb, B:136:0x021c, B:113:0x01d7, B:127:0x01f4, B:130:0x01fe, B:65:0x010d, B:67:0x0117, B:69:0x011d, B:70:0x0127, B:72:0x012d, B:73:0x0137, B:75:0x013d, B:77:0x0143, B:78:0x0149, B:80:0x0151, B:82:0x0157, B:83:0x015e, B:85:0x0164, B:86:0x016b, B:88:0x0173, B:90:0x0179, B:91:0x0180, B:93:0x0186, B:94:0x018d, B:96:0x0195, B:98:0x0199, B:100:0x019f, B:101:0x01a6, B:103:0x01ac, B:19:0x0039, B:21:0x0041), top: B:204:0x0009, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1 A[Catch: all -> 0x02ea, TryCatch #1 {all -> 0x02ea, blocks: (B:7:0x0009, B:9:0x000f, B:15:0x0021, B:17:0x0031, B:27:0x0063, B:29:0x0067, B:35:0x007d, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00a1, B:45:0x00a9, B:47:0x00b1, B:49:0x00ba, B:51:0x00be, B:53:0x00c4, B:62:0x0101, B:64:0x0107, B:54:0x00c9, B:56:0x00cd, B:57:0x00f4, B:59:0x00fc, B:180:0x02d0, B:105:0x01b5, B:107:0x01bb, B:109:0x01c9, B:110:0x01ce, B:117:0x01dd, B:118:0x01e1, B:120:0x01e9, B:131:0x0204, B:132:0x020a, B:134:0x0210, B:138:0x0227, B:140:0x0235, B:142:0x0243, B:144:0x0251, B:146:0x0254, B:150:0x025e, B:137:0x0221, B:156:0x0283, B:149:0x025b, B:151:0x0264, B:153:0x0272, B:155:0x0280, B:157:0x0289, B:158:0x028d, B:160:0x0295, B:162:0x0299, B:163:0x029e, B:165:0x02a6, B:166:0x02ad, B:174:0x02bb, B:136:0x021c, B:113:0x01d7, B:127:0x01f4, B:130:0x01fe, B:65:0x010d, B:67:0x0117, B:69:0x011d, B:70:0x0127, B:72:0x012d, B:73:0x0137, B:75:0x013d, B:77:0x0143, B:78:0x0149, B:80:0x0151, B:82:0x0157, B:83:0x015e, B:85:0x0164, B:86:0x016b, B:88:0x0173, B:90:0x0179, B:91:0x0180, B:93:0x0186, B:94:0x018d, B:96:0x0195, B:98:0x0199, B:100:0x019f, B:101:0x01a6, B:103:0x01ac, B:19:0x0039, B:21:0x0041), top: B:204:0x0009, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cd A[Catch: all -> 0x02ea, TryCatch #1 {all -> 0x02ea, blocks: (B:7:0x0009, B:9:0x000f, B:15:0x0021, B:17:0x0031, B:27:0x0063, B:29:0x0067, B:35:0x007d, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00a1, B:45:0x00a9, B:47:0x00b1, B:49:0x00ba, B:51:0x00be, B:53:0x00c4, B:62:0x0101, B:64:0x0107, B:54:0x00c9, B:56:0x00cd, B:57:0x00f4, B:59:0x00fc, B:180:0x02d0, B:105:0x01b5, B:107:0x01bb, B:109:0x01c9, B:110:0x01ce, B:117:0x01dd, B:118:0x01e1, B:120:0x01e9, B:131:0x0204, B:132:0x020a, B:134:0x0210, B:138:0x0227, B:140:0x0235, B:142:0x0243, B:144:0x0251, B:146:0x0254, B:150:0x025e, B:137:0x0221, B:156:0x0283, B:149:0x025b, B:151:0x0264, B:153:0x0272, B:155:0x0280, B:157:0x0289, B:158:0x028d, B:160:0x0295, B:162:0x0299, B:163:0x029e, B:165:0x02a6, B:166:0x02ad, B:174:0x02bb, B:136:0x021c, B:113:0x01d7, B:127:0x01f4, B:130:0x01fe, B:65:0x010d, B:67:0x0117, B:69:0x011d, B:70:0x0127, B:72:0x012d, B:73:0x0137, B:75:0x013d, B:77:0x0143, B:78:0x0149, B:80:0x0151, B:82:0x0157, B:83:0x015e, B:85:0x0164, B:86:0x016b, B:88:0x0173, B:90:0x0179, B:91:0x0180, B:93:0x0186, B:94:0x018d, B:96:0x0195, B:98:0x0199, B:100:0x019f, B:101:0x01a6, B:103:0x01ac, B:19:0x0039, B:21:0x0041), top: B:204:0x0009, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011d A[Catch: all -> 0x02ea, TryCatch #1 {all -> 0x02ea, blocks: (B:7:0x0009, B:9:0x000f, B:15:0x0021, B:17:0x0031, B:27:0x0063, B:29:0x0067, B:35:0x007d, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00a1, B:45:0x00a9, B:47:0x00b1, B:49:0x00ba, B:51:0x00be, B:53:0x00c4, B:62:0x0101, B:64:0x0107, B:54:0x00c9, B:56:0x00cd, B:57:0x00f4, B:59:0x00fc, B:180:0x02d0, B:105:0x01b5, B:107:0x01bb, B:109:0x01c9, B:110:0x01ce, B:117:0x01dd, B:118:0x01e1, B:120:0x01e9, B:131:0x0204, B:132:0x020a, B:134:0x0210, B:138:0x0227, B:140:0x0235, B:142:0x0243, B:144:0x0251, B:146:0x0254, B:150:0x025e, B:137:0x0221, B:156:0x0283, B:149:0x025b, B:151:0x0264, B:153:0x0272, B:155:0x0280, B:157:0x0289, B:158:0x028d, B:160:0x0295, B:162:0x0299, B:163:0x029e, B:165:0x02a6, B:166:0x02ad, B:174:0x02bb, B:136:0x021c, B:113:0x01d7, B:127:0x01f4, B:130:0x01fe, B:65:0x010d, B:67:0x0117, B:69:0x011d, B:70:0x0127, B:72:0x012d, B:73:0x0137, B:75:0x013d, B:77:0x0143, B:78:0x0149, B:80:0x0151, B:82:0x0157, B:83:0x015e, B:85:0x0164, B:86:0x016b, B:88:0x0173, B:90:0x0179, B:91:0x0180, B:93:0x0186, B:94:0x018d, B:96:0x0195, B:98:0x0199, B:100:0x019f, B:101:0x01a6, B:103:0x01ac, B:19:0x0039, B:21:0x0041), top: B:204:0x0009, outer: #3 }] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void A00(Context context, C1L5 c1l5) {
        InterfaceC89094Dl c58987TgI;
        C47B c3hS;
        Field[] declaredFields;
        int length;
        int i;
        String str;
        synchronized (c1l5) {
            if (!c1l5.A05) {
                final boolean z = false;
                final boolean z2 = true;
                try {
                    if (C1KY.A01()) {
                        C1LC c1lc = A06;
                        c1lc.A00 = "emulator";
                        if (c1l5.A01 != A08 && c1l5.A00 != c1lc) {
                            z = true;
                        }
                        c1l5.A02 = z;
                        c1l5.A05 = true;
                    } else {
                        C1KY c1kyA00 = C1KY.A00();
                        String str2 = c1kyA00.A00;
                        String str3 = c1kyA00.A01;
                        if ("qualcomm".equals(str3) || "mediatek".equals(str3)) {
                            C29591Ka c29591Ka = c1kyA00.A08;
                            if (!c29591Ka.A01()) {
                                C1LC c1lc2 = A06;
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("invalid_cpu_");
                                sbA0k.append((String) str2);
                                c1lc2.A00 = AnonymousClass001.A0Z(c29591Ka, "_", sbA0k);
                                if (c1l5.A01 != A08 && c1l5.A00 != c1lc2) {
                                    z = true;
                                }
                                c1l5.A02 = z;
                                c1l5.A05 = true;
                            } else if (c1kyA00.A02) {
                                C1LC c1lc3 = A06;
                                c1lc3.A00 = AbstractC10760Rg.A0Z("google_device_", str2);
                                if (c1l5.A01 != A08 && c1l5.A00 != c1lc3) {
                                    z = true;
                                }
                                c1l5.A02 = z;
                                c1l5.A05 = true;
                            } else {
                                C1KY c1kyA002 = C1KY.A00();
                                ApiExemption.removeRestriction_DO_NOT_USE();
                                String str4 = c1kyA002.A01;
                                if ("qualcomm".equals(str4)) {
                                    if (Build.VERSION.SDK_INT != 28 || !"samsung".equals(Build.BRAND) || (str = Build.MODEL) == null || (!str.startsWith("SM-G96") && !str.startsWith("SM-N96"))) {
                                        if (!"lge".equals(Build.BRAND) || !C80213nw.A00(context)) {
                                            if (C57522hu.A00(context)) {
                                                final Context applicationContext = context.getApplicationContext();
                                                c58987TgI = new InterfaceC89094Dl(applicationContext) { // from class: X.2hu
                                                    public static boolean A01;
                                                    public final Context A00;

                                                    {
                                                        this.A00 = applicationContext;
                                                    }

                                                    public static boolean A00(Context context2) {
                                                        boolean zA01 = C57532hv.A01();
                                                        if (!zA01) {
                                                            return zA01;
                                                        }
                                                        A01 = C57532hv.A00();
                                                        return zA01;
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public C48K AJc(C47B c47b, C1MI c1mi) {
                                                        int[] iArrAcF = c47b.AcF(c1mi);
                                                        if (iArrAcF.length == 0) {
                                                            return null;
                                                        }
                                                        return new AbstractC80253o0(new C57532hv(this.A00), iArrAcF, c1mi.A00) { // from class: X.1Vh
                                                            public static boolean A01 = true;
                                                            public static boolean A02;
                                                            public final C57532hv A00;

                                                            {
                                                                super(i, iArrAcF);
                                                                this.A00 = c57532hv;
                                                            }

                                                            @Override // p000X.C48K
                                                            public void A05() {
                                                                this.A00.A03();
                                                            }

                                                            @Override // p000X.C48K
                                                            public final boolean A06() {
                                                                if (!A01) {
                                                                    return false;
                                                                }
                                                                try {
                                                                    if (this.A00.A02(A02 ? 500 : this.A05, ((AbstractC80253o0) this).A00) < 0) {
                                                                        A02 = true;
                                                                        return false;
                                                                    }
                                                                    A02 = false;
                                                                    return true;
                                                                } catch (Error unused) {
                                                                    A01 = false;
                                                                    return false;
                                                                }
                                                            }
                                                        };
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public int B5t() {
                                                        return 1;
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public int B5u() {
                                                        return 1;
                                                    }

                                                    public String toString() throws JSONException {
                                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                        try {
                                                            jSONObjectA15.put("name", "qualcomm");
                                                            jSONObjectA15.put("framework", "BoostFramework");
                                                            jSONObjectA15.put("extra", A01 ? "useContext" : "");
                                                            jSONObjectA15.put("access", C57532hv.A02.A04());
                                                            return jSONObjectA15.toString();
                                                        } catch (Exception unused) {
                                                            return "";
                                                        }
                                                    }
                                                };
                                            } else if (C80213nw.A00(context)) {
                                                final Context applicationContext2 = context.getApplicationContext();
                                                c58987TgI = new InterfaceC89094Dl(applicationContext2) { // from class: X.3nw
                                                    public static boolean A01;
                                                    public final Context A00;

                                                    {
                                                        this.A00 = applicationContext2;
                                                    }

                                                    @NeverInline
                                                    public static boolean A00(Context context2) {
                                                        boolean zA01 = C80223nx.A01();
                                                        if (!zA01) {
                                                            return zA01;
                                                        }
                                                        A01 = C80223nx.A00();
                                                        return zA01;
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public C48K AJc(C47B c47b, C1MI c1mi) throws IllegalAccessException, InstantiationException {
                                                        Object objNewInstance;
                                                        int[] iArrAcF = c47b.AcF(c1mi);
                                                        if (iArrAcF.length == 0) {
                                                            return null;
                                                        }
                                                        Context context2 = this.A00;
                                                        C80223nx c80223nx = new C80223nx();
                                                        Constructor constructor = C80223nx.A01.A00;
                                                        if (constructor != null) {
                                                            Object[] objArr = {context2};
                                                            objNewInstance = null;
                                                            try {
                                                                objNewInstance = constructor.newInstance(objArr);
                                                            } catch (Throwable unused) {
                                                            }
                                                        } else {
                                                            Class cls = C80223nx.A04.A01;
                                                            objNewInstance = null;
                                                            if (cls != null) {
                                                                objNewInstance = cls.newInstance();
                                                            }
                                                        }
                                                        c80223nx.A00 = objNewInstance;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C80263o1 c80263o1 = new C80263o1(c1mi.A00, iArrAcF);
                                                        c80263o1.A00 = c80223nx;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        return c80263o1;
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public int B5t() {
                                                        return 8;
                                                    }

                                                    @Override // p000X.InterfaceC89094Dl
                                                    public int B5u() {
                                                        return 1;
                                                    }

                                                    public String toString() throws JSONException {
                                                        JSONObject jSONObject = new JSONObject();
                                                        try {
                                                            jSONObject.put("name", "qualcomm");
                                                            jSONObject.put("framework", "QPerformance");
                                                            jSONObject.put("extra", A01 ? "useContext" : "");
                                                            jSONObject.put("access", C80223nx.A04.A04());
                                                            return jSONObject.toString();
                                                        } catch (Exception unused) {
                                                            return "";
                                                        }
                                                    }
                                                };
                                            } else if (C80233ny.A00(context)) {
                                                c58987TgI = new C80233ny();
                                            } else {
                                                c58987TgI = null;
                                                if (!"samsung".equals(str4) && c1kyA002.A06) {
                                                    if (C76813hQ.A00(context)) {
                                                        c58987TgI = new C76813hQ();
                                                    } else if (C58988TgJ.A00(context)) {
                                                        c58987TgI = new C58988TgJ();
                                                    }
                                                }
                                            }
                                            if (!c1kyA002.A04) {
                                                String[] strArr = {"msmnile", "sdm845", "msm8998", "msm8996e", "msm8996", "msm8994", "msm8992", "kona", "atoll", "lahaina", "sm8350", "sm8450", "sm8475"};
                                                String str5 = C1KY.A00().A00;
                                                int i2 = 0;
                                                while (!strArr[i2].equals(str5)) {
                                                    i2++;
                                                    if (i2 >= 13) {
                                                        break;
                                                    }
                                                }
                                                if (c58987TgI != null || c58987TgI.B5t() == 0) {
                                                    C1LC c1lc4 = A06;
                                                    c1lc4.A00 = AbstractC10760Rg.A0Z("unknown_platform_", str2);
                                                    if (c1l5.A01 != A08 && c1l5.A00 != c1lc4) {
                                                        z = true;
                                                    }
                                                    c1l5.A02 = z;
                                                    c1l5.A05 = true;
                                                } else {
                                                    C1KY c1kyA003 = C1KY.A00();
                                                    String str6 = c1kyA003.A00;
                                                    final C29591Ka c29591Ka2 = c1kyA003.A08;
                                                    int iB5u = c58987TgI.B5u();
                                                    if (iB5u == 1) {
                                                        String[] strArr2 = AbstractC57542hw.A00;
                                                        boolean z3 = false;
                                                        int i3 = 0;
                                                        while (true) {
                                                            if (str6.startsWith(strArr2[i3])) {
                                                                z3 = true;
                                                                break;
                                                            } else {
                                                                i3++;
                                                                if (i3 >= 7) {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        String[] strArr3 = AbstractC57542hw.A03;
                                                        int i4 = 0;
                                                        while (true) {
                                                            if (str6.startsWith(strArr3[i4])) {
                                                                break;
                                                            }
                                                            i4++;
                                                            if (i4 >= 6) {
                                                                Iterator it = C0GE.A04.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        if (str6.startsWith((String) it.next())) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            declaredFields = Class.forName("com.android.internal.R$array").getDeclaredFields();
                                                                            length = declaredFields.length;
                                                                            i = 0;
                                                                        } catch (Exception unused) {
                                                                        }
                                                                        while (true) {
                                                                            if (i < length) {
                                                                                Field field = declaredFields[i];
                                                                                if (field.getName().endsWith("boost_param_value")) {
                                                                                    int[] intArray = context.getResources().getIntArray(field.getInt(null));
                                                                                    if (intArray != null && intArray.length != 0) {
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                i++;
                                                                            } else {
                                                                                try {
                                                                                    for (Field field2 : Class.forName("com.android.internal.R$integer").getDeclaredFields()) {
                                                                                        if (!field2.getName().endsWith("boost_param")) {
                                                                                        }
                                                                                    }
                                                                                } catch (Exception unused2) {
                                                                                }
                                                                                String[] strArr4 = AbstractC57542hw.A02;
                                                                                int i5 = 0;
                                                                                while (!str6.startsWith(strArr4[i5])) {
                                                                                    i5++;
                                                                                    if (i5 >= 2) {
                                                                                        String[] strArr5 = AbstractC57542hw.A01;
                                                                                        int i6 = 0;
                                                                                        while (!str6.startsWith(strArr5[i6])) {
                                                                                            i6++;
                                                                                            if (i6 < 10) {
                                                                                            }
                                                                                        }
                                                                                        c3hS = new AbstractC63742ue(c29591Ka2, z) { // from class: X.34C
                                                                                            public final boolean A00;

                                                                                            {
                                                                                                this.A00 = z;
                                                                                            }

                                                                                            public String toString() {
                                                                                                return this.A00 ? "snapdragon_v2_auto" : "snapdragon_v2";
                                                                                            }
                                                                                        };
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        C1LC c1lc5 = A06;
                                                        c1lc5.A00 = AbstractC10760Rg.A0Z("no_suitable_model_for_", str2);
                                                        if (c1l5.A01 != A08 && c1l5.A00 != c1lc5) {
                                                            z = true;
                                                        }
                                                        c1l5.A02 = z;
                                                        c1l5.A05 = true;
                                                    } else if (iB5u == 2) {
                                                        c3hS = new C3hS(c29591Ka2);
                                                        c1l5.A01 = c58987TgI;
                                                        c1l5.A00 = c3hS;
                                                        if (c58987TgI != A08 && c3hS != A06) {
                                                            z = true;
                                                        }
                                                        c1l5.A02 = z;
                                                        c1l5.A05 = true;
                                                    } else if (iB5u == 4) {
                                                        c3hS = new C57562hy(c29591Ka2);
                                                        c1l5.A01 = c58987TgI;
                                                        c1l5.A00 = c3hS;
                                                        if (c58987TgI != A08) {
                                                            z = true;
                                                        }
                                                        c1l5.A02 = z;
                                                        c1l5.A05 = true;
                                                    }
                                                }
                                            } else if (c58987TgI != null) {
                                                C1LC c1lc42 = A06;
                                                c1lc42.A00 = AbstractC10760Rg.A0Z("unknown_platform_", str2);
                                                if (c1l5.A01 != A08) {
                                                    z = true;
                                                }
                                                c1l5.A02 = z;
                                                c1l5.A05 = true;
                                            }
                                        }
                                    }
                                } else if ("samsung".equals(str4)) {
                                    if (C76813hQ.A00(context)) {
                                        c58987TgI = new C76813hQ();
                                    } else if (C58988TgJ.A00(context)) {
                                        c58987TgI = new C58988TgJ();
                                    }
                                    if (!c1kyA002.A04) {
                                    }
                                } else if ("mediatek".equals(str4)) {
                                    if (C55262dX.A01(context)) {
                                        c58987TgI = new C55262dX();
                                    } else if (C55302db.isValid(context)) {
                                        c58987TgI = new C55302db();
                                    }
                                    if (!c1kyA002.A04) {
                                    }
                                } else if ("hisilicon".equals(str4) || c1kyA002.A03) {
                                    if (C82053rM.A00(context)) {
                                        c58987TgI = new C82053rM();
                                    } else if (C58987TgI.A00(context)) {
                                        c58987TgI = new C58987TgI();
                                    }
                                    if (!c1kyA002.A04) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    if (c1l5.A01 != A08 && c1l5.A00 != A06) {
                        z = true;
                    }
                    c1l5.A02 = z;
                    c1l5.A05 = true;
                    throw th;
                }
            }
        }
    }
}
