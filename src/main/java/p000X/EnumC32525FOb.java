package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32525FOb implements HPF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32525FOb[] A01;
    public static final EnumC32525FOb A02;
    public final String TOPIC_PREFIX = "/";
    public final int requestTopicType;
    public final int responseTopicType;

    static {
        EnumC32525FOb enumC32525FOb = new EnumC32525FOb(FQ1.A2C.value, FQ1.A2D.value);
        A02 = enumC32525FOb;
        EnumC32525FOb[] enumC32525FObArr = {enumC32525FOb};
        A01 = enumC32525FObArr;
        A00 = AbstractC269016z.A00(enumC32525FObArr);
    }

    public EnumC32525FOb(int i, int i2) {
        this.requestTopicType = i;
        this.responseTopicType = i2;
    }

    public static EnumC32525FOb valueOf(String str) {
        return (EnumC32525FOb) Enum.valueOf(EnumC32525FOb.class, str);
    }

    public static EnumC32525FOb[] values() {
        return (EnumC32525FOb[]) A01.clone();
    }

    @Override // p000X.HPF
    public String BAS() {
        String str = this.TOPIC_PREFIX;
        FQ1 fq1 = (FQ1) AbstractC93744aC.A0h(FQ1.A00, this.requestTopicType);
        return AbstractC10760Rg.A0Z(str, fq1 != null ? fq1.name() : null);
    }

    @Override // p000X.HPF
    public String BAp() {
        return String.valueOf(this.responseTopicType);
    }
}
