package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9ZJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ZJ implements AnonymousClass088 {
    public static final /* synthetic */ C9ZJ[] A00;
    public static final C9ZJ A01;
    public final String mValue = "xma_impression";

    static {
        C9ZJ c9zj = new C9ZJ();
        A01 = c9zj;
        A00 = new C9ZJ[]{c9zj};
    }

    public static C9ZJ valueOf(String str) {
        return (C9ZJ) Enum.valueOf(C9ZJ.class, str);
    }

    public static C9ZJ[] values() {
        return (C9ZJ[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
