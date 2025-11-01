package p000X;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2I4, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2I4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C2I4[] A01;
    public static final C2I4 A02;
    public static final C2I4 A03;
    public static final C2I4 A04;

    static {
        C2I4 c2i4 = new C2I4() { // from class: X.2I7
            @Override // p000X.C2I4
            public Typeface A00(Context context) {
                C24750yX.A0G(context, 0);
                Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A01);
                if (typefaceA01 != null) {
                    return typefaceA01;
                }
                Typeface typeface = Typeface.DEFAULT;
                C24750yX.A0D(typeface);
                return typeface;
            }
        };
        A04 = c2i4;
        C2I4 c2i42 = new C2I4() { // from class: X.2IA
        };
        A03 = c2i42;
        C2I4 c2i43 = new C2I4() { // from class: X.2ID
            @Override // p000X.C2I4
            public Typeface A00(Context context) {
                C24750yX.A0G(context, 0);
                Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0N);
                if (typefaceA01 != null) {
                    return typefaceA01;
                }
                Typeface typeface = Typeface.DEFAULT_BOLD;
                C24750yX.A0D(typeface);
                return typeface;
            }
        };
        A02 = c2i43;
        C2I4[] c2i4Arr = {c2i4, c2i42, c2i43};
        A01 = c2i4Arr;
        A00 = AbstractC269016z.A00(c2i4Arr);
    }

    public C2I4(String str, int i) {
    }

    public Typeface A00(Context context) {
        C24750yX.A0G(context, 0);
        Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0C);
        if (typefaceA01 != null) {
            return typefaceA01;
        }
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        return typeface;
    }
}
