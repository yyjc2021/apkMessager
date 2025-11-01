package com.facebook.quicksilver.common.sharing;

import android.os.Parcelable;
import p000X.C0RG;
import p000X.C44839L7x;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class GameEntityShareExtras extends GameShareExtras {
    public static final Parcelable.Creator CREATOR = new C44839L7x(31);
    public Integer A00;
    public String A01;
    public String A02;
    public String A03;

    public GameEntityShareExtras() {
        super.A01 = null;
        super.A02 = null;
        super.A03 = null;
        super.A00 = null;
        this.A00 = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
