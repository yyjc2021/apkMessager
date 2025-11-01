package p000X;

import android.text.TextUtils;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.04x */
/* loaded from: classes.dex */
public final class C061604x {
    public C061504w A01;
    public long A00 = 0;
    public final ArrayList A03 = new ArrayList();
    public final ArrayList A04 = new ArrayList();
    public final ArrayList A02 = new ArrayList();
    public final Map A05 = new HashMap();

    public C061704y A00() {
        if (this.A01 != null && !this.A05.isEmpty()) {
            throw AnonymousClass001.A0L("TrustedCaller needs to be configured with either a TrustedApp or list of trusted packages");
        }
        Map map = this.A05;
        if (!map.isEmpty()) {
            this.A01 = new C061504w(map);
        }
        return new C061704y(this);
    }

    public void A01() {
        this.A00 |= 1;
    }

    public void A02(C061204t c061204t, String str) {
        Set set;
        Map map = this.A05;
        if (map.containsKey(c061204t) && (set = (Set) map.get(c061204t)) != null) {
            set.add(str);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(str);
        map.put(c061204t, hashSet);
    }

    public void A03(C061204t c061204t, Set set) {
        Set set2;
        Map map = this.A05;
        if (map.containsKey(c061204t) && (set2 = (Set) map.get(c061204t)) != null) {
            set2.addAll(set);
            return;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(set);
        map.put(c061204t, hashSetA0x);
    }

    public void A04(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.A03.add(str);
    }

    @NeverInline
    public void A05(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.A04.add(str);
    }
}
