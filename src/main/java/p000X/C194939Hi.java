package p000X;

import android.net.Uri;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.9Hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194939Hi extends C0JW {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Uri A03;
    public final View.OnClickListener A04;
    public final EnumC34131dQ A05;
    public final EnumC45771zl A06;
    public final C209299xJ A07;
    public final C209299xJ A08;
    public final C9Z8 A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final List A0C;
    public final boolean A0D;

    @NeverInline
    public C194939Hi(Uri uri, View.OnClickListener onClickListener, EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, C209299xJ c209299xJ, C209299xJ c209299xJ2, C9Z8 c9z8, CharSequence charSequence, CharSequence charSequence2, List list, int i, int i2, long j, boolean z) {
        C18P.A1I(c9z8, charSequence);
        this.A09 = c9z8;
        this.A0B = charSequence;
        this.A0A = charSequence2;
        this.A02 = j;
        this.A0C = list;
        this.A05 = enumC34131dQ;
        this.A06 = enumC45771zl;
        this.A01 = i;
        this.A00 = i2;
        this.A07 = c209299xJ;
        this.A08 = c209299xJ2;
        this.A0D = z;
        this.A03 = uri;
        this.A04 = onClickListener;
    }

    @NeverInline
    public static C194939Hi A00(EnumC34131dQ enumC34131dQ, C9Z8 c9z8, CharSequence charSequence) {
        return new C194939Hi(null, null, enumC34131dQ, EnumC45771zl.SIZE_32, null, null, c9z8, charSequence, null, C17700kr.A00, 0, 0, 3000L, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C194939Hi) {
                C194939Hi c194939Hi = (C194939Hi) obj;
                if (this.A09 != c194939Hi.A09 || !C24750yX.areEqual(this.A0B, c194939Hi.A0B) || !C24750yX.areEqual(this.A0A, c194939Hi.A0A) || this.A02 != c194939Hi.A02 || !C24750yX.areEqual(this.A0C, c194939Hi.A0C) || this.A05 != c194939Hi.A05 || this.A06 != c194939Hi.A06 || this.A01 != c194939Hi.A01 || this.A00 != c194939Hi.A00 || !C24750yX.areEqual(this.A07, c194939Hi.A07) || !C24750yX.areEqual(this.A08, c194939Hi.A08) || this.A0D != c194939Hi.A0D || !C24750yX.areEqual(this.A03, c194939Hi.A03) || !C24750yX.areEqual(this.A04, c194939Hi.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((AbstractC56782gY.A01((((((((AnonymousClass002.A03(this.A06, (AnonymousClass002.A03(this.A0C, AnonymousClass002.A01(this.A02, (AnonymousClass002.A03(this.A0B, C18N.A06(this.A09)) + AnonymousClass001.A00(this.A0A)) * 31)) + AnonymousClass001.A00(this.A05)) * 31) + this.A01) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A08)) * 31, this.A0D) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A04)) * 31;
        int iA00 = AbstractC56782gY.A00();
        return ((iA01 + iA00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NotificationData(type=");
        sbA0k.append(this.A09);
        sbA0k.append(", text=");
        sbA0k.append((Object) this.A0B);
        sbA0k.append(", subtitleText=");
        sbA0k.append((Object) this.A0A);
        sbA0k.append(C18M.A00(118));
        sbA0k.append(this.A02);
        sbA0k.append(", actorIds=");
        sbA0k.append(this.A0C);
        sbA0k.append(AbstractC22351AkC.A00(19));
        sbA0k.append(this.A05);
        sbA0k.append(", iconSize=");
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC36434HSp.A00(159));
        sbA0k.append(this.A01);
        sbA0k.append(", iconBackgroundDrawableResId=");
        sbA0k.append(this.A00);
        sbA0k.append(", primaryAction=");
        sbA0k.append(this.A07);
        sbA0k.append(", secondaryAction=");
        sbA0k.append(this.A08);
        sbA0k.append(", leftAlignTitleText=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC22351AkC.A00(32));
        sbA0k.append(this.A03);
        sbA0k.append(", contentClickCallback=");
        sbA0k.append(this.A04);
        sbA0k.append(", useLoadingProgress=");
        sbA0k.append(false);
        sbA0k.append(", shouldVibrate=");
        sbA0k.append(false);
        return C18P.A0o(sbA0k);
    }
}
