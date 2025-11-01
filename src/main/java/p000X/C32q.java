package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.32q, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32q extends C0JW {
    public ImmutableList A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    @NeverInline
    public C32q(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 2);
        this.A02 = true;
        this.A00 = immutableList;
        this.A03 = false;
        this.A01 = false;
    }

    public C32q() {
        this(ImmutableList.m410of());
    }
}
