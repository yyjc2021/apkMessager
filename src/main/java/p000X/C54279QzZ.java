package p000X;

import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.QzZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54279QzZ implements C6KA {
    public final /* synthetic */ String A00;
    public final /* synthetic */ HashMap A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C54279QzZ(String str, HashMap map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A02 = z;
        this.A06 = z2;
        this.A05 = z3;
        this.A01 = map;
        this.A03 = z4;
        this.A00 = str;
        this.A04 = z5;
    }

    @Override // p000X.C6KA
    public List Ais(String str, boolean z, boolean z2) {
        String str2;
        HashMap map;
        int iA01;
        C6KA c6ka = C6KA.A00;
        c6ka.getClass();
        ArrayList arrayListA0v = AnonymousClass001.A0v(c6ka.Ais(str, z, z2));
        C6K9.A01(str, arrayListA0v, this.A02, this.A06, this.A05);
        if ("video/av01".equals(str) && (map = this.A01) != null && !map.isEmpty()) {
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                String str3 = ((C116975eZ) it.next()).A03;
                if (str3 != null) {
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    if (map.containsKey(lowerCase) && ((iA01 = AnonymousClass001.A01(map.get(lowerCase))) == -1 || Build.VERSION.SDK_INT < iA01)) {
                        it.remove();
                    }
                }
            }
        }
        if (this.A03 || ((str2 = this.A00) != null && str2.equals(str))) {
            Collections.sort(arrayListA0v, new C55011RWx(str, this, 0));
            AbstractC103564sq.A02("MediaCodecSelectorHelper", "%s dec order (hw first) %s", str, arrayListA0v);
        }
        return arrayListA0v;
    }
}
