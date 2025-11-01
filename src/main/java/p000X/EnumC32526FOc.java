package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32526FOc implements HPF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32526FOc[] A01;
    public static final EnumC32526FOc A02;
    public final String TOPIC_PREFIX = "/";
    public final int requestTopicType;
    public final int responseTopicType;

    static {
        EnumC32526FOc enumC32526FOc = new EnumC32526FOc(FQ1.A2L.value, FQ1.A2O.value);
        A02 = enumC32526FOc;
        EnumC32526FOc[] enumC32526FOcArr = {enumC32526FOc};
        A01 = enumC32526FOcArr;
        A00 = AbstractC269016z.A00(enumC32526FOcArr);
    }

    public EnumC32526FOc(int i, int i2) {
        this.requestTopicType = i;
        this.responseTopicType = i2;
    }

    public static EnumC32526FOc valueOf(String str) {
        return (EnumC32526FOc) Enum.valueOf(EnumC32526FOc.class, str);
    }

    public static EnumC32526FOc[] values() {
        return (EnumC32526FOc[]) A01.clone();
    }

    @Override // p000X.HPF
    public String BAS() {
        int i = this.requestTopicType;
        String str = this.TOPIC_PREFIX;
        FQ1 fq1 = (FQ1) AbstractC93744aC.A0h(FQ1.A00, i);
        return AbstractC10760Rg.A0Z(str, fq1 != null ? fq1.name() : null);
    }

    @Override // p000X.HPF
    public String BAp() {
        int i = this.responseTopicType;
        String str = this.TOPIC_PREFIX;
        FQ1 fq1 = (FQ1) AbstractC93744aC.A0h(FQ1.A00, i);
        return AbstractC10760Rg.A0Z(str, fq1 != null ? fq1.name() : null);
    }
}
