package p000X;

import android.view.View;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YW {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YW[] A01;
    public static final C9YW A04;
    public final int viewId;
    public static final C9YW A02 = new C9YW("BACKGROUND", 0, View.generateViewId());
    public static final C9YW A05 = new C9YW("SPEAKING_A", 1, View.generateViewId());
    public static final C9YW A06 = new C9YW("SPEAKING_B", 2, View.generateViewId());
    public static final C9YW A03 = new C9YW("SILENT_A", 3, View.generateViewId());

    static {
        C9YW c9yw = new C9YW("SILENT_B", 4, View.generateViewId());
        A04 = c9yw;
        C9YW[] c9ywArr = {A02, A05, A06, A03, c9yw};
        A01 = c9ywArr;
        A00 = AbstractC269016z.A00(c9ywArr);
    }

    public C9YW(String str, int i, int i2) {
        this.viewId = i2;
    }

    public static C9YW valueOf(String str) {
        return (C9YW) Enum.valueOf(C9YW.class, str);
    }

    public static C9YW[] values() {
        return (C9YW[]) A01.clone();
    }
}
