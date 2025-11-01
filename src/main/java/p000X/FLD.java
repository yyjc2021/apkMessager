package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLD {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLD[] A01;
    public static final FLD A02;
    public static final FLD A03;
    public static final FLD A04;
    public static final FLD A05;
    public static final FLD A06;
    public static final FLD A07;
    public static final FLD A08;
    public static final FLD A09;
    public static final FLD A0A;
    public static final FLD A0B;
    public static final FLD A0C;
    public static final FLD A0D;
    public static final FLD A0E;
    public static final FLD A0F;
    public static final FLD A0G;
    public static final FLD A0H;
    public static final FLD A0I;

    static {
        FLD fld = new FLD("OMNIPICKER_WITH_GROUP_CREATE", 0);
        A0E = fld;
        FLD fld2 = new FLD("COMPOSER", 1);
        A03 = fld2;
        FLD fld3 = new FLD("BROADCAST_FLOW", 2);
        A02 = fld3;
        FLD fld4 = new FLD("ONE_ON_ONE_THREAD_DETAILS_CREATE_GROUP", 3);
        A0F = fld4;
        FLD fld5 = new FLD("GROUP_THREAD_DETAILS_ADD", 4);
        A05 = fld5;
        FLD fld6 = new FLD("GROUP_THREAD_DETAILS_CREATE_NEW_GROUP", 5);
        A06 = fld6;
        FLD fld7 = new FLD("GROUP_THREAD_DETAILS_MEMBERSHIP_ADD", 6);
        A07 = fld7;
        FLD fld8 = new FLD("GROUP_THREAD_VIEW_ADD_MEMBERS", 7);
        A08 = fld8;
        FLD fld9 = new FLD("FBGROUP_CHATTAB", 8);
        A04 = fld9;
        FLD fld10 = new FLD("M3_OMNIPICKER_CREATE_A_GROUP", 9);
        A0B = fld10;
        FLD fld11 = new FLD("M4_OMNIPICKER_CREATE_A_GROUP", 10);
        A0C = fld11;
        FLD fld12 = new FLD("HIDE_ACTIVE_PEOPLE", 11);
        A09 = fld12;
        FLD fld13 = new FLD("THREAD_LONG_PRESS_MENU", 12);
        A0G = fld13;
        FLD fld14 = new FLD(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 13);
        A0H = fld14;
        FLD fld15 = new FLD("WORKROOMS_THREADLIST", 14);
        A0I = fld15;
        FLD fld16 = new FLD("OMNIPICKER_CREATE_MAGIC_CHAT", 15);
        A0D = fld16;
        FLD fld17 = new FLD("INTEROP_GROUP_CREATION_FLOW", 16);
        A0A = fld17;
        FLD[] fldArr = {fld, fld2, fld3, fld4, fld5, fld6, fld7, fld8, fld9, fld10, fld11, fld12, fld13, fld14, fld15, fld16, fld17};
        A01 = fldArr;
        A00 = AbstractC269016z.A00(fldArr);
    }

    public FLD(String str, int i) {
    }

    public static FLD valueOf(String str) {
        return (FLD) Enum.valueOf(FLD.class, str);
    }

    public static FLD[] values() {
        return (FLD[]) A01.clone();
    }
}
