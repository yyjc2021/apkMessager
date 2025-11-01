package com.facebook.graphql.model;

import com.facebook.graphql.modelutil.BaseModelWithTree;
import p000X.InterfaceC39431ne;
import p000X.SCP;

/* loaded from: classes11.dex */
public final class GraphQLEntity extends BaseModelWithTree implements InterfaceC39431ne {
    public GraphQLEntity(int i, int[] iArr) {
        super(i, iArr);
    }

    public static SCP A00(String str) {
        SCP scpA0Y = SCP.A0Y(null, 440617967);
        scpA0Y.A1u(str);
        return scpA0Y;
    }

    @Override // com.facebook.graphql.modelutil.BaseModel, p000X.HTY, com.facebook.graphservice.tree.TreeJNI, com.facebook.graphservice.interfaces.Tree
    public final String getTypeName() {
        return isValidGraphServicesJNIModel() ? super.getTypeName() : A0T(-2073950043);
    }
}
