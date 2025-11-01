package p000X;

import com.facebook.pando.TreeJNI;
import com.facebook.pando.TreeWithGraphQL;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public abstract class L7K extends C47Z {
    public int A00(int i) {
        Integer optionalIntValueByHashCode = getOptionalIntValueByHashCode(i);
        if (optionalIntValueByHashCode != null) {
            return optionalIntValueByHashCode.intValue();
        }
        return 0;
    }

    public TreeWithGraphQL A01(int i) {
        TreeJNI treeJNIRequiredReinterpretByHashCode = requiredReinterpretByHashCode(i, TreeWithGraphQL.class);
        C24750yX.A0C(treeJNIRequiredReinterpretByHashCode);
        return (TreeWithGraphQL) treeJNIRequiredReinterpretByHashCode;
    }

    public abstract TreeWithGraphQL A02(int i);

    public abstract ImmutableList A03();

    public ImmutableList A04(int i) {
        ImmutableList treeListByHashCode = getTreeListByHashCode(i, TreeWithGraphQL.class);
        C24750yX.A0C(treeListByHashCode);
        return treeListByHashCode;
    }

    public abstract ImmutableList A05(int i);

    public ImmutableList A06(Enum r4) {
        C24750yX.A0G(r4, 1);
        ImmutableList stringListByHashCode = getStringListByHashCode(-1615615642);
        C24750yX.A0F(stringListByHashCode);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(stringListByHashCode);
        while (c4ggA0e.hasNext()) {
            Enum r0 = TreeJNI.parseEnum(AnonymousClass001.A0h(c4ggA0e), r4);
            C24750yX.A0C(r0);
            builderA0x.add((Object) r0);
        }
        return C1C4.A01(builderA0x);
    }

    public final Enum A07() {
        return A08(EnumC99874lS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -896505829);
    }

    public Enum A08(Enum r2, int i) {
        String stringValueByHashCode = getStringValueByHashCode(i);
        if (stringValueByHashCode == null) {
            return null;
        }
        Enum r0 = TreeJNI.parseEnum(stringValueByHashCode, r2);
        C24750yX.A0C(r0);
        return r0;
    }

    public final String A09() {
        return A0B(111972721);
    }

    public final String A0A() {
        return A0B(3556653);
    }

    public abstract String A0B(int i);

    public boolean A0C(int i) {
        Boolean optionalBooleanValueByHashCode = getOptionalBooleanValueByHashCode(i);
        if (optionalBooleanValueByHashCode != null) {
            return optionalBooleanValueByHashCode.booleanValue();
        }
        return false;
    }
}
