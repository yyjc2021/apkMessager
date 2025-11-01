package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.84C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84C implements InterfaceC22350AkB {
    public static final Set A05;
    public final Context A00;
    public final LifecycleCoroutineScope A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final InterfaceC90084Ig A04;

    static {
        Set setSingleton = Collections.singleton("XMA_OPEN_NATIVE");
        C24750yX.A0C(setSingleton);
        A05 = setSingleton;
    }

    public C84C(Context context, LifecycleCoroutineScope lifecycleCoroutineScope, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        this.A00 = context;
        this.A01 = lifecycleCoroutineScope;
        this.A04 = interfaceC90084Ig;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0228 A[Catch: Exception -> 0x0310, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025a A[Catch: Exception -> 0x0310, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0274 A[Catch: Exception -> 0x0310, TRY_ENTER, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a6 A[Catch: Exception -> 0x0310, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015f A[Catch: Exception -> 0x0310, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f7 A[Catch: Exception -> 0x0310, TryCatch #0 {Exception -> 0x0310, blocks: (B:11:0x0057, B:13:0x005d, B:14:0x0066, B:16:0x0083, B:17:0x008a, B:19:0x0096, B:23:0x009f, B:25:0x00af, B:27:0x00c0, B:29:0x00c6, B:31:0x00d5, B:33:0x00e8, B:34:0x00ef, B:36:0x00f5, B:38:0x00fd, B:40:0x010a, B:42:0x0110, B:44:0x0116, B:45:0x011a, B:47:0x0120, B:59:0x0140, B:61:0x0148, B:63:0x0150, B:68:0x015f, B:72:0x0172, B:76:0x0184, B:80:0x0193, B:82:0x01ab, B:84:0x01c2, B:86:0x01c8, B:88:0x01d6, B:94:0x01ef, B:96:0x01f7, B:97:0x01ff, B:99:0x0205, B:101:0x022a, B:103:0x025a, B:111:0x0274, B:120:0x028c, B:123:0x0294, B:128:0x02b1, B:130:0x02df, B:124:0x02a6, B:114:0x027d, B:107:0x0266, B:108:0x026a, B:100:0x0228, B:93:0x01eb, B:89:0x01db, B:79:0x018f, B:75:0x0180, B:71:0x016e, B:52:0x012f, B:131:0x0308), top: B:154:0x0057, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // p000X.InterfaceC22350AkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) throws NoSuchMethodException, SecurityException {
        Uri uri;
        String string;
        C40953JZi c40953JZi;
        C0X0 c0x0BjJ;
        String str;
        Integer num;
        JAL jal;
        boolean z;
        C9DW c9dwA0D;
        C153777Gq c153777GqA0D;
        C9DB c9db;
        C9DX c9dxA0D;
        C9DW c9dwA0D2;
        C9D7 c9d7;
        String strA0A;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Integer numValueOf;
        ImmutableList immutableListM410of;
        ?? A0t;
        String str2;
        String str3;
        C24750yX.A0G(c130906Du, 2);
        if (!A05.contains(c130906Du.A06) || (uri = c130906Du.A01) == null || (string = uri.toString()) == null || !AbstractC18130li.A0V(string, "fb-messenger://ai_lookup_entity", false)) {
            return false;
        }
        C272118f.A01(67919);
        String strValueOf = String.valueOf(uri);
        FbUserSession fbUserSession = this.A02;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36323766786282120L);
        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36323766786478731L);
        JSONObject jSONObject = null;
        C24750yX.A0G(strValueOf, 0);
        EnumC84823wx enumC84823wx = null;
        ?? r2 = 0;
        try {
        } catch (Exception e) {
            C18960nH.A0H("AiLookupDataSerializer", "Encountered Exception when converting a json string to AiLookupParams.", e);
        }
        if (AbstractC41098Jc7.A01(strValueOf) != null) {
            C9D5 c9d5 = new C9D5(C18N.A18(String.valueOf(AbstractC41098Jc7.A01(strValueOf))));
            C9D4 c9d4 = (C9D4) c9d5.A02(C9D4.class, "unified_response");
            C9DC c9dc = c9d4 != null ? new C9DC(c9d4.A00) : null;
            C9D3 c9d3 = (C9D3) c9d5.A02(C9D3.class, "search_metadata");
            if (c9d3 != null) {
                jSONObject = c9d3.A00;
                z = true;
            } else {
                z = false;
            }
            if (c9dc != null) {
                ImmutableList immutableListA07 = c9dc.A07("sections", C9DB.class);
                C9DB c9db2 = (C9DB) AbstractC12100Xa.A0V(immutableListA07);
                if (c9db2 != null && (c9dwA0D = new C9DY(c9db2.A00).A0D().A0D()) != null && (c153777GqA0D = c9dwA0D.A0D()) != null && c153777GqA0D.A0B("__typename").hashCode() == 863148057) {
                    C9D7 c9d72 = new C9D7(c153777GqA0D.A00);
                    C9D6 c9d6 = (C9D6) c9d72.A02(C9D6.class, "image");
                    C153127Ed c153127Ed = c9d6 != null ? new C153127Ed(c9d6.A00) : null;
                    if (immutableListA07.size() >= 2 && (c9db = (C9DB) immutableListA07.get(1)) != null && (c9dxA0D = new C9DY(c9db.A00).A0D()) != null && (c9dwA0D2 = c9dxA0D.A0D()) != null) {
                        C153777Gq c153777GqA0D2 = c9dwA0D2.A0D();
                        C153117Ec c153117EcA0E = c153777GqA0D2 != null ? c153777GqA0D2.A0E() : null;
                        C153777Gq c153777GqA0D3 = c9dwA0D2.A0D();
                        if (c153777GqA0D3 != null) {
                            c9d7 = c153777GqA0D3.A0B("__typename").hashCode() != 863148057 ? null : new C9D7(c153777GqA0D3.A00);
                            if (c9d7 == null) {
                            }
                            AbstractC272018e.A05(49252);
                            if (c153127Ed != null || (strA0A = c153127Ed.A0A("url")) == null || !C53A.A00(C0C4.A04(strA0A))) {
                                strA0A = null;
                            }
                            if (z) {
                                strOptString = null;
                                strOptString2 = null;
                                strOptString3 = null;
                                numValueOf = null;
                                immutableListM410of = null;
                            } else {
                                String strA00 = AbstractC93724aA.A00(100);
                                strOptString = jSONObject.isNull(strA00) ? null : jSONObject.optString(strA00);
                                String strA002 = AbstractC22351AkC.A00(52);
                                strOptString2 = jSONObject.isNull(strA002) ? null : jSONObject.optString(strA002);
                                strOptString3 = jSONObject.isNull("contextToken") ? null : jSONObject.optString("contextToken");
                                numValueOf = Integer.valueOf(jSONObject.optInt("contextTokenType"));
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C18M.A00(556));
                                if (jSONArrayOptJSONArray != null) {
                                    try {
                                        Constructor constructor = C9DA.class.getConstructor(JSONObject.class);
                                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                        int length = jSONArrayOptJSONArray.length();
                                        for (int i = 0; i < length; i++) {
                                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                            if (jSONObjectOptJSONObject != null) {
                                                try {
                                                    builderA0x.add(constructor.newInstance(jSONObjectOptJSONObject));
                                                } catch (InstantiationException | InvocationTargetException unused) {
                                                }
                                            }
                                        }
                                        immutableListM410of = builderA0x.build();
                                    } catch (IllegalAccessException | NoSuchMethodException unused2) {
                                        immutableListM410of = ImmutableList.m410of();
                                    }
                                    if (immutableListM410of == null) {
                                        immutableListM410of = C18N.A0c();
                                    }
                                } else {
                                    immutableListM410of = C18N.A0c();
                                }
                            }
                            String strA0B = c9dc.A0B("response_id");
                            if (immutableListM410of == null) {
                                A0t = AnonymousClass001.A0t();
                                Iterator it = immutableListM410of.iterator();
                                while (it.hasNext()) {
                                    JSONObject jSONObject2 = ((C9DA) it.next()).A00;
                                    String strOptString4 = jSONObject2.optString("title");
                                    C24750yX.A0C(strOptString4);
                                    String strOptString5 = jSONObject2.optString("url");
                                    C24750yX.A0C(strOptString5);
                                    A0t.add(new JZK(strOptString4, strOptString5, null, null));
                                }
                            } else {
                                A0t = C17700kr.A00;
                            }
                            String strA0B2 = c9d72.A0B("title");
                            String strValueOf2 = String.valueOf(c9d72.A0A("subtitle"));
                            String strValueOf3 = String.valueOf(c9d72.A0A(ECE.A00(84)));
                            String strValueOf4 = String.valueOf(strA0A);
                            String strValueOf5 = String.valueOf(c9d72.A00.optLong("media_id"));
                            String strA0B3 = c153117EcA0E == null ? c153117EcA0E.A0B("text") : String.valueOf(c9d7 != null ? c9d7.A0B("title") : null);
                            if (strOptString2 == null) {
                                str2 = null;
                                if (strOptString2 != null) {
                                    if (!AbstractC18130li.A0V(strOptString2, "google.com", false)) {
                                        str3 = "https://www.google.com/favicon.ico";
                                    } else if (AbstractC18130li.A0V(strOptString2, "bing.com", false)) {
                                        str3 = "https://www.bing.com/favicon.ico";
                                    }
                                    JAL jal2 = new JAL();
                                    jal2.A03 = strOptString;
                                    jal2.A01 = strOptString2;
                                    jal2.A00 = str2;
                                    jal2.A02 = str3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    AbstractC93764aE.A0k(2, strValueOf2, strValueOf3, strValueOf4);
                                    C24750yX.A0G(strA0B3, 6);
                                    C40351JAu c40351JAu = new C40351JAu();
                                    c40351JAu.A09 = strA0B2;
                                    c40351JAu.A08 = strValueOf2;
                                    c40351JAu.A03 = strValueOf3;
                                    c40351JAu.A05 = strValueOf4;
                                    c40351JAu.A06 = strValueOf5;
                                    c40351JAu.A02 = strA0B3;
                                    c40351JAu.A0A = A0t;
                                    c40351JAu.A00 = jal2;
                                    c40351JAu.A07 = strA0B;
                                    c40351JAu.A04 = strOptString3;
                                    c40351JAu.A01 = numValueOf;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String strA0B4 = c9d72.A0B("title");
                                    String strValueOf6 = String.valueOf(c9d72.A0A("subtitle"));
                                    Integer num2 = C0RG.A00;
                                    c40953JZi = new C40953JZi(enumC84823wx, r2 == true ? 1 : 0, c40351JAu, new JZW(num2, null, false, zA1X, true, zA1X2), num2, strA0B4, strValueOf6, 136);
                                }
                                str3 = null;
                                JAL jal22 = new JAL();
                                jal22.A03 = strOptString;
                                jal22.A01 = strOptString2;
                                jal22.A00 = str2;
                                jal22.A02 = str3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC93764aE.A0k(2, strValueOf2, strValueOf3, strValueOf4);
                                C24750yX.A0G(strA0B3, 6);
                                C40351JAu c40351JAu2 = new C40351JAu();
                                c40351JAu2.A09 = strA0B2;
                                c40351JAu2.A08 = strValueOf2;
                                c40351JAu2.A03 = strValueOf3;
                                c40351JAu2.A05 = strValueOf4;
                                c40351JAu2.A06 = strValueOf5;
                                c40351JAu2.A02 = strA0B3;
                                c40351JAu2.A0A = A0t;
                                c40351JAu2.A00 = jal22;
                                c40351JAu2.A07 = strA0B;
                                c40351JAu2.A04 = strOptString3;
                                c40351JAu2.A01 = numValueOf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String strA0B42 = c9d72.A0B("title");
                                String strValueOf62 = String.valueOf(c9d72.A0A("subtitle"));
                                Integer num22 = C0RG.A00;
                                c40953JZi = new C40953JZi(enumC84823wx, r2 == true ? 1 : 0, c40351JAu2, new JZW(num22, null, false, zA1X, true, zA1X2), num22, strA0B42, strValueOf62, 136);
                            } else {
                                if (AbstractC18130li.A0V(strOptString2, "google.com", false)) {
                                    str2 = "google.com";
                                } else {
                                    str2 = "bing.com";
                                    if (!AbstractC18130li.A0V(strOptString2, "bing.com", false)) {
                                    }
                                }
                                if (!AbstractC18130li.A0V(strOptString2, "google.com", false)) {
                                }
                                JAL jal222 = new JAL();
                                jal222.A03 = strOptString;
                                jal222.A01 = strOptString2;
                                jal222.A00 = str2;
                                jal222.A02 = str3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC93764aE.A0k(2, strValueOf2, strValueOf3, strValueOf4);
                                C24750yX.A0G(strA0B3, 6);
                                C40351JAu c40351JAu22 = new C40351JAu();
                                c40351JAu22.A09 = strA0B2;
                                c40351JAu22.A08 = strValueOf2;
                                c40351JAu22.A03 = strValueOf3;
                                c40351JAu22.A05 = strValueOf4;
                                c40351JAu22.A06 = strValueOf5;
                                c40351JAu22.A02 = strA0B3;
                                c40351JAu22.A0A = A0t;
                                c40351JAu22.A00 = jal222;
                                c40351JAu22.A07 = strA0B;
                                c40351JAu22.A04 = strOptString3;
                                c40351JAu22.A01 = numValueOf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String strA0B422 = c9d72.A0B("title");
                                String strValueOf622 = String.valueOf(c9d72.A0A("subtitle"));
                                Integer num222 = C0RG.A00;
                                c40953JZi = new C40953JZi(enumC84823wx, r2 == true ? 1 : 0, c40351JAu22, new JZW(num222, null, false, zA1X, true, zA1X2), num222, strA0B422, strValueOf622, 136);
                            }
                        } else {
                            c9d7 = null;
                        }
                        if (c153117EcA0E == null) {
                        }
                        AbstractC272018e.A05(49252);
                        if (c153127Ed != null) {
                            strA0A = null;
                            if (z) {
                            }
                            String strA0B5 = c9dc.A0B("response_id");
                            if (immutableListM410of == null) {
                            }
                            String strA0B22 = c9d72.A0B("title");
                            String strValueOf22 = String.valueOf(c9d72.A0A("subtitle"));
                            String strValueOf32 = String.valueOf(c9d72.A0A(ECE.A00(84)));
                            String strValueOf42 = String.valueOf(strA0A);
                            String strValueOf52 = String.valueOf(c9d72.A00.optLong("media_id"));
                            if (c153117EcA0E == null) {
                            }
                            if (strOptString2 == null) {
                            }
                        }
                    }
                    C18960nH.A0E("AiLookupDataSerializer", "No second compact entity or markdown text found for body text");
                }
            }
            C113225St c113225St = (C113225St) C272118f.A01(68529);
            ThreadKey threadKey = this.A03;
            String str4 = null;
            C113225St.A00(null, AbstractC53952Qjk.A03(c40953JZi.A07), EnumC26017CNr.XMA, EnumC40070Izk.A06, EnumC26019CNt.MESSAGE, CO1.A07, threadKey, c113225St, null);
            c0x0BjJ = this.A04.BjJ();
            if (c0x0BjJ != null) {
                Context context = this.A00;
                LifecycleCoroutineScope lifecycleCoroutineScope = this.A01;
                C40351JAu c40351JAu3 = c40953JZi.A02;
                Pio pioA03 = AbstractC53952Qjk.A03(c40953JZi.A07);
                AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                if (c40351JAu3 == null || (jal = c40351JAu3.A00) == null) {
                    str = null;
                    if (c40351JAu3 == null) {
                        num = null;
                    }
                    AbstractC40551JIs.A00(context, c0x0BjJ, lifecycleCoroutineScope, fbUserSession, threadKey, new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, num, str, null, null, str4, null, PiB.A0B.toString(), null, null, null, null, null, null, null, pioA03 != null ? pioA03.name() : null, AbstractC22351AkC.A00(116), null, null), c40953JZi);
                } else {
                    str = jal.A03;
                }
                str4 = c40351JAu3.A04;
                num = c40351JAu3.A01;
                AbstractC40551JIs.A00(context, c0x0BjJ, lifecycleCoroutineScope, fbUserSession, threadKey, new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, num, str, null, null, str4, null, PiB.A0B.toString(), null, null, null, null, null, null, null, pioA03 != null ? pioA03.name() : null, AbstractC22351AkC.A00(116), null, null), c40953JZi);
            }
            return true;
        }
        C18960nH.A0E("AiLookupDataSerializer", "No valid query params found for serialized model");
        Integer num3 = C0RG.A00;
        C24750yX.A0G(num3, 0);
        JZW jzw = new JZW(null, null, false, false, false, false);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0P;
        c40953JZi = new C40953JZi();
        c40953JZi.A06 = "";
        c40953JZi.A07 = "";
        c40953JZi.A05 = num3;
        c40953JZi.A04 = enumC40032Iyw;
        c40953JZi.A02 = null;
        c40953JZi.A03 = jzw;
        c40953JZi.A01 = null;
        c40953JZi.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C113225St c113225St2 = (C113225St) C272118f.A01(68529);
        ThreadKey threadKey2 = this.A03;
        String str42 = null;
        C113225St.A00(null, AbstractC53952Qjk.A03(c40953JZi.A07), EnumC26017CNr.XMA, EnumC40070Izk.A06, EnumC26019CNt.MESSAGE, CO1.A07, threadKey2, c113225St2, null);
        c0x0BjJ = this.A04.BjJ();
        if (c0x0BjJ != null) {
        }
        return true;
    }
}
