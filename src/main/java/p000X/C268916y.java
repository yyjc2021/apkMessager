package p000X;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.16y */
/* loaded from: classes.dex */
public final class C268916y<T extends Enum<T>> extends AbstractC19080nT<T> implements EnumEntries<T>, Serializable {
    public final Enum[] entries;

    private final Object writeReplace() {
        Enum[] enumArr = this.entries;
        C24750yX.A0G(enumArr, 1);
        C268716w c268716w = new C268716w();
        Class<?> componentType = enumArr.getClass().getComponentType();
        C24750yX.A0F(componentType);
        c268716w.f24c = componentType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c268716w;
    }

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.entries.length;
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        C24750yX.A0G(r3, 0);
        return AbstractC061004r.A04(this.entries, r3.ordinal()) == r3;
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        int length = this.entries.length;
        if (i < 0 || i >= length) {
            AbstractC18550mR.A00(i, length);
        }
        return this.entries[i];
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        C24750yX.A0G(r3, 0);
        int iOrdinal = r3.ordinal();
        if (AbstractC061004r.A04(this.entries, iOrdinal) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p000X.AbstractC19080nT, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        C24750yX.A0G(obj, 0);
        return indexOf(obj);
    }

    public C268916y(Enum[] enumArr) {
        this.entries = enumArr;
    }
}
