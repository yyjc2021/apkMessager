package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9ZI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ZI implements AnonymousClass088 {
    public static final /* synthetic */ C9ZI[] A00;
    public static final C9ZI A01;
    public final String mValue = "url_click";

    static {
        C9ZI c9zi = new C9ZI();
        A01 = c9zi;
        A00 = new C9ZI[]{c9zi};
    }

    public static C9ZI valueOf(String str) {
        return (C9ZI) Enum.valueOf(C9ZI.class, str);
    }

    public static C9ZI[] values() {
        return (C9ZI[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
