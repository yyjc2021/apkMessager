package p000X;

import android.net.Uri;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

/* renamed from: X.2Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51162Od {
    public Uri A00;
    public Uri A01;
    public PicSquare A02;
    public C51182Of A03;
    public EnumC51172Oe A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public Integer A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;

    public C51162Od() {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A06 = immutableListM410of;
        this.A04 = EnumC51172Oe.A0T;
        this.A08 = C0RG.A00;
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of2);
        this.A05 = immutableListM410of2;
    }

    public final C51332Ox A00() {
        C51182Of c51182Of = this.A03;
        Uri uri = this.A01;
        Uri uri2 = this.A00;
        PicSquare picSquare = this.A02;
        ImmutableList immutableList = this.A06;
        boolean z = this.A0A;
        ImmutableList immutableListM410of = this.A07;
        if (immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
        }
        return new C51332Ox(uri, uri2, picSquare, c51182Of, this.A04, immutableList, immutableListM410of, this.A05, this.A08, this.A09, z, this.A0B);
    }

    public final void A01(EnumC51172Oe enumC51172Oe) {
        C24750yX.A0G(enumC51172Oe, 0);
        this.A04 = enumC51172Oe;
    }

    public final void A02(String str) {
        this.A05 = str == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) str);
    }
}
