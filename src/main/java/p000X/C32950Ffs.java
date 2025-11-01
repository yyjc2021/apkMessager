package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.Ffs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32950Ffs {
    public Context A00;
    public FbUserSession A01;
    public FSE A02;
    public C34446GSu A03;
    public HNO A04;
    public C35337GqJ A05;
    public C2B8 A06;
    public C41321rL A07;
    public C30415EMd A08;
    public HNW A09;
    public AbstractC35348GqV A0A;
    public C33321Fnb A0B;
    public C35339GqL A0C;
    public ImmutableList A0D;
    public Integer A0E;
    public String A0F;
    public boolean A0G;

    public final void A00(ImmutableList immutableList, String str) {
        ImmutableSet immutableSetA08 = ImmutableSet.A08(immutableList);
        C24750yX.A0C(immutableSetA08);
        this.A05.A00 = immutableSetA08;
        C35339GqL c35339GqL = this.A0C;
        boolean z = !immutableList.isEmpty();
        synchronized (c35339GqL) {
            c35339GqL.A00 = z;
        }
        this.A0D = ImmutableList.m410of();
        C30415EMd c30415EMd = this.A08;
        c30415EMd.A0N = this.A0F;
        c30415EMd.A0E(str);
        C34446GSu c34446GSu = this.A03;
        String str2 = this.A06._loggingName;
        C24750yX.A0G(str2, 0);
        if (C34446GSu.A07(c34446GSu)) {
            if (c34446GSu.A03) {
                C34446GSu.A06(c34446GSu, "canceled", true);
            }
            c34446GSu.A03 = true;
            C273418w.A0C(c34446GSu.A02).markerStart(948059662, 0);
            C273418w.A0C(c34446GSu.A02).markerPoint(948059662, 0, "SEARCH_START");
            C34446GSu.A04(c34446GSu, str2, 948059662, 0);
        }
    }
}
