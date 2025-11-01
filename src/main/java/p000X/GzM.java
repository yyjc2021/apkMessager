package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GzM implements InterfaceC14140d5 {
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
    
        r14 = r6.getQueryParameterNames();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009d, code lost:
    
        if (r14 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
    
        r14 = p000X.C18170lm.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a2, code lost:
    
        r14 = p000X.C18170lm.A00;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[LOOP:0: B:29:0x0066->B:31:0x006c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.0Fu] */
    /* JADX WARN: Type inference failed for: r11v5, types: [X.0Fu] */
    @Override // p000X.InterfaceC14140d5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Boe(Context context, Intent intent, C0QS c0qs) {
        G3X g3x;
        int i;
        Uri data;
        boolean zA0W;
        String authority;
        String string;
        C32892FeC c32892FeC;
        String scheme;
        ArrayList arrayListA1S;
        Iterator it;
        Iterator<String> it2;
        CKM ckmA00;
        Set<String> queryParameterNames;
        ?? A0w;
        String strA0e;
        String string2;
        String strA0e2;
        ?? A0w2;
        CKM ckmA002;
        C24750yX.A0G(c0qs, 1);
        synchronized (AbstractC33623Fsi.A01) {
            g3x = AbstractC33623Fsi.A00;
        }
        if (g3x == null || (i = g3x.A00) <= 0 || g3x.A03.nextInt(i) != 0 || (data = intent.getData()) == null || data.getAuthority() == null || data.getScheme() == null) {
            return;
        }
        String scheme2 = data.getScheme();
        if (scheme2 != null) {
            zA0W = C24750yX.A0W("http", 1, scheme2);
            authority = zA0W ? "--sanitized-authority--" : data.getAuthority();
            string = c0qs.toString();
            c32892FeC = g3x.A01;
            String str = authority;
            if (authority == null) {
                str = "";
            }
            scheme = data.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            Arrays.copyOf(new Object[]{str, scheme, string}, 3);
            List list = g3x.A02;
            arrayListA1S = AnonymousClass177.A1S(list);
            it = list.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(((HOK) it.next()).Cje());
            }
            it2 = data.getPathSegments().iterator();
            while (true) {
                if (it2.hasNext()) {
                    ckmA00 = null;
                    break;
                } else {
                    ckmA00 = G3X.A00(AnonymousClass001.A0h(it2), arrayListA1S);
                    if (ckmA00 == null) {
                    }
                }
            }
        } else {
            zA0W = true;
        }
        string = c0qs.toString();
        c32892FeC = g3x.A01;
        String str2 = authority;
        if (authority == null) {
        }
        scheme = data.getScheme();
        if (scheme == null) {
        }
        Arrays.copyOf(new Object[]{str2, scheme, string}, 3);
        List list2 = g3x.A02;
        arrayListA1S = AnonymousClass177.A1S(list2);
        it = list2.iterator();
        while (it.hasNext()) {
        }
        it2 = data.getPathSegments().iterator();
        while (true) {
            if (it2.hasNext()) {
            }
        }
        if (queryParameterNames.isEmpty()) {
            A0w = C05A.A0E();
        } else {
            A0w = AnonymousClass001.A0w();
            Iterator<String> it3 = queryParameterNames.iterator();
            while (it3.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it3);
                CKM ckmA003 = G3X.A00(data.getQueryParameter(strA0h), arrayListA1S);
                if (ckmA003 != null) {
                    A0w.put(strA0h, ckmA003);
                }
            }
        }
        if (ckmA00 == null && A0w.isEmpty()) {
            string2 = null;
        } else {
            Uri.Builder builderScheme = new Uri.Builder().scheme(data.getScheme());
            builderScheme.authority(zA0W ? "--sanitized-authority--" : data.getAuthority());
            if (ckmA00 == null) {
                strA0e = "--sanitized--";
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("--");
                sbA0k.append(ckmA00);
                strA0e = AnonymousClass001.A0e("--", sbA0k);
            }
            builderScheme.path(strA0e);
            Iterator<String> it4 = queryParameterNames.iterator();
            int i2 = 1;
            while (it4.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(it4);
                Object obj = A0w.get(strA0h2);
                if (zA0W) {
                    strA0h2 = AbstractC10760Rg.A0G(i2, "--", "sanitized-param-", "--");
                }
                i2++;
                if (obj == null) {
                    strA0e2 = "--sanitized--";
                } else {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("--");
                    sbA0k2.append(obj);
                    strA0e2 = AnonymousClass001.A0e("--", sbA0k2);
                }
                builderScheme.appendQueryParameter(strA0h2, strA0e2);
            }
            string2 = builderScheme.build().toString();
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            A0w2 = C05A.A0E();
        } else {
            A0w2 = AnonymousClass001.A0w();
            Iterator itA0z = AnonymousClass001.A0z(extras);
            while (itA0z.hasNext()) {
                String str3 = (String) C18N.A0o(itA0z);
                Object obj2 = extras.get(str3);
                if (obj2 != null && (ckmA002 = G3X.A00(obj2.toString(), arrayListA1S)) != null) {
                    A0w2.put(str3, ckmA002);
                }
            }
        }
        if (string2 == null) {
            if (A0w2.isEmpty()) {
                String str4 = authority;
                if (authority == null) {
                    str4 = "";
                }
                String scheme3 = data.getScheme();
                if (scheme3 == null) {
                    scheme3 = "";
                }
                c32892FeC.A00(str4, scheme3, false);
                if (authority == null) {
                    authority = "";
                }
                String scheme4 = data.getScheme();
                Arrays.copyOf(new Object[]{authority, scheme4 != null ? scheme4 : "", string}, 3);
                return;
            }
            string2 = zA0W ? AbstractC10760Rg.A0k(data.getScheme(), "://", "--sanitized-authority--") : "";
        }
        String str5 = authority;
        if (authority == null) {
            str5 = "";
        }
        Arrays.copyOf(new Object[]{str5, string}, 2);
        String str6 = authority;
        if (authority == null) {
            str6 = "";
        }
        String scheme5 = data.getScheme();
        if (scheme5 == null) {
            scheme5 = "";
        }
        C24750yX.A0G(string2, 2);
        C24750yX.A0G(string, 4);
        InterfaceC09250Jq interfaceC09250JqACl = c32892FeC.A01.ACl("intent", 817898872);
        if (interfaceC09250JqACl.isSampled()) {
            interfaceC09250JqACl.A8c("operation", "outgoing_intent");
            interfaceC09250JqACl.A8c("authority", str6);
            interfaceC09250JqACl.A8c("scheme", scheme5);
            interfaceC09250JqACl.A8c("sanitized_uri", string2);
            interfaceC09250JqACl.A8c("scopeType", string);
            if (!A0w2.isEmpty()) {
                List<C03R> listA0J = AbstractC20990qt.A0J(A0w2);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0J);
                for (C03R c03r : listA0J) {
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append((String) c03r.first);
                    sbA0k3.append("=--");
                    sbA0k3.append(c03r.second);
                    sbA0k3.append("--");
                    C18N.A1L(sbA0k3, arrayListA1S2);
                }
                interfaceC09250JqACl.A8e("sensitive_extras", C18N.A1b(arrayListA1S2, 0));
            }
            interfaceC09250JqACl.CxF(new FQC("UII detected in outgoing Intent"));
            interfaceC09250JqACl.report();
        }
        if (authority == null) {
            authority = "";
        }
        String scheme6 = data.getScheme();
        c32892FeC.A00(authority, scheme6 != null ? scheme6 : "", true);
    }

    @Override // p000X.InterfaceC14140d5
    public boolean D8D(Intent intent, C0QS c0qs) {
        C24750yX.A0G(c0qs, 1);
        return (c0qs == C0QS.INTERNAL || c0qs == C0QS.SAME_KEY || intent.getData() == null) ? false : true;
    }
}
