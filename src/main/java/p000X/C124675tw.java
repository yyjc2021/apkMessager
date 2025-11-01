package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.5tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124675tw implements C44B {
    public String A00;

    @Override // p000X.C44B
    public synchronized Map Ail() {
        ImmutableMap.Builder builder;
        builder = new ImmutableMap.Builder(4);
        String str = this.A00;
        if (str == null) {
            str = "";
        }
        builder.put("latestInboxAdId", str);
        return builder.build();
    }
}
