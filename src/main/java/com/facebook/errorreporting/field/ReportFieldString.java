package com.facebook.errorreporting.field;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC19560oH;
import p000X.C19620oN;
import p000X.C24750yX;

/* loaded from: classes.dex */
public class ReportFieldString extends AbstractC19560oH {
    public static final C19620oN Companion = new C19620oN();
    public static final int DEFAULT_STRING_FIELD_LENGTH = 48;
    public static final int FIX_ME_DISK_ID = -1;
    public static final int FIX_ME_MEM_ID = -2;
    public final boolean overflowToDisk;
    public final boolean useLeadByte;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportFieldString(int i, String str, boolean z) {
        this(i, str, z, true, 48, true);
        C24750yX.A0G(str, 2);
    }

    public static final ReportFieldString createForTesting(String str) {
        C24750yX.A0G(str, 0);
        return new ReportFieldString(0, str, false);
    }

    public final boolean getOverflowToDisk() {
        return this.overflowToDisk;
    }

    public final boolean getUseLeadByte() {
        return this.useLeadByte;
    }

    public static final ReportFieldString createFixMe(String str) {
        return C19620oN.A00(str);
    }

    public static final ReportFieldString createFixMePersist(String str) {
        return C19620oN.A01(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportFieldString(int i, String str, boolean z, boolean z2, int i2, boolean z3) {
        super(i, str, z, Math.min(126, i2));
        C24750yX.A0G(str, 2);
        this.useLeadByte = z2;
        this.overflowToDisk = z3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportFieldString(int i, String str, boolean z, int i2, boolean z2) {
        this(i, str, z, true, i2, z2);
        C24750yX.A0G(str, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReportFieldString(int i, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 2);
        boolean z3 = !z2;
        this(i, str, z, z3, z2 ? 1 : 48, z3);
    }

    public /* synthetic */ ReportFieldString(int i, String str, boolean z, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, z, i2, (i3 & 16) != 0 ? false : z2);
    }
}
