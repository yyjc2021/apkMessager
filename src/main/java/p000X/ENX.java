package p000X;

import android.content.Context;
import android.text.TextUtils;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ENX {
    public static ENX A00;

    public /* bridge */ /* synthetic */ ENY A00(Context context, String str, String str2, Map map, long j) {
        String str3;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(map, 2);
        if (str2 == null || str2.length() == 0) {
            AbstractMap abstractMap = (AbstractMap) map;
            String str4 = str;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (TextUtils.isEmpty(str)) {
                str4 = "appId";
            }
            sbA0k.append(str4);
            String strA00 = LD2.A00();
            if (!TextUtils.isEmpty(strA00)) {
                sbA0k.append(":");
                sbA0k.append(strA00);
            }
            if (abstractMap != null) {
                if (abstractMap.containsKey("_PRELOAD_ID_KEY_")) {
                    sbA0k.append(":");
                    sbA0k.append(AbstractC93734aB.A17("_PRELOAD_ID_KEY_", abstractMap));
                } else {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(abstractMap.keySet());
                    Collections.sort(arrayListA0v);
                    Iterator it = arrayListA0v.iterator();
                    while (it.hasNext()) {
                        String str5 = (String) abstractMap.get(it.next());
                        sbA0k.append(":");
                        if (str5 == null) {
                            str3 = null;
                        } else {
                            char[] charArray = str5.toCharArray();
                            Arrays.sort(charArray);
                            str3 = new String(charArray);
                        }
                        sbA0k.append(str3);
                    }
                }
            }
            str2 = sbA0k.toString();
        }
        if (str2 == null) {
            C24750yX.A0F(str2);
        }
        ENY eny = new ENY();
        ECF.A1J(context, eny);
        BitSet bitSetA16 = ECG.A16(2);
        eny.A01 = str;
        bitSetA16.set(0);
        eny.A02 = str2;
        bitSetA16.set(1);
        eny.A03 = new HashMap(map);
        eny.A00 = j;
        AbstractC120205lZ.A00(bitSetA16, new String[]{"appId", "dataCacheKey"}, 2);
        return eny;
    }
}
