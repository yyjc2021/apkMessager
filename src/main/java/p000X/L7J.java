package p000X;

import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class L7J extends AbstractC90474Kd {
    public final Map A00 = new LinkedHashMap();

    @Override // p000X.L7K
    public int A00(int i) {
        Object objValueOf;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objValueOf = map.get(numValueOf);
        } else {
            objValueOf = map.get(numValueOf);
            if (objValueOf == null) {
                objValueOf = Integer.valueOf(super.A00(i));
                map.put(numValueOf, objValueOf);
            }
        }
        return AnonymousClass001.A01(objValueOf);
    }

    @Override // p000X.L7K
    public TreeWithGraphQL A01(int i) {
        Object objA01;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objA01 = map.get(numValueOf);
        } else {
            objA01 = map.get(numValueOf);
            if (objA01 == null) {
                objA01 = super.A01(i);
                map.put(numValueOf, objA01);
            }
        }
        return (TreeWithGraphQL) objA01;
    }

    @Override // p000X.AbstractC90474Kd, p000X.L7K
    public TreeWithGraphQL A02(int i) {
        Object objA02;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objA02 = map.get(numValueOf);
        } else {
            objA02 = map.get(numValueOf);
            if (objA02 == null) {
                objA02 = super.A02(i);
                map.put(numValueOf, objA02);
            }
        }
        return (TreeWithGraphQL) objA02;
    }

    @Override // p000X.L7K
    public ImmutableList A03() {
        Object optionalTreeListByHashCode;
        Map map = this.A00;
        if (map.containsKey(-483275299)) {
            optionalTreeListByHashCode = map.get(-483275299);
        } else {
            optionalTreeListByHashCode = map.get(-483275299);
            if (optionalTreeListByHashCode == null) {
                optionalTreeListByHashCode = getOptionalTreeListByHashCode(-483275299, TreeWithGraphQL.class);
                map.put(-483275299, optionalTreeListByHashCode);
            }
        }
        return (ImmutableList) optionalTreeListByHashCode;
    }

    @Override // p000X.L7K
    public ImmutableList A04(int i) {
        Object objA04;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objA04 = map.get(numValueOf);
        } else {
            objA04 = map.get(numValueOf);
            if (objA04 == null) {
                objA04 = super.A04(i);
                map.put(numValueOf, objA04);
            }
        }
        return (ImmutableList) objA04;
    }

    @Override // p000X.L7K
    public ImmutableList A05(int i) {
        Object stringListByHashCode;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            stringListByHashCode = map.get(numValueOf);
        } else {
            stringListByHashCode = map.get(numValueOf);
            if (stringListByHashCode == null) {
                stringListByHashCode = getStringListByHashCode(i);
                C24750yX.A0C(stringListByHashCode);
                map.put(numValueOf, stringListByHashCode);
            }
        }
        return (ImmutableList) stringListByHashCode;
    }

    @Override // p000X.L7K
    public ImmutableList A06(Enum r4) {
        Object objA06;
        C24750yX.A0G(r4, 1);
        Map map = this.A00;
        if (map.containsKey(-1615615642)) {
            objA06 = map.get(-1615615642);
        } else {
            objA06 = map.get(-1615615642);
            if (objA06 == null) {
                objA06 = super.A06(r4);
                map.put(-1615615642, objA06);
            }
        }
        return (ImmutableList) objA06;
    }

    @Override // p000X.L7K
    public Enum A08(Enum r4, int i) {
        Object objA08;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objA08 = map.get(numValueOf);
        } else {
            objA08 = map.get(numValueOf);
            if (objA08 == null) {
                objA08 = super.A08(r4, i);
                map.put(numValueOf, objA08);
            }
        }
        return (Enum) objA08;
    }

    @Override // p000X.L7K
    public String A0B(int i) {
        Object stringValueByHashCode;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            stringValueByHashCode = map.get(numValueOf);
        } else {
            stringValueByHashCode = map.get(numValueOf);
            if (stringValueByHashCode == null) {
                stringValueByHashCode = getStringValueByHashCode(i);
                map.put(numValueOf, stringValueByHashCode);
            }
        }
        return (String) stringValueByHashCode;
    }

    @Override // p000X.L7K
    public boolean A0C(int i) {
        Object objValueOf;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objValueOf = map.get(numValueOf);
        } else {
            objValueOf = map.get(numValueOf);
            if (objValueOf == null) {
                objValueOf = Boolean.valueOf(super.A0C(i));
                map.put(numValueOf, objValueOf);
            }
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public double A0E(int i) {
        Object objValueOf;
        Map map = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
            objValueOf = map.get(numValueOf);
        } else {
            objValueOf = map.get(numValueOf);
            if (objValueOf == null) {
                Double optionalDoubleValueByHashCode = getOptionalDoubleValueByHashCode(i);
                objValueOf = Double.valueOf(optionalDoubleValueByHashCode != null ? optionalDoubleValueByHashCode.doubleValue() : 0.0d);
                map.put(numValueOf, objValueOf);
            }
        }
        return ((Number) objValueOf).doubleValue();
    }

    public long A0F() {
        Object objValueOf;
        Map map = this.A00;
        if (map.containsKey(140925729)) {
            objValueOf = map.get(140925729);
        } else {
            objValueOf = map.get(140925729);
            if (objValueOf == null) {
                Long optionalTimeValueByHashCode = getOptionalTimeValueByHashCode(140925729);
                objValueOf = Long.valueOf(optionalTimeValueByHashCode != null ? optionalTimeValueByHashCode.longValue() : 0L);
                map.put(140925729, objValueOf);
            }
        }
        return AnonymousClass001.A07(objValueOf);
    }
}
