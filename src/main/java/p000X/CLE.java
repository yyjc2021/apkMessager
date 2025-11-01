package p000X;

import android.view.View;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLE[] A01;
    public static final CLE A04;
    public final int viewId;
    public static final CLE A02 = new CLE("BACKGROUND", 0, View.generateViewId());
    public static final CLE A05 = new CLE("SPEAKING_A", 1, View.generateViewId());
    public static final CLE A06 = new CLE("SPEAKING_B", 2, View.generateViewId());
    public static final CLE A03 = new CLE("SILENT_A", 3, View.generateViewId());

    static {
        CLE cle = new CLE("SILENT_B", 4, View.generateViewId());
        A04 = cle;
        CLE[] cleArr = {A02, A05, A06, A03, cle};
        A01 = cleArr;
        A00 = AbstractC269016z.A00(cleArr);
    }

    public CLE(String str, int i, int i2) {
        this.viewId = i2;
    }

    public static CLE valueOf(String str) {
        return (CLE) Enum.valueOf(CLE.class, str);
    }

    public static CLE[] values() {
        return (CLE[]) A01.clone();
    }
}
