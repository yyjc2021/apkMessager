package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.Hel, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36876Hel extends AbstractC36875Hek {
    public final Map A00;
    public final Map A01;
    public final LEF A02;
    public final C36878Hen A03;
    public final String A04;
    public final Map A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36876Hel(LEF lef, C36878Hen c36878Hen, String str, Map map) {
        super(lef, c36878Hen, str);
        C18Q.A0W(str, map, c36878Hen);
        this.A04 = str;
        this.A05 = map;
        this.A03 = c36878Hen;
        this.A02 = lef;
        this.A00 = map;
        this.A01 = map;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36876Hel) {
                C36876Hel c36876Hel = (C36876Hel) obj;
                if (!C24750yX.areEqual(this.A04, c36876Hel.A04) || !C24750yX.areEqual(this.A05, c36876Hel.A05) || !C24750yX.areEqual(this.A03, c36876Hel.A03) || this.A02 != c36876Hel.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, AbstractC93734aB.A03(this.A04))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Single(_appId=");
        sbA0k.append(this.A04);
        sbA0k.append(", params=");
        sbA0k.append(this.A05);
        sbA0k.append(", _cacheTtl=");
        sbA0k.append(this.A03);
        sbA0k.append(", _queryPurpose=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
