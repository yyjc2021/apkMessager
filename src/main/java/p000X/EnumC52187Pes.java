package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pes, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52187Pes {
    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final /* synthetic */ EnumEntries A03;
    public static final /* synthetic */ EnumC52187Pes[] A04;
    public static final EnumC52187Pes A05;
    public static final EnumC52187Pes A06;
    public static final EnumC52187Pes A07;
    public static final EnumC52187Pes A08;
    public static final EnumC52187Pes A09;
    public static final EnumC52187Pes A0A;

    static {
        EnumC52187Pes enumC52187Pes = new EnumC52187Pes("BOOMERANG", 0);
        A05 = enumC52187Pes;
        EnumC52187Pes enumC52187Pes2 = new EnumC52187Pes("HANDSFREE", 1);
        A06 = enumC52187Pes2;
        EnumC52187Pes enumC52187Pes3 = new EnumC52187Pes("LAYOUT", 2);
        A07 = enumC52187Pes3;
        EnumC52187Pes enumC52187Pes4 = new EnumC52187Pes("LIVE", 3);
        A08 = enumC52187Pes4;
        EnumC52187Pes enumC52187Pes5 = new EnumC52187Pes("MULTI_CAPTURE", 4);
        A09 = enumC52187Pes5;
        EnumC52187Pes enumC52187Pes6 = new EnumC52187Pes("NORMAL", 5);
        A0A = enumC52187Pes6;
        EnumC52187Pes[] enumC52187PesArr = {enumC52187Pes, enumC52187Pes2, enumC52187Pes3, enumC52187Pes4, enumC52187Pes5, enumC52187Pes6};
        A04 = enumC52187PesArr;
        A03 = AbstractC269016z.A00(enumC52187PesArr);
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) enumC52187Pes, (Object) enumC52187Pes2, (Object) enumC52187Pes3, (Object) enumC52187Pes6);
        C24750yX.A0C(immutableListM414of);
        A00 = immutableListM414of;
        ImmutableList immutableListM414of2 = ImmutableList.m414of((Object) enumC52187Pes, (Object) enumC52187Pes2, (Object) enumC52187Pes3, (Object) enumC52187Pes6);
        C24750yX.A0C(immutableListM414of2);
        A02 = immutableListM414of2;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) enumC52187Pes2, (Object) enumC52187Pes6);
        C24750yX.A0C(immutableListM412of);
        A01 = immutableListM412of;
    }

    public EnumC52187Pes(String str, int i) {
    }

    public static EnumC52187Pes valueOf(String str) {
        return (EnumC52187Pes) Enum.valueOf(EnumC52187Pes.class, str);
    }

    public static EnumC52187Pes[] values() {
        return (EnumC52187Pes[]) A04.clone();
    }
}
