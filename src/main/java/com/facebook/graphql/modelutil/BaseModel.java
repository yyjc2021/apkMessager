package com.facebook.graphql.modelutil;

import android.util.SparseArray;
import com.facebook.common.stringformat.StringFormatUtil;
import p000X.AnonymousClass001;
import p000X.HTY;
import p000X.InterfaceC39441nf;
import p000X.TWK;

/* loaded from: classes11.dex */
public abstract class BaseModel extends HTY implements InterfaceC39441nf {
    public static final Object A00 = AnonymousClass001.A0S();

    public static String A04(SparseArray sparseArray, SparseArray sparseArray2) {
        sparseArray.clear();
        String str = (String) sparseArray.get(-2073950043);
        return str == null ? (String) sparseArray2.get(-2073950043) : str;
    }

    public static void A05(TWK twk, BaseModelWithTree baseModelWithTree) {
        twk.A1V(94851343, baseModelWithTree.A0F(94851343));
        twk.A1U();
    }

    @Override // p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public String getTypeName() {
        if (isValid()) {
            return super.getTypeName();
        }
        return null;
    }

    @Override // com.facebook.graphservice.tree.TreeJNI
    public String toString() {
        return isValid() ? super.toString() : StringFormatUtil.formatStrLocaleSafe("%s@%x", AnonymousClass001.A0Y(this), Integer.valueOf(hashCode()));
    }
}
