package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.8VY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8VY {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C8VY[] A01;
    public static final C8VY A02;
    public static final C8VY A03;
    public static final C8VY A04;

    static {
        C8VY c8vy = new C8VY("NONE", 0);
        A02 = c8vy;
        C8VY c8vy2 = new C8VY("PENDING_PIN", 1);
        A03 = c8vy2;
        C8VY c8vy3 = new C8VY("PENDING_UNPIN", 2);
        A04 = c8vy3;
        C8VY[] c8vyArr = {c8vy, c8vy2, c8vy3};
        A01 = c8vyArr;
        A00 = AbstractC269016z.A00(c8vyArr);
    }

    public C8VY(String str, int i) {
    }

    public static C8VY valueOf(String str) {
        return (C8VY) Enum.valueOf(C8VY.class, str);
    }

    public static C8VY[] values() {
        return (C8VY[]) A01.clone();
    }
}
