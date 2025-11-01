package p000X;

import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import java.util.Map;

/* renamed from: X.8pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186348pq extends C0JW {

    /* renamed from: $t */
    public final int f414$t = 0;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C186348pq(C186318pn c186318pn, BTQ btq, C8HE c8he, Integer num, List list, Map map) {
        C24750yX.A0G(list, 1);
        this.A04 = list;
        this.A05 = map;
        this.A03 = c186318pn;
        this.A01 = c8he;
        this.A00 = btq;
        this.A02 = num;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f414$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186348pq)) {
                return false;
            }
            C186348pq c186348pq = (C186348pq) obj;
            if (c186348pq.f414$t != 1 || !C24750yX.areEqual(this.A02, c186348pq.A02) || !C24750yX.areEqual(this.A05, c186348pq.A05) || !C24750yX.areEqual(this.A03, c186348pq.A03) || !C24750yX.areEqual(this.A01, c186348pq.A01) || !C24750yX.areEqual(this.A04, c186348pq.A04)) {
                return false;
            }
            obj2 = this.A00;
            obj3 = c186348pq.A00;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C186348pq)) {
                return false;
            }
            C186348pq c186348pq2 = (C186348pq) obj;
            if (c186348pq2.f414$t != 0 || !C24750yX.areEqual(this.A04, c186348pq2.A04) || !C24750yX.areEqual(this.A05, c186348pq2.A05) || !C24750yX.areEqual(this.A03, c186348pq2.A03) || !C24750yX.areEqual(this.A01, c186348pq2.A01) || !C24750yX.areEqual(this.A00, c186348pq2.A00)) {
                return false;
            }
            obj2 = this.A02;
            obj3 = c186348pq2.A02;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        int iA02;
        if (this.f414$t != 0) {
            iA03 = (((((AnonymousClass002.A03(this.A05, C18N.A06(this.A02)) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A04)) * 31;
            iA02 = AbstractC93734aB.A02(this.A00);
        } else {
            iA03 = (AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A05, C18N.A06(this.A04)))) + AnonymousClass001.A00(this.A00)) * 31;
            iA02 = AbstractC93734aB.A02(this.A02);
        }
        return iA03 + iA02;
    }

    public String toString() {
        if (this.f414$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridViewModel(items=");
        sbA0k.append(this.A04);
        sbA0k.append(", videoSizeMap=");
        sbA0k.append(this.A05);
        sbA0k.append(", gridLayoutStrategy=");
        sbA0k.append(this.A03);
        sbA0k.append(", floatingLayoutConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", floatingGridViewModel=");
        sbA0k.append(this.A00);
        sbA0k.append(", gridBackgroundColor=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    public C186348pq(MigComposerColorTheme migComposerColorTheme, InterfaceC161547hI interfaceC161547hI, Capabilities capabilities, C130886Ds c130886Ds, C60X c60x, C112255Nq c112255Nq) {
        C24750yX.A0G(c60x, 2);
        this.A02 = c112255Nq;
        this.A05 = c60x;
        this.A03 = interfaceC161547hI;
        this.A01 = migComposerColorTheme;
        this.A04 = c130886Ds;
        this.A00 = capabilities;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C186348pq(MigComposerColorTheme migComposerColorTheme, C60X c60x, C112255Nq c112255Nq, int i) {
        C60X c60x2 = c60x;
        MigComposerColorTheme migComposerColorTheme2 = migComposerColorTheme;
        this((i & 8) != 0 ? null : migComposerColorTheme2, (InterfaceC161547hI) null, (Capabilities) null, (C130886Ds) null, (i & 2) != 0 ? C60V.A00 : c60x2, c112255Nq);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C186348pq(C186318pn c186318pn, C8HE c8he, Integer num, List list, Map map, int i) {
        Integer num2 = num;
        this(c186318pn, (BTQ) null, c8he, (i & 32) != 0 ? null : num2, list, map);
    }
}
