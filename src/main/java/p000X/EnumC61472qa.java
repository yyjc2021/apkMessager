package p000X;

import java.util.HashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC61472qa {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC61472qa[] A02;
    public static final EnumC61472qa A03;
    public static final EnumC61472qa A04;
    public static final EnumC61472qa A05;
    public static final EnumC61472qa A06;
    public static final EnumC61472qa A07;
    public static final EnumC61472qa A08;
    public static final EnumC61472qa A09;
    public static final EnumC61472qa A0A;
    public static final EnumC61472qa A0B;
    public static final EnumC61472qa A0C;
    public static final EnumC61472qa A0D;
    public static final EnumC61472qa A0E;
    public static final EnumC61472qa A0F;
    public static final EnumC61472qa A0G;
    public static final EnumC61472qa A0H;
    public final int value;

    static {
        EnumC61472qa enumC61472qa = new EnumC61472qa("RESERVED", 0, 0);
        A0E = enumC61472qa;
        EnumC61472qa enumC61472qa2 = new EnumC61472qa("IMAGE", 1, 1);
        A0A = enumC61472qa2;
        EnumC61472qa enumC61472qa3 = new EnumC61472qa("VIDEO", 2, 2);
        A0F = enumC61472qa3;
        EnumC61472qa enumC61472qa4 = new EnumC61472qa("GRAPHQL", 3, 3);
        A09 = enumC61472qa4;
        EnumC61472qa enumC61472qa5 = new EnumC61472qa("API", 4, 4);
        A04 = enumC61472qa5;
        EnumC61472qa enumC61472qa6 = new EnumC61472qa("ANALYTICS", 5, 5);
        A03 = enumC61472qa6;
        EnumC61472qa enumC61472qa7 = new EnumC61472qa("DO_NOT_USE", 6, 6);
        A08 = enumC61472qa7;
        EnumC61472qa enumC61472qa8 = new EnumC61472qa("CRITICAL_API", 7, 7);
        A06 = enumC61472qa8;
        EnumC61472qa enumC61472qa9 = new EnumC61472qa("MEDIA_UPLOAD", 8, 8);
        A0C = enumC61472qa9;
        EnumC61472qa enumC61472qa10 = new EnumC61472qa("VIDEO_CALL", 9, 9);
        A0G = enumC61472qa10;
        EnumC61472qa enumC61472qa11 = new EnumC61472qa("IMAGE_THUMBNAIL", 10, 10);
        A0B = enumC61472qa11;
        EnumC61472qa enumC61472qa12 = new EnumC61472qa("VIDEO_COVER_IMAGE", 11, 11);
        A0H = enumC61472qa12;
        EnumC61472qa enumC61472qa13 = new EnumC61472qa("AUDIO", 12, 12);
        A05 = enumC61472qa13;
        EnumC61472qa enumC61472qa14 = new EnumC61472qa("DOCUMENT", 13, 13);
        A07 = enumC61472qa14;
        EnumC61472qa enumC61472qa15 = new EnumC61472qa("OTHER", 14, 255);
        A0D = enumC61472qa15;
        EnumC61472qa[] enumC61472qaArr = {enumC61472qa, enumC61472qa2, enumC61472qa3, enumC61472qa4, enumC61472qa5, enumC61472qa6, enumC61472qa7, enumC61472qa8, enumC61472qa9, enumC61472qa10, enumC61472qa11, enumC61472qa12, enumC61472qa13, enumC61472qa14, enumC61472qa15};
        A02 = enumC61472qaArr;
        A01 = AbstractC269016z.A00(enumC61472qaArr);
        A00 = new HashMap();
        for (EnumC61472qa enumC61472qa16 : values()) {
            A00.put(Integer.valueOf(enumC61472qa16.value), enumC61472qa16);
        }
    }

    public EnumC61472qa(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC61472qa valueOf(String str) {
        return (EnumC61472qa) Enum.valueOf(EnumC61472qa.class, str);
    }

    public static EnumC61472qa[] values() {
        return (EnumC61472qa[]) A02.clone();
    }
}
