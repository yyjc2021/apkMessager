package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7sZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC167467sZ {
    public static final ImmutableList A00(FbUserSession fbUserSession, ThreadKey threadKey, Capabilities capabilities, C1511871q c1511871q, CharSequence charSequence, int i, boolean z) {
        ImmutableList immutableListBuild;
        boolean zA12 = threadKey.A12();
        String strA01 = C1511871q.A01(fbUserSession, c1511871q, charSequence, i, z, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324067430847648L));
        if (strA01 == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            String strA04 = c1511871q.A04(strA01);
            boolean zStartsWith = strA01.startsWith("/");
            EnumC134246Ry[] enumC134246RyArrValues = EnumC134246Ry.values();
            ArrayList<EnumC134246Ry> arrayList = new ArrayList();
            for (EnumC134246Ry enumC134246Ry : enumC134246RyArrValues) {
                Integer num = enumC134246Ry.threadCapability;
                if (num == null || capabilities.A00(num.intValue())) {
                    arrayList.add(enumC134246Ry);
                }
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            for (EnumC134246Ry enumC134246Ry2 : arrayList) {
                List list = enumC134246Ry2.searchStrings;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            Context context = c1511871q.A00;
                            String string = context.getString(iIntValue);
                            C24750yX.A0C(string);
                            if (string.length() > 0 && (!zStartsWith || enumC134246Ry2.allowSlashTrigger)) {
                                if (!zA12 || enumC134246Ry2.allowOneToOneThread) {
                                    if (C1511871q.A03(c1511871q, context.getString(iIntValue), strA04)) {
                                        builder.add((Object) enumC134246Ry2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
