package p000X;

import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;

/* renamed from: X.Ap3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22641Ap3 extends C0JW {
    public final int A00;
    public final Uri A01;
    public final Uri A02;
    public final Uri A03;
    public final JKm A04;
    public final C46118Lqn A05;
    public final Sticker A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final String A0A;

    public C22641Ap3(Uri uri, Uri uri2, Uri uri3, JKm jKm, C46118Lqn c46118Lqn, String str, String str2, int i, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(uri, 3);
        this.A07 = str;
        this.A05 = c46118Lqn;
        this.A03 = uri;
        this.A01 = uri2;
        this.A09 = z;
        this.A0A = str2;
        this.A02 = uri3;
        this.A00 = i;
        this.A04 = jKm;
        String str3 = c46118Lqn.A02;
        this.A08 = str3;
        TriState triState = TriState.YES;
        StickerCapabilities stickerCapabilitiesA01 = AbstractC1718680i.A01(triState, null, triState, null, null, null, null);
        AvatarStickerMetadata avatarStickerMetadata = new AvatarStickerMetadata(c46118Lqn.A03, i, str3, str2, z);
        C143476nB c143476nB = new C143476nB();
        c143476nB.A0D = str;
        c143476nB.A0E = c46118Lqn.A01;
        c143476nB.A0B = avatarStickerMetadata;
        c143476nB.A0F = "2191329907595522";
        c143476nB.A0A = EnumC143496nE.AVATAR;
        c143476nB.A08 = uri;
        c143476nB.A01 = uri2;
        c143476nB.A03(stickerCapabilitiesA01);
        this.A06 = c143476nB.A00();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22641Ap3) {
                C22641Ap3 c22641Ap3 = (C22641Ap3) obj;
                if (!C24750yX.areEqual(this.A07, c22641Ap3.A07) || !C24750yX.areEqual(this.A05, c22641Ap3.A05) || !C24750yX.areEqual(this.A03, c22641Ap3.A03) || !C24750yX.areEqual(this.A01, c22641Ap3.A01) || this.A09 != c22641Ap3.A09 || !C24750yX.areEqual(this.A0A, c22641Ap3.A0A) || !C24750yX.areEqual(this.A02, c22641Ap3.A02) || this.A00 != c22641Ap3.A00 || !C24750yX.areEqual(this.A04, c22641Ap3.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A04, (((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, AbstractC93734aB.A03(this.A07))) + AnonymousClass001.A00(this.A01)) * 31, this.A09) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A02(this.A02)) * 31) + this.A00) * 31);
    }
}
