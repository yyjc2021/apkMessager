package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62182ro extends Exception {
    @NeverInline
    public static C62182ro A00(C2CD c2cd) {
        return new C62182ro(AbstractC10760Rg.A0Z("Got no disk cache for CacheChoice: ", Integer.valueOf(c2cd.A0D.ordinal()).toString()));
    }
}
