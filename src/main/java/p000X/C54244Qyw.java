package p000X;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qyw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54244Qyw implements InterfaceC165177nU {
    public static final Pattern A0G;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C6OB A04;
    public InterfaceC55897Rrz A05;
    public C139526g2 A06;
    public HeroPlayerSetting A07;
    public DataInputStream A08;
    public String A09;
    public Map A0A;
    public AtomicReference A0B;
    public LocalSocket A0C;
    public OutputStream A0D;
    public Map A0E;
    public boolean A0F;

    static {
        Pattern patternCompile = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        C24750yX.A0C(patternCompile);
        A0G = patternCompile;
    }

    public static final String A00(String str, Object obj) {
        String strA0Z = AnonymousClass001.A0Z(obj, ": ", AnonymousClass001.A0o(str));
        C24750yX.A0C(strA0Z);
        return strA0Z;
    }

    private final void A01() throws IOException {
        OutputStream outputStream = this.A0D;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
        this.A0D = null;
        DataInputStream dataInputStream = this.A08;
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (IOException unused2) {
            }
        }
        this.A08 = null;
        try {
            LocalSocket localSocket = this.A0C;
            if (localSocket != null) {
                localSocket.close();
            }
        } catch (Exception unused3) {
        }
        this.A0C = null;
    }

    public static void A02(C54244Qyw c54244Qyw, Object obj, String str) throws IOException {
        c54244Qyw.A03(A00(str, obj));
    }

    private final void A03(String str) throws IOException {
        OutputStream outputStream = this.A0D;
        if (outputStream != null) {
            outputStream.write(AbstractC44812L6r.A1Z(AbstractC10760Rg.A0Z(str, "\r\n")));
        }
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A05 = interfaceC55897Rrz;
    }

    @Override // p000X.InterfaceC165177nU
    public Map BAo() {
        Map map = this.A0E;
        return map == null ? AnonymousClass001.A0w() : map;
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        C6OB c6ob = this.A04;
        if (c6ob != null) {
            return c6ob.A06;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8 A[Catch: IOException -> 0x04fd, all -> 0x0515, TRY_LEAVE, TryCatch #5 {IOException -> 0x04fd, blocks: (B:45:0x00ef, B:47:0x00f8), top: B:289:0x00ef, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0109 A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0124 A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014b A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0154 A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017d A[Catch: IOException -> 0x04f1, TryCatch #4 {IOException -> 0x04f1, blocks: (B:49:0x0105, B:51:0x0109, B:53:0x0111, B:54:0x0113, B:64:0x0146, B:55:0x0116, B:57:0x011a, B:58:0x011e, B:60:0x0124, B:61:0x0128, B:66:0x014b, B:67:0x0150, B:69:0x0154, B:71:0x0158, B:72:0x0161, B:75:0x0167, B:77:0x016b, B:79:0x0171, B:81:0x0175, B:83:0x017d, B:84:0x0183, B:85:0x0186, B:86:0x018f, B:93:0x01b3, B:94:0x01b4, B:96:0x01c4, B:98:0x01e1, B:100:0x01e7, B:101:0x01ed, B:103:0x020e, B:104:0x0214, B:108:0x021f, B:110:0x0228, B:111:0x022e, B:113:0x023a, B:114:0x0240, B:116:0x024b, B:117:0x0251, B:119:0x025a, B:124:0x0265, B:126:0x0271, B:128:0x0275, B:129:0x027b, B:130:0x027e, B:132:0x0282, B:135:0x028d, B:137:0x0291, B:139:0x0298, B:142:0x029f, B:144:0x02a3, B:148:0x02b2, B:151:0x02dc, B:152:0x02eb, B:147:0x02ab, B:106:0x021a, B:153:0x02ee, B:155:0x02fb, B:160:0x0309, B:162:0x030f, B:163:0x0312, B:165:0x032c, B:166:0x0330, B:168:0x0336, B:170:0x033c, B:171:0x0340, B:175:0x0350, B:177:0x035a, B:183:0x036d, B:191:0x0388, B:196:0x039e, B:204:0x03b8, B:205:0x03c7, B:206:0x03ca, B:172:0x0349, B:275:0x04ea, B:276:0x04f0, B:271:0x04e0, B:273:0x04e8, B:89:0x0193, B:90:0x0197, B:92:0x019d), top: B:294:0x0105, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191  */
    @Override // p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) throws IOException, NumberFormatException {
        C139526g2 c139526g2;
        AtomicBoolean atomicBoolean;
        Iterator itA12;
        long j;
        long j2;
        String strA0g;
        StringBuilder sbA0n;
        C6OB c6ob2;
        int i;
        LocalSocket localSocket;
        LocalSocket localSocket2;
        String str;
        Map map;
        List listA0t;
        long jMax;
        List listA14;
        String strA00;
        C6OE c6oe;
        C6OE c6oe2;
        C6OD c6odA00;
        String str2;
        C6OD c6odA002;
        String str3;
        C24750yX.A0G(c6ob, 0);
        HeroPlayerSetting heroPlayerSetting = this.A07;
        if (!heroPlayerSetting.enableCDNDebugHeaders || (str3 = this.A06.A08) == null) {
            c139526g2 = this.A06;
            atomicBoolean = c139526g2.A09;
            if ((atomicBoolean != null || !atomicBoolean.get()) && c139526g2.A00 == EnumC115975cr.WARM_UP) {
                c139526g2.A00 = EnumC115975cr.IN_PLAY;
            }
            this.A04 = c6ob;
            this.A02 = 0L;
            C6OD.A00(c6ob);
            Map map2 = C6OD.A00(c6ob).A0P;
            C24750yX.A0B(map2);
            itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                C24750yX.A0F(key);
                C24750yX.A0F(value);
                C18O.A1K(key, 0, value);
                Map map3 = this.A0A;
                synchronized (map3) {
                    map3.put(key, value);
                }
            }
            j = c6ob.A04;
            j2 = c6ob.A03;
            try {
                try {
                    try {
                        if (j != 0 || j2 != -1) {
                            StringBuilder sbA0n2 = AnonymousClass001.A0n("Range: ");
                            sbA0n2.append("bytes=");
                            sbA0n2.append(j);
                            strA0g = AnonymousClass001.A0g(sbA0n2, '-');
                            if (j2 != -1) {
                                sbA0n = AnonymousClass001.A0n(strA0g);
                                sbA0n.append(AbstractC50864Ofz.A0M(j2, j));
                            }
                            String strA002 = A00("Uri", AbstractC93754aD.A0s(c6ob.A06));
                            c6ob2 = this.A04;
                            if (c6ob2 != null || (c6odA002 = C6OD.A00(c6ob2)) == null || (i = c6odA002.A04) < 0) {
                                i = 0;
                            }
                            String strA003 = A00("Priority", Integer.valueOf(i));
                            String strA004 = A00("isFirstMedia", false);
                            this.A0C = new LocalSocket();
                            AbstractC115865ce.A01("localsocketconnect");
                            localSocket = this.A0C;
                            if (localSocket != null) {
                                localSocket.connect(new LocalSocketAddress(this.A09));
                            }
                            localSocket2 = this.A0C;
                            if (localSocket2 != null) {
                                localSocket2.setSoTimeout(C6OD.A00(c6ob).A0U ? this.A01 : this.A00);
                            }
                            LocalSocket localSocket3 = this.A0C;
                            this.A0D = localSocket3 == null ? localSocket3.getOutputStream() : null;
                            LocalSocket localSocket4 = this.A0C;
                            this.A08 = new DataInputStream(localSocket4 == null ? localSocket4.getInputStream() : null);
                            A03(strA0g);
                            A03(strA002);
                            A03(strA003);
                            A03(strA004);
                            str = c139526g2.A04;
                            if (str != null) {
                                A02(this, str, "play_origin");
                            }
                            if (this.A04 != null && (str2 = c6ob.A08) != null) {
                                A02(this, str2, AbstractC93724aA.A00(309));
                            }
                            if (heroPlayerSetting.enableRequestEtdHeader && i == 0 && this.A04 != null && (c6odA00 = C6OD.A00(c6ob)) != null && c6odA00.A00 > 0) {
                                C6OD c6odA003 = C6OD.A00(c6ob);
                                A02(this, c6odA003 == null ? Integer.valueOf(c6odA003.A00) : null, "etd_ms");
                            }
                            A03("");
                            map = this.A0A;
                            synchronized (map) {
                                try {
                                    Iterator itA122 = AnonymousClass001.A12(map);
                                    while (itA122.hasNext()) {
                                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                                        A03(AbstractC10760Rg.A0k(AnonymousClass001.A0j(entryA132), ": ", AnonymousClass001.A0i(entryA132)));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            A03("");
                            this.A0B.get();
                            boolean zA1N = AnonymousClass001.A1N(heroPlayerSetting.isTATracingEnabled ? 1 : 0);
                            A02(this, c139526g2.A08, TraceFieldType.VideoId);
                            A02(this, c139526g2.A00.name(), "video_request_type");
                            AbstractC116205dI.A01(this.A04);
                            if (this.A04 != null) {
                                C6OD c6odA004 = C6OD.A00(c6ob);
                                A02(this, (c6odA004 != null ? EnumC132956Mw.A00(c6odA004.A08) : EnumC132956Mw.UNKNOWN).name, AbstractC76793hO.A00(237));
                                A02(this, Long.valueOf(j), "video_pos");
                                String strA005 = AbstractC76793hO.A00(236);
                                C6OD c6odA005 = C6OD.A00(c6ob);
                                A02(this, c6odA005 != null ? Integer.valueOf(c6odA005.A07) : null, strA005);
                                if (zA1N) {
                                    C6OD c6odA006 = C6OD.A00(c6ob);
                                    A02(this, c6odA006 != null ? Long.valueOf(c6odA006.A09) : null, "video_bitrate");
                                    C6OD c6odA007 = C6OD.A00(c6ob);
                                    A02(this, c6odA007 != null ? Integer.valueOf(c6odA007.A06) : null, "video_duration_ms");
                                    C6OD c6odA008 = C6OD.A00(c6ob);
                                    A02(this, c6odA008 != null ? Integer.valueOf(c6odA008.A00) : null, "bufferDurationMs");
                                    C6OD c6odA009 = C6OD.A00(c6ob);
                                    if (c6odA009 != null && c6odA009.A0H != null) {
                                        String strA006 = AbstractC76793hO.A00(234);
                                        C6OD c6odA0010 = C6OD.A00(c6ob);
                                        A02(this, (c6odA0010 == null || (c6oe2 = c6odA0010.A0H) == null) ? null : Boolean.valueOf(c6oe2.A03), strA006);
                                    }
                                }
                                if (heroPlayerSetting.enableRequestAnalyticsTagsHeaderLogging) {
                                    C6OD c6odA0011 = C6OD.A00(c6ob);
                                    if (c6odA0011 == null || (c6oe = c6odA0011.A0H) == null) {
                                        strA00 = AbstractC93724aA.A00(1695);
                                    } else {
                                        String str4 = c6oe.A00;
                                        String str5 = XplatRemoteAsset.UNKNOWN;
                                        if (str4 == null || str4.length() == 0) {
                                            str4 = XplatRemoteAsset.UNKNOWN;
                                        }
                                        String str6 = c6oe.A01;
                                        if (str6 != null && str6.length() != 0) {
                                            str5 = str6;
                                        }
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("player_origin");
                                        sbA0k.append(':');
                                        sbA0k.append(str4);
                                        sbA0k.append(';');
                                        sbA0k.append("player_suborigin");
                                        sbA0k.append(':');
                                        sbA0k.append(str5);
                                        sbA0k.append(';');
                                        String str7 = c6oe.A03 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
                                        sbA0k.append("prefetch");
                                        sbA0k.append(':');
                                        strA00 = AnonymousClass001.A0e(str7, sbA0k);
                                        C24750yX.A0C(strA00);
                                    }
                                    A02(this, strA00, "X-FB-Request-Analytics-Tags");
                                }
                            }
                            A03("");
                            HashMap mapA0w = AnonymousClass001.A0w();
                            DataInputStream dataInputStream = this.A08;
                            if (dataInputStream != null) {
                                int i2 = dataInputStream.readInt();
                                if (i2 > 10240) {
                                    throw AnonymousClass001.A0H("header too long");
                                }
                                if (i2 >= 0) {
                                    byte[] bArr = new byte[i2];
                                    DataInputStream dataInputStream2 = this.A08;
                                    if (dataInputStream2 != null) {
                                        dataInputStream2.read(bArr);
                                    }
                                    Charset charsetForName = Charset.forName("US-ASCII");
                                    C24750yX.A0C(charsetForName);
                                    List listA0x = AbstractC93744aC.A0x(new String(bArr, charsetForName), "\\r?\\n", 0);
                                    if (listA0x.isEmpty()) {
                                        listA0t = C17700kr.A00;
                                    } else {
                                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                        while (listIteratorA0z.hasPrevious()) {
                                            if (C18P.A09(listIteratorA0z) != 0) {
                                                listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                                break;
                                            }
                                        }
                                        listA0t = C17700kr.A00;
                                    }
                                    for (String str8 : C18N.A1b(listA0t, 0)) {
                                        int iA04 = AbstractC18130li.A04(str8, ':', 0);
                                        if (iA04 >= 0) {
                                            String strA05 = C24750yX.A05(str8, 0, iA04);
                                            int iA03 = AbstractC44810L6p.A03(strA05, 1);
                                            int i3 = 0;
                                            boolean z = false;
                                            while (i3 <= iA03) {
                                                int i4 = iA03;
                                                if (!z) {
                                                    i4 = i3;
                                                }
                                                boolean zA1Z = ECH.A1Z(C24750yX.A00(strA05.charAt(i4), 32));
                                                if (z) {
                                                    if (!zA1Z) {
                                                        break;
                                                    }
                                                    iA03--;
                                                } else if (zA1Z) {
                                                    i3++;
                                                } else {
                                                    z = true;
                                                }
                                            }
                                            String strA0o = AbstractC93754aD.A0o(iA03, i3, strA05);
                                            String strA18 = AbstractC93734aB.A18(str8, iA04 + 1);
                                            int iA032 = AbstractC44810L6p.A03(strA18, 1);
                                            int i5 = 0;
                                            boolean z2 = false;
                                            while (i5 <= iA032) {
                                                int i6 = iA032;
                                                if (!z2) {
                                                    i6 = i5;
                                                }
                                                boolean zA1Z2 = ECH.A1Z(C24750yX.A00(strA18.charAt(i6), 32));
                                                if (z2) {
                                                    if (!zA1Z2) {
                                                        break;
                                                    }
                                                    iA032--;
                                                } else if (zA1Z2) {
                                                    i5++;
                                                } else {
                                                    z2 = true;
                                                }
                                            }
                                            mapA0w.put(strA0o, Arrays.asList(AbstractC93754aD.A0o(iA032, i5, strA18)));
                                        }
                                    }
                                    this.A0E = mapA0w;
                                    if (mapA0w.containsKey("status-code") && (listA14 = AbstractC50863Ofy.A14("status-code", mapA0w)) != null && AbstractC165607oQ.A1b(listA14)) {
                                        int i7 = Integer.parseInt(C18N.A0w(listA14, 0));
                                        A01();
                                        Map mapA0E = this.A0E;
                                        if (mapA0E == null) {
                                            mapA0E = C05A.A0E();
                                        }
                                        throw new C127345zI(c6ob, null, null, mapA0E, Util.A07, i7);
                                    }
                                    if (mapA0w.containsKey("error-reason")) {
                                        A01();
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        sbA0k2.append("upstreamErr: ");
                                        throw new OlL(c6ob, AnonymousClass001.A0b(mapA0w.get("error-reason"), sbA0k2), 1);
                                    }
                                    List listA142 = AbstractC50863Ofy.A14("Content-Length", mapA0w);
                                    String strA0w = listA142 != null ? listA142.isEmpty() ? "" : C18N.A0w(listA142, 0) : null;
                                    long j3 = -1;
                                    if (TextUtils.isEmpty(strA0w) || strA0w == null) {
                                        jMax = -1;
                                    } else {
                                        try {
                                            jMax = Long.parseLong(strA0w);
                                        } catch (NumberFormatException e) {
                                            AbstractC93734aB.A1Y("Unexpected Content-Length [%s]", "LocalSocketProxyDataSource", new Object[]{strA0w, e});
                                        }
                                    }
                                    List listA143 = AbstractC50863Ofy.A14("Content-Range", mapA0w);
                                    String strA0i = listA143 != null ? listA143.isEmpty() ? "" : AbstractC44811L6q.A0i(listA143, 0) : null;
                                    if (!TextUtils.isEmpty(strA0i)) {
                                        Matcher matcher = A0G.matcher(strA0i);
                                        if (matcher.find()) {
                                            try {
                                                String strGroup = matcher.group(1);
                                                String strGroup2 = matcher.group(2);
                                                if (strGroup != null && strGroup2 != null) {
                                                    j3 = (Long.parseLong(strGroup2) - Long.parseLong(strGroup)) + 1;
                                                }
                                                if (jMax < 0) {
                                                    jMax = j3;
                                                } else if (jMax != j3) {
                                                    AbstractC93734aB.A1Y("Inconsistent headers [%s] [%s]", "LocalSocketProxyDataSource", new Object[]{strA0w, strA0i});
                                                    jMax = (long) Math.max(jMax, j3);
                                                }
                                            } catch (NumberFormatException e2) {
                                                AbstractC93734aB.A1Y("Unexpected Content-Range [%s]", "LocalSocketProxyDataSource", new Object[]{strA0i, e2});
                                            }
                                        }
                                    }
                                    if (j2 == -1) {
                                        j2 = jMax;
                                    }
                                    this.A03 = j2;
                                    this.A0F = true;
                                    InterfaceC55897Rrz interfaceC55897Rrz = this.A05;
                                    if (interfaceC55897Rrz != null) {
                                        interfaceC55897Rrz.CbL(this, AbstractC139646gE.A00(c6ob, jMax == -1), true);
                                    }
                                    return this.A03;
                                }
                            }
                            throw AnonymousClass001.A0H("No input stream to read header.");
                        }
                        sbA0n = AnonymousClass001.A0n("Range: ");
                        sbA0n.append("unspecified");
                        localSocket2 = this.A0C;
                        if (localSocket2 != null) {
                        }
                        LocalSocket localSocket32 = this.A0C;
                        this.A0D = localSocket32 == null ? localSocket32.getOutputStream() : null;
                        LocalSocket localSocket42 = this.A0C;
                        this.A08 = new DataInputStream(localSocket42 == null ? localSocket42.getInputStream() : null);
                        A03(strA0g);
                        A03(strA002);
                        A03(strA003);
                        A03(strA004);
                        str = c139526g2.A04;
                        if (str != null) {
                        }
                        if (this.A04 != null) {
                            A02(this, str2, AbstractC93724aA.A00(309));
                        }
                        if (heroPlayerSetting.enableRequestEtdHeader) {
                            C6OD c6odA0032 = C6OD.A00(c6ob);
                            A02(this, c6odA0032 == null ? Integer.valueOf(c6odA0032.A00) : null, "etd_ms");
                        }
                        A03("");
                        map = this.A0A;
                        synchronized (map) {
                        }
                    } catch (IOException e3) {
                        A01();
                        throw new OlL(c6ob, e3, 2000, 1);
                    }
                    AbstractC115865ce.A01("localsocketconnect");
                    localSocket = this.A0C;
                    if (localSocket != null) {
                    }
                } catch (IOException e4) {
                    A01();
                    int iHashCode = this.A09.hashCode();
                    C6OB c6ob3 = AbstractC139646gE.A00;
                    C51433OtG c51433OtG = new C51433OtG(c6ob, e4, 2000, 1);
                    c51433OtG.addressHashCode = iHashCode;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c51433OtG;
                }
            } finally {
                AbstractC115865ce.A00();
            }
            strA0g = sbA0n.toString();
            String strA0022 = A00("Uri", AbstractC93754aD.A0s(c6ob.A06));
            c6ob2 = this.A04;
            if (c6ob2 != null) {
                i = 0;
            }
            String strA0032 = A00("Priority", Integer.valueOf(i));
            String strA0042 = A00("isFirstMedia", false);
            this.A0C = new LocalSocket();
        } else {
            String strA007 = AbstractC93724aA.A00(1720);
            Map map4 = this.A0A;
            synchronized (map4) {
                map4.put(strA007, str3);
            }
            c139526g2 = this.A06;
            atomicBoolean = c139526g2.A09;
            if (atomicBoolean != null) {
                c139526g2.A00 = EnumC115975cr.IN_PLAY;
                this.A04 = c6ob;
                this.A02 = 0L;
                C6OD.A00(c6ob);
                Map map22 = C6OD.A00(c6ob).A0P;
                C24750yX.A0B(map22);
                itA12 = AnonymousClass001.A12(map22);
                while (itA12.hasNext()) {
                }
                j = c6ob.A04;
                j2 = c6ob.A03;
                if (j != 0) {
                    StringBuilder sbA0n22 = AnonymousClass001.A0n("Range: ");
                    sbA0n22.append("bytes=");
                    sbA0n22.append(j);
                    strA0g = AnonymousClass001.A0g(sbA0n22, '-');
                    if (j2 != -1) {
                    }
                }
                String strA00222 = A00("Uri", AbstractC93754aD.A0s(c6ob.A06));
                c6ob2 = this.A04;
                if (c6ob2 != null) {
                }
                String strA00322 = A00("Priority", Integer.valueOf(i));
                String strA00422 = A00("isFirstMedia", false);
                this.A0C = new LocalSocket();
                AbstractC115865ce.A01("localsocketconnect");
                localSocket = this.A0C;
                if (localSocket != null) {
                }
                localSocket2 = this.A0C;
                if (localSocket2 != null) {
                }
                LocalSocket localSocket322 = this.A0C;
                this.A0D = localSocket322 == null ? localSocket322.getOutputStream() : null;
                LocalSocket localSocket422 = this.A0C;
                this.A08 = new DataInputStream(localSocket422 == null ? localSocket422.getInputStream() : null);
                A03(strA0g);
                A03(strA00222);
                A03(strA00322);
                A03(strA00422);
                str = c139526g2.A04;
                if (str != null) {
                }
                if (this.A04 != null) {
                }
                if (heroPlayerSetting.enableRequestEtdHeader) {
                }
                A03("");
                map = this.A0A;
                synchronized (map) {
                }
            } else {
                c139526g2.A00 = EnumC115975cr.IN_PLAY;
                this.A04 = c6ob;
                this.A02 = 0L;
                C6OD.A00(c6ob);
                Map map222 = C6OD.A00(c6ob).A0P;
                C24750yX.A0B(map222);
                itA12 = AnonymousClass001.A12(map222);
                while (itA12.hasNext()) {
                }
                j = c6ob.A04;
                j2 = c6ob.A03;
                if (j != 0) {
                }
                String strA002222 = A00("Uri", AbstractC93754aD.A0s(c6ob.A06));
                c6ob2 = this.A04;
                if (c6ob2 != null) {
                }
                String strA003222 = A00("Priority", Integer.valueOf(i));
                String strA004222 = A00("isFirstMedia", false);
                this.A0C = new LocalSocket();
                AbstractC115865ce.A01("localsocketconnect");
                localSocket = this.A0C;
                if (localSocket != null) {
                }
                localSocket2 = this.A0C;
                if (localSocket2 != null) {
                }
                LocalSocket localSocket3222 = this.A0C;
                this.A0D = localSocket3222 == null ? localSocket3222.getOutputStream() : null;
                LocalSocket localSocket4222 = this.A0C;
                this.A08 = new DataInputStream(localSocket4222 == null ? localSocket4222.getInputStream() : null);
                A03(strA0g);
                A03(strA002222);
                A03(strA003222);
                A03(strA004222);
                str = c139526g2.A04;
                if (str != null) {
                }
                if (this.A04 != null) {
                }
                if (heroPlayerSetting.enableRequestEtdHeader) {
                }
                A03("");
                map = this.A0A;
                synchronized (map) {
                }
            }
        }
    }

    @Override // p000X.InterfaceC165177nU
    public void close() throws IOException {
        A01();
        if (this.A0F) {
            this.A0F = false;
            InterfaceC55897Rrz interfaceC55897Rrz = this.A05;
            if (interfaceC55897Rrz != null) {
                C6OB c6ob = this.A04;
                C6OB c6ob2 = AbstractC139646gE.A00;
                if (c6ob == null) {
                    c6ob = AbstractC139646gE.A00;
                }
                interfaceC55897Rrz.CbD(this, c6ob, true);
            }
        }
    }

    @Override // p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws OlL, EOFException {
        int i3;
        C24750yX.A0G(bArr, 0);
        try {
            if (this.A03 != -1) {
                i2 = (int) Math.min(i2, r2 - this.A02);
            }
            if (i2 != 0) {
                DataInputStream dataInputStream = this.A08;
                if (dataInputStream != null && (i3 = dataInputStream.read(bArr, i, i2)) != -1) {
                    this.A02 += i3;
                    InterfaceC55897Rrz interfaceC55897Rrz = this.A05;
                    if (interfaceC55897Rrz != null) {
                        C6OB c6ob = this.A04;
                        C6OB c6ob2 = AbstractC139646gE.A00;
                        if (c6ob == null) {
                            c6ob = AbstractC139646gE.A00;
                        }
                        interfaceC55897Rrz.BsL(this, c6ob, i3, true);
                    }
                    return i3;
                }
                long j = this.A03;
                if (j != -1 && j != this.A02) {
                    throw AbstractC50863Ofy.A0c();
                }
            }
            return -1;
        } catch (IOException e) {
            C6OB c6ob3 = this.A04;
            if (c6ob3 != null) {
                C6OB c6ob4 = AbstractC139646gE.A00;
            } else {
                c6ob3 = new C6OB(Uri.EMPTY, null, 0L, -1L);
            }
            throw new OlL(c6ob3, e, 2000, 2);
        }
    }
}
