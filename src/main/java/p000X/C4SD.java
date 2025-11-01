package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4SD, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C4SD[] A01;
    public static final C4SD A02;
    public static final C4SD A03;
    public static final C4SD A04;
    public static final C4SD A05;
    public final String[] attrs;

    /* renamed from: id */
    public final int f371id;

    static {
        C4SD c4sd = new C4SD(0, 222831159, "ComponentRender", "name");
        A03 = c4sd;
        C4SD c4sd2 = new C4SD(1, 222827873, "ComponentMount", "name");
        A02 = c4sd2;
        C4SD c4sd3 = new C4SD(2, 222828438, "ComponentTreeResolve", "root", Property.SYMBOL_Z_ORDER_SOURCE, "attribution");
        A05 = c4sd3;
        C4SD c4sd4 = new C4SD(3, 222835900, "ComponentTreeLayout", "root", "sizeConstraints", Property.SYMBOL_Z_ORDER_SOURCE);
        A04 = c4sd4;
        C4SD[] c4sdArr = {c4sd, c4sd2, c4sd3, c4sd4};
        A01 = c4sdArr;
        A00 = AbstractC269016z.A00(c4sdArr);
    }

    public C4SD(int i, int i2, String str, String... strArr) {
        this.f371id = i2;
        this.attrs = strArr;
    }

    public static C4SD valueOf(String str) {
        return (C4SD) Enum.valueOf(C4SD.class, str);
    }

    public static C4SD[] values() {
        return (C4SD[]) A01.clone();
    }
}
