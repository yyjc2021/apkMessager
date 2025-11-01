package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.9HV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HV extends C0JW {
    public final String A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final List A06;
    public final List A07;

    @NeverInline
    public C9HV(String str, String str2, String str3, List list, List list2, List list3, List list4, List list5) {
        this.A01 = str;
        this.A02 = str2;
        this.A06 = list;
        this.A07 = list2;
        this.A04 = list3;
        this.A05 = list4;
        this.A03 = list5;
        this.A00 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HV) {
                C9HV c9hv = (C9HV) obj;
                if (!C24750yX.areEqual(this.A01, c9hv.A01) || !C24750yX.areEqual(this.A02, c9hv.A02) || !C24750yX.areEqual(this.A06, c9hv.A06) || !C24750yX.areEqual(this.A07, c9hv.A07) || !C24750yX.areEqual(this.A04, c9hv.A04) || !C24750yX.areEqual(this.A05, c9hv.A05) || !C24750yX.areEqual(this.A03, c9hv.A03) || !C24750yX.areEqual(this.A00, c9hv.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A06, ((C18P.A05(this.A01) * 31) + C18P.A05(this.A02)) * 31))))) + AbstractC93734aB.A04(this.A00);
    }
}
