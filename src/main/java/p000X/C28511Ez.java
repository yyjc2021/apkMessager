package p000X;

import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ez */
/* loaded from: classes2.dex */
public final class C28511Ez implements AnonymousClass478 {
    public static final Set A09 = C1F0.A00(new Object[]{"falco_data_quality_stream"});
    public static final Set A0A = C1F0.A00(new Object[]{"falco_data_quality_batch"});
    public Set A00;
    public Set A01;
    public Set A02;
    public Set A03;
    public Set A04;
    public JSONObject A05;
    public JSONObject A06;
    public Set A07;
    public Set A08;

    public static final HashSet A00(String str) throws JSONException {
        HashSet hashSet = new HashSet();
        if (str.length() != 0) {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (!(obj instanceof String)) {
                    throw new JSONException("Expecting array of strings.");
                }
                hashSet.add(obj);
            }
        }
        return hashSet;
    }

    private synchronized void A01() {
        if (this.A07 == null || this.A08 == null) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514008772682L, "");
            if (!strBGE.equals("")) {
                try {
                    JSONObject jSONObject = new JSONObject(strBGE);
                    JSONArray jSONArray = jSONObject.getJSONArray("fully_federated_events");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("partially_federated_events");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        hashSet.add(jSONArray.getString(i));
                    }
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        hashSet2.add(jSONArray2.getString(i2));
                    }
                } catch (JSONException e) {
                    C18960nH.A0L("MobileConfigAnalyticsConfig", "Exception when de-serializing federated analytics config: %s", e, strBGE);
                }
            }
            this.A07 = hashSet;
            this.A08 = hashSet2;
        }
    }

    @Override // p000X.AnonymousClass478
    public boolean AQT() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325897086851911L);
    }

    @Override // p000X.AnonymousClass478
    public boolean AQf() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153573270487493L);
    }

    @Override // p000X.AnonymousClass478
    public boolean AQj() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153573269897665L);
    }

    @Override // p000X.AnonymousClass478
    public int AYq() {
        return C18N.A08(C1CO.A08(), 36593013988721813L);
    }

    @Override // p000X.AnonymousClass478
    public int AbN() {
        return C18N.A08(C1CO.A08(), 36592039033700693L);
    }

    @Override // p000X.AnonymousClass478
    public int Acb() {
        return C18N.A08(C1CO.A08(), 36593013988787350L);
    }

    @Override // p000X.AnonymousClass478
    public boolean Ali() {
        return C18N.A1X(C1CO.A08(), 36311539011947787L);
    }

    @Override // p000X.AnonymousClass478
    public boolean Alp() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564054892987L);
    }

    @Override // p000X.AnonymousClass478
    public boolean Alq() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564059283928L);
    }

    @Override // p000X.AnonymousClass478
    public String Amp() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514008576073L, "");
    }

    @Override // p000X.AnonymousClass478
    public long Amu() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592039031996752L);
    }

    @Override // p000X.AnonymousClass478
    public Set An3() {
        if (this.A00 == null) {
            synchronized (this) {
                if (this.A00 == null) {
                    HashSet hashSet = new HashSet();
                    String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009034828L, "");
                    if (strBGE.equals("")) {
                        this.A00 = hashSet;
                    } else {
                        try {
                            hashSet = A00(strBGE);
                        } catch (JSONException e) {
                            C18960nH.A0L("MobileConfigAnalyticsConfig", "Exception when de-serializing non-streamable events config: %s", e, strBGE);
                        }
                        this.A00 = hashSet;
                    }
                }
            }
        }
        return this.A00;
    }

    @Override // p000X.AnonymousClass478
    public Set Aq4() {
        if (this.A07 == null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            A01();
        }
        return this.A07;
    }

    @Override // p000X.AnonymousClass478
    public long ArW() {
        return C18N.A0B(C1CO.A08(), 36592039031472461L);
    }

    @Override // p000X.AnonymousClass478
    public long ArX() {
        return C18N.A0B(C1CO.A08(), 36592039030948165L);
    }

    @Override // p000X.AnonymousClass478
    public long ArY() {
        return C18N.A0B(C1CO.A08(), 36592039031210313L);
    }

    @Override // p000X.AnonymousClass478
    public long ArZ() {
        return C18N.A0B(C1CO.A08(), 36592039030686017L);
    }

    @Override // p000X.AnonymousClass478
    public long Arc() {
        return C18N.A0B(C1CO.A08(), 36592039031341387L);
    }

    @Override // p000X.AnonymousClass478
    public long Ard() {
        return C18N.A0B(C1CO.A08(), 36592039030817091L);
    }

    @Override // p000X.AnonymousClass478
    public long Are() {
        return C18N.A0B(C1CO.A08(), 36592039031079239L);
    }

    @Override // p000X.AnonymousClass478
    public long Arf() {
        return C18N.A0B(C1CO.A08(), 36592039030554943L);
    }

    @Override // p000X.AnonymousClass478
    public int Arg() {
        C24M c24m = new C24M(50L, "highpri_foreground_hard_max_events_per_batch");
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A03 = c24m;
        return (int) C18N.A0A(c1doA02, interfaceC90164IoA08, 36592039030292797L);
    }

    @Override // p000X.AnonymousClass478
    public int Arh() {
        C24M c24m = new C24M(1L, "highpri_foreground_soft_max_events_per_batch");
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A03 = c24m;
        return (int) C18N.A0A(c1doA02, interfaceC90164IoA08, 36592039031734607L);
    }

    @Override // p000X.AnonymousClass478
    public int B41() {
        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592039032389969L);
    }

    @Override // p000X.AnonymousClass478
    public Set B4Z() {
        if (this.A08 == null) {
            C1BN.A0D(FbInjector.A00());
            A01();
        }
        return this.A08;
    }

    @Override // p000X.AnonymousClass478
    public long B9C() {
        return C18N.A0B(C1CO.A08(), 36592039031406924L);
    }

    @Override // p000X.AnonymousClass478
    public long B9D() {
        return C18N.A0B(C1CO.A08(), 36592039030882628L);
    }

    @Override // p000X.AnonymousClass478
    public long B9E() {
        return C18N.A0B(C1CO.A08(), 36592039031144776L);
    }

    @Override // p000X.AnonymousClass478
    public long B9F() {
        return C18N.A0B(C1CO.A08(), 36592039030620480L);
    }

    @Override // p000X.AnonymousClass478
    public long B9H() {
        return C18N.A0B(C1CO.A08(), 36592039031275850L);
    }

    @Override // p000X.AnonymousClass478
    public long B9I() {
        return C18N.A0B(C1CO.A08(), 36592039030751554L);
    }

    @Override // p000X.AnonymousClass478
    public long B9J() {
        return C18N.A0B(C1CO.A08(), 36592039031013702L);
    }

    @Override // p000X.AnonymousClass478
    public long B9K() {
        return C18N.A0B(C1CO.A08(), 36592039030489406L);
    }

    @Override // p000X.AnonymousClass478
    public int B9L() {
        C24M c24m = new C24M(50L, "regular_foreground_hard_max_events_per_batch");
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A03 = c24m;
        return (int) C18N.A0A(c1doA02, interfaceC90164IoA08, 36592039030227260L);
    }

    @Override // p000X.AnonymousClass478
    public int B9M() {
        C24M c24m = new C24M(50L, "regular_foreground_soft_max_events_per_batch");
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A03 = c24m;
        return (int) C18N.A0A(c1doA02, interfaceC90164IoA08, 36592039031669070L);
    }

    @Override // p000X.AnonymousClass478
    public boolean BDy() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153573268914620L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Throwable, org.json.JSONException] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    @Override // p000X.AnonymousClass478
    public Set BG6() {
        ?? r1;
        ?? th;
        String str;
        ?? r7;
        ByteArrayInputStream byteArrayInputStream;
        int i;
        InflaterInputStream inflaterInputStream;
        BufferedReader bufferedReader;
        InflaterInputStream inflaterInputStream2;
        BufferedReader bufferedReader2;
        if (this.A04 == null) {
            synchronized (this) {
                if (this.A04 == null) {
                    HashSet hashSet = new HashSet();
                    ?? r3 = "";
                    String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514008903755L, "");
                    byte[] bArrDecode = r3;
                    if (!strBGE.equals("")) {
                        try {
                            if (strBGE.length() <= 0 || !strBGE.startsWith("falcob64gzj:")) {
                                str = strBGE;
                                r1 = th;
                                bArrDecode = r3;
                                HashSet hashSetA00 = A00(str);
                                hashSetA00.removeAll(A0A);
                                hashSetA00.addAll(A09);
                                this.A04 = hashSetA00;
                            } else {
                                th = strBGE.substring(12);
                                C24750yX.A0C(th);
                                if (th.length() == 0) {
                                    strBGE = "";
                                    str = strBGE;
                                    r1 = th;
                                    bArrDecode = r3;
                                    HashSet hashSetA002 = A00(str);
                                    hashSetA002.removeAll(A0A);
                                    hashSetA002.addAll(A09);
                                    this.A04 = hashSetA002;
                                } else {
                                    bArrDecode = Base64.decode((String) th, 0);
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
                                        try {
                                            r7 = byteArrayInputStream.read();
                                            i = byteArrayInputStream.read();
                                            byteArrayInputStream.reset();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                C0GM.A00(byteArrayInputStream, th);
                                                throw th3;
                                            }
                                        }
                                    } catch (IOException unused) {
                                        C24750yX.A0F(bArrDecode);
                                        str = new String(bArrDecode, AnonymousClass062.A05);
                                        r1 = th;
                                        bArrDecode = bArrDecode;
                                        r7 = r7;
                                    }
                                    if (i == -1 || r7 == -1) {
                                        throw new EOFException();
                                    }
                                    int i2 = (i << 8) | r7;
                                    r1 = 35615;
                                    try {
                                        try {
                                            if (i2 == 35615) {
                                                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                Reader inputStreamReader = new InputStreamReader(gZIPInputStream, AnonymousClass062.A05);
                                                BufferedReader bufferedReader3 = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                                str = AnonymousClass063.A00(bufferedReader3);
                                                bufferedReader = bufferedReader3;
                                                inflaterInputStream = gZIPInputStream;
                                                if (bufferedReader3 != null) {
                                                    bufferedReader2 = bufferedReader3;
                                                    inflaterInputStream2 = gZIPInputStream;
                                                    bufferedReader2.close();
                                                    bufferedReader = bufferedReader2;
                                                    inflaterInputStream = inflaterInputStream2;
                                                }
                                                inflaterInputStream.close();
                                                byteArrayInputStream.close();
                                                r1 = bufferedReader;
                                                bArrDecode = bArrDecode;
                                                r7 = inflaterInputStream;
                                                HashSet hashSetA0022 = A00(str);
                                                hashSetA0022.removeAll(A0A);
                                                hashSetA0022.addAll(A09);
                                                this.A04 = hashSetA0022;
                                            } else {
                                                InflaterInputStream inflaterInputStream3 = new InflaterInputStream(byteArrayInputStream);
                                                Reader inputStreamReader2 = new InputStreamReader(inflaterInputStream3, AnonymousClass062.A05);
                                                BufferedReader bufferedReader4 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                                str = AnonymousClass063.A00(bufferedReader4);
                                                bufferedReader2 = bufferedReader4;
                                                inflaterInputStream2 = inflaterInputStream3;
                                                bufferedReader = bufferedReader4;
                                                inflaterInputStream = inflaterInputStream3;
                                                if (bufferedReader4 != null) {
                                                    bufferedReader2.close();
                                                    bufferedReader = bufferedReader2;
                                                    inflaterInputStream = inflaterInputStream2;
                                                }
                                                inflaterInputStream.close();
                                                byteArrayInputStream.close();
                                                r1 = bufferedReader;
                                                bArrDecode = bArrDecode;
                                                r7 = inflaterInputStream;
                                                HashSet hashSetA00222 = A00(str);
                                                hashSetA00222.removeAll(A0A);
                                                hashSetA00222.addAll(A09);
                                                this.A04 = hashSetA00222;
                                            }
                                        } catch (Throwable th4) {
                                            try {
                                                throw th4;
                                            } catch (Throwable th5) {
                                                C0GM.A00(r7, th4);
                                                throw th5;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        try {
                                            throw th6;
                                        } catch (Throwable th7) {
                                            C0GM.A00(r1, th6);
                                            throw th7;
                                        }
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            r1 = "Exception when de-serializing streamable events config: %s";
                            C18960nH.A0L("MobileConfigAnalyticsConfig", "Exception when de-serializing streamable events config: %s", e, strBGE);
                            bArrDecode = e;
                        }
                    }
                    hashSet.removeAll(A0A);
                    hashSet.addAll(A09);
                    this.A04 = hashSet;
                }
            }
        }
        return this.A04;
    }

    @Override // p000X.AnonymousClass478
    public boolean BR0() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564058169804L);
    }

    @Override // p000X.AnonymousClass478
    public boolean BX7() {
        return BG6().size() > 0 || C18N.A1X(C1CO.A08(), 2342153573268914620L);
    }

    @Override // p000X.AnonymousClass478
    public boolean BXX() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564055548350L);
    }

    @Override // p000X.AnonymousClass478
    public boolean BXa() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564056662467L);
    }
}
