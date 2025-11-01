package p000X;

import java.util.HashSet;

/* loaded from: classes9.dex */
public final class OL2 extends HashSet {

    /* renamed from: $t */
    public final int f3037$t;

    public OL2(int i) {
        Object obj;
        this.f3037$t = i;
        switch (i) {
            case 0:
                add("street-address");
                add("address-line1");
                add("address-line2");
                add("address-line3");
                add("address-level1");
                add("address-level2");
                add("address-level3");
                add("address-level4");
                add("country");
                add("country-name");
                obj = "postal-code";
                break;
            case 1:
                obj = "email";
                break;
            case 2:
                add("name");
                add("given-name");
                obj = "family-name";
                break;
            case 3:
                add("tel");
                add("tel-country-code");
                add("tel-national");
                add("tel-area-code");
                add("tel-local");
                add("tel-local-prefix");
                obj = "tel-local-suffix";
                break;
            case 4:
                addAll(C0Cj.A0m);
                addAll(C0Cj.A0o);
                add(AbstractC061304u.A1H);
                obj = AbstractC061304u.A2A;
                break;
            case 5:
                AnonymousClass001.A1J(this, 3931002);
                AnonymousClass001.A1J(this, 3931003);
                AnonymousClass001.A1J(this, 3931004);
                return;
            default:
                add(SX7.A1D);
                add(SX7.A1J);
                add(SX7.A0K);
                add(SX7.A1P);
                add(SX7.A1F);
                add(SX7.A1O);
                add(SX7.A1M);
                add(SX7.A1N);
                obj = SX7.A1I;
                break;
        }
        add(obj);
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.f3037$t) {
            case 0:
                if (obj instanceof String) {
                    return super.contains(obj);
                }
                return false;
            case 1:
                if (obj instanceof String) {
                    return super.contains(obj);
                }
                return false;
            case 2:
                if (obj instanceof String) {
                    return super.contains(obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.contains(obj);
                }
                return false;
            case 4:
                if (obj instanceof C061204t) {
                    return super.contains(obj);
                }
                return false;
            case 5:
                if (obj == null || (obj instanceof Integer)) {
                    return super.contains(obj);
                }
                return false;
            case 6:
                if (obj instanceof SX7) {
                    return super.contains(obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        switch (this.f3037$t) {
            case 0:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return false;
            case 1:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return false;
            case 2:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return false;
            case 3:
                if (obj instanceof String) {
                    return super.remove(obj);
                }
                return false;
            case 4:
                if (obj instanceof C061204t) {
                    return super.remove(obj);
                }
                return false;
            case 5:
                if (obj == null || (obj instanceof Integer)) {
                    return super.remove(obj);
                }
                return false;
            case 6:
                if (obj instanceof SX7) {
                    return super.remove(obj);
                }
                return false;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        switch (this.f3037$t) {
            case 0:
                return super.size();
            case 1:
                return super.size();
            case 2:
                return super.size();
            case 3:
                return super.size();
            case 4:
                return super.size();
            case 5:
                return super.size();
            case 6:
                return super.size();
            default:
                return super.size();
        }
    }
}
