package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139526g2 {
    public EnumC115975cr A00;
    public boolean A01;
    public final EnumC115985cs A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final AtomicBoolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C139526g2(EnumC115975cr enumC115975cr, EnumC115985cs enumC115985cs, String str, String str2, String str3, String str4, String str5, String str6, AtomicBoolean atomicBoolean, boolean z, boolean z2, boolean z3) {
        this.A08 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A09 = atomicBoolean;
        this.A00 = enumC115975cr;
        this.A02 = enumC115985cs;
        this.A0A = z;
        this.A01 = z2;
        this.A07 = str4;
        this.A06 = str5;
        this.A0B = z3;
        this.A03 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C139526g2 c139526g2 = (C139526g2) obj;
                if (!AbstractC57752iI.A00(this.A08, c139526g2.A08) || !AbstractC57752iI.A00(this.A04, c139526g2.A04) || !AbstractC57752iI.A00(this.A05, c139526g2.A05) || !AbstractC57752iI.A00(this.A09, c139526g2.A09) || this.A02 != c139526g2.A02 || this.A00 != c139526g2.A00 || this.A0A != c139526g2.A0A || !AbstractC57752iI.A00(this.A03, c139526g2.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, this.A04, this.A05, this.A09, this.A00, this.A02, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A01)});
    }

    public C139526g2(EnumC115975cr enumC115975cr, EnumC115985cs enumC115985cs, String str, String str2, String str3, String str4, AtomicBoolean atomicBoolean, boolean z, boolean z2, boolean z3) {
        this.A08 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A09 = atomicBoolean;
        this.A00 = enumC115975cr;
        this.A02 = enumC115985cs;
        this.A0A = z;
        this.A01 = z2;
        this.A07 = XplatRemoteAsset.UNKNOWN;
        this.A06 = XplatRemoteAsset.UNKNOWN;
        this.A0B = false;
        this.A03 = str4;
    }

    public C139526g2(EnumC115975cr enumC115975cr, EnumC115985cs enumC115985cs, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        this.A08 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A09 = null;
        this.A00 = enumC115975cr;
        this.A02 = enumC115985cs;
        this.A0A = z;
        this.A01 = z2;
        this.A07 = XplatRemoteAsset.UNKNOWN;
        this.A06 = XplatRemoteAsset.UNKNOWN;
        this.A0B = false;
        this.A03 = str4;
    }

    public C139526g2(EnumC115975cr enumC115975cr, EnumC115985cs enumC115985cs, String str, String str2, String str3, String str4, AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        this.A08 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A09 = atomicBoolean;
        this.A00 = enumC115975cr;
        this.A02 = enumC115985cs;
        this.A0A = z;
        this.A01 = z2;
        this.A07 = XplatRemoteAsset.UNKNOWN;
        this.A06 = XplatRemoteAsset.UNKNOWN;
        this.A0B = false;
        this.A03 = str4;
    }
}
