package p000X;

import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3MX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3MX {
    public static final AnonymousClass067 A06 = AnonymousClass067.A00();
    public InterfaceC12750aj A00;
    public InterfaceC12750aj A01;
    public InterfaceC12750aj A02;
    public InterfaceC12750aj A03;
    public InterfaceC12750aj A04;
    public InterfaceC12750aj A05;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC76703fo A00(C3MX c3mx, int i) {
        InterfaceC12750aj interfaceC12750aj;
        if (i == 0) {
            interfaceC12750aj = c3mx.A03;
        } else if (i == 1) {
            interfaceC12750aj = c3mx.A05;
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i != 9) {
                    throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("%d is not a MobileConfigUnitType", Integer.valueOf(i)));
                }
                interfaceC12750aj = c3mx.A03;
            } else {
                interfaceC12750aj = c3mx.A01;
                if (interfaceC12750aj == null) {
                    return null;
                }
            }
        }
        return (InterfaceC76703fo) interfaceC12750aj.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad A[Catch: IOException -> 0x014c, TryCatch #0 {IOException -> 0x014c, blocks: (B:2:0x0000, B:3:0x0023, B:5:0x0029, B:7:0x0031, B:10:0x0036, B:14:0x0040, B:16:0x0046, B:20:0x0058, B:22:0x0060, B:29:0x0077, B:30:0x007e, B:32:0x008b, B:33:0x0095, B:34:0x0098, B:35:0x00a7, B:37:0x00ad, B:38:0x00b9, B:40:0x00bd, B:42:0x00c3, B:43:0x00cc, B:65:0x0136, B:46:0x00db, B:51:0x00e3, B:57:0x0103, B:58:0x0107, B:59:0x010b, B:62:0x0113, B:63:0x011f, B:19:0x004e, B:67:0x0147), top: B:72:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd A[Catch: IOException -> 0x014c, TryCatch #0 {IOException -> 0x014c, blocks: (B:2:0x0000, B:3:0x0023, B:5:0x0029, B:7:0x0031, B:10:0x0036, B:14:0x0040, B:16:0x0046, B:20:0x0058, B:22:0x0060, B:29:0x0077, B:30:0x007e, B:32:0x008b, B:33:0x0095, B:34:0x0098, B:35:0x00a7, B:37:0x00ad, B:38:0x00b9, B:40:0x00bd, B:42:0x00c3, B:43:0x00cc, B:65:0x0136, B:46:0x00db, B:51:0x00e3, B:57:0x0103, B:58:0x0107, B:59:0x010b, B:62:0x0113, B:63:0x011f, B:19:0x004e, B:67:0x0147), top: B:72:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db A[Catch: IOException -> 0x014c, TryCatch #0 {IOException -> 0x014c, blocks: (B:2:0x0000, B:3:0x0023, B:5:0x0029, B:7:0x0031, B:10:0x0036, B:14:0x0040, B:16:0x0046, B:20:0x0058, B:22:0x0060, B:29:0x0077, B:30:0x007e, B:32:0x008b, B:33:0x0095, B:34:0x0098, B:35:0x00a7, B:37:0x00ad, B:38:0x00b9, B:40:0x00bd, B:42:0x00c3, B:43:0x00cc, B:65:0x0136, B:46:0x00db, B:51:0x00e3, B:57:0x0103, B:58:0x0107, B:59:0x010b, B:62:0x0113, B:63:0x011f, B:19:0x004e, B:67:0x0147), top: B:72:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A01(InterfaceC75863dl interfaceC75863dl, Collection collection, boolean z) throws JSONException {
        Object objValueOf;
        String str;
        C1B0 c1b0A00;
        InterfaceC76713fp interfaceC76713fp;
        try {
            C06T c06tA02 = A06.A02();
            C06T c06tA0D = c06tA02.A0D("configs");
            C1DO c1doA02 = AbstractC62132rj.A02();
            ((AbstractC62132rj) c1doA02).A00 = true;
            C1DO c1doA01 = C1DO.A01(c1doA02);
            c1doA01.A06 = true;
            Iterator it = collection.iterator();
            String str2 = "";
            C06T c06tA0D2 = null;
            C066006y c066006yA0C = null;
            while (it.hasNext()) {
                C78023jr c78023jr = (C78023jr) it.next();
                if (z || !c78023jr.A09) {
                    int i = c78023jr.A03;
                    String strValueOf = c78023jr.A00;
                    if (i > 0 && i < 1048576) {
                        strValueOf = String.valueOf(i);
                    }
                    if (c06tA0D2 == null || !str2.equals(strValueOf)) {
                        c06tA0D2 = c06tA0D.A0D(strValueOf);
                        c066006yA0C = c06tA0D2.A0C("fields");
                    } else {
                        strValueOf = str2;
                    }
                    InterfaceC88754Bt interfaceC88754BtAgV = interfaceC75863dl.AgV(c78023jr);
                    if (interfaceC88754BtAgV != null) {
                        long jA00 = c78023jr.A00();
                        C06T c06tA0D3 = c066006yA0C.A0D();
                        int i2 = c78023jr.A04;
                        if (i2 != -1) {
                            boolean z2 = i2 >= 16384;
                            if (z2) {
                                C06T.A00(c06tA0D3, c78023jr.A01, "pname");
                            }
                            C06T.A00(c06tA0D3, Integer.valueOf(i2), "k");
                            int i3 = c78023jr.A06;
                            if (i3 == 1) {
                                objValueOf = Integer.valueOf(interfaceC88754BtAgV.AcD(c1doA01, jA00) ? 1 : 0);
                                str = "bln";
                            } else if (i3 == 2) {
                                objValueOf = Long.valueOf(interfaceC88754BtAgV.AxU(c1doA01, jA00));
                                str = "i64";
                            } else if (i3 == 3) {
                                C06T.A00(c06tA0D3, AnonymousClass001.A1O((((jA00 >>> 60) & 1) > 1L ? 1 : (((jA00 >>> 60) & 1) == 1L ? 0 : -1))) ? interfaceC88754BtAgV.BGV(c1doA01, "", jA00) : interfaceC88754BtAgV.BGU(c1doA01, jA00), "str");
                                C06T.A00(c06tA0D3, Integer.valueOf(c1doA01.A04.A00.getSource()), "src");
                                c1b0A00 = AbstractC98824jb.A00(interfaceC88754BtAgV);
                                if (c1b0A00 != null) {
                                    interfaceC88754BtAgV = c1b0A00.A0J(C18N.A0l(c78023jr.A05), c78023jr.A02);
                                } else if (interfaceC88754BtAgV instanceof InterfaceC76713fp) {
                                }
                                interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtAgV;
                                if (interfaceC76713fp != null) {
                                    int iBKw = interfaceC76713fp.BKw();
                                    if (iBKw != 0) {
                                        C06T.A00(c06tA0D3, Integer.valueOf(iBKw), "tt");
                                    }
                                    String strAxB = interfaceC76713fp.AxB(jA00);
                                    int iAxE = interfaceC76713fp.AxE(jA00);
                                    if (!TextUtils.isEmpty(strAxB) && iAxE != 0) {
                                        C06T.A00(c06tA0D3, Integer.valueOf(iAxE), "lm");
                                        C06T.A00(c06tA0D3, strAxB, "li");
                                    }
                                }
                            } else if (i3 == 4) {
                                objValueOf = Double.valueOf(interfaceC88754BtAgV.AkV(c1doA01, jA00));
                                str = "dbl";
                            } else {
                                C18960nH.A0P("MobileConfigDebugUtil", "Caught unsupported type %d for config %s, param %s in api consistency logging", Integer.valueOf(i3), c78023jr.A00, c78023jr.A01);
                                c1b0A00 = AbstractC98824jb.A00(interfaceC88754BtAgV);
                                if (c1b0A00 != null) {
                                }
                                interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtAgV;
                                if (interfaceC76713fp != null) {
                                }
                            }
                            C06T.A00(c06tA0D3, objValueOf, str);
                            C06T.A00(c06tA0D3, Integer.valueOf(c1doA01.A04.A00.getSource()), "src");
                            c1b0A00 = AbstractC98824jb.A00(interfaceC88754BtAgV);
                            if (c1b0A00 != null) {
                            }
                            interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtAgV;
                            if (interfaceC76713fp != null) {
                            }
                        }
                    }
                    str2 = strValueOf;
                }
            }
            return C18Q.A0G(c06tA02);
        } catch (IOException e) {
            C18960nH.A0H("MobileConfigDebugUtil", "Failed to generate consistency logging JSON", e);
            return null;
        }
    }

    public static HashMap A02(InterfaceC88754Bt interfaceC88754Bt, long j) {
        HashMap mapA0w = AnonymousClass001.A0w();
        int iA00 = C18P.A00(j);
        C1DO c1do = C1DO.A0A;
        C1DO c1doA01 = C1DO.A01(c1do);
        c1doA01.A06 = true;
        mapA0w.put("value", iA00 != 1 ? iA00 != 2 ? iA00 != 3 ? iA00 != 4 ? "UNSUPPORTED TYPE" : String.valueOf(interfaceC88754Bt.AkV(c1doA01, j)) : ((j >>> 60) & 1) == 1 ? interfaceC88754Bt.BGV(c1do, "__fbt_null__", j) : interfaceC88754Bt.BGU(c1do, j) : String.valueOf(interfaceC88754Bt.AxU(c1doA01, j)) : String.valueOf(interfaceC88754Bt.AcD(c1doA01, j)));
        MobileConfigValueSource mobileConfigValueSource = c1doA01.A04.A00;
        int iOrdinal = mobileConfigValueSource.ordinal();
        if (iOrdinal != 1 && iOrdinal != 0) {
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, iOrdinal != 2 ? AbstractC10760Rg.A0i("default[", "]", mobileConfigValueSource.getSource()) : "override");
        }
        mapA0w.put("sourceEnum", mobileConfigValueSource.getSourceAsString());
        return mapA0w;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01ac A[Catch: JSONException -> 0x01ef, TryCatch #0 {JSONException -> 0x01ef, blocks: (B:3:0x0002, B:5:0x0026, B:10:0x003b, B:12:0x0049, B:13:0x0051, B:15:0x0059, B:17:0x0063, B:19:0x006b, B:20:0x0073, B:22:0x007a, B:24:0x007f, B:25:0x00a2, B:27:0x00a8, B:30:0x00b8, B:32:0x00c0, B:35:0x00da, B:38:0x00e8, B:40:0x00f0, B:41:0x00fe, B:43:0x0104, B:44:0x0108, B:46:0x0112, B:47:0x011c, B:65:0x0179, B:69:0x0197, B:70:0x01a4, B:68:0x0191, B:71:0x01a8, B:73:0x01ac, B:76:0x01ce, B:77:0x01d4, B:79:0x01da, B:80:0x01de, B:67:0x0187, B:52:0x013f, B:55:0x0152, B:56:0x0158, B:58:0x0160, B:34:0x00c4, B:82:0x01e9), top: B:88:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01da A[Catch: JSONException -> 0x01ef, TryCatch #0 {JSONException -> 0x01ef, blocks: (B:3:0x0002, B:5:0x0026, B:10:0x003b, B:12:0x0049, B:13:0x0051, B:15:0x0059, B:17:0x0063, B:19:0x006b, B:20:0x0073, B:22:0x007a, B:24:0x007f, B:25:0x00a2, B:27:0x00a8, B:30:0x00b8, B:32:0x00c0, B:35:0x00da, B:38:0x00e8, B:40:0x00f0, B:41:0x00fe, B:43:0x0104, B:44:0x0108, B:46:0x0112, B:47:0x011c, B:65:0x0179, B:69:0x0197, B:70:0x01a4, B:68:0x0191, B:71:0x01a8, B:73:0x01ac, B:76:0x01ce, B:77:0x01d4, B:79:0x01da, B:80:0x01de, B:67:0x0187, B:52:0x013f, B:55:0x0152, B:56:0x0158, B:58:0x0160, B:34:0x00c4, B:82:0x01e9), top: B:88:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A03(List list) throws JSONException {
        int i;
        String strA0x;
        StringBuilder sbA0n;
        String strLocaleSafe;
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            C1B0 c1b0A00 = AbstractC98824jb.A00((InterfaceC88754Bt) this.A03.get());
            C1B0 c1b0A002 = AbstractC98824jb.A00((InterfaceC88754Bt) this.A05.get());
            InterfaceC12750aj interfaceC12750aj = this.A01;
            C1B0 c1b0A003 = interfaceC12750aj != null ? AbstractC98824jb.A00((InterfaceC88754Bt) interfaceC12750aj.get()) : null;
            String str = "";
            if (c1b0A00 == null || c1b0A002 == null) {
                return "";
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            int[] iArrA0P = c1b0A00.A0P();
            for (int i2 : iArrA0P) {
                AnonymousClass001.A1J(hashSetA0x, i2);
            }
            for (int i3 : c1b0A002.A0P()) {
                AnonymousClass001.A1J(hashSetA0x, i3);
            }
            if (c1b0A003 != null) {
                for (int i4 : c1b0A003.A0P()) {
                    AnonymousClass001.A1J(hashSetA0x, i4);
                }
            }
            if (hashSetA0x.isEmpty()) {
                return jSONObjectA15.toString(2);
            }
            jSONObjectA15.put("1:mobileconfig_test", new JSONArray().put("0: notice: Missing names in this file? Go https://fburl.com/decode_mc_ids to decode.").put("1: notice: This Bug Report File only contains configs accessed locally by the app. If you config hasn't been read by code this run, it won't be in this file. All data comes from the session cache.").put("2: notice: Information following __MC_METADATA__ explained here: https://fburl.com/wiki/o9mszfqf."));
            Iterator it = list.iterator();
            JSONArray jSONArray = null;
            int i5 = 0;
            while (it.hasNext()) {
                C78023jr c78023jr = (C78023jr) it.next();
                if (C18O.A1Z(hashSetA0x, c78023jr.A02)) {
                    if (jSONArray == null || !str.equals(c78023jr.A00) || i5 != (i = c78023jr.A03)) {
                        jSONArray = new JSONArray();
                        i = c78023jr.A03;
                        jSONObjectA15.put(AbstractC10760Rg.A0k(Integer.toString(i), ":", c78023jr.A00), jSONArray);
                    }
                    InterfaceC76703fo interfaceC76703foA00 = A00(this, c78023jr.A08);
                    long jA00 = c78023jr.A00();
                    if (interfaceC76703foA00 == null) {
                        strA0x = "null mc";
                    } else {
                        HashMap mapA02 = A02(interfaceC76703foA00, jA00);
                        strA0x = (String) mapA02.get("value");
                        if (C18P.A00(jA00) == 3) {
                            strA0x = AbstractC10760Rg.A0k("\"", strA0x, "\"");
                        }
                        if (mapA02.containsKey(Property.SYMBOL_Z_ORDER_SOURCE)) {
                            strA0x = AbstractC10760Rg.A0x(strA0x, " (", (String) mapA02.get(Property.SYMBOL_Z_ORDER_SOURCE), ")");
                        }
                    }
                    if (strA0x.length() > 500) {
                        strA0x = AbstractC10760Rg.A0Z(strA0x.substring(0, 25), "... (truncated)");
                    }
                    C1B0 c1b0A004 = AbstractC98824jb.A00(interfaceC76703foA00);
                    InterfaceC88754Bt interfaceC88754BtA0I = c1b0A004 != null ? c1b0A004.A0I(jA00) : null;
                    MobileConfigValueSource mobileConfigValueSourceFromStringOfInt = MobileConfigValueSource.fromStringOfInt(A02(interfaceC76703foA00, jA00).containsKey("sourceEnum") ? (String) A02(interfaceC76703foA00, jA00).get("sourceEnum") : "-1");
                    String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("%d: %s: %s __MC_METADATA__", Integer.valueOf(c78023jr.A04), c78023jr.A01, strA0x);
                    int iOrdinal = mobileConfigValueSourceFromStringOfInt.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 1) {
                            String strA0V = iOrdinal != 3 ? iOrdinal != 5 ? AbstractC10760Rg.A0V("def", mobileConfigValueSourceFromStringOfInt.getSource()) : AbstractC165597oP.A00(209) : StrictModeDI.empty;
                            sbA0n = AnonymousClass001.A0n(strLocaleSafe2);
                            sbA0n.append(" (");
                            sbA0n.append(strA0V);
                            sbA0n.append(")");
                        }
                        if (interfaceC88754BtA0I instanceof InterfaceC76713fp) {
                            strLocaleSafe = "";
                        } else {
                            InterfaceC76713fp interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtA0I;
                            int iAgy = interfaceC76713fp.Agy();
                            long jBAR = interfaceC76713fp.BAR();
                            String strBAH = interfaceC76713fp.BAH();
                            Integer numValueOf = Integer.valueOf(mobileConfigValueSourceFromStringOfInt.getSource());
                            Integer numValueOf2 = Integer.valueOf(iAgy);
                            Long lValueOf = Long.valueOf(jBAR);
                            if (strBAH == null) {
                                strBAH = StrictModeDI.empty;
                            }
                            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d %d %d %s", numValueOf, numValueOf2, lValueOf, strBAH);
                        }
                        if (!strLocaleSafe.isEmpty()) {
                            strLocaleSafe2 = AbstractC10760Rg.A0x(strLocaleSafe2, " (", strLocaleSafe, ")");
                        }
                        jSONArray.put(strLocaleSafe2);
                        str = c78023jr.A00;
                        i5 = i;
                    } else {
                        sbA0n = AnonymousClass001.A0n(strLocaleSafe2);
                        sbA0n.append(" (override)");
                    }
                    strLocaleSafe2 = sbA0n.toString();
                    if (interfaceC88754BtA0I instanceof InterfaceC76713fp) {
                    }
                    if (!strLocaleSafe.isEmpty()) {
                    }
                    jSONArray.put(strLocaleSafe2);
                    str = c78023jr.A00;
                    i5 = i;
                }
            }
            return jSONObjectA15.toString(2);
        } catch (JSONException e) {
            return AbstractC10760Rg.A1C("Generating log in JSON format failed with error: ", e);
        }
    }
}
