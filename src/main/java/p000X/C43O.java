package p000X;

import android.net.Uri;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaBatchFederatedAnalyticsWorker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Objects;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpPost;

/* renamed from: X.43O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C43O {
    public C4ZC A00;
    public C92214Su A01;
    public C92114Sj A02;
    public final List A03;
    public final List A04;
    public final Map A05;
    public final Map A06;
    public final /* synthetic */ C43N A07;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C43O(C43N c43n) {
        this();
        this.A07 = c43n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0490 A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04bd A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04f2 A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0511 A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0521 A[Catch: Exception -> 0x0575, all -> 0x05c3, LOOP:15: B:186:0x051b->B:188:0x0521, LOOP_END, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x052b A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0537 A[Catch: Exception -> 0x0575, all -> 0x05c3, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0563 A[Catch: Exception -> 0x0575, all -> 0x05c3, TRY_LEAVE, TryCatch #1 {Exception -> 0x0575, blocks: (B:150:0x047d, B:152:0x0490, B:153:0x0495, B:155:0x049b, B:158:0x04a5, B:162:0x04af, B:163:0x04b3, B:164:0x04b7, B:166:0x04bd, B:170:0x04d1, B:171:0x04d9, B:173:0x04dc, B:174:0x04ea, B:176:0x04f2, B:178:0x0500, B:182:0x050b, B:184:0x0511, B:185:0x0517, B:186:0x051b, B:188:0x0521, B:189:0x0525, B:191:0x052b, B:192:0x052d, B:193:0x0531, B:195:0x0537, B:197:0x0543, B:198:0x0545, B:199:0x0563, B:172:0x04da), top: B:224:0x047d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x032b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0545 A[EDGE_INSN: B:262:0x0545->B:198:0x0545 BREAK  A[LOOP:16: B:193:0x0531->B:264:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0234 A[LOOP:4: B:78:0x022e->B:80:0x0234, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02eb  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.43f] */
    /* JADX WARN: Type inference failed for: r7v1, types: [org.apache.http.HttpEntity] */
    /* JADX WARN: Type inference failed for: r7v5, types: [X.40x] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(CallerContext callerContext, C863740i c863740i, String str) {
        C0M4 c0m4;
        Object objA05;
        final List<C43S> list;
        final ArrayList arrayList;
        Iterator it;
        C92214Su c92214Su;
        Iterator it2;
        ?? c870643f;
        String str2;
        HttpPost httpPost;
        ViewerContext viewerContext;
        String strA06;
        String strAZL;
        ImmutableList immutableList;
        C4YK c4yk;
        ResponseHandler responseHandler;
        RequestPriority requestPriorityA00;
        Iterator it3;
        Integer num;
        Iterator it4;
        long jMin;
        Iterator it5;
        Iterator it6;
        int iIntValue;
        C864740u c864740uBAG;
        Object obj;
        C863740i c863740i2 = c863740i;
        final CallerContext callerContextA03 = CallerContext.A03(callerContext, str);
        C43N c43n = this.A07;
        ImmutableSet immutableSet = C43N.A0E;
        this.A00 = ((C43T) c43n.A02.get()).A00;
        if (c863740i == null) {
            c863740i2 = new C863740i();
        }
        if (C43N.A0E.contains(str) && C18P.A1Q(147537)) {
            ((C5JM) c43n.A04.get()).A00(c863740i2);
        }
        int iIntValue2 = c863740i2.A06.intValue();
        try {
            try {
                if (iIntValue2 == 1) {
                    c0m4 = c43n.A0A;
                } else {
                    if (iIntValue2 != 2 || C18P.A1Q(98452)) {
                        objA05 = AbstractC272018e.A05(98451);
                        InterfaceC76523fT interfaceC76523fT = (InterfaceC76523fT) objA05;
                        list = this.A03;
                        arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (C43S c43s : list) {
                            InterfaceC93664a3 interfaceC93664a3 = c43s.A01;
                            if (!(interfaceC93664a3 instanceof InterfaceC864040m) || (c864740uBAG = ((InterfaceC864040m) interfaceC93664a3).B5G(c43s.A02)) == null) {
                                c864740uBAG = interfaceC93664a3.BAG(c43s.A02);
                            }
                            C06T c06tA02 = ((AnonymousClass067) c43n.A09.get()).A02();
                            c06tA02.A0A(C06U.A00());
                            String str3 = c864740uBAG.A0L;
                            C06T.A00(c06tA02, str3, "method");
                            C06T c06tA00 = ((C864940w) c43n.A00.get()).A00(c864740uBAG);
                            if (((Boolean) AbstractC272018e.A05(65735)).booleanValue()) {
                                C06T.A00(c06tA00, ConstantsKt.CAMERA_ID_BACK, "artillery_sample");
                            }
                            C06T.A00(c06tA00, c864740uBAG.A0H, "fb_api_req_friendly_name");
                            String strA0k = c864740uBAG.A0M;
                            if ("GET".equals(str3)) {
                                strA0k = AbstractC10760Rg.A0k(strA0k, "?", C870643f.A00(c06tA00));
                                c06tA00.A02();
                            } else if ("POST".equals(str3)) {
                                c06tA02.A0I(c06tA00, "body");
                                c06tA00.A0A(C0JL.A00());
                                C0JM c0jm = c06tA00.A03;
                                if (c0jm == null) {
                                    c0jm = new C0JM();
                                    c0jm.A02 = new Object[1];
                                    c0jm.A01 = new int[1];
                                    c0jm.A00 = 0;
                                    c06tA00.A03 = c0jm;
                                }
                                int i = 0;
                                while (true) {
                                    if (i >= c0jm.A00) {
                                        break;
                                    }
                                    if (!c0jm.A02[i].equals(C06U.class)) {
                                        i++;
                                    } else if (i >= 0) {
                                        c0jm.A01[i] = 1;
                                    }
                                }
                                int i2 = c0jm.A00;
                                int i3 = i2 + 1;
                                Object[] objArr = c0jm.A02;
                                int length = objArr.length;
                                if (length < i3) {
                                    while (length < i3) {
                                        length *= 2;
                                    }
                                    Object[] objArr2 = new Object[length];
                                    System.arraycopy(objArr, 0, objArr2, 0, i2);
                                    c0jm.A02 = objArr2;
                                    int[] iArr = new int[length];
                                    System.arraycopy(c0jm.A01, 0, iArr, 0, c0jm.A00);
                                    c0jm.A01 = iArr;
                                }
                                Object[] objArr3 = c0jm.A02;
                                int i4 = c0jm.A00;
                                objArr3[i4] = C06U.class;
                                c0jm.A01[i4] = 1;
                                c0jm.A00 = i4 + 1;
                            } else {
                                if (!"DELETE".equals(str3)) {
                                    throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z(C18M.A00(877), str3));
                                }
                                strA0k = AbstractC10760Rg.A0k(strA0k, "?", C870643f.A00(c06tA00));
                                c06tA00.A02();
                            }
                            String str4 = c43s.A04;
                            if (str4 != null) {
                                C06T.A00(c06tA02, str4, "name");
                            }
                            String str5 = c43s.A03;
                            if (str5 != null) {
                                C06T.A00(c06tA02, str5, "depends_on");
                            }
                            ImmutableList immutableListM410of = ImmutableList.m410of();
                            if (c864740uBAG.A00() != null) {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C06T c06tA0D = c06tA02.A0D("attached_files");
                                for (C864240o c864240o : c864740uBAG.A00()) {
                                    c06tA0D.A0D(c864240o.A02);
                                    builder.add((Object) c864240o);
                                }
                                immutableListM410of = builder.build();
                            }
                            C06T.A00(c06tA02, false, "omit_response_on_success");
                            C06T.A00(c06tA02, strA0k, "relative_url");
                            C870543e c870543e = new C870543e(c06tA02, c864740uBAG, c43s, immutableListM410of);
                            arrayList.add(c870543e);
                            C30261Mx c30261Mx = c870543e.A01.A08;
                            C1GT.A00(c30261Mx.A00, null, C41D.A00());
                            if (c30261Mx.A01 == null) {
                                obj = c30261Mx.A00.get();
                                if (obj == null) {
                                    obj = RequestPriority.INTERACTIVE;
                                }
                            } else {
                                obj = c30261Mx.A01;
                            }
                            arrayList2.add(obj);
                        }
                        C06T c06tA022 = ((AnonymousClass067) c43n.A09.get()).A02();
                        C066006y c066006yA0C = c06tA022.A0C(MessengerPapayaBatchFederatedAnalyticsWorker.BATCH_ENGINE_QPL_ANNOTATION);
                        c066006yA0C.A0A(C06U.A00());
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            c066006yA0C.A0E(((C870543e) it.next()).A00);
                        }
                        C06T.A00(c06tA022, callerContextA03.A0G(), "fb_api_caller_class");
                        C06T.A00(c06tA022, str, "fb_api_req_friendly_name");
                        c92214Su = this.A01;
                        if (c92214Su != null) {
                            C06T c06tA0D2 = c06tA022.A0D("device_api");
                            c06tA0D2.A0A(C06U.A00());
                            C06T.A00(c06tA0D2, c92214Su.A03, "method");
                            C06T c06tA0D3 = c06tA0D2.A0D("device_context");
                            C4GG it7 = c92214Su.A01.entrySet().iterator();
                            while (it7.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(it7);
                                C06T.A00(c06tA0D3, entryA13.getValue(), AnonymousClass001.A0j(entryA13));
                            }
                            C06T c06tA0D4 = c06tA0D2.A0D(AbstractC93724aA.A00(124));
                            C4GG it8 = c92214Su.A00.entrySet().iterator();
                            while (it8.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(it8);
                                C06T.A00(c06tA0D4, entryA132.getValue(), AnonymousClass001.A0j(entryA132));
                            }
                            C06T c06tA0D5 = c06tA0D2.A0D("method_context");
                            C4GG it9 = c92214Su.A02.entrySet().iterator();
                            while (it9.hasNext()) {
                                Map.Entry entryA133 = AnonymousClass001.A13(it9);
                                C06T.A00(c06tA0D5, entryA133.getValue(), AnonymousClass001.A0j(entryA133));
                            }
                        }
                        this.A00.CjE(c06tA022);
                        it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                c870643f = new C870643f(c06tA022);
                                break;
                            }
                            if (!((C870543e) it2.next()).A03.isEmpty()) {
                                c870643f = new C865040x();
                                c870643f.A00(c06tA022);
                                Iterator it10 = arrayList.iterator();
                                while (it10.hasNext()) {
                                    C4GG it11 = ((C870543e) it10.next()).A03.iterator();
                                    while (it11.hasNext()) {
                                        C864240o c864240o2 = (C864240o) it11.next();
                                        c870643f.A02(c864240o2.A01, c864240o2.A02);
                                    }
                                }
                            }
                        }
                        HttpEntity httpEntityA01 = C41B.A01(c870643f);
                        Uri.Builder builderAqX = interfaceC76523fT.AqX();
                        if (((Boolean) AbstractC272018e.A05(65735)).booleanValue()) {
                            builderAqX.appendQueryParameter("artillery_sample", ConstantsKt.CAMERA_ID_BACK);
                        }
                        builderAqX.appendQueryParameter("include_headers", "false");
                        builderAqX.appendQueryParameter("decode_body_json", "false");
                        builderAqX.appendQueryParameter("streamable_json_response", "true");
                        C864940w c864940w = (C864940w) c43n.A00.get();
                        builderAqX.appendQueryParameter("locale", c864940w.A00.A01());
                        str2 = (String) c864940w.A01.get();
                        if (str2 != null) {
                            builderAqX.appendQueryParameter("client_country_code", str2);
                        }
                        httpPost = new HttpPost(builderAqX.build().toString());
                        viewerContext = (ViewerContext) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 66264);
                        if (viewerContext != null || (strA06 = viewerContext.mAuthToken) == null || strA06.isEmpty()) {
                            if (str.equalsIgnoreCase("authLogin") && !str.equalsIgnoreCase("handleGetSessionlessQEs") && !str.equalsIgnoreCase(C18M.A00(1483)) && !str.equalsIgnoreCase("secured_action_validate_batch")) {
                                throw new C46688MLs(String.format("auth token while building %s is null, user logged out?", str));
                            }
                            C0M4 c0m42 = c43n.A0D;
                            strA06 = AbstractC29281Ij.A06("|", ((C0L4) c0m42.get()).AZO(), ((C0L4) c0m42.get()).AZU());
                        }
                        httpPost.addHeader("Authorization", AbstractC10760Rg.A0Z("OAuth ", strA06));
                        httpPost.setEntity(httpEntityA01);
                        strAZL = interfaceC76523fT.AZL();
                        if (strAZL != null) {
                            httpPost.addHeader("User-Agent", strAZL);
                        }
                        immutableList = c863740i2.A05;
                        if (immutableList != null) {
                            C4GG it12 = immutableList.iterator();
                            while (it12.hasNext()) {
                                httpPost.addHeader((Header) it12.next());
                            }
                        }
                        if (c863740i2.A00 != FbTraceNode.A03) {
                            httpPost.addHeader(C18M.A00(887), "true");
                            httpPost.addHeader(C18M.A00(886), c863740i2.A00.A00());
                        }
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314369394614664L)) {
                            httpPost.addHeader("Date", ((C78543ks) c43n.A0C.get()).A0U(C0RG.A0T, C18P.A0D(c43n.A05)));
                        }
                        final C863740i c863740i3 = c863740i2;
                        responseHandler = new ResponseHandler(callerContextA03, c863740i3, this, list, arrayList) { // from class: X.43h
                            public final CallerContext A00;
                            public final C863740i A01;
                            public final List A02;
                            public final List A03;
                            public final /* synthetic */ C43O A04;

                            {
                                this.A04 = this;
                                this.A01 = c863740i3;
                                this.A02 = list;
                                this.A03 = arrayList;
                                this.A00 = callerContextA03;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:105:0x0211 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:3:0x0037, B:5:0x003d, B:7:0x0043, B:9:0x0047, B:19:0x0059, B:22:0x0069, B:24:0x0071, B:26:0x0075, B:28:0x00ae, B:29:0x00b6, B:33:0x00c2, B:35:0x00d8, B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:79:0x0211, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc, B:67:0x01e7, B:69:0x01ed, B:71:0x01f5, B:73:0x01fb, B:75:0x0203, B:76:0x0208, B:78:0x020c, B:13:0x004e, B:17:0x0055, B:30:0x00b8, B:84:0x0225, B:83:0x021e, B:21:0x005f), top: B:94:0x0037, inners: #3, #5 }] */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x00d8 A[Catch: all -> 0x0226, TRY_LEAVE, TryCatch #1 {all -> 0x0226, blocks: (B:3:0x0037, B:5:0x003d, B:7:0x0043, B:9:0x0047, B:19:0x0059, B:22:0x0069, B:24:0x0071, B:26:0x0075, B:28:0x00ae, B:29:0x00b6, B:33:0x00c2, B:35:0x00d8, B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:79:0x0211, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc, B:67:0x01e7, B:69:0x01ed, B:71:0x01f5, B:73:0x01fb, B:75:0x0203, B:76:0x0208, B:78:0x020c, B:13:0x004e, B:17:0x0055, B:30:0x00b8, B:84:0x0225, B:83:0x021e, B:21:0x005f), top: B:94:0x0037, inners: #3, #5 }] */
                            /* JADX WARN: Removed duplicated region for block: B:38:0x00f9 A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                            /* JADX WARN: Removed duplicated region for block: B:61:0x01af A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                            /* JADX WARN: Removed duplicated region for block: B:63:0x01bc A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                            @Override // org.apache.http.client.ResponseHandler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws C113845Vs, C79183m8 {
                                List list2;
                                C870543e c870543e2;
                                C863740i c863740i4;
                                CallerContext callerContext2;
                                C43S c43s2;
                                InterfaceC93664a3 interfaceC93664a32;
                                C864740u c864740u;
                                C871843s c871843sBQo;
                                Throwable c4q6;
                                int i5;
                                Object objA0T;
                                C867842a c867842a;
                                Object objBAm;
                                String str6;
                                try {
                                    HttpEntity entity = httpResponse.getEntity();
                                    C43O c43o = this.A04;
                                    C43N c43n2 = c43o.A07;
                                    ImmutableSet immutableSet2 = C43N.A0E;
                                    C0M4 c0m43 = c43n2.A01;
                                    ((C30631Ou) c0m43.get()).A09(httpResponse);
                                    AbstractC78133k5 abstractC78133k5A0I = ((C38441lR) c43n2.A07.get()).A0I(entity.getContent());
                                    C871543p c871543p = new C871543p();
                                    ((AbstractC91864Qo) c871543p).A00 = abstractC78133k5A0I;
                                    ((C4NF) c871543p).A00 = 0;
                                    C79183m8 c79183m8 = null;
                                    int i6 = 0;
                                    loop0: while (true) {
                                        try {
                                            try {
                                                for (EnumC39391nP enumC39391nPA22 = c871543p.A22(); enumC39391nPA22 != null; enumC39391nPA22 = c871543p.A22()) {
                                                    int i7 = ((C4NF) c871543p).A00;
                                                    if (i7 == 2) {
                                                        if (enumC39391nPA22 != EnumC39391nP.A05 && enumC39391nPA22 != EnumC39391nP.A06) {
                                                        }
                                                        list2 = this.A02;
                                                        if (i6 == list2.size() || c43o.A01 == null) {
                                                            C43S c43s3 = (C43S) list2.get(i6);
                                                            c870543e2 = (C870543e) this.A03.get(i6);
                                                            if (c871543p.A19() != EnumC39391nP.A09) {
                                                                c871543p.A22();
                                                            }
                                                            try {
                                                                c863740i4 = this.A01;
                                                                callerContext2 = this.A00;
                                                                c43s2 = c870543e2.A02;
                                                                interfaceC93664a32 = c43s2.A01;
                                                                c864740u = c870543e2.A01;
                                                                c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                            } catch (C79183m8 e) {
                                                                TriState triState = c870543e2.A02.A00;
                                                                if (c79183m8 == null && (triState.equals(TriState.YES) || (this.A01.A08 && triState.equals(TriState.UNSET)))) {
                                                                    e.batchOperationName = c43s3.A04;
                                                                    c79183m8 = e;
                                                                }
                                                                String str7 = c43s3.A04;
                                                                if (str7 != null) {
                                                                    c43o.A05.put(str7, e);
                                                                }
                                                            }
                                                            if (c871843sBQo != C871843s.A02) {
                                                                AbstractC78133k5 abstractC78133k5 = c871843sBQo.A01;
                                                                C0M4 c0m44 = c43n2.A08;
                                                                abstractC78133k5.A1t((AbstractC91914Qt) c0m44.get());
                                                                Integer num2 = c864740u.A0D;
                                                                if (num2 == C0RG.A0C) {
                                                                    c867842a = new C867842a(c864740u, (C30631Ou) c0m43.get(), abstractC78133k5, ImmutableList.m410of(), c871843sBQo.A00);
                                                                } else if (num2 != C0RG.A0N) {
                                                                    if (num2 == C0RG.A01) {
                                                                        i5 = c871843sBQo.A00;
                                                                        objA0T = abstractC78133k5.A1G(AbstractC38141kx.class);
                                                                    } else if (num2 == C0RG.A00) {
                                                                        i5 = c871843sBQo.A00;
                                                                        objA0T = ((C47P) c0m44.get()).A0T(abstractC78133k5.A1G(AbstractC38141kx.class));
                                                                    } else {
                                                                        c4q6 = AnonymousClass001.A0L("Unknown api response type");
                                                                    }
                                                                    c867842a = new C867842a(c864740u, (C30631Ou) c0m43.get(), objA0T, ImmutableList.m410of(), i5, 0L, 0L);
                                                                } else {
                                                                    c4q6 = AnonymousClass001.A0q("Not supportable");
                                                                }
                                                                if (interfaceC93664a32 instanceof InterfaceC864040m) {
                                                                    try {
                                                                        objBAm = interfaceC93664a32.BAm(c867842a, c43s2.A02);
                                                                    } catch (C3mB e2) {
                                                                        C18960nH.A0S("MethodBatcherImpl", e2, C18M.A00(768));
                                                                        Object obj2 = c43s2.A02;
                                                                        objBAm = ((C1UK) c43n2.A0B.get()).A03(callerContext2, interfaceC93664a32, c863740i4, interfaceC93664a32.BAG(obj2), null, obj2).A00;
                                                                        str6 = c43s3.A04;
                                                                        c43o.A04.add(objBAm);
                                                                        if (str6 != null) {
                                                                        }
                                                                        i6++;
                                                                    } catch (C79213mC unused) {
                                                                        Object obj22 = c43s2.A02;
                                                                        objBAm = ((C1UK) c43n2.A0B.get()).A03(callerContext2, interfaceC93664a32, c863740i4, interfaceC93664a32.BAG(obj22), null, obj22).A00;
                                                                        str6 = c43s3.A04;
                                                                        c43o.A04.add(objBAm);
                                                                        if (str6 != null) {
                                                                        }
                                                                        i6++;
                                                                    }
                                                                } else {
                                                                    objBAm = interfaceC93664a32.BAm(c867842a, c43s2.A02);
                                                                }
                                                                str6 = c43s3.A04;
                                                                c43o.A04.add(objBAm);
                                                                if (str6 != null) {
                                                                    c43o.A06.put(str6, objBAm);
                                                                }
                                                                i6++;
                                                            } else {
                                                                c4q6 = new C4Q6(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, "Batch method not executed", c43s2.A04, null, null, null, null, null, -1, 0, true));
                                                            }
                                                            throw c4q6;
                                                        } else {
                                                            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c871543p.A1G(AbstractC38141kx.class);
                                                            C92114Sj c92114Sj = new C92114Sj();
                                                            c92114Sj.A01 = abstractC38141kx.A0G("api_success_response");
                                                            c92114Sj.A00 = abstractC38141kx.A0G("api_error_response");
                                                            AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("internal_result");
                                                            if (Objects.equal(abstractC38141kxA0G.A0G(C18M.A00(388)).A0K(), "success")) {
                                                                c92114Sj.A02 = abstractC38141kxA0G.A0G("response");
                                                            }
                                                            c43o.A02 = c92114Sj;
                                                        }
                                                    } else if (i7 == 1) {
                                                        if (enumC39391nPA22 == EnumC39391nP.A09) {
                                                            list2 = this.A02;
                                                            if (i6 == list2.size()) {
                                                            }
                                                            C43S c43s32 = (C43S) list2.get(i6);
                                                            c870543e2 = (C870543e) this.A03.get(i6);
                                                            if (c871543p.A19() != EnumC39391nP.A09) {
                                                            }
                                                            c863740i4 = this.A01;
                                                            callerContext2 = this.A00;
                                                            c43s2 = c870543e2.A02;
                                                            interfaceC93664a32 = c43s2.A01;
                                                            c864740u = c870543e2.A01;
                                                            c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                            if (c871843sBQo != C871843s.A02) {
                                                            }
                                                            throw c4q6;
                                                        }
                                                    } else {
                                                        if (i7 == 0 && enumC39391nPA22 == EnumC39391nP.A09) {
                                                            list2 = this.A02;
                                                            if (i6 == list2.size()) {
                                                            }
                                                            C43S c43s322 = (C43S) list2.get(i6);
                                                            c870543e2 = (C870543e) this.A03.get(i6);
                                                            if (c871543p.A19() != EnumC39391nP.A09) {
                                                            }
                                                            c863740i4 = this.A01;
                                                            callerContext2 = this.A00;
                                                            c43s2 = c870543e2.A02;
                                                            interfaceC93664a32 = c43s2.A01;
                                                            c864740u = c870543e2.A01;
                                                            c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                            if (c871843sBQo != C871843s.A02) {
                                                            }
                                                            throw c4q6;
                                                        }
                                                    }
                                                }
                                                break loop0;
                                            } catch (IOException e3) {
                                                C18960nH.A0H(AnonymousClass001.A0X(c871543p), "Error finding next batch.", e3);
                                            }
                                        } catch (Throwable th) {
                                            ((AbstractC91864Qo) c871543p).A00.close();
                                            throw th;
                                        }
                                    }
                                    if (i6 != this.A02.size()) {
                                        throw new Exception("Received wrong number of batches in response");
                                    }
                                    if (c79183m8 != null) {
                                        throw c79183m8;
                                    }
                                    ((AbstractC91864Qo) c871543p).A00.close();
                                    return null;
                                } catch (Exception e4) {
                                    Throwables.throwIfInstanceOf(e4, IOException.class);
                                    C113845Vs c113845Vs = new C113845Vs();
                                    c113845Vs.initCause(e4);
                                    throw c113845Vs;
                                }
                            }
                        };
                        requestPriorityA00 = c863740i2.A01;
                        if (requestPriorityA00 == null) {
                            Iterator it13 = arrayList2.iterator();
                            requestPriorityA00 = null;
                            while (it13.hasNext()) {
                                RequestPriority requestPriority = (RequestPriority) it13.next();
                                if (requestPriority != null && (requestPriorityA00 == null || requestPriorityA00.requestPriority < requestPriority.requestPriority)) {
                                    requestPriorityA00 = requestPriority;
                                }
                            }
                            if (requestPriorityA00 == null) {
                                requestPriorityA00 = C41D.A00();
                            }
                        }
                        it3 = arrayList.iterator();
                        do {
                            if (it3.hasNext()) {
                                num = C0RG.A01;
                            } else {
                                num = ((C870543e) it3.next()).A01.A0F;
                                iIntValue = num.intValue();
                                if (iIntValue != 0) {
                                }
                            }
                            it4 = arrayList.iterator();
                            jMin = Long.MAX_VALUE;
                            while (it4.hasNext()) {
                                long j = ((C870543e) it4.next()).A01.A06;
                                if (j > 0) {
                                    jMin = Math.min(jMin, j);
                                }
                            }
                            if (jMin == Long.MAX_VALUE) {
                                jMin = 0;
                            }
                            if (arrayList.size() > 0) {
                                arrayList.get(0);
                            }
                            it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                it5.next();
                            }
                            EnumC61472qa enumC61472qa = !arrayList.isEmpty() ? EnumC61472qa.A0E : ((C870543e) arrayList.get(0)).A01.A0A;
                            it6 = arrayList.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (enumC61472qa != ((C870543e) it6.next()).A01.A0A) {
                                        enumC61472qa = EnumC61472qa.A0D;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            ((C60192oE) c43n.A06.get()).A01(C41B.A00(callerContextA03, requestPriorityA00, c863740i2, enumC61472qa, num, str, responseHandler, httpPost, jMin));
                            return;
                        } while (iIntValue == 1);
                        throw C18O.A0W("Unknown idempotency=", "CONSERVATIVE");
                    }
                    c0m4 = c43n.A03;
                }
                final C863740i c863740i32 = c863740i2;
                responseHandler = new ResponseHandler(callerContextA03, c863740i32, this, list, arrayList) { // from class: X.43h
                    public final CallerContext A00;
                    public final C863740i A01;
                    public final List A02;
                    public final List A03;
                    public final /* synthetic */ C43O A04;

                    {
                        this.A04 = this;
                        this.A01 = c863740i32;
                        this.A02 = list;
                        this.A03 = arrayList;
                        this.A00 = callerContextA03;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:105:0x0211 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[Catch: all -> 0x0226, TryCatch #1 {all -> 0x0226, blocks: (B:3:0x0037, B:5:0x003d, B:7:0x0043, B:9:0x0047, B:19:0x0059, B:22:0x0069, B:24:0x0071, B:26:0x0075, B:28:0x00ae, B:29:0x00b6, B:33:0x00c2, B:35:0x00d8, B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:79:0x0211, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc, B:67:0x01e7, B:69:0x01ed, B:71:0x01f5, B:73:0x01fb, B:75:0x0203, B:76:0x0208, B:78:0x020c, B:13:0x004e, B:17:0x0055, B:30:0x00b8, B:84:0x0225, B:83:0x021e, B:21:0x005f), top: B:94:0x0037, inners: #3, #5 }] */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8 A[Catch: all -> 0x0226, TRY_LEAVE, TryCatch #1 {all -> 0x0226, blocks: (B:3:0x0037, B:5:0x003d, B:7:0x0043, B:9:0x0047, B:19:0x0059, B:22:0x0069, B:24:0x0071, B:26:0x0075, B:28:0x00ae, B:29:0x00b6, B:33:0x00c2, B:35:0x00d8, B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:79:0x0211, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc, B:67:0x01e7, B:69:0x01ed, B:71:0x01f5, B:73:0x01fb, B:75:0x0203, B:76:0x0208, B:78:0x020c, B:13:0x004e, B:17:0x0055, B:30:0x00b8, B:84:0x0225, B:83:0x021e, B:21:0x005f), top: B:94:0x0037, inners: #3, #5 }] */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9 A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:61:0x01af A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x01bc A[Catch: 3m8 -> 0x01e6, all -> 0x0226, TryCatch #3 {3m8 -> 0x01e6, blocks: (B:36:0x00db, B:38:0x00f9, B:40:0x010e, B:41:0x0127, B:54:0x016f, B:59:0x01a6, B:61:0x01af, B:56:0x0177, B:57:0x0182, B:58:0x01a0, B:44:0x012c, B:46:0x0130, B:48:0x0134, B:49:0x013c, B:50:0x0156, B:52:0x015a, B:64:0x01df, B:65:0x01e5, B:62:0x01b5, B:63:0x01bc), top: B:95:0x00db, outer: #1 }] */
                    @Override // org.apache.http.client.ResponseHandler
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws C113845Vs, C79183m8 {
                        List list2;
                        C870543e c870543e2;
                        C863740i c863740i4;
                        CallerContext callerContext2;
                        C43S c43s2;
                        InterfaceC93664a3 interfaceC93664a32;
                        C864740u c864740u;
                        C871843s c871843sBQo;
                        Throwable c4q6;
                        int i5;
                        Object objA0T;
                        C867842a c867842a;
                        Object objBAm;
                        String str6;
                        try {
                            HttpEntity entity = httpResponse.getEntity();
                            C43O c43o = this.A04;
                            C43N c43n2 = c43o.A07;
                            ImmutableSet immutableSet2 = C43N.A0E;
                            C0M4 c0m43 = c43n2.A01;
                            ((C30631Ou) c0m43.get()).A09(httpResponse);
                            AbstractC78133k5 abstractC78133k5A0I = ((C38441lR) c43n2.A07.get()).A0I(entity.getContent());
                            C871543p c871543p = new C871543p();
                            ((AbstractC91864Qo) c871543p).A00 = abstractC78133k5A0I;
                            ((C4NF) c871543p).A00 = 0;
                            C79183m8 c79183m8 = null;
                            int i6 = 0;
                            loop0: while (true) {
                                try {
                                    try {
                                        for (EnumC39391nP enumC39391nPA22 = c871543p.A22(); enumC39391nPA22 != null; enumC39391nPA22 = c871543p.A22()) {
                                            int i7 = ((C4NF) c871543p).A00;
                                            if (i7 == 2) {
                                                if (enumC39391nPA22 != EnumC39391nP.A05 && enumC39391nPA22 != EnumC39391nP.A06) {
                                                }
                                                list2 = this.A02;
                                                if (i6 == list2.size() || c43o.A01 == null) {
                                                    C43S c43s322 = (C43S) list2.get(i6);
                                                    c870543e2 = (C870543e) this.A03.get(i6);
                                                    if (c871543p.A19() != EnumC39391nP.A09) {
                                                        c871543p.A22();
                                                    }
                                                    try {
                                                        c863740i4 = this.A01;
                                                        callerContext2 = this.A00;
                                                        c43s2 = c870543e2.A02;
                                                        interfaceC93664a32 = c43s2.A01;
                                                        c864740u = c870543e2.A01;
                                                        c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                    } catch (C79183m8 e) {
                                                        TriState triState = c870543e2.A02.A00;
                                                        if (c79183m8 == null && (triState.equals(TriState.YES) || (this.A01.A08 && triState.equals(TriState.UNSET)))) {
                                                            e.batchOperationName = c43s322.A04;
                                                            c79183m8 = e;
                                                        }
                                                        String str7 = c43s322.A04;
                                                        if (str7 != null) {
                                                            c43o.A05.put(str7, e);
                                                        }
                                                    }
                                                    if (c871843sBQo != C871843s.A02) {
                                                        AbstractC78133k5 abstractC78133k5 = c871843sBQo.A01;
                                                        C0M4 c0m44 = c43n2.A08;
                                                        abstractC78133k5.A1t((AbstractC91914Qt) c0m44.get());
                                                        Integer num2 = c864740u.A0D;
                                                        if (num2 == C0RG.A0C) {
                                                            c867842a = new C867842a(c864740u, (C30631Ou) c0m43.get(), abstractC78133k5, ImmutableList.m410of(), c871843sBQo.A00);
                                                        } else if (num2 != C0RG.A0N) {
                                                            if (num2 == C0RG.A01) {
                                                                i5 = c871843sBQo.A00;
                                                                objA0T = abstractC78133k5.A1G(AbstractC38141kx.class);
                                                            } else if (num2 == C0RG.A00) {
                                                                i5 = c871843sBQo.A00;
                                                                objA0T = ((C47P) c0m44.get()).A0T(abstractC78133k5.A1G(AbstractC38141kx.class));
                                                            } else {
                                                                c4q6 = AnonymousClass001.A0L("Unknown api response type");
                                                            }
                                                            c867842a = new C867842a(c864740u, (C30631Ou) c0m43.get(), objA0T, ImmutableList.m410of(), i5, 0L, 0L);
                                                        } else {
                                                            c4q6 = AnonymousClass001.A0q("Not supportable");
                                                        }
                                                        if (interfaceC93664a32 instanceof InterfaceC864040m) {
                                                            try {
                                                                objBAm = interfaceC93664a32.BAm(c867842a, c43s2.A02);
                                                            } catch (C3mB e2) {
                                                                C18960nH.A0S("MethodBatcherImpl", e2, C18M.A00(768));
                                                                Object obj22 = c43s2.A02;
                                                                objBAm = ((C1UK) c43n2.A0B.get()).A03(callerContext2, interfaceC93664a32, c863740i4, interfaceC93664a32.BAG(obj22), null, obj22).A00;
                                                                str6 = c43s322.A04;
                                                                c43o.A04.add(objBAm);
                                                                if (str6 != null) {
                                                                }
                                                                i6++;
                                                            } catch (C79213mC unused) {
                                                                Object obj222 = c43s2.A02;
                                                                objBAm = ((C1UK) c43n2.A0B.get()).A03(callerContext2, interfaceC93664a32, c863740i4, interfaceC93664a32.BAG(obj222), null, obj222).A00;
                                                                str6 = c43s322.A04;
                                                                c43o.A04.add(objBAm);
                                                                if (str6 != null) {
                                                                }
                                                                i6++;
                                                            }
                                                        } else {
                                                            objBAm = interfaceC93664a32.BAm(c867842a, c43s2.A02);
                                                        }
                                                        str6 = c43s322.A04;
                                                        c43o.A04.add(objBAm);
                                                        if (str6 != null) {
                                                            c43o.A06.put(str6, objBAm);
                                                        }
                                                        i6++;
                                                    } else {
                                                        c4q6 = new C4Q6(new ApiErrorResult(EnumC125885wC.API_EC_DOMAIN, "Batch method not executed", c43s2.A04, null, null, null, null, null, -1, 0, true));
                                                    }
                                                    throw c4q6;
                                                } else {
                                                    AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c871543p.A1G(AbstractC38141kx.class);
                                                    C92114Sj c92114Sj = new C92114Sj();
                                                    c92114Sj.A01 = abstractC38141kx.A0G("api_success_response");
                                                    c92114Sj.A00 = abstractC38141kx.A0G("api_error_response");
                                                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("internal_result");
                                                    if (Objects.equal(abstractC38141kxA0G.A0G(C18M.A00(388)).A0K(), "success")) {
                                                        c92114Sj.A02 = abstractC38141kxA0G.A0G("response");
                                                    }
                                                    c43o.A02 = c92114Sj;
                                                }
                                            } else if (i7 == 1) {
                                                if (enumC39391nPA22 == EnumC39391nP.A09) {
                                                    list2 = this.A02;
                                                    if (i6 == list2.size()) {
                                                    }
                                                    C43S c43s3222 = (C43S) list2.get(i6);
                                                    c870543e2 = (C870543e) this.A03.get(i6);
                                                    if (c871543p.A19() != EnumC39391nP.A09) {
                                                    }
                                                    c863740i4 = this.A01;
                                                    callerContext2 = this.A00;
                                                    c43s2 = c870543e2.A02;
                                                    interfaceC93664a32 = c43s2.A01;
                                                    c864740u = c870543e2.A01;
                                                    c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                    if (c871843sBQo != C871843s.A02) {
                                                    }
                                                    throw c4q6;
                                                }
                                            } else {
                                                if (i7 == 0 && enumC39391nPA22 == EnumC39391nP.A09) {
                                                    list2 = this.A02;
                                                    if (i6 == list2.size()) {
                                                    }
                                                    C43S c43s32222 = (C43S) list2.get(i6);
                                                    c870543e2 = (C870543e) this.A03.get(i6);
                                                    if (c871543p.A19() != EnumC39391nP.A09) {
                                                    }
                                                    c863740i4 = this.A01;
                                                    callerContext2 = this.A00;
                                                    c43s2 = c870543e2.A02;
                                                    interfaceC93664a32 = c43s2.A01;
                                                    c864740u = c870543e2.A01;
                                                    c871843sBQo = c43o.A00.BQo((C30631Ou) c0m43.get(), c43s2, c871543p);
                                                    if (c871843sBQo != C871843s.A02) {
                                                    }
                                                    throw c4q6;
                                                }
                                            }
                                        }
                                        break loop0;
                                    } catch (IOException e3) {
                                        C18960nH.A0H(AnonymousClass001.A0X(c871543p), "Error finding next batch.", e3);
                                    }
                                } catch (Throwable th) {
                                    ((AbstractC91864Qo) c871543p).A00.close();
                                    throw th;
                                }
                            }
                            if (i6 != this.A02.size()) {
                                throw new Exception("Received wrong number of batches in response");
                            }
                            if (c79183m8 != null) {
                                throw c79183m8;
                            }
                            ((AbstractC91864Qo) c871543p).A00.close();
                            return null;
                        } catch (Exception e4) {
                            Throwables.throwIfInstanceOf(e4, IOException.class);
                            C113845Vs c113845Vs = new C113845Vs();
                            c113845Vs.initCause(e4);
                            throw c113845Vs;
                        }
                    }
                };
                requestPriorityA00 = c863740i2.A01;
                if (requestPriorityA00 == null) {
                }
                it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                    it4 = arrayList.iterator();
                    jMin = Long.MAX_VALUE;
                    while (it4.hasNext()) {
                    }
                    if (jMin == Long.MAX_VALUE) {
                    }
                    if (arrayList.size() > 0) {
                    }
                    it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    it6 = arrayList.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                        }
                    }
                    ((C60192oE) c43n.A06.get()).A01(C41B.A00(callerContextA03, requestPriorityA00, c863740i2, enumC61472qa, num, str, responseHandler, httpPost, jMin));
                    return;
                } while (iIntValue == 1);
                throw C18O.A0W("Unknown idempotency=", "CONSERVATIVE");
            } catch (Exception e) {
                e = e;
                if (e instanceof C113845Vs) {
                    e = (Exception) ((C113845Vs) e).getCause();
                }
                Iterator it14 = list.iterator();
                C4YK c4yk2 = null;
                while (it14.hasNext()) {
                    InterfaceC93664a3 interfaceC93664a32 = ((C43S) it14.next()).A01;
                    if (interfaceC93664a32 instanceof AbstractC864840v) {
                        AbstractC864840v abstractC864840v = (AbstractC864840v) interfaceC93664a32;
                        if (e instanceof C79183m8) {
                            C79183m8 c79183m8 = (C79183m8) e;
                            c4yk = new C4YK(StringFormatUtil.formatStrLocaleSafe(C18M.A00(630), abstractC864840v, c79183m8.getMessage()), c79183m8);
                            c4yk.mApiMethod = abstractC864840v;
                        } else {
                            c4yk = null;
                        }
                        if (c4yk2 == null && c4yk != null) {
                            c4yk2 = c4yk;
                        }
                    }
                }
                if (c4yk2 == null) {
                    throw e;
                }
                throw c4yk2;
            }
        } finally {
            C41B.A02(httpPost);
        }
        objA05 = c0m4.get();
        InterfaceC76523fT interfaceC76523fT2 = (InterfaceC76523fT) objA05;
        list = this.A03;
        arrayList = new ArrayList();
        ArrayList arrayList22 = new ArrayList();
        while (r18.hasNext()) {
        }
        C06T c06tA0222 = ((AnonymousClass067) c43n.A09.get()).A02();
        C066006y c066006yA0C2 = c06tA0222.A0C(MessengerPapayaBatchFederatedAnalyticsWorker.BATCH_ENGINE_QPL_ANNOTATION);
        c066006yA0C2.A0A(C06U.A00());
        it = arrayList.iterator();
        while (it.hasNext()) {
        }
        C06T.A00(c06tA0222, callerContextA03.A0G(), "fb_api_caller_class");
        C06T.A00(c06tA0222, str, "fb_api_req_friendly_name");
        c92214Su = this.A01;
        if (c92214Su != null) {
        }
        this.A00.CjE(c06tA0222);
        it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
            }
        }
        HttpEntity httpEntityA012 = C41B.A01(c870643f);
        Uri.Builder builderAqX2 = interfaceC76523fT2.AqX();
        if (((Boolean) AbstractC272018e.A05(65735)).booleanValue()) {
        }
        builderAqX2.appendQueryParameter("include_headers", "false");
        builderAqX2.appendQueryParameter("decode_body_json", "false");
        builderAqX2.appendQueryParameter("streamable_json_response", "true");
        C864940w c864940w2 = (C864940w) c43n.A00.get();
        builderAqX2.appendQueryParameter("locale", c864940w2.A00.A01());
        str2 = (String) c864940w2.A01.get();
        if (str2 != null) {
        }
        httpPost = new HttpPost(builderAqX2.build().toString());
        viewerContext = (ViewerContext) AbstractC272018e.A07(FbInjector.A02 != null ? FbInjector.A00() : FbInjector.A02, 66264);
        if (viewerContext != null) {
            if (str.equalsIgnoreCase("authLogin")) {
            }
            C0M4 c0m422 = c43n.A0D;
            strA06 = AbstractC29281Ij.A06("|", ((C0L4) c0m422.get()).AZO(), ((C0L4) c0m422.get()).AZU());
        }
        httpPost.addHeader("Authorization", AbstractC10760Rg.A0Z("OAuth ", strA06));
        httpPost.setEntity(httpEntityA012);
        strAZL = interfaceC76523fT2.AZL();
        if (strAZL != null) {
        }
        immutableList = c863740i2.A05;
        if (immutableList != null) {
        }
        if (c863740i2.A00 != FbTraceNode.A03) {
        }
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314369394614664L)) {
        }
    }

    @Deprecated
    public final void A01(CallerContext callerContext, String str) {
        A00(callerContext, null, str);
    }

    public void A02(C43S c43s) {
        this.A03.add(c43s);
    }

    public C43O() {
        this.A03 = new ArrayList();
        this.A04 = new ArrayList();
        this.A06 = new HashMap();
        this.A05 = new HashMap();
    }
}
