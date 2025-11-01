package com.facebook.memorytimeline;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0G0;
import p000X.C10460Pt;
import p000X.C10470Pv;

/* loaded from: classes.dex */
public abstract class MemoryTimelineSerializer {
    public static String A00(C10470Pv c10470Pv) {
        if (c10470Pv == null) {
            return "";
        }
        Map map = c10470Pv.A01;
        Collection<C10460Pt> collection = c10470Pv.A00;
        StringBuilder sbA0l = AnonymousClass001.A0l((map == null ? 0 : map.size() * 60) + 10 + (collection != null ? collection.size() * 35 : 0));
        boolean z = true;
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (z) {
                    z = false;
                } else {
                    sbA0l.append(',');
                }
                sbA0l.append(AnonymousClass001.A0j(entryA13));
                sbA0l.append(':');
                sbA0l.append(AnonymousClass001.A0i(entryA13));
            }
        }
        if (collection != null) {
            for (C10460Pt c10460Pt : collection) {
                if (z) {
                    z = false;
                } else {
                    sbA0l.append(',');
                }
                C0G0 c0g0 = c10460Pt.A02;
                sbA0l.append(c0g0.A01("_"));
                sbA0l.append(':');
                sbA0l.append(c10460Pt.A00);
                long j = c10460Pt.A01;
                if (j != -1) {
                    sbA0l.append(',');
                    sbA0l.append(c0g0.A02("_"));
                    sbA0l.append(':');
                    sbA0l.append(j);
                }
            }
        }
        return sbA0l.toString();
    }
}
