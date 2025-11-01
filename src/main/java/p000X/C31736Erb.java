package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.Erb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31736Erb extends C0JW {
    public ThreadKey A00;
    public EnumC32484FMc A01;
    public Integer A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31736Erb) {
                C31736Erb c31736Erb = (C31736Erb) obj;
                if (this.A09 != c31736Erb.A09 || !C24750yX.areEqual(this.A06, c31736Erb.A06) || !C24750yX.areEqual(this.A00, c31736Erb.A00) || !C24750yX.areEqual(this.A07, c31736Erb.A07) || !C24750yX.areEqual(this.A08, c31736Erb.A08) || !C24750yX.areEqual(this.A04, c31736Erb.A04) || this.A01 != c31736Erb.A01 || !C24750yX.areEqual(this.A03, c31736Erb.A03) || !C24750yX.areEqual(this.A05, c31736Erb.A05) || !C24750yX.areEqual(this.A02, c31736Erb.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A01, (AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A07, (((AbstractC93734aB.A06(this.A09) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A00)) * 31)) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A02);
    }
}
