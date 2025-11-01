package p000X;

import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56742gS {
    public ThreadThemeInfo A00;
    public ThreadThemeInfo A01;
    public Set A03 = new HashSet();
    public ImmutableMap A02 = RegularImmutableMap.A03;

    public void A00(ThreadThemeInfo threadThemeInfo) {
        this.A01 = threadThemeInfo;
        if (this.A03.contains("normalTheme")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A03);
        this.A03 = hashSet;
        hashSet.add("normalTheme");
    }

    public void A01(ImmutableMap immutableMap) {
        this.A02 = immutableMap;
        if (immutableMap != null) {
            return;
        }
        C2N6.A07(immutableMap, "themeVariantMap");
        throw C0RU.createAndThrow();
    }
}
