package p000X;

import android.net.Uri;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.5iB */
/* loaded from: classes4.dex */
public abstract class AbstractC118585iB {
    public static final ImmutableList A00(C0C9 c0c9, ImmutableList immutableList, ImmutableList immutableList2) {
        C24750yX.A0G(c0c9, 3);
        if (immutableList.size() == immutableList2.size()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                String strA04 = c0c9.A04(null, immutableList.get(i).toString(), immutableList2.get(i).toString(), false);
                if (strA04 != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA04);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    builder.add((Object) uriA04);
                }
            }
            immutableList = builder.build();
            if (immutableList == null) {
                C24750yX.A0F(immutableList);
            }
        }
        return immutableList;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A01(String str) {
        List listA0p;
        ImmutableList immutableListBuild;
        if (str == null) {
            C18960nH.A0E("SearchMsysThreadTranscription", "default profile pic url list is null");
            immutableListBuild = ImmutableList.m410of();
        } else {
            List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
            if (listA04.isEmpty()) {
                listA0p = C17700kr.A00;
                String[] strArr = (String[]) listA0p.toArray(new String[0]);
                ImmutableList.Builder builder = ImmutableList.builder();
                while (i < r2) {
                }
                immutableListBuild = builder.build();
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listA0p = C17700kr.A00;
                String[] strArr2 = (String[]) listA0p.toArray(new String[0]);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                for (String str2 : strArr2) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    builder2.add((Object) uriA04);
                }
                immutableListBuild = builder2.build();
            }
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
