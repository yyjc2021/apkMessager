package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iti, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class EnumC39713Iti {
    public static final EnumC39713Iti[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC39713Iti[] A02;
    public static final EnumC39713Iti A03;
    public final int type;

    static {
        I0K i0k = new I0K();
        A03 = i0k;
        EnumC39713Iti[] enumC39713ItiArr = {i0k, new EnumC39713Iti() { // from class: X.I0J
        }};
        A02 = enumC39713ItiArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC39713ItiArr);
        A01 = c268916yA00;
        A00 = (EnumC39713Iti[]) c268916yA00.toArray(new EnumC39713Iti[0]);
    }

    public EnumC39713Iti(String str, int i, int i2) {
        this.type = i2;
    }
}
