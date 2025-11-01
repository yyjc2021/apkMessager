package p000X;

import com.facebook.orca.R$drawable.C01925;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6XB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6XB {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C6XB[] A01;
    public static final C6XB A02;
    public static final C6XB A03;
    public static final C6XB A04;
    public static final C6XB A05;
    public static final C6XB A06;
    public static final C6XB A07;
    public static final C6XB A08;
    public static final C6XB A09;
    public static final C6XB A0A;
    public static final C6XB A0B;
    public static final C6XB A0C;
    public static final C6XB A0D;
    public static final C6XB A0E;
    public static final C6XB A0F;
    public static final C6XB A0G;
    public static final C6XB A0H;
    public static final C6XB A0I;
    public final int resourceId;

    static {
        C6XB c6xb = new C6XB("ANGRY_LOOP", 0, C01925.AngryLoop12);
        A02 = c6xb;
        C6XB c6xb2 = new C6XB("ANGRY_THREAD", 1, C01925.AngryThread14);
        A03 = c6xb2;
        C6XB c6xb3 = new C6XB("CRY_WAVE_TOP_SM", 2, C01925.BubbleTopSmall10);
        A06 = c6xb3;
        C6XB c6xb4 = new C6XB("CRY_WAVE_TOP_LG", 3, C01925.BubbleTopC1);
        A05 = c6xb4;
        C6XB c6xb5 = new C6XB("CRY_WAVE_BOTTOM", 4, C01925.BubblewavebottomC1);
        A04 = c6xb5;
        C6XB c6xb6 = new C6XB("LAUGH_ACTIVE_ECHO_LEFT", 5, C01925.LaughEchoActive01);
        A07 = c6xb6;
        C6XB c6xb7 = new C6XB("LAUGH_ACTIVE_ECHO_RIGHT", 6, C01925.LaughEchoActive01);
        A08 = c6xb7;
        C6XB c6xb8 = new C6XB("LAUGH_IDLE_ECHO_LEFT", 7, C01925.LaughEchoIdle01);
        A0D = c6xb8;
        C6XB c6xb9 = new C6XB("LAUGH_IDLE_ECHO_RIGHT", 8, C01925.LaughEchoIdle01);
        A0E = c6xb9;
        C6XB c6xb10 = new C6XB("LAUGH_ACTIVE_WAVE_TOP_SM", 9, C01925.laugh_waveTop_active_sm);
        A0C = c6xb10;
        C6XB c6xb11 = new C6XB("LAUGH_ACTIVE_WAVE_BOTTOM_SM", 10, C01925.laugh_waveBottom_active_sm);
        A0A = c6xb11;
        C6XB c6xb12 = new C6XB("LAUGH_ACTIVE_WAVE_TOP_LG", 11, C01925.laugh_waveTop_active_lg);
        A0B = c6xb12;
        C6XB c6xb13 = new C6XB("LAUGH_ACTIVE_WAVE_BOTTOM_LG", 12, C01925.laugh_waveBottom_active_lg);
        A09 = c6xb13;
        C6XB c6xb14 = new C6XB("LAUGH_IDLE_WAVE_TOP_SM", 13, C01925.laugh_waveTop_idle_sm);
        A0I = c6xb14;
        C6XB c6xb15 = new C6XB("LAUGH_IDLE_WAVE_BOTTOM_SM", 14, C01925.laugh_waveBottom_idle_sm);
        A0G = c6xb15;
        C6XB c6xb16 = new C6XB("LAUGH_IDLE_WAVE_TOP_LG", 15, C01925.laugh_waveTop_idle_lg);
        A0H = c6xb16;
        C6XB c6xb17 = new C6XB("LAUGH_IDLE_WAVE_BOTTOM_LG", 16, C01925.laugh_waveBottom_idle_lg);
        A0F = c6xb17;
        C6XB[] c6xbArr = {c6xb, c6xb2, c6xb3, c6xb4, c6xb5, c6xb6, c6xb7, c6xb8, c6xb9, c6xb10, c6xb11, c6xb12, c6xb13, c6xb14, c6xb15, c6xb16, c6xb17};
        A01 = c6xbArr;
        A00 = AbstractC269016z.A00(c6xbArr);
    }

    public C6XB(String str, int i, int i2) {
        this.resourceId = i2;
    }

    public static C6XB valueOf(String str) {
        return (C6XB) Enum.valueOf(C6XB.class, str);
    }

    public static C6XB[] values() {
        return (C6XB[]) A01.clone();
    }
}
